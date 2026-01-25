

interface IconWrapperProps {
  src: string;
  alt?: string;
  size?: 'sm' | 'md' | 'lg' | 'xl';
  className?: string;
}

const sizes = {
  sm: 'w-3 h-3',    // 12px
  md: 'w-4 h-4',    // 16px
  lg: 'w-5 h-5',    // 20px
  xl: 'w-6 h-6',    // 24px
};

export default function IconWrapper({ src, alt = '', size = 'md', className = '' }: IconWrapperProps) {
  return (
    <div className={`relative shrink-0 ${sizes[size]} ${className}`}>
      <img 
        alt={alt} 
        src={src} 
        className="block max-w-none w-full h-full object-contain" 
      />
    </div>
  );
}
