// Assets from Figma - Modules View (Updated)
const imgIcon6 = "https://www.figma.com/api/mcp/asset/4f709176-19f4-426c-ab85-1b8dba849017";
const imgIcon8 = "https://www.figma.com/api/mcp/asset/404e26e0-675a-49b7-aeaa-389a17f30cba";
const imgIcon9 = "https://www.figma.com/api/mcp/asset/a4b835c1-e85c-4f0a-a557-8a6a5a329b07";

interface Module {
  name: string;
  code: string;
  isActive: boolean;
  activeTask: string | null;
  lastAudit: string;
  artefactSummary: {
    active: number;
    consumed: number;
    historical: number;
  };
}

const modules: Module[] = [
  {
    name: 'Inventario',
    code: 'inventario',
    isActive: true,
    activeTask: 'REQ-3/Task-4',
    lastAudit: '2026-01-25 12:15:00',
    artefactSummary: {
      active: 5,
      consumed: 8,
      historical: 12,
    },
  },
  {
    name: 'RRHH (Recursos Humanos)',
    code: 'rrhh',
    isActive: false,
    activeTask: null,
    lastAudit: '2026-01-24 16:30:00',
    artefactSummary: {
      active: 3,
      consumed: 4,
      historical: 7,
    },
  },
  {
    name: 'Compras',
    code: 'compras',
    isActive: false,
    activeTask: null,
    lastAudit: '2026-01-23 09:45:00',
    artefactSummary: {
      active: 2,
      consumed: 3,
      historical: 5,
    },
  },
  {
    name: 'Ventas',
    code: 'ventas',
    isActive: false,
    activeTask: null,
    lastAudit: '2026-01-22 14:20:00',
    artefactSummary: {
      active: 1,
      consumed: 2,
      historical: 4,
    },
  },
];

interface ModuleCardProps {
  module: Module;
}

function ModuleCard({ module }: ModuleCardProps) {
  return (
    <div className="border-2 border-[#f8f8f2] flex flex-col gap-4 items-start pb-0.5 pt-[26px] px-[26px] relative rounded-lg w-full h-[397.2px]" data-name="Container" data-node-id="3:907">
      {/* Header */}
      <div className="flex h-[55.2px] items-start justify-between relative w-full" data-name="Container" data-node-id="3:908">
        <div className="h-[55.2px] relative" data-name="Container" data-node-id="3:909">
          <div className="flex gap-3 items-center relative" data-name="Container">
            <div className="relative w-6 h-6 shrink-0" data-name="Icon" data-node-id="3:910">
              <img alt="Module" className="block max-w-none w-full h-full object-contain" src={imgIcon8} />
            </div>
            <div className="flex-1 h-[55.2px] relative" data-name="Container" data-node-id="3:914">
              <div className="flex flex-col items-start relative w-full h-full" data-name="Container">
                <div className="h-[31.2px] relative w-full" data-name="Heading 2" data-node-id="3:915">
                  <p className="font-roboto font-semibold leading-[31.2px] text-[#f8f8f2] text-2xl" data-node-id="3:916">
                    {module.name}
                  </p>
                </div>
                <div className="bg-[#3e3d32] flex h-[21px] items-start px-1.5 py-0.5 rounded relative" data-name="Code" data-node-id="3:917">
                  <p className="font-cousine leading-5 text-[#f8f8f2] text-sm" data-node-id="3:918">
                    {module.code}
                  </p>
                </div>
              </div>
            </div>
          </div>
        </div>
        {module.isActive && (
          <div className="h-6 rounded px-2 flex items-center" data-name="Text" data-node-id="3:919">
            <p className="font-roboto font-semibold leading-4 text-[#f8f8f2] text-xs" data-node-id="3:920">
              ACTIVE
            </p>
          </div>
        )}
      </div>

      {/* Active Task */}
      <div className="border-b border-[#f8f8f2] h-[77px] relative w-full" data-name="Container" data-node-id="3:921">
        <div className="flex gap-2 h-7 items-center relative w-full mb-2" data-name="Container" data-node-id="3:922">
          <div className="relative w-4 h-4 shrink-0" data-name="Icon" data-node-id="3:923">
            <img alt="Task" className="block max-w-none w-full h-full object-contain" src={imgIcon9} />
          </div>
          <div className="h-7 relative" data-name="Heading 3" data-node-id="3:929">
            <p className="font-roboto font-semibold leading-7 text-[#f8f8f2] text-xl" data-node-id="3:930">
              Active Task
            </p>
          </div>
        </div>
        {module.activeTask ? (
          <div className="bg-[#3e3d32] flex h-[21px] items-start px-1.5 py-0.5 rounded relative" data-name="Code" data-node-id="3:931">
            <p className="font-cousine leading-[21px] text-[#f8f8f2] text-sm" data-node-id="3:932">
              {module.activeTask}
            </p>
          </div>
        ) : (
          <div className="flex h-[18px] items-start relative" data-name="Text" data-node-id="3:982">
            <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm" data-node-id="3:983">
              No active task
            </p>
          </div>
        )}
      </div>

      {/* Last Audit */}
      <div className="border-b border-[#f8f8f2] flex flex-col gap-2 items-start pb-px relative w-full" data-name="Container" data-node-id="3:933">
        <div className="flex gap-2 h-7 items-center relative w-full" data-name="Container" data-node-id="3:934">
          <div className="relative w-4 h-4 shrink-0" data-name="Icon" data-node-id="3:935">
            <img alt="Clock" className="block max-w-none w-full h-full object-contain" src={imgIcon6} />
          </div>
          <div className="h-7 relative" data-name="Heading 3" data-node-id="3:938">
            <p className="font-roboto font-semibold leading-7 text-[#f8f8f2] text-xl" data-node-id="3:939">
              Last Audit
            </p>
          </div>
        </div>
        <div className="h-5 relative w-full" data-name="Container" data-node-id="3:940">
          <p className="font-cousine leading-5 text-[#f8f8f2] text-sm" data-node-id="3:941">
            {module.lastAudit}
          </p>
        </div>
      </div>

      {/* Artefact Summary */}
      <div className="flex flex-col gap-3 items-start relative w-full" data-name="Container" data-node-id="3:942">
        <div className="h-7 relative w-full" data-name="Heading 3" data-node-id="3:943">
          <p className="font-roboto font-semibold leading-7 text-[#f8f8f2] text-xl" data-node-id="3:944">
            Artefact Summary
          </p>
        </div>
        <div className="grid grid-cols-3 gap-3 h-[52px] relative w-full" data-name="Container" data-node-id="3:945">
          <div className="flex flex-col gap-1 items-start relative" data-name="Container" data-node-id="3:946">
            <div className="h-8 relative w-full" data-name="Container" data-node-id="3:947">
              <p className="font-roboto font-bold leading-8 text-[#f8f8f2] text-2xl text-center w-full" data-node-id="3:948">
                {module.artefactSummary.active}
              </p>
            </div>
            <div className="h-4 relative w-full" data-name="Container" data-node-id="3:949">
              <p className="font-roboto font-normal leading-4 text-[#f8f8f2] text-xs text-center w-full" data-node-id="3:950">
                Active
              </p>
            </div>
          </div>
          <div className="flex flex-col gap-1 items-start relative" data-name="Container" data-node-id="3:951">
            <div className="h-8 relative w-full" data-name="Container" data-node-id="3:952">
              <p className="font-roboto font-bold leading-8 text-[#f8f8f2] text-2xl text-center w-full" data-node-id="3:953">
                {module.artefactSummary.consumed}
              </p>
            </div>
            <div className="h-4 relative w-full" data-name="Container" data-node-id="3:954">
              <p className="font-roboto font-normal leading-4 text-[#f8f8f2] text-xs text-center w-full" data-node-id="3:955">
                Consumed
              </p>
            </div>
          </div>
          <div className="flex flex-col gap-1 items-start relative" data-name="Container" data-node-id="3:956">
            <div className="h-8 relative w-full" data-name="Container" data-node-id="3:957">
              <p className="font-roboto font-bold leading-8 text-[#f8f8f2] text-2xl text-center w-full" data-node-id="3:958">
                {module.artefactSummary.historical}
              </p>
            </div>
            <div className="h-4 relative w-full" data-name="Container" data-node-id="3:959">
              <p className="font-roboto font-normal leading-4 text-[#f8f8f2] text-xs text-center w-full" data-node-id="3:960">
                Historical
              </p>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
}

export default function ModulesView() {
  return (
    <div className="pt-[140px] px-6 pb-8 flex flex-col gap-6 items-start w-full max-w-[1280px] mx-auto" data-name="ModulesView" data-node-id="3:903">
      {/* Title */}
      <div className="h-9 relative w-full" data-name="Heading 1" data-node-id="3:904">
        <p className="font-roboto font-bold leading-9 text-[#f8f8f2] text-3xl" data-node-id="3:905">
          BudgetPro Modules
        </p>
      </div>

      {/* Modules Grid */}
      <div className="grid grid-cols-2 gap-6 w-full" data-name="Container" data-node-id="3:906">
        {modules.map((module, index) => (
          <ModuleCard key={module.code} module={module} />
        ))}
      </div>
    </div>
  );
}
