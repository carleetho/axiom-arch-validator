import useRepository from '../hooks/useRepository';
import Card from './common/Card';
import IconWrapper from './common/IconWrapper';

// Assets from Figma - Status View
const imgIcon8 = "https://www.figma.com/api/mcp/asset/b4121094-79ce-4af5-b3ad-9637e639d8c6";
const imgIcon9 = "https://www.figma.com/api/mcp/asset/d859d685-a647-4617-8fd0-ea38589c0111";
const imgIcon10 = "https://www.figma.com/api/mcp/asset/1e8f2a00-e473-4946-a764-29ec31a0c641";
const imgIcon11 = "https://www.figma.com/api/mcp/asset/19e7c6a5-7ea3-4b6e-a157-cc47b082f937";
const imgIcon12 = "https://www.figma.com/api/mcp/asset/3d2eb287-b3f6-438a-adff-cfd7a76cf8b3";

export default function StatusView() {
  useRepository();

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
    <div className="pt-[140px] px-6 pb-8 flex flex-col gap-6 items-start w-full max-w-[1152px] mx-auto">
      {/* Title */}
      <h1 className="font-roboto font-bold leading-9 text-neutral-50 text-3xl">
        System Status
      </h1>

      {/* First Row: Active Module and Active Task */}
      <div className="grid grid-cols-2 gap-4 w-full">
        {/* Active Module Card */}
        <Card className="flex flex-col gap-3 p-6">
          <div className="flex gap-2 items-center">
            <IconWrapper src={imgIcon8} size="lg" />
            <h3 className="font-roboto font-semibold text-neutral-50 text-xl">Active Module</h3>
          </div>
          <p className="font-cousine text-neutral-50 text-2xl">
            {systemStatus.activeModule}
          </p>
        </Card>

        {/* Active Task Card */}
        <Card className="flex flex-col gap-3 p-6">
          <div className="flex gap-2 items-center">
            <IconWrapper src={imgIcon9} size="lg" />
            <h3 className="font-roboto font-semibold text-neutral-50 text-xl">Active Task</h3>
          </div>
          <p className="font-cousine text-neutral-50 text-2xl">
            {systemStatus.activeTask.id}
          </p>
          <p className="font-roboto font-normal text-neutral-50 text-sm">
            Status: <span className="ml-1">{systemStatus.activeTask.status}</span>
          </p>
        </Card>
      </div>

      {/* Second Row: Last Action and Last Updated */}
      <Card className="p-6">
        <div className="grid grid-cols-2 gap-6 w-full">
          {/* Last Action */}
          <div>
            <div className="flex gap-2 items-center mb-2">
              <IconWrapper src={imgIcon10} size="md" />
              <h3 className="font-roboto font-semibold text-neutral-50 text-xl">Last Action</h3>
            </div>
            <div className="bg-surface-dark flex px-1.5 py-0.5 rounded">
              <p className="font-cousine text-neutral-50 text-sm">
                {systemStatus.lastAction}
              </p>
            </div>
          </div>

          {/* Last Updated */}
          <div className="flex flex-col gap-2">
            <div className="flex gap-2 items-center">
              <IconWrapper src={imgIcon11} size="md" />
              <h3 className="font-roboto font-semibold text-neutral-50 text-xl">Last Updated</h3>
            </div>
            <p className="font-cousine text-neutral-50 text-sm">
              {systemStatus.lastUpdated}
            </p>
          </div>
        </div>
      </Card>

      {/* System Suggestion */}
      <Card className="flex flex-col p-6">
        <div className="flex gap-4">
          <IconWrapper src={imgIcon12} size="lg" />
          <div className="flex flex-col gap-2">
            <h3 className="font-roboto font-semibold text-neutral-50 text-xl">System Suggestion</h3>
            <p className="font-roboto font-normal text-neutral-50 text-base">
              {systemStatus.suggestion}
            </p>
          </div>
        </div>
      </Card>

      {/* Metrics Row */}
      <div className="w-full flex gap-4">
        {/* Active Artefacts */}
        <Card className="flex flex-col gap-1 items-center p-4 flex-1">
          <p className="font-roboto font-bold text-neutral-50 text-3xl text-center w-full">
            {systemStatus.metrics.activeArtefacts}
          </p>
          <p className="font-roboto font-normal text-neutral-50 text-sm text-center w-full">
            Active Artefacts
          </p>
        </Card>

        {/* Consumed */}
        <Card className="flex flex-col gap-1 items-center p-4 flex-1">
          <p className="font-roboto font-bold text-neutral-50 text-3xl text-center w-full">
            {systemStatus.metrics.consumed}
          </p>
          <p className="font-roboto font-normal text-neutral-50 text-sm text-center w-full">
            Consumed
          </p>
        </Card>

        {/* Audit Warnings */}
        <Card className="flex flex-col gap-1 items-center p-4 flex-1">
          <p className="font-roboto font-bold text-neutral-50 text-3xl text-center w-full">
            {systemStatus.metrics.auditWarnings}
          </p>
          <p className="font-roboto font-normal text-neutral-50 text-sm text-center w-full">
            Audit Warnings
          </p>
        </Card>
      </div>
    </div>
  );
}
