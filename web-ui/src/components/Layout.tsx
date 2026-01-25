import { useState } from 'react';
import ReadOnlyControlPanel from './ReadOnlyControlPanel';
import StatusView from './StatusView';
import TasksView from './TasksView';
import ModulesView from './ModulesView';
import AuditsView from './AuditsView';
import ArtefactGovernanceView from './ArtefactGovernanceView';
import BitacoraView from './BitacoraView';
import ErrorsAndLogsView from './ErrorsAndLogsView';
import IconWrapper from './common/IconWrapper';

// Assets from Figma - Navigation Icons
const imgVector = "https://www.figma.com/api/mcp/asset/a4b31d16-82f6-4e3a-a66b-e8db198f6d7b";
const imgIcon = "https://www.figma.com/api/mcp/asset/5b463ec3-893f-450a-b328-4d576ec04d30";
const imgIcon1 = "https://www.figma.com/api/mcp/asset/ebdf40f2-f71b-4440-94ba-2cba3a849ee1";
const imgIcon2 = "https://www.figma.com/api/mcp/asset/8b0d4953-2f82-436d-bb2b-4cd858735a32";
const imgIcon3 = "https://www.figma.com/api/mcp/asset/c683a68e-54da-4a42-a017-53e10bcb9e1e";
const imgIcon4 = "https://www.figma.com/api/mcp/asset/94850ed4-2b61-4144-b4ea-78b8dc0b49bb";
const imgIcon5 = "https://www.figma.com/api/mcp/asset/08e4c41b-9668-47e2-a19b-48f696ef6f1b";
const imgIcon6 = "https://www.figma.com/api/mcp/asset/a1974e3e-6ca7-406c-9ca3-5bc3b7d245b5";
const imgIcon7 = "https://www.figma.com/api/mcp/asset/d948d506-635b-46fd-bccd-bfa1c219f97a";

type ViewType = 'workspace' | 'status' | 'tasks' | 'modules' | 'audits' | 'governance' | 'bitacora' | 'errors';

export default function Layout() {
  const [activeView, setActiveView] = useState<ViewType>('errors');

  const renderView = () => {
    switch (activeView) {
      case 'workspace':
        return <ReadOnlyControlPanel />;
      case 'status':
        return <StatusView />;
      case 'tasks':
        return <TasksView />;
      case 'modules':
        return <ModulesView />;
      case 'audits':
        return <AuditsView />;
      case 'governance':
        return <ArtefactGovernanceView />;
      case 'bitacora':
        return <BitacoraView />;
      case 'errors':
        return <ErrorsAndLogsView />;
      default:
        return <StatusView />;
    }
  };

  const navItems = [
    { id: 'workspace', icon: imgIcon, label: 'Workspace' },
    { id: 'status', icon: imgIcon1, label: 'Status' },
    { id: 'tasks', icon: imgIcon2, label: 'Tasks' },
    { id: 'modules', icon: imgIcon3, label: 'Modules' },
    { id: 'audits', icon: imgIcon4, label: 'Audits' },
    { id: 'governance', icon: imgIcon5, label: 'Artefact Governance' },
    { id: 'bitacora', icon: imgIcon6, label: 'Bitácora' },
    { id: 'errors', icon: imgIcon7, label: 'Errors & Logs' },
  ];

  return (
    <div className="bg-neutral-800 relative w-full min-h-screen pb-8">
      {/* Header */}
      <div className="fixed top-0 left-0 right-0 border-b border-neutral-50 flex flex-col h-[69px] items-start pb-px z-50 bg-neutral-800">
        <div className="flex h-[68px] items-center justify-between px-6 relative w-full">
          <div className="flex gap-3 items-center">
            <h1 className="font-roboto font-bold leading-8 text-neutral-50 text-2xl">
              AXIOM
            </h1>
            <p className="font-roboto font-normal leading-5 text-neutral-50 text-sm">
              BudgetPro Architectural Guardian
            </p>
          </div>
          <div className="relative rounded w-9 h-9 cursor-pointer hover:bg-neutral-700 transition-colors flex items-center justify-center">
            <IconWrapper src={imgVector} size="lg" />
          </div>
        </div>
      </div>

      {/* Navigation */}
      <div className="fixed top-[69px] left-0 right-0 border-b border-neutral-50 flex flex-col h-[47px] items-start pb-px z-40 bg-neutral-800">
        <div className="flex gap-1 h-[46px] items-start pl-6 relative w-full overflow-x-auto">
          {navItems.map((item) => (
            <button
              key={item.id}
              className={`
                border-b-2 h-[46px] relative cursor-pointer hover:bg-neutral-700 transition-colors px-4 flex items-center gap-2
                ${activeView === item.id ? 'border-neutral-50' : 'border-transparent'}
              `}
              onClick={() => setActiveView(item.id as ViewType)}
            >
              <IconWrapper src={item.icon} size="md" />
              <p className="font-roboto font-medium leading-5 text-neutral-50 text-sm whitespace-nowrap">
                {item.label}
              </p>
            </button>
          ))}
        </div>
      </div>

      {/* Content Area */}
      {renderView()}
    </div>
  );
}
