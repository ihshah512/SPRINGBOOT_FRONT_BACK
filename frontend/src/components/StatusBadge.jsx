const CLASSES = {
  ACTIVE: 'active',
  DEPLOYED: 'deployed',
  ON_LEAVE: 'on_leave',
  DISCHARGED: 'discharged',
  RETIRED: 'retired',
};

export default function StatusBadge({ status }) {
  const cls = CLASSES[status] || 'retired';
  return <span className={`badge badge-${cls}`}>{status}</span>;
}
