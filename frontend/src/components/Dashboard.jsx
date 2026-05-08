import StatusBadge from './StatusBadge';

export default function Dashboard({ data, loading, onRefresh }) {
  const counts = { ACTIVE: 0, DEPLOYED: 0, ON_LEAVE: 0, DISCHARGED: 0, RETIRED: 0 };
  data.forEach((p) => {
    if (counts[p.status] !== undefined) counts[p.status]++;
  });
  const slice = data.slice(0, 10);

  return (
    <div className="section">
      <div className="section-header">
        <div className="section-title">SYSTEM STATUS</div>
        <button className="btn btn-sm" onClick={onRefresh}>↻ REFRESH</button>
      </div>

      <div className="stats-row">
        <div className="stat-card">
          <div className="stat-label">TOTAL PERSONNEL</div>
          <div className="stat-value">{loading ? '—' : data.length}</div>
        </div>
        <div className="stat-card">
          <div className="stat-label">ACTIVE</div>
          <div className="stat-value">{loading ? '—' : counts.ACTIVE}</div>
        </div>
        <div className="stat-card amber">
          <div className="stat-label">DEPLOYED</div>
          <div className="stat-value">{loading ? '—' : counts.DEPLOYED}</div>
        </div>
        <div className="stat-card blue">
          <div className="stat-label">ON LEAVE</div>
          <div className="stat-value">{loading ? '—' : counts.ON_LEAVE}</div>
        </div>
        <div className="stat-card red">
          <div className="stat-label">DISCHARGED</div>
          <div className="stat-value">{loading ? '—' : counts.DISCHARGED}</div>
        </div>
      </div>

      <div className="section-title" style={{ marginBottom: 16 }}>RECENT PERSONNEL</div>
      <div className="table-wrap">
        <table>
          <thead>
            <tr>
              <th>SERVICE #</th><th>NAME</th><th>RANK</th><th>BRANCH</th><th>CLEARANCE</th><th>STATUS</th>
            </tr>
          </thead>
          <tbody>
            {loading ? (
              <tr><td colSpan={6} className="empty-row"><span className="loader" />LOADING</td></tr>
            ) : slice.length === 0 ? (
              <tr><td colSpan={6} className="empty-row">NO RECORDS FOUND</td></tr>
            ) : (
              slice.map((p) => (
                <tr key={p.id}>
                  <td>{p.serviceNumber}</td>
                  <td>{p.lastName}, {p.firstName}</td>
                  <td>{p.rank}</td>
                  <td>{p.branch}</td>
                  <td>{p.clearanceLevel}</td>
                  <td><StatusBadge status={p.status} /></td>
                </tr>
              ))
            )}
          </tbody>
        </table>
      </div>
    </div>
  );
}
