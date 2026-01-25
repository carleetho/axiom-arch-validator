
import IconWrapper from './IconWrapper';

type ButtonVariant = 'primary' | 'secondary' | 'outline' | 'ghost';

interface ButtonProps extends React.ButtonHTMLAttributes<HTMLButtonElement> {
  variant?: ButtonVariant;
  icon?: string;
  children: React.ReactNode;
}

const variants = {
  primary: 'bg-neutral-900 hover:bg-neutral-800 text-white',
  secondary: 'bg-surface-dark hover:bg-neutral-700 text-neutral-50',
  outline: 'border border-neutral-50 hover:bg-neutral-700 text-neutral-50',
  ghost: 'hover:bg-neutral-700 text-neutral-50',
};

export default function Button({ 
  variant = 'primary', 
  icon, 
  children, 
  className = '',
  ...props 
}: ButtonProps) {
  return (
    <button 
      className={`
        h-[42px] rounded px-6 flex items-center justify-center cursor-pointer transition-colors relative
        ${variants[variant]} 
        ${className}
      `}
      {...props}
    >
      {icon && (
        <div className="absolute left-6">
          <IconWrapper src={icon} size="md" />
        </div>
      )}
      <p className={`font-roboto font-medium leading-6 text-base text-center ${icon ? 'ml-6' : ''}`}>
        {children}
      </p>
    </button>
  );
}
