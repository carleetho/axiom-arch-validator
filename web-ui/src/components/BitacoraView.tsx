// Assets from Figma - Bitácora View
const imgIcon6 = "https://www.figma.com/api/mcp/asset/a1974e3e-6ca7-406c-9ca3-5bc3b7d245b5";
const imgIcon8 = "https://www.figma.com/api/mcp/asset/774c318b-b29f-4b01-9f89-c09ddff06c34";
const imgIcon9 = "https://www.figma.com/api/mcp/asset/b0bce39d-0fe8-4f6f-bd92-8125fa35dae7";

interface Event {
  timestamp: string;
  action: 'FOCUS' | 'AUDIT' | 'STATUS' | 'DISCOVER';
  module: string;
  task: string | null;
  source: 'CLI' | 'UI';
  details: string;
}

const events: Event[] = [
  {
    timestamp: '2026-01-25 14:32:15',
    action: 'FOCUS',
    module: 'inventario',
    task: 'REQ-3/Task-4',
    source: 'CLI',
    details: 'axiom focus REQ-3/Task-4',
  },
  {
    timestamp: '2026-01-25 14:32:00',
    action: 'AUDIT',
    module: 'inventario',
    task: null,
    source: 'CLI',
    details: 'axiom audit inventario',
  },
  {
    timestamp: '2026-01-25 14:05:30',
    action: 'STATUS',
    module: 'inventario',
    task: null,
    source: 'UI',
    details: 'Viewed dashboard status',
  },
  {
    timestamp: '2026-01-25 12:15:00',
    action: 'AUDIT',
    module: 'inventario',
    task: null,
    source: 'CLI',
    details: 'axiom audit inventario',
  },
  {
    timestamp: '2026-01-25 09:48:00',
    action: 'FOCUS',
    module: 'inventario',
    task: 'REQ-3/Task-3',
    source: 'CLI',
    details: 'axiom focus REQ-3/Task-3',
  },
  {
    timestamp: '2026-01-24 16:35:00',
    action: 'DISCOVER',
    module: 'rrhh',
    task: null,
    source: 'CLI',
    details: 'axiom discover rrhh',
  },
  {
    timestamp: '2026-01-24 16:30:00',
    action: 'AUDIT',
    module: 'rrhh',
    task: null,
    source: 'CLI',
    details: 'axiom audit rrhh',
  },
  {
    timestamp: '2026-01-24 15:30:00',
    action: 'FOCUS',
    module: 'rrhh',
    task: 'REQ-5/Task-1',
    source: 'UI',
    details: 'Changed focus via UI',
  },
  {
    timestamp: '2026-01-24 14:22:00',
    action: 'STATUS',
    module: 'inventario',
    task: null,
    source: 'CLI',
    details: 'axiom status',
  },
  {
    timestamp: '2026-01-23 09:45:00',
    action: 'AUDIT',
    module: 'compras',
    task: null,
    source: 'CLI',
    details: 'axiom audit compras',
  },
  {
    timestamp: '2026-01-23 09:20:00',
    action: 'DISCOVER',
    module: 'compras',
    task: null,
    source: 'CLI',
    details: 'axiom discover compras',
  },
  {
    timestamp: '2026-01-22 17:00:00',
    action: 'STATUS',
    module: 'inventario',
    task: null,
    source: 'UI',
    details: 'Viewed dashboard status',
  },
];

const stats = {
  focusActions: 3,
  auditsRun: 4,
  discoveries: 2,
  cliCommands: 9,
};

export default function BitacoraView() {
  return (
    <div className="pt-[140px] px-6 pb-8 flex flex-col gap-6 items-start w-full max-w-[1152px] mx-auto" data-name="HistoryView" data-node-id="3:3509">
      {/* Header */}
      <div className="flex h-9 items-center justify-between relative w-full" data-name="Container" data-node-id="3:3510">
        <div className="h-9 relative" data-name="Heading 1" data-node-id="3:3511">
          <p className="font-roboto font-bold leading-9 text-[#f8f8f2] text-3xl" data-node-id="3:3512">
            Bitácora (Event History)
          </p>
        </div>
        <div className="h-5 relative" data-name="Container" data-node-id="3:3513">
          <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm" data-node-id="3:3514">
            Read-only Timeline
          </p>
        </div>
      </div>

      {/* Events Table */}
      <div className="border border-[#f8f8f2] flex flex-col items-start overflow-hidden p-px relative rounded-lg w-full" data-name="Container" data-node-id="3:3515">
        <div className="w-full" data-name="Table" data-node-id="3:3517">
          {/* Table Header */}
          <div className="border-b border-[#f8f8f2] h-[44.5px] w-full" data-name="Table Header" data-node-id="3:3843">
            <div className="grid grid-cols-[270px_134px_160px_182px_96px_308px] h-[44.5px] items-center" data-name="Table Row" data-node-id="3:3844">
              <div className="h-[44.5px] flex items-center px-4" data-name="Header Cell" data-node-id="3:3845">
                <p className="font-roboto font-semibold leading-5 text-[#f8f8f2] text-sm" data-node-id="3:3846">
                  Timestamp
                </p>
              </div>
              <div className="h-[44.5px] flex items-center px-4" data-name="Header Cell" data-node-id="3:3847">
                <p className="font-roboto font-semibold leading-5 text-[#f8f8f2] text-sm" data-node-id="3:3848">
                  Action
                </p>
              </div>
              <div className="h-[44.5px] flex items-center px-4" data-name="Header Cell" data-node-id="3:3849">
                <p className="font-roboto font-semibold leading-5 text-[#f8f8f2] text-sm" data-node-id="3:3850">
                  Module
                </p>
              </div>
              <div className="h-[44.5px] flex items-center px-4" data-name="Header Cell" data-node-id="3:3851">
                <p className="font-roboto font-semibold leading-5 text-[#f8f8f2] text-sm" data-node-id="3:3852">
                  Task
                </p>
              </div>
              <div className="h-[44.5px] flex items-center px-4" data-name="Header Cell" data-node-id="3:3853">
                <p className="font-roboto font-semibold leading-5 text-[#f8f8f2] text-sm" data-node-id="3:3854">
                  Source
                </p>
              </div>
              <div className="h-[44.5px] flex items-center px-4" data-name="Header Cell" data-node-id="3:3855">
                <p className="font-roboto font-semibold leading-5 text-[#f8f8f2] text-sm" data-node-id="3:3856">
                  Details
                </p>
              </div>
            </div>
          </div>

          {/* Table Body */}
          <div className="w-full max-h-[588px] overflow-y-auto" data-name="Table Body" data-node-id="3:3518">
            {events.map((event, index) => (
              <div
                key={index}
                className={`grid grid-cols-[270px_134px_160px_182px_96px_308px] h-[49px] items-center ${index < events.length - 1 ? 'border-b border-[#f8f8f2]' : ''}`}
                data-name="Table Row"
                data-node-id={`3:${3519 + index}`}
              >
                {/* Timestamp */}
                <div className="h-[49px] flex items-center px-4" data-name="Table Cell" data-node-id={`3:${3520 + index * 6}`}>
                  <div className="flex gap-2 h-5 items-center relative" data-name="Container" data-node-id={`3:${3521 + index * 6}`}>
                    <div className="relative w-4 h-4 shrink-0" data-name="Icon" data-node-id={`3:${3522 + index * 6}`}>
                      <img alt="Clock" className="block max-w-none w-full h-full object-contain" src={imgIcon6} />
                    </div>
                    <div className="h-5 relative" data-name="Text" data-node-id={`3:${3525 + index * 6}`}>
                      <p className="font-cousine leading-5 text-[#f8f8f2] text-sm" data-node-id={`3:${3526 + index * 6}`}>
                        {event.timestamp}
                      </p>
                    </div>
                  </div>
                </div>

                {/* Action */}
                <div className="h-[49px] flex items-center px-4" data-name="Table Cell" data-node-id={`3:${3527 + index * 6}`}>
                  <div className="h-[23px] rounded px-2 py-1 flex items-center" data-name="Text" data-node-id={`3:${3528 + index * 6}`}>
                    <p className="font-roboto font-semibold leading-4 text-[#f8f8f2] text-xs" data-node-id={`3:${3529 + index * 6}`}>
                      {event.action}
                    </p>
                  </div>
                </div>

                {/* Module */}
                <div className="h-[49px] flex items-center px-4" data-name="Table Cell" data-node-id={`3:${3530 + index * 6}`}>
                  <div className="bg-[#3e3d32] flex h-[21px] items-start px-1.5 py-0.5 rounded relative" data-name="Code" data-node-id={`3:${3531 + index * 6}`}>
                    <p className="font-cousine leading-5 text-[#f8f8f2] text-sm" data-node-id={`3:${3532 + index * 6}`}>
                      {event.module}
                    </p>
                  </div>
                </div>

                {/* Task */}
                <div className="h-[49px] flex items-center px-4" data-name="Table Cell" data-node-id={`3:${3533 + index * 6}`}>
                  {event.task ? (
                    <div className="bg-[#3e3d32] flex h-[21px] items-start px-1.5 py-0.5 rounded relative" data-name="Code" data-node-id={`3:${3534 + index * 6}`}>
                      <p className="font-cousine leading-5 text-[#f8f8f2] text-sm" data-node-id={`3:${3535 + index * 6}`}>
                        {event.task}
                      </p>
                    </div>
                  ) : (
                    <div className="h-[18px] flex items-start relative" data-name="Text" data-node-id={`3:${3561 + index * 6}`}>
                      <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm" data-node-id={`3:${3562 + index * 6}`}>
                        —
                      </p>
                    </div>
                  )}
                </div>

                {/* Source */}
                <div className="h-[49px] flex items-center px-4" data-name="Table Cell" data-node-id={`3:${3536 + index * 6}`}>
                  <div className="flex gap-2 h-5 items-center relative" data-name="Container" data-node-id={`3:${3537 + index * 6}`}>
                    <div className="relative w-4 h-4 shrink-0" data-name="Icon" data-node-id={`3:${3538 + index * 6}`}>
                      <img alt={event.source} className="block max-w-none w-full h-full object-contain" src={event.source === 'CLI' ? imgIcon8 : imgIcon9} />
                    </div>
                    <div className="h-5 relative" data-name="Text" data-node-id={`3:${3541 + index * 6}`}>
                      <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm" data-node-id={`3:${3542 + index * 6}`}>
                        {event.source}
                      </p>
                    </div>
                  </div>
                </div>

                {/* Details */}
                <div className="h-[49px] flex items-center px-4" data-name="Table Cell" data-node-id={`3:${3543 + index * 6}`}>
                  <div className="bg-[#3e3d32] flex h-[21px] items-start px-1.5 py-0.5 rounded relative" data-name="Code" data-node-id={`3:${3544 + index * 6}`}>
                    <p className="font-cousine leading-[18.667px] text-[#f8f8f2] text-sm truncate" data-node-id={`3:${3545 + index * 6}`}>
                      {event.details}
                    </p>
                  </div>
                </div>
              </div>
            ))}
          </div>
        </div>
      </div>

      {/* Statistics */}
      <div className="grid grid-cols-4 gap-4 h-[90px] relative w-full" data-name="Container" data-node-id="3:3857">
        <div className="border border-[#f8f8f2] flex flex-col gap-1 items-start pb-px pt-[17px] px-[17px] relative rounded-lg" data-name="Container" data-node-id="3:3858">
          <div className="h-8 relative w-full" data-name="Container" data-node-id="3:3859">
            <p className="font-roboto font-bold leading-8 text-[#f8f8f2] text-2xl text-center w-full" data-node-id="3:3860">
              {stats.focusActions}
            </p>
          </div>
          <div className="h-5 relative w-full" data-name="Container" data-node-id="3:3861">
            <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm text-center w-full" data-node-id="3:3862">
              Focus Actions
            </p>
          </div>
        </div>
        <div className="border border-[#f8f8f2] flex flex-col gap-1 items-start pb-px pt-[17px] px-[17px] relative rounded-lg" data-name="Container" data-node-id="3:3863">
          <div className="h-8 relative w-full" data-name="Container" data-node-id="3:3864">
            <p className="font-roboto font-bold leading-8 text-[#f8f8f2] text-2xl text-center w-full" data-node-id="3:3865">
              {stats.auditsRun}
            </p>
          </div>
          <div className="h-5 relative w-full" data-name="Container" data-node-id="3:3866">
            <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm text-center w-full" data-node-id="3:3867">
              Audits Run
            </p>
          </div>
        </div>
        <div className="border border-[#f8f8f2] flex flex-col gap-1 items-start pb-px pt-[17px] px-[17px] relative rounded-lg" data-name="Container" data-node-id="3:3868">
          <div className="h-8 relative w-full" data-name="Container" data-node-id="3:3869">
            <p className="font-roboto font-bold leading-8 text-[#f8f8f2] text-2xl text-center w-full" data-node-id="3:3870">
              {stats.discoveries}
            </p>
          </div>
          <div className="h-5 relative w-full" data-name="Container" data-node-id="3:3871">
            <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm text-center w-full" data-node-id="3:3872">
              Discoveries
            </p>
          </div>
        </div>
        <div className="border border-[#f8f8f2] flex flex-col gap-1 items-start pb-px pt-[17px] px-[17px] relative rounded-lg" data-name="Container" data-node-id="3:3873">
          <div className="h-8 relative w-full" data-name="Container" data-node-id="3:3874">
            <p className="font-roboto font-bold leading-8 text-[#f8f8f2] text-2xl text-center w-full" data-node-id="3:3875">
              {stats.cliCommands}
            </p>
          </div>
          <div className="h-5 relative w-full" data-name="Container" data-node-id="3:3876">
            <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm text-center w-full" data-node-id="3:3877">
              CLI Commands
            </p>
          </div>
        </div>
      </div>
    </div>
  );
}
