// Assets from Figma - Audits View
const imgIcon8 = "https://www.figma.com/api/mcp/asset/ab8a59c4-60b7-4527-b36b-7261668f3aa1";
const imgIcon9 = "https://www.figma.com/api/mcp/asset/9bebbf11-e0c0-4435-b6c1-24b05028d90a";
const imgIcon10 = "https://www.figma.com/api/mcp/asset/39e88f95-ff49-4159-a3fb-5789983beba8";
const imgIcon11 = "https://www.figma.com/api/mcp/asset/ac937795-3891-4060-b74b-35a6e5df3c7e";

interface AuditHistoryItem {
  id: string;
  timestamp: string;
  module: string;
  critical?: number;
  warnings?: number;
  info?: number;
}

interface Issue {
  type: 'WARNING' | 'INFO' | 'CRITICAL';
  category: string;
  description: string;
  location: string;
}

const auditHistory: AuditHistoryItem[] = [
  {
    id: 'audit-20260125-143215',
    timestamp: '2026-01-25 14:32:15',
    module: 'inventario',
    warnings: 3,
    info: 5,
  },
  {
    id: 'audit-20260124-163000',
    timestamp: '2026-01-24 16:30:00',
    module: 'rrhh',
    critical: 1,
    warnings: 2,
    info: 3,
  },
  {
    id: 'audit-20260123-094500',
    timestamp: '2026-01-23 09:45:00',
    module: 'compras',
    warnings: 1,
    info: 2,
  },
];

const issues: Issue[] = [
  {
    type: 'WARNING',
    category: 'Domain Purity',
    description: 'Producto aggregate references infrastructure concern',
    location: 'src/modules/inventario/domain/Producto.ts:45',
  },
  {
    type: 'WARNING',
    category: 'Aggregate Coupling',
    description: 'High coupling detected between Producto and Proveedor',
    location: 'src/modules/inventario/domain/',
  },
  {
    type: 'WARNING',
    category: 'Structural Validation',
    description: 'Missing repository interface for Categoria',
    location: 'src/modules/inventario/domain/',
  },
  {
    type: 'INFO',
    category: 'Documentation',
    description: 'Aggregate boundaries documented correctly',
    location: '',
  },
  {
    type: 'INFO',
    category: 'Domain Purity',
    description: 'Value objects are immutable',
    location: '',
  },
  {
    type: 'INFO',
    category: 'Event Sourcing',
    description: 'Domain events properly defined',
    location: '',
  },
  {
    type: 'INFO',
    category: 'Aggregate Coupling',
    description: 'Loose coupling between aggregates maintained',
    location: '',
  },
  {
    type: 'INFO',
    category: 'Structural Validation',
    description: 'Directory structure follows conventions',
    location: '',
  },
];

const auditSummary = {
  critical: 0,
  warnings: 3,
  info: 5,
};

function AuditHistoryCard({ audit, isSelected }: { audit: AuditHistoryItem; isSelected: boolean }) {
  return (
    <div className={`border border-[#f8f8f2] h-[140.667px] relative rounded-lg w-full ${isSelected ? 'ring-2 ring-[#f8f8f2]' : ''}`} data-name="Button" data-node-id="3:1204">
      <div className="flex h-[22.667px] items-start justify-between px-4 pt-4 w-full" data-name="Container" data-node-id="3:1205">
        <div className="bg-[#3e3d32] h-[22.667px] rounded px-1.5 flex items-center" data-name="Code" data-node-id="3:1206">
          <p className="font-cousine leading-[18.667px] text-[#f8f8f2] text-sm" data-node-id="3:1207">
            {audit.id}
          </p>
        </div>
        <div className="relative w-4 h-4 shrink-0" data-name="Icon" data-node-id="3:1208">
          <img alt="Arrow" className="block max-w-none w-full h-full object-contain" src={imgIcon8} />
        </div>
      </div>
      <div className="h-5 px-4 mt-2 w-full" data-name="Container" data-node-id="3:1210">
        <p className="font-cousine leading-5 text-[#f8f8f2] text-sm" data-node-id="3:1211">
          {audit.timestamp}
        </p>
      </div>
      <div className="flex h-[26px] items-start px-4 py-1 rounded" data-name="Text" data-node-id="3:1212">
        <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm" data-node-id="3:1213">
          {audit.module}
        </p>
      </div>
      <div className="flex gap-4 h-4 items-start px-4 mt-2 w-full" data-name="Container" data-node-id="3:1214">
        {audit.critical !== undefined && (
          <div className="h-4 relative" data-name="Text" data-node-id="3:1215">
            <p className="font-roboto font-normal leading-4 text-[#f8f8f2] text-xs" data-node-id="3:1216">
              {audit.critical} Critical
            </p>
          </div>
        )}
        {audit.warnings !== undefined && (
          <div className="h-4 relative" data-name="Text" data-node-id="3:1217">
            <p className="font-roboto font-normal leading-4 text-[#f8f8f2] text-xs" data-node-id="3:1218">
              {audit.warnings} Warnings
            </p>
          </div>
        )}
        {audit.info !== undefined && (
          <div className="h-4 relative" data-name="Text" data-node-id="3:1219">
            <p className="font-roboto font-normal leading-4 text-[#f8f8f2] text-xs" data-node-id="3:1220">
              {audit.info} Info
            </p>
          </div>
        )}
      </div>
    </div>
  );
}

function IssueCard({ issue }: { issue: Issue }) {
  const getIcon = () => {
    switch (issue.type) {
      case 'WARNING':
        return imgIcon9;
      case 'CRITICAL':
        return imgIcon10;
      case 'INFO':
      default:
        return imgIcon11;
    }
  };

  return (
    <div className="border border-[#f8f8f2] flex flex-col items-start pb-px pt-[17px] px-[17px] relative rounded-lg w-full" data-name="Container" data-node-id="3:1274">
      <div className="flex gap-3 items-start relative w-full" data-name="Container" data-node-id="3:1275">
        <div className="relative w-4 h-4 shrink-0" data-name="Icon" data-node-id="3:1276">
          <img alt={issue.type} className="block max-w-none w-full h-full object-contain" src={getIcon()} />
        </div>
        <div className="flex-1 relative" data-name="Container" data-node-id="3:1280">
          <div className="flex gap-3 h-6 items-center relative w-full mb-2" data-name="Container" data-node-id="3:1281">
            <div className="h-6 relative" data-name="Text" data-node-id="3:1282">
              <p className="font-roboto font-semibold leading-6 text-[#f8f8f2] text-base" data-node-id="3:1283">
                {issue.type}
              </p>
            </div>
            <div className="h-5 relative" data-name="Text" data-node-id="3:1284">
              <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm" data-node-id="3:1285">
                •
              </p>
            </div>
            <div className="h-5 relative" data-name="Text" data-node-id="3:1286">
              <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm" data-node-id="3:1287">
                {issue.category}
              </p>
            </div>
          </div>
          <div className="h-6 relative w-full mb-2" data-name="Paragraph" data-node-id="3:1288">
            <p className="font-roboto font-normal leading-6 text-[#f8f8f2] text-base" data-node-id="3:1289">
              {issue.description}
            </p>
          </div>
          {issue.location && (
            <div className="bg-[#3e3d32] flex h-[21px] items-start px-1.5 py-0.5 rounded relative" data-name="Code" data-node-id="3:1290">
              <p className="font-cousine leading-[18.667px] text-[#f8f8f2] text-sm" data-node-id="3:1291">
                {issue.location}
              </p>
            </div>
          )}
        </div>
      </div>
    </div>
  );
}

export default function AuditsView() {
  const selectedAudit = auditHistory[0]; // First audit is selected by default

  return (
    <div className="pt-[140px] px-6 pb-8 flex flex-col gap-6 items-start w-full max-w-[1280px] mx-auto" data-name="AuditsView" data-node-id="3:1193">
      {/* Header */}
      <div className="flex h-9 items-center justify-between relative w-full" data-name="Container" data-node-id="3:1194">
        <div className="h-9 relative" data-name="Heading 1" data-node-id="3:1195">
          <p className="font-roboto font-bold leading-9 text-[#f8f8f2] text-3xl" data-node-id="3:1196">
            Audit Results
          </p>
        </div>
        <div className="h-5 relative" data-name="Container" data-node-id="3:1197">
          <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm" data-node-id="3:1198">
            Read-only • Informational
          </p>
        </div>
      </div>

      {/* Main Content */}
      <div className="flex gap-6 w-full" data-name="Container" data-node-id="3:1199">
        {/* Audit History - Left Panel */}
        <div className="flex flex-col gap-4 w-[410.667px]" data-name="Container" data-node-id="3:1200">
          <div className="h-7 relative w-full" data-name="Heading 3" data-node-id="3:1201">
            <p className="font-roboto font-semibold leading-7 text-[#f8f8f2] text-xl" data-node-id="3:1202">
              Audit History
            </p>
          </div>
          <div className="flex flex-col gap-2 w-full" data-name="Container" data-node-id="3:1203">
            {auditHistory.map((audit) => (
              <AuditHistoryCard key={audit.id} audit={audit} isSelected={audit.id === selectedAudit.id} />
            ))}
          </div>
        </div>

        {/* Audit Summary and Issues - Right Panel */}
        <div className="flex flex-col gap-4 flex-1" data-name="Container" data-node-id="3:1251">
          {/* Audit Summary */}
          <div className="border border-[#f8f8f2] flex flex-col gap-4 items-start pb-px pt-[25px] px-[25px] relative rounded-lg w-full" data-name="Container" data-node-id="3:1252">
            <div className="h-[31.2px] relative w-full" data-name="Heading 2" data-node-id="3:1253">
              <p className="font-roboto font-semibold leading-[31.2px] text-[#f8f8f2] text-2xl" data-node-id="3:1254">
                Audit Summary
              </p>
            </div>
            <div className="grid grid-cols-3 gap-4 h-[92px] relative w-full" data-name="Container" data-node-id="3:1255">
              <div className="flex flex-col gap-1 items-start pt-4 px-4 rounded relative" data-name="Container" data-node-id="3:1256">
                <div className="h-9 relative w-full" data-name="Container" data-node-id="3:1257">
                  <p className="font-roboto font-bold leading-9 text-[#f8f8f2] text-3xl text-center w-full" data-node-id="3:1258">
                    {auditSummary.critical}
                  </p>
                </div>
                <div className="h-5 relative w-full" data-name="Container" data-node-id="3:1259">
                  <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm text-center w-full" data-node-id="3:1260">
                    Critical
                  </p>
                </div>
              </div>
              <div className="flex flex-col gap-1 items-start pt-4 px-4 rounded relative" data-name="Container" data-node-id="3:1261">
                <div className="h-9 relative w-full" data-name="Container" data-node-id="3:1262">
                  <p className="font-roboto font-bold leading-9 text-[#f8f8f2] text-3xl text-center w-full" data-node-id="3:1263">
                    {auditSummary.warnings}
                  </p>
                </div>
                <div className="h-5 relative w-full" data-name="Container" data-node-id="3:1264">
                  <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm text-center w-full" data-node-id="3:1265">
                    Warnings
                  </p>
                </div>
              </div>
              <div className="flex flex-col gap-1 items-start pt-4 px-4 rounded relative" data-name="Container" data-node-id="3:1266">
                <div className="h-9 relative w-full" data-name="Container" data-node-id="3:1267">
                  <p className="font-roboto font-bold leading-9 text-[#f8f8f2] text-3xl text-center w-full" data-node-id="3:1268">
                    {auditSummary.info}
                  </p>
                </div>
                <div className="h-5 relative w-full" data-name="Container" data-node-id="3:1269">
                  <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm text-center w-full" data-node-id="3:1270">
                    Info
                  </p>
                </div>
              </div>
            </div>
          </div>

          {/* Issues Detected */}
          <div className="h-7 relative w-full" data-name="Heading 3" data-node-id="3:1271">
            <p className="font-roboto font-semibold leading-7 text-[#f8f8f2] text-xl" data-node-id="3:1272">
              Issues Detected
            </p>
          </div>
          <div className="flex flex-col gap-2 w-full" data-name="Container" data-node-id="3:1273">
            {issues.map((issue, index) => (
              <IssueCard key={index} issue={issue} />
            ))}
          </div>
        </div>
      </div>
    </div>
  );
}
