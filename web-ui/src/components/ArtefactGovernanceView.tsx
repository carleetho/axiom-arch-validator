// Assets from Figma - Artefact Governance View
const imgIcon5 = "https://www.figma.com/api/mcp/asset/325b4b24-97c9-4473-8fed-ea1573965d72";
const imgIcon8 = "https://www.figma.com/api/mcp/asset/0497b162-66fb-492d-9e61-4fa4397d145d";
const imgIcon9 = "https://www.figma.com/api/mcp/asset/1a02f3bf-970a-4eaa-9e6d-4a9c22297130";

interface Artefact {
  id: string;
  name: string;
  type: 'Decision' | 'Rule' | 'Roadmap' | 'Audit' | 'Strategy';
  module: string;
  semanticState: 'ACTIVE' | 'CONSUMED BY REQ-1/Task-12' | 'CONSUMED BY REQ-2/Task-8' | 'SUPERSEDED' | 'HISTORICAL';
  lastModified: string;
}

const artefacts: Artefact[] = [
  {
    id: 'ADR-001',
    name: 'Use Domain-Driven Design for BudgetPro',
    type: 'Decision',
    module: 'core',
    semanticState: 'ACTIVE',
    lastModified: '2025-11-10',
  },
  {
    id: 'ADR-002',
    name: 'Inventario module aggregate boundaries',
    type: 'Decision',
    module: 'inventario',
    semanticState: 'CONSUMED BY REQ-1/Task-12',
    lastModified: '2026-01-20',
  },
  {
    id: 'RULE-INV-001',
    name: 'Producto must maintain stock consistency',
    type: 'Rule',
    module: 'inventario',
    semanticState: 'ACTIVE',
    lastModified: '2025-12-05',
  },
  {
    id: 'RULE-INV-002',
    name: 'MovimientoInventario event structure',
    type: 'Rule',
    module: 'inventario',
    semanticState: 'CONSUMED BY REQ-2/Task-8',
    lastModified: '2026-01-18',
  },
  {
    id: 'ROADMAP-2026-Q1',
    name: 'BudgetPro Q1 2026 Development Plan',
    type: 'Roadmap',
    module: 'core',
    semanticState: 'ACTIVE',
    lastModified: '2026-01-05',
  },
  {
    id: 'ROADMAP-2025-Q4',
    name: 'BudgetPro Q4 2025 Foundation',
    type: 'Roadmap',
    module: 'core',
    semanticState: 'SUPERSEDED',
    lastModified: '2025-12-31',
  },
  {
    id: 'AUDIT-INV-20260125',
    name: 'Inventario architectural audit',
    type: 'Audit',
    module: 'inventario',
    semanticState: 'ACTIVE',
    lastModified: '2026-01-25',
  },
  {
    id: 'AUDIT-INV-20260110',
    name: 'Inventario initial assessment',
    type: 'Audit',
    module: 'inventario',
    semanticState: 'HISTORICAL',
    lastModified: '2026-01-10',
  },
  {
    id: 'STRAT-001',
    name: 'Multi-module architecture strategy',
    type: 'Strategy',
    module: 'core',
    semanticState: 'ACTIVE',
    lastModified: '2025-12-20',
  },
  {
    id: 'ADR-003',
    name: 'Event sourcing for domain events',
    type: 'Decision',
    module: 'core',
    semanticState: 'ACTIVE',
    lastModified: '2025-11-22',
  },
  {
    id: 'RULE-RRHH-001',
    name: 'Empleado aggregate validation rules',
    type: 'Rule',
    module: 'rrhh',
    semanticState: 'ACTIVE',
    lastModified: '2025-12-10',
  },
  {
    id: 'ADR-004',
    name: 'Initial database technology choice',
    type: 'Decision',
    module: 'core',
    semanticState: 'SUPERSEDED',
    lastModified: '2025-11-12',
  },
];

const summaryStats = {
  active: 7,
  consumed: 2,
  superseded: 2,
  historical: 1,
};

export default function ArtefactGovernanceView() {
  return (
    <div className="pt-[140px] px-6 pb-8 flex flex-col gap-6 items-start w-full max-w-[1280px] mx-auto" data-name="ArtefactGovernanceView" data-node-id="3:3005">
      {/* Header */}
      <div className="flex h-9 items-center justify-between relative w-full" data-name="Container" data-node-id="3:3006">
        <div className="h-9 relative" data-name="Heading 1" data-node-id="3:3007">
          <p className="font-roboto font-bold leading-9 text-[#f8f8f2] text-3xl" data-node-id="3:3008">
            Artefact Governance
          </p>
        </div>
        <div className="h-5 relative" data-name="Container" data-node-id="3:3009">
          <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm" data-node-id="3:3010">
            Knowledge Lifecycle Visualization
          </p>
        </div>
      </div>

      {/* Summary Statistics */}
      <div className="grid grid-cols-4 gap-4 h-24 relative w-full" data-name="Container" data-node-id="3:3011">
        <div className="border-2 border-[#f8f8f2] flex flex-col gap-1 items-start pb-0.5 pt-[18px] px-[18px] relative rounded-lg" data-name="Container" data-node-id="3:3012">
          <div className="h-9 relative w-full" data-name="Container" data-node-id="3:3013">
            <p className="font-roboto font-bold leading-9 text-[#f8f8f2] text-3xl text-center w-full" data-node-id="3:3014">
              {summaryStats.active}
            </p>
          </div>
          <div className="h-5 relative w-full" data-name="Container" data-node-id="3:3015">
            <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm text-center w-full" data-node-id="3:3016">
              Active (Governs)
            </p>
          </div>
        </div>
        <div className="border-2 border-[#f8f8f2] flex flex-col gap-1 items-start pb-0.5 pt-[18px] px-[18px] relative rounded-lg" data-name="Container" data-node-id="3:3017">
          <div className="h-9 relative w-full" data-name="Container" data-node-id="3:3018">
            <p className="font-roboto font-bold leading-9 text-[#f8f8f2] text-3xl text-center w-full" data-node-id="3:3019">
              {summaryStats.consumed}
            </p>
          </div>
          <div className="h-5 relative w-full" data-name="Container" data-node-id="3:3020">
            <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm text-center w-full" data-node-id="3:3021">
              Consumed by Task
            </p>
          </div>
        </div>
        <div className="border-2 border-[#f8f8f2] flex flex-col gap-1 items-start pb-0.5 pt-[18px] px-[18px] relative rounded-lg" data-name="Container" data-node-id="3:3022">
          <div className="h-9 relative w-full" data-name="Container" data-node-id="3:3023">
            <p className="font-roboto font-bold leading-9 text-[#f8f8f2] text-3xl text-center w-full" data-node-id="3:3024">
              {summaryStats.superseded}
            </p>
          </div>
          <div className="h-5 relative w-full" data-name="Container" data-node-id="3:3025">
            <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm text-center w-full" data-node-id="3:3026">
              Superseded
            </p>
          </div>
        </div>
        <div className="border-2 border-[#f8f8f2] flex flex-col gap-1 items-start pb-0.5 pt-[18px] px-[18px] relative rounded-lg" data-name="Container" data-node-id="3:3027">
          <div className="h-9 relative w-full" data-name="Container" data-node-id="3:3028">
            <p className="font-roboto font-bold leading-9 text-[#f8f8f2] text-3xl text-center w-full" data-node-id="3:3029">
              {summaryStats.historical}
            </p>
          </div>
          <div className="h-5 relative w-full" data-name="Container" data-node-id="3:3030">
            <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm text-center w-full" data-node-id="3:3031">
              Historical
            </p>
          </div>
        </div>
      </div>

      {/* Filters Section */}
      <div className="border border-[#f8f8f2] flex flex-col gap-3 items-start pb-px pt-[17px] px-[17px] relative rounded-lg w-full" data-name="Container" data-node-id="3:3032">
        <div className="flex gap-2 h-7 items-center relative w-full" data-name="Container" data-node-id="3:3033">
          <div className="relative w-4 h-4 shrink-0" data-name="Icon" data-node-id="3:3034">
            <img alt="Filter" className="block max-w-none w-full h-full object-contain" src={imgIcon8} />
          </div>
          <div className="h-7 relative" data-name="Heading 3" data-node-id="3:3036">
            <p className="font-roboto font-semibold leading-7 text-[#f8f8f2] text-xl" data-node-id="3:3037">
              Filters
            </p>
          </div>
        </div>
        <div className="flex gap-4 h-16 items-start relative w-full" data-name="Container" data-node-id="3:3038">
          <div className="h-16 relative w-[160.917px]" data-name="Container" data-node-id="3:3039">
            <div className="flex flex-col gap-2 items-start relative w-full h-full" data-name="Container">
              <div className="h-5 relative w-full" data-name="Label" data-node-id="3:3040">
                <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm" data-node-id="3:3041">
                  Semantic State
                </p>
              </div>
              <div className="border border-[#f8f8f2] h-9 overflow-hidden relative rounded w-full" data-name="Dropdown" data-node-id="3:3042">
                <select className="bg-transparent w-full h-full px-3 text-[#f8f8f2] text-sm outline-none">
                  <option>All States</option>
                  <option>Active</option>
                  <option>Consumed by Task</option>
                  <option>Superseded</option>
                  <option>Historical</option>
                </select>
              </div>
            </div>
          </div>
          <div className="h-16 relative w-[103.683px]" data-name="Container" data-node-id="3:3053">
            <div className="flex flex-col gap-2 items-start relative w-full h-full" data-name="Container">
              <div className="h-5 relative w-full" data-name="Label" data-node-id="3:3054">
                <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm" data-node-id="3:3055">
                  Type
                </p>
              </div>
              <div className="border border-[#f8f8f2] h-9 overflow-hidden relative rounded w-full" data-name="Dropdown" data-node-id="3:3056">
                <select className="bg-transparent w-full h-full px-3 text-[#f8f8f2] text-sm outline-none">
                  <option>All Types</option>
                  <option>Decision</option>
                  <option>Rule</option>
                  <option>Roadmap</option>
                  <option>Audit</option>
                  <option>Strategy</option>
                </select>
              </div>
            </div>
          </div>
        </div>
      </div>

      {/* Artefacts Table */}
      <div className="border border-[#f8f8f2] flex flex-col items-start overflow-hidden p-px relative rounded-lg w-full" data-name="Container" data-node-id="3:3069">
        <div className="w-full" data-name="Table" data-node-id="3:3070">
          {/* Table Header */}
          <div className="border-b border-[#f8f8f2] h-[44.5px] w-full" data-name="Table Header" data-node-id="3:3071">
            <div className="grid grid-cols-[224px_407px_114px_147px_251px_135px] h-[44.5px] items-center" data-name="Table Row" data-node-id="3:3072">
              <div className="h-[44.5px] flex items-center px-4" data-name="Header Cell" data-node-id="3:3073">
                <p className="font-roboto font-semibold leading-5 text-[#f8f8f2] text-sm" data-node-id="3:3074">
                  ID
                </p>
              </div>
              <div className="h-[44.5px] flex items-center px-4" data-name="Header Cell" data-node-id="3:3075">
                <p className="font-roboto font-semibold leading-5 text-[#f8f8f2] text-sm" data-node-id="3:3076">
                  Name
                </p>
              </div>
              <div className="h-[44.5px] flex items-center px-4" data-name="Header Cell" data-node-id="3:3077">
                <p className="font-roboto font-semibold leading-5 text-[#f8f8f2] text-sm" data-node-id="3:3078">
                  Type
                </p>
              </div>
              <div className="h-[44.5px] flex items-center px-4" data-name="Header Cell" data-node-id="3:3079">
                <p className="font-roboto font-semibold leading-5 text-[#f8f8f2] text-sm" data-node-id="3:3080">
                  Module
                </p>
              </div>
              <div className="h-[44.5px] flex items-center px-4" data-name="Header Cell" data-node-id="3:3081">
                <p className="font-roboto font-semibold leading-5 text-[#f8f8f2] text-sm" data-node-id="3:3082">
                  Semantic State
                </p>
              </div>
              <div className="h-[44.5px] flex items-center px-4" data-name="Header Cell" data-node-id="3:3083">
                <p className="font-roboto font-semibold leading-5 text-[#f8f8f2] text-sm" data-node-id="3:3084">
                  Last Modified
                </p>
              </div>
            </div>
          </div>

          {/* Table Body */}
          <div className="w-full" data-name="Table Body" data-node-id="3:3085">
            {artefacts.map((artefact, index) => (
              <div
                key={artefact.id}
                className={`grid grid-cols-[224px_407px_114px_147px_251px_135px] h-[50.5px] items-center ${index < artefacts.length - 1 ? 'border-b border-[#f8f8f2]' : ''}`}
                data-name="Table Row"
                data-node-id={`3:${3086 + index}`}
              >
                {/* ID */}
                <div className="h-[50.5px] flex items-center px-4" data-name="Table Cell" data-node-id={`3:${3087 + index * 6}`}>
                  <div className="bg-[#3e3d32] flex h-[21px] items-start px-1.5 py-0.5 rounded relative" data-name="Code" data-node-id={`3:${3088 + index * 6}`}>
                    <p className="font-cousine leading-5 text-[#f8f8f2] text-sm" data-node-id={`3:${3089 + index * 6}`}>
                      {artefact.id}
                    </p>
                  </div>
                </div>

                {/* Name */}
                <div className="h-[50.5px] flex items-center px-4" data-name="Table Cell" data-node-id={`3:${3090 + index * 6}`}>
                  <div className="flex gap-2 h-6 items-center relative w-full" data-name="Container" data-node-id={`3:${3091 + index * 6}`}>
                    <div className="relative w-4 h-4 shrink-0" data-name="Icon" data-node-id={`3:${3092 + index * 6}`}>
                      <img alt="Document" className="block max-w-none w-full h-full object-contain" src={imgIcon9} />
                    </div>
                    <div className="h-6 relative flex-1" data-name="Text" data-node-id={`3:${3098 + index * 6}`}>
                      <p className="font-roboto font-normal leading-6 text-[#f8f8f2] text-base truncate" data-node-id={`3:${3099 + index * 6}`}>
                        {artefact.name}
                      </p>
                    </div>
                  </div>
                </div>

                {/* Type */}
                <div className="h-[50.5px] flex items-center px-4" data-name="Table Cell" data-node-id={`3:${3100 + index * 6}`}>
                  <div className="h-6 rounded px-2 flex items-center" data-name="Text" data-node-id={`3:${3101 + index * 6}`}>
                    <p className="font-roboto font-medium leading-4 text-[#f8f8f2] text-xs" data-node-id={`3:${3102 + index * 6}`}>
                      {artefact.type}
                    </p>
                  </div>
                </div>

                {/* Module */}
                <div className="h-[50.5px] flex items-center px-4" data-name="Table Cell" data-node-id={`3:${3103 + index * 6}`}>
                  <div className="bg-[#3e3d32] flex h-[21px] items-start px-1.5 py-0.5 rounded relative" data-name="Code" data-node-id={`3:${3104 + index * 6}`}>
                    <p className="font-cousine leading-5 text-[#f8f8f2] text-sm" data-node-id={`3:${3105 + index * 6}`}>
                      {artefact.module}
                    </p>
                  </div>
                </div>

                {/* Semantic State */}
                <div className="h-[50.5px] flex items-center px-4" data-name="Table Cell" data-node-id={`3:${3106 + index * 6}`}>
                  <div className="h-6 rounded px-2 flex items-center" data-name="SemanticBadge" data-node-id={`3:${3107 + index * 6}`}>
                    <p className="font-roboto font-semibold leading-4 text-[#f8f8f2] text-xs" data-node-id={`3:${3108 + index * 6}`}>
                      {artefact.semanticState}
                    </p>
                  </div>
                </div>

                {/* Last Modified */}
                <div className="h-[50.5px] flex items-center px-4" data-name="Table Cell" data-node-id={`3:${3109 + index * 6}`}>
                  <div className="flex h-[17px] items-start relative" data-name="Text" data-node-id={`3:${3110 + index * 6}`}>
                    <p className="font-cousine leading-5 text-[#f8f8f2] text-sm" data-node-id={`3:${3111 + index * 6}`}>
                      {artefact.lastModified}
                    </p>
                  </div>
                </div>
              </div>
            ))}
          </div>
        </div>
      </div>

      {/* Semantic State Legend */}
      <div className="border border-[#f8f8f2] flex flex-col gap-3 items-start pb-px pt-[17px] px-[17px] relative rounded-lg w-full" data-name="Container" data-node-id="3:3398">
        <div className="flex gap-2 h-7 items-center relative w-full" data-name="Container" data-node-id="3:3399">
          <div className="relative w-4 h-4 shrink-0" data-name="Icon" data-node-id="3:3400">
            <img alt="Info" className="block max-w-none w-full h-full object-contain" src={imgIcon5} />
          </div>
          <div className="h-7 relative" data-name="Heading 3" data-node-id="3:3404">
            <p className="font-roboto font-semibold leading-7 text-[#f8f8f2] text-xl" data-node-id="3:3405">
              Semantic State Legend
            </p>
          </div>
        </div>
        <div className="h-4 relative w-full" data-name="Container" data-node-id="3:3406">
          <p className="font-roboto font-normal italic leading-4 text-[#f8f8f2] text-xs" data-node-id="3:3407">
            States are derived from task execution, not inferred.
          </p>
        </div>
        <div className="grid grid-cols-2 gap-3 h-[60px] relative w-full" data-name="Container" data-node-id="3:3408">
          <div className="flex gap-2 items-start relative" data-name="Container" data-node-id="3:3409">
            <div className="h-6 rounded px-2 flex items-center shrink-0" data-name="SemanticBadge" data-node-id="3:3410">
              <p className="font-roboto font-semibold leading-4 text-[#f8f8f2] text-xs" data-node-id="3:3411">
                ACTIVE
              </p>
            </div>
            <div className="h-5 relative flex-1" data-name="Text" data-node-id="3:3412">
              <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm" data-node-id="3:3413">
                Currently governs architecture and execution
              </p>
            </div>
          </div>
          <div className="flex gap-2 items-start relative" data-name="Container" data-node-id="3:3414">
            <div className="h-6 rounded px-2 flex items-center shrink-0" data-name="SemanticBadge" data-node-id="3:3415">
              <p className="font-roboto font-semibold leading-4 text-[#f8f8f2] text-xs" data-node-id="3:3416">
                CONSUMED BY REQ-X/Task-Y
              </p>
            </div>
            <div className="h-5 relative flex-1" data-name="Text" data-node-id="3:3417">
              <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm" data-node-id="3:3418">
                Implemented by specific task, no longer governing
              </p>
            </div>
          </div>
          <div className="flex gap-2 items-start relative" data-name="Container" data-node-id="3:3419">
            <div className="h-6 rounded px-2 flex items-center shrink-0" data-name="SemanticBadge" data-node-id="3:3420">
              <p className="font-roboto font-semibold leading-4 text-[#f8f8f2] text-xs" data-node-id="3:3421">
                SUPERSEDED
              </p>
            </div>
            <div className="h-5 relative flex-1" data-name="Text" data-node-id="3:3422">
              <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm" data-node-id="3:3423">
                Replaced by newer decision or rule
              </p>
            </div>
          </div>
          <div className="flex gap-2 items-start relative" data-name="Container" data-node-id="3:3424">
            <div className="h-6 rounded px-2 flex items-center shrink-0" data-name="SemanticBadge" data-node-id="3:3425">
              <p className="font-roboto font-semibold leading-4 text-[#f8f8f2] text-xs" data-node-id="3:3426">
                HISTORICAL
              </p>
            </div>
            <div className="h-5 relative flex-1" data-name="Text" data-node-id="3:3427">
              <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm" data-node-id="3:3428">
                Archived for reference only
              </p>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
}
