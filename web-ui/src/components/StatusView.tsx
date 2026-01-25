import useRepository from '../hooks/useRepository';

// Assets from Figma - Status View
const imgIcon8 = "https://www.figma.com/api/mcp/asset/b4121094-79ce-4af5-b3ad-9637e639d8c6";
const imgIcon9 = "https://www.figma.com/api/mcp/asset/d859d685-a647-4617-8fd0-ea38589c0111";
const imgIcon10 = "https://www.figma.com/api/mcp/asset/1e8f2a00-e473-4946-a764-29ec31a0c641";
const imgIcon11 = "https://www.figma.com/api/mcp/asset/19e7c6a5-7ea3-4b6e-a157-cc47b082f937";
const imgIcon12 = "https://www.figma.com/api/mcp/asset/3d2eb287-b3f6-438a-adff-cfd7a76cf8b3";

export default function StatusView() {
  const { repoInfo } = useRepository();

  // Datos del sistema - estos vendrían de un hook o API real
  const systemStatus = {
    activeModule: 'inventario',
    activeTask: {
      id: 'REQ-3 / Task-4',
      status: 'In Progress',
    },
    lastAction: 'axiom focus REQ-3/Task-4',
    lastUpdated: '2026-01-25 14:32:15',
    suggestion: 'Consider running audit before implementing domain logic',
    metrics: {
      activeArtefacts: 7,
      consumed: 12,
      auditWarnings: 3,
    },
  };

  return (
    <div className="pt-[140px] px-6 pb-8 flex flex-col gap-6 items-start w-full max-w-[1152px] mx-auto" data-name="Dashboard" data-node-id="3:506">
      {/* Title */}
      <div className="h-9 relative w-full" data-name="Heading 1" data-node-id="3:507">
        <p className="font-roboto font-bold leading-9 text-[#f8f8f2] text-3xl" data-node-id="3:508">
          System Status
        </p>
      </div>

      {/* First Row: Active Module and Active Task */}
      <div className="grid grid-cols-2 gap-4 h-[142px] relative w-full" data-name="Container" data-node-id="3:509">
        {/* Active Module Card */}
        <div className="border border-[#f8f8f2] flex flex-col gap-3 items-start pb-px pt-[21px] px-[21px] relative rounded-lg w-full" data-name="Container" data-node-id="3:510">
          <div className="flex gap-2 h-7 items-center relative w-full" data-name="Container" data-node-id="3:511">
            <div className="relative w-5 h-5 shrink-0" data-name="Icon" data-node-id="3:512">
              <img alt="Target" className="block max-w-none w-full h-full object-contain" src={imgIcon8} />
            </div>
            <div className="h-7 relative" data-name="Heading 3" data-node-id="3:516">
              <p className="font-roboto font-semibold leading-7 text-[#f8f8f2] text-xl" data-node-id="3:517">
                Active Module
              </p>
            </div>
          </div>
          <div className="h-8 relative w-full" data-name="Container" data-node-id="3:518">
            <p className="font-cousine leading-8 text-[#f8f8f2] text-2xl" data-node-id="3:519">
              {systemStatus.activeModule}
            </p>
          </div>
        </div>

        {/* Active Task Card */}
        <div className="border border-[#f8f8f2] flex flex-col gap-3 items-start pb-px pt-[21px] px-[21px] relative rounded-lg w-full" data-name="Container" data-node-id="3:520">
          <div className="flex gap-2 h-7 items-center relative w-full" data-name="Container" data-node-id="3:521">
            <div className="relative w-5 h-5 shrink-0" data-name="Icon" data-node-id="3:522">
              <img alt="Lightning" className="block max-w-none w-full h-full object-contain" src={imgIcon9} />
            </div>
            <div className="h-7 relative" data-name="Heading 3" data-node-id="3:524">
              <p className="font-roboto font-semibold leading-7 text-[#f8f8f2] text-xl" data-node-id="3:525">
                Active Task
              </p>
            </div>
          </div>
          <div className="h-8 relative w-full" data-name="Container" data-node-id="3:526">
            <p className="font-cousine leading-8 text-[#f8f8f2] text-2xl" data-node-id="3:527">
              {systemStatus.activeTask.id}
            </p>
          </div>
          <div className="h-5 relative w-full" data-name="Container" data-node-id="3:528">
            <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm" data-node-id="3:529">
              Status: <span className="ml-1">{systemStatus.activeTask.status}</span>
            </p>
          </div>
        </div>
      </div>

      {/* Second Row: Last Action and Last Updated */}
      <div className="border border-[#f8f8f2] flex flex-col items-start pb-px pt-[21px] px-[21px] relative rounded-lg w-full" data-name="Container" data-node-id="3:532">
        <div className="grid grid-cols-2 gap-6 h-[60px] relative w-full" data-name="Container" data-node-id="3:533">
          {/* Last Action */}
          <div className="relative" data-name="Container" data-node-id="3:534">
            <div className="flex gap-2 h-7 items-center relative w-full mb-2" data-name="Container" data-node-id="3:535">
              <div className="relative w-4 h-4 shrink-0" data-name="Icon" data-node-id="3:536">
                <img alt="Action" className="block max-w-none w-full h-full object-contain" src={imgIcon10} />
              </div>
              <div className="h-7 relative" data-name="Heading 3" data-node-id="3:538">
                <p className="font-roboto font-semibold leading-7 text-[#f8f8f2] text-xl" data-node-id="3:539">
                  Last Action
                </p>
              </div>
            </div>
            <div className="bg-[#3e3d32] flex h-[21px] items-start px-1.5 py-0.5 rounded relative" data-name="Code" data-node-id="3:540">
              <p className="font-cousine leading-[21px] text-[#f8f8f2] text-sm" data-node-id="3:541">
                {systemStatus.lastAction}
              </p>
            </div>
          </div>

          {/* Last Updated */}
          <div className="flex flex-col gap-2 items-start relative" data-name="Container" data-node-id="3:542">
            <div className="flex gap-2 h-7 items-center relative w-full" data-name="Container" data-node-id="3:543">
              <div className="relative w-4 h-4 shrink-0" data-name="Icon" data-node-id="3:544">
                <img alt="Calendar" className="block max-w-none w-full h-full object-contain" src={imgIcon11} />
              </div>
              <div className="h-7 relative" data-name="Heading 3" data-node-id="3:549">
                <p className="font-roboto font-semibold leading-7 text-[#f8f8f2] text-xl" data-node-id="3:550">
                  Last Updated
                </p>
              </div>
            </div>
            <div className="h-5 relative w-full" data-name="Container" data-node-id="3:551">
              <p className="font-cousine leading-5 text-[#f8f8f2] text-sm" data-node-id="3:552">
                {systemStatus.lastUpdated}
              </p>
            </div>
          </div>
        </div>
      </div>

      {/* System Suggestion */}
      <div className="border border-[#f8f8f2] flex flex-col items-start pb-px pt-[21px] px-[21px] relative rounded-lg w-full" data-name="Container" data-node-id="3:553">
        <div className="h-[60px] relative w-full" data-name="Container" data-node-id="3:554">
          <div className="absolute left-0 w-5 h-5 top-0.5" data-name="Icon" data-node-id="3:555">
            <img alt="Lightbulb" className="block max-w-none w-full h-full object-contain" src={imgIcon12} />
          </div>
          <div className="flex flex-col gap-2 h-[60px] items-start left-8 relative" data-name="Container" data-node-id="3:559">
            <div className="h-7 relative w-full" data-name="Heading 3" data-node-id="3:560">
              <p className="font-roboto font-semibold leading-7 text-[#f8f8f2] text-xl" data-node-id="3:561">
                System Suggestion
              </p>
            </div>
            <div className="h-6 relative w-full" data-name="Paragraph" data-node-id="3:562">
              <p className="font-roboto font-normal leading-6 text-[#f8f8f2] text-base" data-node-id="3:563">
                {systemStatus.suggestion}
              </p>
            </div>
          </div>
        </div>
      </div>

      {/* Metrics Row */}
      <div className="h-[94px] relative w-full flex gap-4" data-name="Container" data-node-id="3:564">
        {/* Active Artefacts */}
        <div className="border border-[#f8f8f2] flex flex-col gap-1 items-start pb-px pt-[17px] px-[17px] rounded-lg flex-1" data-name="Container" data-node-id="3:565">
          <div className="h-9 relative w-full" data-name="Container" data-node-id="3:566">
            <p className="font-roboto font-bold leading-9 text-[#f8f8f2] text-3xl text-center w-full" data-node-id="3:567">
              {systemStatus.metrics.activeArtefacts}
            </p>
          </div>
          <div className="h-5 relative w-full" data-name="Container" data-node-id="3:568">
            <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm text-center w-full" data-node-id="3:569">
              Active Artefacts
            </p>
          </div>
        </div>

        {/* Consumed */}
        <div className="border border-[#f8f8f2] flex flex-col gap-1 items-start pb-px pt-[17px] px-[17px] rounded-lg flex-1" data-name="Container" data-node-id="3:570">
          <div className="h-9 relative w-full" data-name="Container" data-node-id="3:571">
            <p className="font-roboto font-bold leading-9 text-[#f8f8f2] text-3xl text-center w-full" data-node-id="3:572">
              {systemStatus.metrics.consumed}
            </p>
          </div>
          <div className="h-5 relative w-full" data-name="Container" data-node-id="3:573">
            <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm text-center w-full" data-node-id="3:574">
              Consumed
            </p>
          </div>
        </div>

        {/* Audit Warnings */}
        <div className="border border-[#f8f8f2] flex flex-col gap-1 items-start pb-px pt-[17px] px-[17px] rounded-lg flex-1" data-name="Container" data-node-id="3:575">
          <div className="h-9 relative w-full" data-name="Container" data-node-id="3:576">
            <p className="font-roboto font-bold leading-9 text-[#f8f8f2] text-3xl text-center w-full" data-node-id="3:577">
              {systemStatus.metrics.auditWarnings}
            </p>
          </div>
          <div className="h-5 relative w-full" data-name="Container" data-node-id="3:578">
            <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm text-center w-full" data-node-id="3:579">
              Audit Warnings
            </p>
          </div>
        </div>
      </div>
    </div>
  );
}
