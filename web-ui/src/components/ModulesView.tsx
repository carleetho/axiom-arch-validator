import Card from './common/Card';
import IconWrapper from './common/IconWrapper';
import Badge from './common/Badge';

// Assets from Figma - Modules View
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

// Mock data removed. Modules are now derived from API response.

interface ModuleCardProps {
  module: Module;
}

function ModuleCard({ module }: ModuleCardProps) {
  return (
    <Card className="flex flex-col gap-4 p-6 h-full">
      {/* Header */}
      <div className="flex items-start justify-between w-full">
        <div className="flex gap-3 items-center">
          <IconWrapper src={imgIcon8} size="xl" />
          <div className="flex flex-col">
            <p className="font-roboto font-semibold text-neutral-50 text-2xl truncate">
              {module.name}
            </p>
            <div className="bg-surface-dark px-1.5 py-0.5 rounded w-fit">
              <p className="font-cousine text-neutral-50 text-sm">
                {module.code}
              </p>
            </div>
          </div>
        </div>
        {module.isActive && (
          <Badge variant="success">ACTIVE</Badge>
        )}
      </div>

      {/* Active Task */}
      <div className="border-b border-neutral-50 pb-4 w-full flex flex-col gap-2">
        <div className="flex gap-2 items-center">
          <IconWrapper src={imgIcon9} size="md" />
          <p className="font-roboto font-semibold text-neutral-50 text-xl">
            Active Task
          </p>
        </div>
        {module.activeTask ? (
          <div className="bg-surface-dark px-1.5 py-0.5 rounded w-fit">
            <p className="font-cousine text-neutral-50 text-sm">
              {module.activeTask}
            </p>
          </div>
        ) : (
           <p className="font-roboto font-normal text-neutral-50 text-sm">
            No active task detected
          </p>
        )}
      </div>

       {/* Last Audit */}
       <div className="border-b border-neutral-50 pb-4 w-full flex flex-col gap-2">
        <div className="flex gap-2 items-center">
          <IconWrapper src={imgIcon6} size="md" />
          <p className="font-roboto font-semibold text-neutral-50 text-xl">
            Last Audit
          </p>
        </div>
        <p className="font-cousine text-neutral-50 text-sm">
          {module.lastAudit}
        </p>
      </div>

      {/* Artefact Summary placeholder for now as backend doesn't provide this yet */}
    </Card>
  );
}

import useRepository from '../hooks/useRepository';

export default function ModulesView() {
  const { repoInfo } = useRepository();
  const detectedModules = repoInfo.modules || [];

  const modules: Module[] = detectedModules.map(name => ({
      name: name,
      code: name.toLowerCase().replace('_', '-'),
      isActive: true, // simplified for MVP
      activeTask: null,
      lastAudit: 'Never',
      artefactSummary: { active: 0, consumed: 0, historical: 0 }
  }));

  if (modules.length === 0) {
      return (
          <div className="pt-[140px] px-6 pb-8 flex flex-col gap-6 items-start w-full max-w-[1280px] mx-auto">
               <h1 className="font-roboto font-bold leading-9 text-neutral-50 text-3xl">BudgetPro Modules</h1>
               <p className="text-neutral-50">No modules detected. Please connect to a repository with 'scripts/' folder.</p>
          </div>
      );
  }

  return (
    <div className="pt-[140px] px-6 pb-8 flex flex-col gap-6 items-start w-full max-w-[1280px] mx-auto">
      {/* Title */}
      <h1 className="font-roboto font-bold leading-9 text-neutral-50 text-3xl">
        BudgetPro Modules
      </h1>

      {/* Modules Grid */}
      <div className="grid grid-cols-2 gap-6 w-full">
        {modules.map((module) => (
          <ModuleCard key={module.code} module={module} />
        ))}
      </div>
    </div>
  );
}
