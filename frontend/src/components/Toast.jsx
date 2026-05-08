export default function Toast({ message, type, visible }) {
  const cls = ['toast'];
  if (type === 'error') cls.push('error');
  if (visible) cls.push('show');
  return <div className={cls.join(' ')}>{message}</div>;
}
