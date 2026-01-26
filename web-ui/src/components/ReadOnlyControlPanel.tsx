import useRepository from '../hooks/useRepository';
import Card from './common/Card';
import Button from './common/Button';
import IconWrapper from './common/IconWrapper';
import Badge from './common/Badge';

// Assets from Figma
const imgIcon8 = "https://www.figma.com/api/mcp/asset/653bcb89-db1d-46d1-91be-de9df27f08c5";
const imgIcon9 = "https://www.figma.com/api/mcp/asset/9f4daf8e-8cb1-4d84-aa8c-a8a6aa97d737";
const imgIcon10 = "https://www.figma.com/api/mcp/asset/3ae91972-a6d3-486c-ab59-7b5adab1766f";
const imgIcon11 = "https://www.figma.com/api/mcp/asset/10865c58-5d4f-4ee6-a7e2-15d05863ded5";
const imgIcon12 = "https://www.figma.com/api/mcp/asset/8fb326e6-d503-4a29-9b3d-b68dc4d4fba5";
const imgIcon13 = "https://www.figma.com/api/mcp/asset/aede8049-8b02-4902-a2bd-67be687d19c6";

export default function ReadOnlyControlPanel() {
  const {
    repoInfo,
    validationItems,
    detectedModules,
    localPath,
    isLoading,
    error,
    selectLocalFolder,
    clearConnection,
  } = useRepository();

  const formatValue = (value: string | null | undefined): string => {
    return value || '—';
  };

  return (
    <div className="pt-[140px] px-6 pb-8 flex flex-col gap-6 items-start w-full max-w-[1152px] mx-auto">
        {/* Title Section */}
        <div className="flex flex-col gap-2 items-start relative w-full">
          <h1 className="font-roboto font-bold leading-9 text-neutral-50 text-3xl">
            Workspace / Repo Connector
          </h1>
          <p className="font-roboto font-normal leading-6 text-neutral-50 text-base">
            Local BudgetPro repository connection and validation
          </p>
        </div>

        {/* Error Alert */}
        {error && (
            <div className="w-full bg-red-900/30 border border-red-500 text-red-100 px-4 py-3 rounded relative" role="alert">
                <strong className="font-bold">Error: </strong>
                <span className="block sm:inline">{error}</span>
            </div>
        )}
        
        {/* Loading Indicator */}
        {isLoading && (
            <div className="w-full text-neutral-50 text-center animate-pulse">
                Processing request...
            </div>
        )}

        {/* Connection Status Card */}
        <Card className="flex flex-col items-start p-6 gap-4">
          <div className="border-b border-neutral-50 flex gap-3 h-[65px] items-center pb-px relative w-full">
            <div className={`border-2 h-12 relative rounded-lg px-4 py-2 ${repoInfo.isConnected ? 'border-success' : 'border-neutral-50'}`}>
              <p className={`font-roboto font-bold leading-7 text-lg ${repoInfo.isConnected ? 'text-success' : 'text-neutral-50'}`}>
                {repoInfo.isConnected ? 'CONNECTED' : 'NOT CONNECTED'}
              </p>
            </div>
            <div className="flex-1">
              <p className="font-roboto font-normal leading-5 text-neutral-50 text-sm">Detected Project</p>
              <p className="font-roboto font-semibold leading-6 text-neutral-50 text-base">{formatValue(repoInfo.detectedProject)}</p>
            </div>
          </div>
          
          <div className="w-full flex flex-col gap-4">
            <div className="flex flex-col gap-1 w-full">
              <p className="font-roboto font-normal text-neutral-50 text-sm">Root Path (Local)</p>
              <div className="border border-neutral-50 h-[38px] rounded w-full flex items-center px-3 bg-neutral-900">
                <p className="font-cousine text-neutral-50 text-sm truncate">{formatValue(repoInfo.rootPath)}</p>
              </div>
            </div>

            <div className="flex flex-col gap-1 w-full">
              <p className="font-roboto font-normal text-neutral-50 text-sm">Git Remote Origin (Read-only)</p>
              <div className="border border-neutral-50 h-[38px] rounded w-full flex items-center px-3 bg-neutral-900">
                <p className="font-cousine text-neutral-50 text-sm truncate">{formatValue(repoInfo.remoteOrigin)}</p>
              </div>
            </div>

            <div className="grid grid-cols-2 gap-4 w-full">
              <div className="flex flex-col gap-1">
                <div className="flex items-center gap-1">
                  <IconWrapper src={imgIcon8} size="sm" />
                  <p className="font-roboto font-normal text-neutral-50 text-sm">Branch</p>
                </div>
                <div className="border border-neutral-50 h-[38px] rounded w-full flex items-center px-3 bg-neutral-900">
                  <p className="font-cousine text-neutral-50 text-sm truncate">{formatValue(repoInfo.branch)}</p>
                </div>
              </div>
              <div className="flex flex-col gap-1">
                <div className="flex items-center gap-1">
                  <IconWrapper src={imgIcon9} size="sm" />
                  <p className="font-roboto font-normal text-neutral-50 text-sm">Commit</p>
                </div>
                <div className="border border-neutral-50 h-[38px] rounded w-full flex items-center px-3 bg-neutral-900">
                  <p className="font-cousine text-neutral-50 text-sm truncate">{formatValue(repoInfo.commit)}</p>
                </div>
              </div>
            </div>

            <div className="grid grid-cols-2 gap-4 w-full">
              <div className="flex flex-col gap-1">
                <p className="font-roboto font-normal text-neutral-50 text-sm">Dirty State</p>
                <div className="border border-neutral-50 h-[38px] rounded w-full flex items-center px-3 bg-neutral-900">
                  <p className="font-roboto font-semibold text-neutral-50 text-sm">
                    {repoInfo.dirtyState === 'CLEAN' ? 'CLEAN' : repoInfo.dirtyState === 'DIRTY' ? 'DIRTY' : '—'}
                  </p>
                </div>
              </div>
              <div className="flex flex-col gap-1">
                <p className="font-roboto font-normal text-neutral-50 text-sm">Last Sync Timestamp</p>
                <div className="border border-neutral-50 h-[38px] rounded w-full flex items-center px-3 bg-neutral-900">
                  <p className="font-roboto text-neutral-50 text-sm truncate">{formatValue(repoInfo.lastSyncTimestamp)}</p>
                </div>
              </div>
            </div>
          </div>
        </Card>

        {/* Select Local Repository Card */}
        <Card className="flex flex-col gap-4 p-6">
          <div className="flex items-center gap-2">
            <IconWrapper src={imgIcon10} size="lg" />
            <h2 className="font-roboto font-semibold text-neutral-50 text-2xl">Select Local Repository</h2>
          </div>
          
          <div className="w-full">
             <div className="flex flex-col gap-2 w-full mb-4">
               <p className="font-roboto font-normal text-neutral-50 text-sm">Local Filesystem Path</p>
               <div className="border border-neutral-50 h-[38px] rounded w-full flex items-center px-3 bg-neutral-900">
                 <p className="font-cousine text-neutral-50 text-sm truncate">{formatValue(localPath)}</p>
               </div>
             </div>
             <div className="flex gap-3 w-full">
               <Button onClick={selectLocalFolder} icon={imgIcon11}>
                 Select Local BudgetPro Folder
               </Button>
               <Button variant="outline" onClick={clearConnection}>
                 Clear Connection
               </Button>
             </div>
          </div>
        </Card>

        {/* Repo URL Card */}
        <Card className="p-6">
          <h2 className="font-roboto font-semibold text-neutral-50 text-2xl mb-4">Repo URL (metadata only)</h2>
          <p className="font-roboto font-normal text-neutral-50 text-sm mb-4">For display/verification only. This does not establish a connection.</p>
          
          <div className="border border-neutral-50 h-[38px] rounded w-full flex items-center px-4 mb-4 bg-neutral-900">
            <p className="font-cousine text-neutral-50 text-sm truncate">{formatValue(repoInfo.remoteOrigin)}</p>
          </div>
          
          <div className="border border-neutral-50 h-[46px] rounded w-full flex items-center px-3 bg-neutral-900">
            <IconWrapper src={imgIcon12} size="md" className="mr-3" />
            <div className="flex items-center gap-2 overflow-hidden">
               <span className="font-roboto font-bold text-neutral-50 text-sm whitespace-nowrap">Remote URLs are not executable targets.</span>
               <span className="font-roboto font-normal text-neutral-50 text-sm truncate">Clone locally and select the folder above.</span>
            </div>
          </div>
        </Card>

        {/* BudgetPro Validation Checklist */}
        {validationItems.length > 0 && (
          <Card className="flex flex-col gap-4 p-6">
             <h2 className="font-roboto font-semibold text-neutral-50 text-2xl">BudgetPro Validation Checklist</h2>
             <div className="flex flex-col gap-3 w-full">
               {validationItems.map((item, index) => (
                 <Card key={index} hasBorder={true} className="p-4 min-h-[166px] flex flex-col gap-2">
                    <div className="flex gap-4">
                      <IconWrapper src={imgIcon13} size="lg" />
                      <div className="flex flex-col gap-2 w-full">
                        <p className="font-roboto font-medium text-neutral-50 text-base">{item.name}</p>
                        <div className="flex flex-col gap-2">
                           <div>
                             <p className="font-roboto font-normal text-neutral-50 text-sm mb-1">Expected:</p>
                             <div className="h-6 rounded bg-surface-dark flex items-center px-2">
                               <p className="font-cousine text-neutral-50 text-xs truncate">{item.expected}</p>
                             </div>
                           </div>
                           <div>
                             <p className="font-roboto font-normal text-neutral-50 text-sm mb-1">Detected:</p>
                             <div className="h-6 rounded bg-surface-dark flex items-center px-2">
                               <p className="font-cousine text-neutral-50 text-xs truncate">{item.detected}</p>
                             </div>
                           </div>
                        </div>
                      </div>
                    </div>
                 </Card>
               ))}
             </div>

            {/* Detected Modules Section */}
            {detectedModules.length > 0 && (
              <div className="border-t border-neutral-50 pt-4 w-full flex flex-col gap-2">
                <p className="font-roboto font-normal text-neutral-50 text-sm">Detected BudgetPro Modules</p>
                <div className="flex gap-2 flex-wrap">
                  {detectedModules.map((module, index) => (
                    <Badge key={index} variant="neutral">
                      {module.name}
                    </Badge>
                  ))}
                </div>
              </div>
            )}
          </Card>
        )}
    </div>
  );
}
