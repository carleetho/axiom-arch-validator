

interface CardProps {
  children: React.ReactNode;
  className?: string;
  hasBorder?: boolean;
}

export default function Card({ children, className = '', hasBorder = true }: CardProps) {
  return (
    <div className={`
      relative rounded-lg w-full bg-neutral-800
      ${hasBorder ? 'border border-neutral-50' : ''}
      ${className}
    `}>
      {children}
    </div>
  );
}
