export default function AuditInfo({ onInfoClick }) {
  return (
    <div className="section">
      <div className="section-header">
        <div className="section-title">AUDIT TRAIL</div>
        <button className="btn btn-sm" onClick={onInfoClick}>i INFO</button>
      </div>
      <div className="audit-info">
        Audit entries are written to the <span className="green">audit_log</span> table in PostgreSQL by the backend's AuditService.
        <br /><br />
        To view them, connect to your database:
        <code>psql -U sentinel_user -d sentinel_db -c "SELECT * FROM audit_log ORDER BY timestamp DESC LIMIT 50;"</code>
        Or open <strong>pgAdmin 4</strong> → expand sentinel_db → Tables → audit_log → right-click → View/Edit Data.
      </div>
    </div>
  );
}
