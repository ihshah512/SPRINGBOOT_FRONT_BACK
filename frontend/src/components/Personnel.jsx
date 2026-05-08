import StatusBadge from './StatusBadge';

const STATUSES = ['ACTIVE', 'DEPLOYED', 'ON_LEAVE', 'DISCHARGED', 'RETIRED'];

export default function Personnel({ data, loading, onRefresh, onAdd, onUpdateStatus }) {
  return (
    <div className="section">
      <div className="section-header">
        <div className="section-title">PERSONNEL REGISTRY</div>
        <div>
          <button className="btn btn-sm" onClick={onRefresh}>↻ REFRESH</button>
          <button className="btn btn-sm" onClick={onAdd}>+ ADD RECORD</button>
        </div>
      </div>

      <div className="table-wrap">
        <table>
          <thead>
            <tr>
              <th>ID</th><th>SERVICE #</th><th>NAME</th><th>RANK</th><th>BRANCH</th>
              <th>CLEARANCE</th><th>STATUS</th><th>ACTION</th>
            </tr>
          </thead>
          <tbody>
            {loading ? (
              <tr><td colSpan={8} className="empty-row"><span className="loader" />FETCHING RECORDS...</td></tr>
            ) : data.length === 0 ? (
              <tr><td colSpan={8} className="empty-row">NO RECORDS FOUND - ADD PERSONNEL TO BEGIN</td></tr>
            ) : (
              data.map((p) => (
                <tr key={p.id}>
                  <td style={{ color: 'var(--text-dim)' }}>#{p.id}</td>
                  <td>{p.serviceNumber}</td>
                  <td>{p.lastName}, {p.firstName}</td>
                  <td>{p.rank}</td>
                  <td>{p.branch}</td>
                  <td>{p.clearanceLevel}</td>
                  <td><StatusBadge status={p.status} /></td>
                  <td>
                    <select
                      className="status-select"
                      value=""
                      onChange={(e) => {
                        if (e.target.value) onUpdateStatus(p.id, e.target.value);
                        e.target.value = '';
                      }}
                      title="Change status"
                    >
                      <option value="">— CHANGE STATUS —</option>
                      {STATUSES.map((s) => <option key={s} value={s}>{s}</option>)}
                    </select>
                  </td>
                </tr>
              ))
            )}
          </tbody>
        </table>
      </div>
    </div>
  );
}
