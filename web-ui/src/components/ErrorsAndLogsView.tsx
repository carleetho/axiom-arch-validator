// Assets from Figma - Errors & Logs View
const imgIcon8 = "https://www.figma.com/api/mcp/asset/2464b5a6-9bac-4e93-934f-e62d16ebbf76";
const imgIcon9 = "https://www.figma.com/api/mcp/asset/01d2184f-1b69-4b75-a6c6-48f28529aeeb";
const imgWarningIcon = "https://www.figma.com/api/mcp/asset/7fe50197-e331-4cac-b641-aba376ceef18";
const imgInfoIcon = "https://www.figma.com/api/mcp/asset/8be8ccc3-2be3-422f-a8eb-bb947c64e483";
const imgErrorIcon = "https://www.figma.com/api/mcp/asset/cca52829-ca34-471e-908f-10408d47e7f8";

interface LogEntry {
  id: string;
  level: 'ERROR' | 'WARNING' | 'INFO';
  category: 'Script Execution' | 'Parsing Issues' | 'State Recovery';
  description: string;
  detail: string;
  source: string;
  timestamp: string;
}

const logEntries: LogEntry[] = [
  {
    id: '1',
    level: 'WARNING',
    category: 'Script Execution',
    description: 'Slow artefact parsing detected',
    detail: 'Processing ADR-002 took 3.2s (threshold: 2s)',
    source: 'artefact-parser.ts',
    timestamp: '2026-01-25 14:33:00',
  },
  {
    id: '2',
    level: 'INFO',
    category: 'State Recovery',
    description: 'Successfully recovered from incomplete audit state',
    detail: 'Resumed audit for module: inventario',
    source: 'state-manager.ts',
    timestamp: '2026-01-25 12:16:00',
  },
  {
    id: '3',
    level: 'WARNING',
    category: 'Parsing Issues',
    description: 'Ambiguous task dependency reference',
    detail: 'Task REQ-5/Task-1 references non-existent REQ-4/Task-9',
    source: 'task-parser.ts',
    timestamp: '2026-01-24 16:45:00',
  },
  {
    id: '4',
    level: 'INFO',
    category: 'State Recovery',
    description: 'Active task synchronized with Braingrid',
    detail: 'Updated focus to REQ-3/Task-4',
    source: 'sync-manager.ts',
    timestamp: '2026-01-24 14:28:00',
  },
  {
    id: '5',
    level: 'ERROR',
    category: 'Script Execution',
    description: 'Audit script returned non-zero exit code',
    detail: 'Module: compras, Exit code: 1 (non-blocking)',
    source: 'audit-runner.ts',
    timestamp: '2026-01-23 10:15:00',
  },
  {
    id: '6',
    level: 'WARNING',
    category: 'Parsing Issues',
    description: 'Deprecated artefact format detected',
    detail: 'RULE-INV-001 uses old metadata schema',
    source: 'artefact-parser.ts',
    timestamp: '2026-01-23 09:50:00',
  },
  {
    id: '7',
    level: 'INFO',
    category: 'State Recovery',
    description: 'Cache invalidated and rebuilt',
    detail: 'Artefact cache refreshed (127 items)',
    source: 'cache-manager.ts',
    timestamp: '2026-01-22 17:12:00',
  },
  {
    id: '8',
    level: 'WARNING',
    category: 'Script Execution',
    description: 'CLI output truncated due to size',
    detail: 'axiom audit output exceeded 10MB limit',
    source: 'output-handler.ts',
    timestamp: '2026-01-21 14:00:00',
  },
];

const summaryStats = {
  errors: 1,
  warnings: 4,
  infoEvents: 3,
};

const categoryStats = {
  scriptExecution: 3,
  parsingIssues: 2,
  stateRecovery: 3,
};

function getLevelIcon(level: LogEntry['level']) {
  switch (level) {
    case 'ERROR':
      return imgErrorIcon;
    case 'WARNING':
      return imgWarningIcon;
    case 'INFO':
      return imgInfoIcon;
    default:
      return imgInfoIcon;
  }
}

interface LogEntryCardProps {
  entry: LogEntry;
}

function LogEntryCard({ entry }: LogEntryCardProps) {
  const icon = getLevelIcon(entry.level);

  return (
    <div className="border-l-4 border-[#f8f8f2] flex flex-col items-start pl-6 pr-5 pt-5 relative rounded-br-lg rounded-tr-lg w-full" data-name="Container" data-node-id={`3:${3999 + parseInt(entry.id)}`}>
      <div className="h-[136px] relative w-full" data-name="Container" data-node-id={`3:${4000 + parseInt(entry.id)}`}>
        <div className="absolute left-0 top-[2px] w-5 h-5" data-name="Container" data-node-id={`3:${4001 + parseInt(entry.id)}`}>
          <div className="relative w-5 h-5" data-name="Icon" data-node-id={`3:${4002 + parseInt(entry.id)}`}>
            <img alt={entry.level} className="block max-w-none w-full h-full object-contain" src={icon} />
          </div>
        </div>
        <div className="absolute left-9 top-0 flex flex-col gap-2 w-[1200px]" data-name="Container" data-node-id={`3:${4006 + parseInt(entry.id)}`}>
          {/* Header: Level, Category, Timestamp */}
          <div className="flex h-6 items-center justify-between relative w-full" data-name="Container" data-node-id={`3:${4007 + parseInt(entry.id)}`}>
            <div className="h-6 relative" data-name="Container" data-node-id={`3:${4008 + parseInt(entry.id)}`}>
              <div className="flex gap-3 items-center relative" data-name="Container">
                <div className="h-6 relative" data-name="Text" data-node-id={`3:${4009 + parseInt(entry.id)}`}>
                  <p className="font-roboto font-semibold leading-6 text-[#f8f8f2] text-base" data-node-id={`3:${4010 + parseInt(entry.id)}`}>
                    {entry.level}
                  </p>
                </div>
                <div className="h-5 relative w-[5.283px]" data-name="Text" data-node-id={`3:${4011 + parseInt(entry.id)}`}>
                  <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm" data-node-id={`3:${4012 + parseInt(entry.id)}`}>
                    •
                  </p>
                </div>
                <div className="h-5 relative flex-1" data-name="Text" data-node-id={`3:${4013 + parseInt(entry.id)}`}>
                  <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm" data-node-id={`3:${4014 + parseInt(entry.id)}`}>
                    {entry.category}
                  </p>
                </div>
              </div>
            </div>
            <div className="h-5 relative" data-name="Container" data-node-id={`3:${4015 + parseInt(entry.id)}`}>
              <div className="flex gap-2 items-center relative" data-name="Container">
                <div className="relative w-3 h-3 shrink-0" data-name="Icon" data-node-id={`3:${4016 + parseInt(entry.id)}`}>
                  <img alt="Clock" className="block max-w-none w-full h-full object-contain" src={imgIcon8} />
                </div>
                <div className="h-5 relative flex-1" data-name="Text" data-node-id={`3:${4019 + parseInt(entry.id)}`}>
                  <p className="font-cousine leading-5 text-[#f8f8f2] text-sm" data-node-id={`3:${4020 + parseInt(entry.id)}`}>
                    {entry.timestamp}
                  </p>
                </div>
              </div>
            </div>
          </div>

          {/* Description */}
          <div className="h-6 relative w-full" data-name="Paragraph" data-node-id={`3:${4021 + parseInt(entry.id)}`}>
            <p className="font-roboto font-normal leading-6 text-[#f8f8f2] text-base" data-node-id={`3:${4022 + parseInt(entry.id)}`}>
              {entry.description}
            </p>
          </div>

          {/* Detail/Code */}
          <div className="flex flex-col items-start pt-[15px] relative w-full" data-name="Container" data-node-id={`3:${4023 + parseInt(entry.id)}`}>
            <div className="bg-[#3e3d32] flex h-[21px] items-start px-1.5 py-0.5 rounded relative" data-name="Code" data-node-id={`3:${4024 + parseInt(entry.id)}`}>
              <p className="font-cousine leading-5 text-[#f8f8f2] text-sm" data-node-id={`3:${4025 + parseInt(entry.id)}`}>
                {entry.detail}
              </p>
            </div>
          </div>

          {/* Source */}
          <div className="h-4 relative w-full" data-name="Container" data-node-id={`3:${4026 + parseInt(entry.id)}`}>
            <p className="font-roboto font-normal leading-4 text-[#f8f8f2] text-xs inline" data-node-id={`3:${4027 + parseInt(entry.id)}`}>
              Source:{' '}
            </p>
            <div className="bg-[#3e3d32] inline-flex h-[17px] items-start px-1.5 py-0.5 rounded relative ml-2" data-name="Code" data-node-id={`3:${4028 + parseInt(entry.id)}`}>
              <p className="font-cousine leading-[14px] text-[#f8f8f2] text-[10.5px]" data-node-id={`3:${4029 + parseInt(entry.id)}`}>
                {entry.source}
              </p>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
}

export default function ErrorsAndLogsView() {
  return (
    <div className="pt-[140px] px-6 pb-8 flex flex-col gap-6 items-start w-full max-w-[1280px] mx-auto" data-name="ErrorsView" data-node-id="3:3957">
      {/* Header */}
      <div className="flex h-9 items-center justify-between relative w-full" data-name="Container" data-node-id="3:3958">
        <div className="h-9 relative" data-name="Heading 1" data-node-id="3:3959">
          <p className="font-roboto font-bold leading-9 text-[#f8f8f2] text-3xl" data-node-id="3:3960">
            Errors & Logs
          </p>
        </div>
        <div className="h-5 relative" data-name="Container" data-node-id="3:3961">
          <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm" data-node-id="3:3962">
            Non-blocking • Transparency Only
          </p>
        </div>
      </div>

      {/* Summary Statistics */}
      <div className="grid grid-cols-3 gap-4 h-24 relative w-full" data-name="Container" data-node-id="3:3963">
        <div className="border-2 border-[#f8f8f2] flex flex-col gap-1 items-start pb-0.5 pt-[18px] px-[18px] relative rounded-lg" data-name="Container" data-node-id="3:3964">
          <div className="h-9 relative w-full" data-name="Container" data-node-id="3:3965">
            <p className="font-roboto font-bold leading-9 text-[#f8f8f2] text-3xl text-center w-full" data-node-id="3:3966">
              {summaryStats.errors}
            </p>
          </div>
          <div className="h-5 relative w-full" data-name="Container" data-node-id="3:3967">
            <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm text-center w-full" data-node-id="3:3968">
              Errors
            </p>
          </div>
        </div>
        <div className="border-2 border-[#f8f8f2] flex flex-col gap-1 items-start pb-0.5 pt-[18px] px-[18px] relative rounded-lg" data-name="Container" data-node-id="3:3969">
          <div className="h-9 relative w-full" data-name="Container" data-node-id="3:3970">
            <p className="font-roboto font-bold leading-9 text-[#f8f8f2] text-3xl text-center w-full" data-node-id="3:3971">
              {summaryStats.warnings}
            </p>
          </div>
          <div className="h-5 relative w-full" data-name="Container" data-node-id="3:3972">
            <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm text-center w-full" data-node-id="3:3973">
              Warnings
            </p>
          </div>
        </div>
        <div className="border-2 border-[#f8f8f2] flex flex-col gap-1 items-start pb-0.5 pt-[18px] px-[18px] relative rounded-lg" data-name="Container" data-node-id="3:3974">
          <div className="h-9 relative w-full" data-name="Container" data-node-id="3:3975">
            <p className="font-roboto font-bold leading-9 text-[#f8f8f2] text-3xl text-center w-full" data-node-id="3:3976">
              {summaryStats.infoEvents}
            </p>
          </div>
          <div className="h-5 relative w-full" data-name="Container" data-node-id="3:3977">
            <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm text-center w-full" data-node-id="3:3978">
              Info Events
            </p>
          </div>
        </div>
      </div>

      {/* By Category */}
      <div className="border border-[#f8f8f2] flex flex-col gap-4 items-start pb-px pt-[21px] px-[21px] relative rounded-lg w-full" data-name="Container" data-node-id="3:3979">
        <div className="h-7 relative w-full" data-name="Heading 3" data-node-id="3:3980">
          <p className="font-roboto font-semibold leading-7 text-[#f8f8f2] text-xl" data-node-id="3:3981">
            By Category
          </p>
        </div>
        <div className="grid grid-cols-3 gap-4 h-[76px] relative w-full" data-name="Container" data-node-id="3:3982">
          <div className="flex flex-col gap-1 items-start pt-3 px-3 relative rounded" data-name="Container" data-node-id="3:3983">
            <div className="h-7 relative w-full" data-name="Container" data-node-id="3:3984">
              <p className="font-roboto font-bold leading-7 text-[#f8f8f2] text-xl text-center w-full" data-node-id="3:3985">
                {categoryStats.scriptExecution}
              </p>
            </div>
            <div className="h-5 relative w-full" data-name="Container" data-node-id="3:3986">
              <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm text-center w-full" data-node-id="3:3987">
                Script Execution
              </p>
            </div>
          </div>
          <div className="flex flex-col gap-1 items-start pt-3 px-3 relative rounded" data-name="Container" data-node-id="3:3988">
            <div className="h-7 relative w-full" data-name="Container" data-node-id="3:3989">
              <p className="font-roboto font-bold leading-7 text-[#f8f8f2] text-xl text-center w-full" data-node-id="3:3990">
                {categoryStats.parsingIssues}
              </p>
            </div>
            <div className="h-5 relative w-full" data-name="Container" data-node-id="3:3991">
              <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm text-center w-full" data-node-id="3:3992">
                Parsing Issues
              </p>
            </div>
          </div>
          <div className="flex flex-col gap-1 items-start pt-3 px-3 relative rounded" data-name="Container" data-node-id="3:3993">
            <div className="h-7 relative w-full" data-name="Container" data-node-id="3:3994">
              <p className="font-roboto font-bold leading-7 text-[#f8f8f2] text-xl text-center w-full" data-node-id="3:3995">
                {categoryStats.stateRecovery}
              </p>
            </div>
            <div className="h-5 relative w-full" data-name="Container" data-node-id="3:3996">
              <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm text-center w-full" data-node-id="3:3997">
                State Recovery
              </p>
            </div>
          </div>
        </div>
      </div>

      {/* Log Entries */}
      <div className="flex flex-col gap-3 items-start relative w-full" data-name="Container" data-node-id="3:3998">
        {logEntries.map((entry) => (
          <LogEntryCard key={entry.id} entry={entry} />
        ))}
      </div>

      {/* Non-Blocking Design Footer */}
      <div className="border border-[#f8f8f2] flex flex-col items-start pb-px pt-[17px] px-[17px] relative rounded-lg w-full" data-name="Container" data-node-id="3:4247">
        <div className="h-11 relative w-full" data-name="Container" data-node-id="3:4248">
          <div className="absolute left-0 top-[2px] w-5 h-5" data-name="Icon" data-node-id="3:4249">
            <img alt="Info" className="block max-w-none w-full h-full object-contain" src={imgIcon9} />
          </div>
          <div className="absolute left-8 top-0 flex flex-col gap-1 w-[966.233px]" data-name="Container" data-node-id="3:4253">
            <div className="h-5 relative w-full" data-name="Paragraph" data-node-id="3:4254">
              <p className="font-roboto font-semibold leading-5 text-[#f8f8f2] text-sm" data-node-id="3:4255">
                Non-Blocking Design
              </p>
            </div>
            <div className="h-5 relative w-full" data-name="Paragraph" data-node-id="3:4256">
              <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm" data-node-id="3:4257">
                All errors and warnings are logged for transparency but do not prevent workflow execution. AXIOM prioritizes developer autonomy over forced remediation.
              </p>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
}
