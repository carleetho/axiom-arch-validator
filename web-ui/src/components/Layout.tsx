import { useState } from 'react';
import ReadOnlyControlPanel from './ReadOnlyControlPanel';
import StatusView from './StatusView';
import TasksView from './TasksView';
import ModulesView from './ModulesView';
import AuditsView from './AuditsView';
import ArtefactGovernanceView from './ArtefactGovernanceView';
import BitacoraView from './BitacoraView';
import ErrorsAndLogsView from './ErrorsAndLogsView';

// Assets from Figma - Navigation Icons (Updated)
const imgVector = "https://www.figma.com/api/mcp/asset/a4b31d16-82f6-4e3a-a66b-e8db198f6d7b";
const imgVector1 = "https://www.figma.com/api/mcp/asset/18046964-b863-4c8d-ba68-3e46c6ce1ca3";
const imgVector2 = "https://www.figma.com/api/mcp/asset/8fc05d1f-af3f-4fa1-84f3-d8461040c1c2";
const imgVector3 = "https://www.figma.com/api/mcp/asset/dc3de14b-4045-4058-a6ad-7056d03a7cba";
const imgVector4 = "https://www.figma.com/api/mcp/asset/db862acc-09b4-4124-8f9b-40cfdb42aa09";
const imgVector5 = "https://www.figma.com/api/mcp/asset/9e8a8a68-20b3-4640-ad34-45b6964632f1";
const imgVector6 = "https://www.figma.com/api/mcp/asset/6b151374-3dd2-4b44-888f-e9cd6c69d817";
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

  return (
    <div className="bg-[#272822] relative w-full min-h-screen pb-8" data-name="Read-Only Control Panel" data-node-id="3:428">
      {/* Header */}
      <div className="fixed top-0 left-0 right-0 border-b border-[#f8f8f2] flex flex-col h-[69px] items-start pb-px z-50 bg-[#272822]" data-name="Header" data-node-id="3:429">
        <div className="flex h-[68px] items-center justify-between px-6 relative w-full" data-name="Container" data-node-id="3:430">
          <div className="h-8 relative" data-name="Container" data-node-id="3:431">
            <div className="flex gap-3 items-center">
              <div className="h-8 relative" data-name="Container" data-node-id="3:432">
                <p className="font-roboto font-bold leading-8 text-[#f8f8f2] text-2xl" data-node-id="3:433">
                  AXIOM
                </p>
              </div>
              <div className="h-5 relative" data-name="Container" data-node-id="3:434">
                <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm" data-node-id="3:435">
                  BudgetPro Architectural Guardian
                </p>
              </div>
            </div>
          </div>
          <div className="relative rounded w-9 h-9 cursor-pointer hover:bg-[#3e3e3a] transition-colors" data-name="ThemeToggle" data-node-id="3:436">
            <div className="flex flex-col items-center justify-center w-full h-full">
              <div className="h-5 w-5 overflow-hidden relative" data-name="Icon" data-node-id="3:437">
                <div className="absolute inset-[33.33%]" data-name="Vector" data-node-id="3:438">
                  <img alt="Sun" className="block max-w-none w-full h-full object-contain" src={imgVector} />
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      {/* Navigation */}
      <div className="fixed top-[69px] left-0 right-0 border-b border-[#f8f8f2] flex flex-col h-[47px] items-start pb-px z-40 bg-[#272822]" data-name="Navigation" data-node-id="3:447">
        <div className="flex gap-1 h-[46px] items-start pl-6 relative w-full overflow-x-auto" data-name="Container" data-node-id="3:448">
          <div 
            className={`border-b-2 h-[46px] relative cursor-pointer hover:bg-[#3e3e3a] transition-colors ${activeView === 'workspace' ? 'border-[#f8f8f2]' : 'border-transparent'}`}
            onClick={() => setActiveView('workspace')}
            data-name="Button" 
            data-node-id="3:449"
          >
            <div className="flex gap-2 items-center pb-0.5 px-4 relative w-full h-full">
              <div className="relative w-4 h-4 shrink-0" data-name="Icon" data-node-id="3:450">
                <img alt="Workspace" className="block max-w-none w-full h-full object-contain" src={imgIcon} />
              </div>
              <div className="flex-1 h-5 relative" data-name="Text" data-node-id="3:452">
                <p className="font-roboto font-medium leading-5 text-[#f8f8f2] text-sm whitespace-nowrap" data-node-id="3:453">
                  Workspace
                </p>
              </div>
            </div>
          </div>
          <div 
            className={`border-b-2 h-[46px] relative cursor-pointer hover:bg-[#3e3e3a] transition-colors ${activeView === 'status' ? 'border-[#f8f8f2]' : 'border-transparent'}`}
            onClick={() => setActiveView('status')}
            data-name="Button" 
            data-node-id="3:454"
          >
            <div className="flex gap-2 items-center pb-0.5 px-4 relative w-full h-full">
              <div className="relative w-4 h-4 shrink-0" data-name="Icon" data-node-id="3:455">
                <img alt="Status" className="block max-w-none w-full h-full object-contain" src={imgIcon1} />
              </div>
              <div className="flex-1 h-5 relative" data-name="Text" data-node-id="3:460">
                <p className="font-roboto font-medium leading-5 text-[#f8f8f2] text-sm whitespace-nowrap" data-node-id="3:461">
                  Status
                </p>
              </div>
            </div>
          </div>
          <div 
            className={`border-b-2 h-[46px] relative cursor-pointer hover:bg-[#3e3e3a] transition-colors ${activeView === 'tasks' ? 'border-[#f8f8f2]' : 'border-transparent'}`}
            onClick={() => setActiveView('tasks')}
            data-name="Button" 
            data-node-id="3:462"
          >
            <div className="flex gap-2 items-center pb-0.5 pl-4 relative w-full h-full">
              <div className="relative w-4 h-4 shrink-0" data-name="Icon" data-node-id="3:463">
                <img alt="Tasks" className="block max-w-none w-full h-full object-contain" src={imgIcon2} />
              </div>
              <div className="h-5 relative" data-name="Text" data-node-id="3:469">
                <p className="font-roboto font-medium leading-5 text-[#f8f8f2] text-sm whitespace-nowrap" data-node-id="3:470">
                  Tasks
                </p>
              </div>
            </div>
          </div>
          <div 
            className={`border-b-2 h-[46px] relative cursor-pointer hover:bg-[#3e3e3a] transition-colors ${activeView === 'modules' ? 'border-[#f8f8f2]' : 'border-transparent'}`}
            onClick={() => setActiveView('modules')}
            data-name="Button" 
            data-node-id="3:471"
          >
            <div className="flex gap-2 items-center pb-0.5 px-4 relative w-full h-full">
              <div className="relative w-4 h-4 shrink-0" data-name="Icon" data-node-id="3:472">
                <img alt="Modules" className="block max-w-none w-full h-full object-contain" src={imgIcon3} />
              </div>
              <div className="flex-1 h-5 relative" data-name="Text" data-node-id="3:476">
                <p className="font-roboto font-medium leading-5 text-[#f8f8f2] text-sm whitespace-nowrap" data-node-id="3:477">
                  Modules
                </p>
              </div>
            </div>
          </div>
          <div 
            className={`border-b-2 h-[46px] relative cursor-pointer hover:bg-[#3e3e3a] transition-colors ${activeView === 'audits' ? 'border-[#f8f8f2]' : 'border-transparent'}`}
            onClick={() => setActiveView('audits')}
            data-name="Button" 
            data-node-id="3:478"
          >
            <div className="flex gap-2 items-center pb-0.5 px-4 relative w-full h-full">
              <div className="relative w-4 h-4 shrink-0" data-name="Icon" data-node-id="3:479">
                <img alt="Audits" className="block max-w-none w-full h-full object-contain" src={imgIcon4} />
              </div>
              <div className="flex-1 h-5 relative" data-name="Text" data-node-id="3:484">
                <p className="font-roboto font-medium leading-5 text-[#f8f8f2] text-sm whitespace-nowrap" data-node-id="3:485">
                  Audits
                </p>
              </div>
            </div>
          </div>
          <div 
            className={`border-b-2 h-[46px] relative cursor-pointer hover:bg-[#3e3e3a] transition-colors ${activeView === 'governance' ? 'border-[#f8f8f2]' : 'border-transparent'}`}
            onClick={() => setActiveView('governance')}
            data-name="Button" 
            data-node-id="3:486"
          >
            <div className="flex gap-2 items-center pb-0.5 px-4 relative w-full h-full">
              <div className="relative w-4 h-4 shrink-0" data-name="Icon" data-node-id="3:487">
                <img alt="Artefact Governance" className="block max-w-none w-full h-full object-contain" src={imgIcon5} />
              </div>
              <div className="flex-1 h-5 relative" data-name="Text" data-node-id="3:491">
                <p className="font-roboto font-medium leading-5 text-[#f8f8f2] text-sm whitespace-nowrap" data-node-id="3:492">
                  Artefact Governance
                </p>
              </div>
            </div>
          </div>
          <div 
            className={`border-b-2 h-[46px] relative cursor-pointer hover:bg-[#3e3e3a] transition-colors ${activeView === 'bitacora' ? 'border-[#f8f8f2]' : 'border-transparent'}`}
            onClick={() => setActiveView('bitacora')}
            data-name="Button" 
            data-node-id="3:493"
          >
            <div className="flex gap-2 items-center pb-0.5 px-4 relative w-full h-full">
              <div className="relative w-4 h-4 shrink-0" data-name="Icon" data-node-id="3:494">
                <img alt="Bitácora" className="block max-w-none w-full h-full object-contain" src={imgIcon6} />
              </div>
              <div className="flex-1 h-5 relative" data-name="Text" data-node-id="3:497">
                <p className="font-roboto font-medium leading-5 text-[#f8f8f2] text-sm whitespace-nowrap" data-node-id="3:498">
                  Bitácora
                </p>
              </div>
            </div>
          </div>
          <div 
            className={`border-b-2 h-[46px] relative cursor-pointer hover:bg-[#3e3e3a] transition-colors ${activeView === 'errors' ? 'border-[#f8f8f2]' : 'border-transparent'}`}
            onClick={() => setActiveView('errors')}
            data-name="Button" 
            data-node-id="3:499"
          >
            <div className="flex gap-2 items-center pb-0.5 px-4 relative w-full h-full">
              <div className="relative w-4 h-4 shrink-0" data-name="Icon" data-node-id="3:500">
                <img alt="Errors & Logs" className="block max-w-none w-full h-full object-contain" src={imgIcon7} />
              </div>
              <div className="flex-1 h-5 relative" data-name="Text" data-node-id="3:504">
                <p className="font-roboto font-medium leading-5 text-[#f8f8f2] text-sm whitespace-nowrap" data-node-id="3:505">
                  Errors & Logs
                </p>
              </div>
            </div>
          </div>
        </div>
      </div>

      {/* Content Area */}
      {renderView()}
    </div>
  );
}
