

type BadgeVariant = 'success' | 'warning' | 'error' | 'info' | 'neutral';

interface BadgeProps {
  children: React.ReactNode;
  variant?: BadgeVariant;
  className?: string;
}

const variants = {
  success: 'text-success border-success',
  warning: 'text-warning border-warning',
  error: 'text-error border-error',
  info: 'text-info border-info',
  neutral: 'text-neutral-50 border-neutral-50',
};

export default function Badge({ children, variant = 'neutral', className = '' }: BadgeProps) {
  return (
    <div className={`h-6 rounded px-2 flex items-center border ${variants[variant]} ${className}`}>
      <p className="font-roboto font-semibold leading-4 text-xs">
        {children}
      </p>
    </div>
  );
}
