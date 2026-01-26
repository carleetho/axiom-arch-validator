import { useState, useEffect, useCallback } from 'react';
import { repositoryService, BitacoraResponse } from '../services/repositoryService';
import { auditService, AuditReport } from '../services/auditService';
import { ApiError } from '../services/apiClient';

// Keeping the shape compatible with UI where possible
export interface RepositoryInfo {
  rootPath: string | null;
  remoteOrigin: string | null;
  branch: string | null; // Not provided by current backend
  commit: string | null; // Not provided by current backend
  dirtyState: 'CLEAN' | 'DIRTY' | 'UNKNOWN'; // Not provided
  lastSyncTimestamp: string | null;
  detectedProject: string | null;
  isConnected: boolean;
  // New fields
  currentFocus?: string | null;
  validationStatus?: string | null;
  activeRequirement?: string | null;
  lastAction?: string | null;
  modules?: string[] | null;
}

export interface ValidationItem {
    name: string;
    expected: string;
    detected: string;
    isValid: boolean;
}

const useRepository = () => {
    const [repoInfo, setRepoInfo] = useState<RepositoryInfo>({
        rootPath: null,
        remoteOrigin: null,
        branch: null,
        commit: null,
        dirtyState: 'UNKNOWN',
        lastSyncTimestamp: null,
        detectedProject: null,
        isConnected: false,
    });

    const [validationItems, setValidationItems] = useState<ValidationItem[]>([]);
    const [detectedModules, setDetectedModules] = useState<any[]>([]); // simplified
    const [localPath, setLocalPath] = useState<string>('');
    const [isLoading, setIsLoading] = useState<boolean>(false);
    const [error, setError] = useState<string | null>(null);
    const [auditReport, setAuditReport] = useState<AuditReport | null>(null);

    const mapBitacoraToInfo = (bitacora: BitacoraResponse): RepositoryInfo => ({
        rootPath: bitacora.projectRoot,
        remoteOrigin: 'Origin', // Placeholder
        branch: null,
        commit: null,
        dirtyState: 'UNKNOWN',
        lastSyncTimestamp: bitacora.lastAudit,
        detectedProject: 'BudgetPro', // If we have Bitacora, valid generic assumption or from status
        isConnected: true,
        currentFocus: bitacora.currentFocus,
        validationStatus: bitacora.validationStatus,
        activeRequirement: bitacora.activeRequirement,
        lastAction: bitacora.lastAction,
        modules: bitacora.modules,
    });

    const fetchRepositoryInfo = useCallback(async () => {
        setIsLoading(true);
        setError(null);
        try {
            const data = await repositoryService.getRepositoryInfo();
            setRepoInfo(mapBitacoraToInfo(data));
            setDetectedModules(data.modules.map(m => ({ name: m })));
        } catch (err: any) {
             // 404 is expected if not connected
             if (err instanceof ApiError && err.status === 404) {
                 clearConnectionState();
             } else {
                 console.error('Error fetching repo info:', err);
                 // Don't set error on global load to avoid annoying alerts if just not connected
             }
        } finally {
            setIsLoading(false);
        }
    }, []);

    const selectLocalFolder = useCallback(async () => {
        setIsLoading(true);
        setError(null);
        try {
            // MVP: Prompt user for path or use backend suggestion
            // First try to get a path suggestion (simulating file picker)
            let path = '';
            try {
                const suggestion = await repositoryService.selectFolder();
                path = suggestion.path;
            } catch {
                path = '/home/user/projects/my-repo';
            }

            const inputPath = window.prompt("Enter local repository path:", path);
            if (!inputPath) {
                setIsLoading(false);
                return;
            }

            const initInfo = await repositoryService.selectRepository(inputPath);
            setLocalPath(initInfo.path);
            
            // Refresh full info
            await fetchRepositoryInfo();

        } catch (err: any) {
            console.error('Error selecting folder:', err);
            setError(err.message || 'Failed to select folder');
            clearConnectionState();
        } finally {
            setIsLoading(false);
        }
    }, [fetchRepositoryInfo]);

    const executeAudit = useCallback(async () => {
        setIsLoading(true);
        setError(null);
        try {
            const report = await auditService.executeAudit();
            setAuditReport(report);
            await fetchRepositoryInfo(); // Refresh state
        } catch (err: any) {
            console.error('Audit failed:', err);
            setError(err.message || 'Audit execution failed');
        } finally {
            setIsLoading(false);
        }
    }, [fetchRepositoryInfo]);

    const clearConnectionState = () => {
        setRepoInfo({
            rootPath: null,
            remoteOrigin: null,
            branch: null,
            commit: null,
            dirtyState: 'UNKNOWN',
            lastSyncTimestamp: null,
            detectedProject: null,
            isConnected: false,
        });
        setValidationItems([]);
        setDetectedModules([]);
        setLocalPath('');
        setAuditReport(null);
    };

    const clearConnection = useCallback(async () => {
        clearConnectionState();
        // Ideally tell backend to clear session if endpoint existed
    }, []);

    // Initial load
    useEffect(() => {
        fetchRepositoryInfo();
    }, [fetchRepositoryInfo]);

    return {
        repoInfo,
        validationItems,
        detectedModules,
        localPath,
        isLoading,
        error,
        auditReport,
        selectLocalFolder,
        executeAudit,
        clearConnection,
        refreshInfo: fetchRepositoryInfo,
        setLocalPath // Expose if needed for UI input binding
    };
};

export default useRepository;
