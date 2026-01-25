// Assets from Figma - Tasks View
const imgIcon8 = "https://www.figma.com/api/mcp/asset/8bd4731d-e761-42d4-af71-e31c49cde9e6";
const imgIcon9 = "https://www.figma.com/api/mcp/asset/d3fc83ba-e807-4147-80ae-e56914ca51b9";
const imgIcon10 = "https://www.figma.com/api/mcp/asset/080a6031-ca1d-4456-90c6-bfc8f73f2a8f";

interface Task {
  id: string;
  title: string;
  module: string;
  phase: string;
  status: 'In Progress' | 'Planned' | 'Review' | 'Completed';
  dependencies: string[];
  isActive: boolean;
}

const tasks: Task[] = [
  {
    id: 'REQ-3/Task-4',
    title: 'Implement Producto aggregate root validation',
    module: 'inventario',
    phase: 'Implementation',
    status: 'In Progress',
    dependencies: ['REQ-3/Task-2', 'REQ-3/Task-3'],
    isActive: true,
  },
  {
    id: 'REQ-3/Task-5',
    title: 'Create unit tests for Producto domain logic',
    module: 'inventario',
    phase: 'Testing',
    status: 'Planned',
    dependencies: ['REQ-3/Task-4'],
    isActive: false,
  },
  {
    id: 'REQ-2/Task-8',
    title: 'Define MovimientoInventario event schema',
    module: 'inventario',
    phase: 'Discovery',
    status: 'Review',
    dependencies: [],
    isActive: false,
  },
  {
    id: 'REQ-1/Task-12',
    title: 'Document inventory module architecture',
    module: 'inventario',
    phase: 'Documentation',
    status: 'Completed',
    dependencies: ['REQ-1/Task-10', 'REQ-1/Task-11'],
    isActive: false,
  },
  {
    id: 'REQ-5/Task-1',
    title: 'Design Empleado aggregate boundaries',
    module: 'rrhh',
    phase: 'Discovery',
    status: 'Planned',
    dependencies: [],
    isActive: false,
  },
];

const getStatusIcon = (status: Task['status']) => {
  switch (status) {
    case 'In Progress':
      return imgIcon8; // Clock icon
    case 'Completed':
      return imgIcon10; // Checkmark icon
    case 'Planned':
    case 'Review':
    default:
      return imgIcon9; // Empty circle icon
  }
};

export default function TasksView() {
  const activeFocus = tasks.find(task => task.isActive) || tasks[0];

  return (
    <div className="pt-[140px] px-6 pb-8 flex flex-col gap-6 items-start w-full max-w-[1280px] mx-auto" data-name="TasksView" data-node-id="3:660">
      {/* Header */}
      <div className="flex h-9 items-center justify-between relative w-full" data-name="Container" data-node-id="3:661">
        <div className="h-9 relative" data-name="Heading 1" data-node-id="3:662">
          <p className="font-roboto font-bold leading-9 text-[#f8f8f2] text-3xl" data-node-id="3:663">
            Tasks
          </p>
        </div>
        <div className="h-5 relative" data-name="Container" data-node-id="3:664">
          <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm" data-node-id="3:665">
            Mirrored from Braingrid • Read-only
          </p>
        </div>
      </div>

      {/* Active Focus Section */}
      <div className="border-l-4 border-[#f8f8f2] flex flex-col gap-2 items-start pl-6 pr-5 pt-5 pb-5 relative rounded-tr-lg rounded-br-lg w-full" data-name="Container" data-node-id="3:666">
        <div className="flex gap-2 h-7 items-center relative w-full" data-name="Container" data-node-id="3:667">
          <div className="relative w-5 h-5 shrink-0" data-name="Icon" data-node-id="3:668">
            <img alt="Target" className="block max-w-none w-full h-full object-contain" src={imgIcon8} />
          </div>
          <div className="h-7 relative" data-name="Heading 3" data-node-id="3:672">
            <p className="font-roboto font-semibold leading-7 text-[#f8f8f2] text-xl" data-node-id="3:673">
              Active Focus
            </p>
          </div>
        </div>
        <div className="h-7 relative w-full" data-name="Container" data-node-id="3:674">
          <p className="font-cousine leading-7 text-[#f8f8f2] text-lg" data-node-id="3:675">
            {activeFocus.id}
          </p>
        </div>
      </div>

      {/* Tasks Table */}
      <div className="border border-[#f8f8f2] flex flex-col items-start overflow-hidden p-px relative rounded-lg w-full" data-name="Container" data-node-id="3:676">
        <div className="w-full" data-name="Table" data-node-id="3:677">
          {/* Table Header */}
          <div className="border-b border-[#f8f8f2] h-[44.5px] w-full" data-name="Table Header" data-node-id="3:678">
            <div className="grid grid-cols-[158px_371px_104px_136px_130px_287px_92px] h-[44.5px] items-center" data-name="Table Row" data-node-id="3:679">
              <div className="h-[44.5px] flex items-center px-4" data-name="Header Cell" data-node-id="3:680">
                <p className="font-roboto font-semibold leading-5 text-[#f8f8f2] text-sm" data-node-id="3:681">
                  Task ID
                </p>
              </div>
              <div className="h-[44.5px] flex items-center px-4" data-name="Header Cell" data-node-id="3:682">
                <p className="font-roboto font-semibold leading-5 text-[#f8f8f2] text-sm" data-node-id="3:683">
                  Title
                </p>
              </div>
              <div className="h-[44.5px] flex items-center px-4" data-name="Header Cell" data-node-id="3:684">
                <p className="font-roboto font-semibold leading-5 text-[#f8f8f2] text-sm" data-node-id="3:685">
                  Module
                </p>
              </div>
              <div className="h-[44.5px] flex items-center px-4" data-name="Header Cell" data-node-id="3:686">
                <p className="font-roboto font-semibold leading-5 text-[#f8f8f2] text-sm" data-node-id="3:687">
                  Phase
                </p>
              </div>
              <div className="h-[44.5px] flex items-center px-4" data-name="Header Cell" data-node-id="3:688">
                <p className="font-roboto font-semibold leading-5 text-[#f8f8f2] text-sm" data-node-id="3:689">
                  Status
                </p>
              </div>
              <div className="h-[44.5px] flex items-center px-4" data-name="Header Cell" data-node-id="3:690">
                <p className="font-roboto font-semibold leading-5 text-[#f8f8f2] text-sm" data-node-id="3:691">
                  Dependencies
                </p>
              </div>
              <div className="h-[44.5px] flex items-center justify-center px-4" data-name="Header Cell" data-node-id="3:692">
                <p className="font-roboto font-semibold leading-5 text-[#f8f8f2] text-sm text-center" data-node-id="3:693">
                  Focus
                </p>
              </div>
            </div>
          </div>

          {/* Table Body */}
          <div className="w-full" data-name="Table Body" data-node-id="3:694">
            {tasks.map((task, index) => (
              <div
                key={task.id}
                className={`grid grid-cols-[158px_371px_104px_136px_130px_287px_92px] h-[50.5px] items-center ${index < tasks.length - 1 ? 'border-b border-[#f8f8f2]' : ''}`}
                data-name="Table Row"
                data-node-id={`3:${695 + index}`}
              >
                {/* Task ID */}
                <div className="h-[50.5px] flex items-center px-4" data-name="Table Cell" data-node-id={`3:${696 + index * 28}`}>
                  <div className="bg-[#3e3d32] flex h-[21px] items-start px-1.5 py-0.5 rounded" data-name="Code" data-node-id={`3:${697 + index * 28}`}>
                    <p className="font-cousine leading-[21px] text-[#f8f8f2] text-sm" data-node-id={`3:${698 + index * 28}`}>
                      {task.id}
                    </p>
                  </div>
                </div>

                {/* Title */}
                <div className="h-[50.5px] flex items-center px-4" data-name="Table Cell" data-node-id={`3:${699 + index * 28}`}>
                  <div className="h-6 relative w-full" data-name="Container" data-node-id={`3:${700 + index * 28}`}>
                    <p className="font-roboto font-normal leading-6 text-[#f8f8f2] text-base truncate" data-node-id={`3:${701 + index * 28}`}>
                      {task.title}
                    </p>
                  </div>
                </div>

                {/* Module */}
                <div className="h-[50.5px] flex items-center px-4" data-name="Table Cell" data-node-id={`3:${702 + index * 28}`}>
                  <div className="h-6 rounded px-2 flex items-center" data-name="Text" data-node-id={`3:${703 + index * 28}`}>
                    <p className="font-roboto font-medium leading-4 text-[#f8f8f2] text-xs" data-node-id={`3:${704 + index * 28}`}>
                      {task.module}
                    </p>
                  </div>
                </div>

                {/* Phase */}
                <div className="h-[50.5px] flex items-center px-4" data-name="Table Cell" data-node-id={`3:${705 + index * 28}`}>
                  <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm" data-node-id={`3:${706 + index * 28}`}>
                    {task.phase}
                  </p>
                </div>

                {/* Status */}
                <div className="h-[50.5px] flex items-center px-4" data-name="Table Cell" data-node-id={`3:${707 + index * 28}`}>
                  <div className="flex gap-2 h-5 items-center" data-name="Container" data-node-id={`3:${708 + index * 28}`}>
                    <div className="relative w-4 h-4 shrink-0" data-name="Icon" data-node-id={`3:${709 + index * 28}`}>
                      <img alt={task.status} className="block max-w-none w-full h-full object-contain" src={getStatusIcon(task.status)} />
                    </div>
                    <div className="h-5 relative" data-name="Text" data-node-id={`3:${712 + index * 28}`}>
                      <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm" data-node-id={`3:${713 + index * 28}`}>
                        {task.status}
                      </p>
                    </div>
                  </div>
                </div>

                {/* Dependencies */}
                <div className="h-[50.5px] flex items-center px-4" data-name="Table Cell" data-node-id={`3:${714 + index * 28}`}>
                  <div className="h-[22.667px] flex gap-2 items-center flex-wrap" data-name="Container" data-node-id={`3:${715 + index * 28}`}>
                    {task.dependencies.length > 0 ? (
                      task.dependencies.map((dep, depIndex) => (
                        <div key={depIndex} className="bg-[#3e3d32] h-[22.667px] rounded px-1.5 flex items-center" data-name="Code" data-node-id={`3:${716 + index * 28 + depIndex}`}>
                          <p className="font-cousine leading-[18.667px] text-[#f8f8f2] text-sm" data-node-id={`3:${717 + index * 28 + depIndex}`}>
                            {dep}
                          </p>
                        </div>
                      ))
                    ) : (
                      <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm" data-name="Text" data-node-id={`3:${766 + index * 28}`}>
                        None
                      </p>
                    )}
                  </div>
                </div>

                {/* Focus */}
                <div className="h-[50.5px] flex items-center justify-center px-4" data-name="Table Cell" data-node-id={`3:${720 + index * 28}`}>
                  <div className="h-6 rounded px-3 flex items-center" data-name="Button" data-node-id={`3:${721 + index * 28}`}>
                    <p className="font-roboto font-medium leading-4 text-[#f8f8f2] text-xs text-center" data-node-id={`3:${722 + index * 28}`}>
                      {task.isActive ? 'Active' : 'Focus'}
                    </p>
                  </div>
                </div>
              </div>
            ))}
          </div>
        </div>
      </div>
    </div>
  );
}
