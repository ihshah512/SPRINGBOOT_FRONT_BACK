import { useState } from 'react';

const INITIAL = {
  serviceNumber: '',
  firstName: '',
  lastName: '',
  rank: '',
  branch: '',
  clearanceLevel: '',
  dateEnlisted: '',
};

export default function AddPersonnelModal({ onClose, onSubmit }) {
  const [form, setForm] = useState(INITIAL);
  const [submitting, setSubmitting] = useState(false);

  function update(field, value) {
    setForm((f) => ({ ...f, [field]: value }));
  }

  async function handleSubmit() {
    if (!Object.values(form).every((v) => v && v.toString().trim())) {
      onSubmit(null, 'ALL FIELDS ARE REQUIRED');
      return;
    }
    setSubmitting(true);
    try {
      await onSubmit({ ...form, serviceNumber: form.serviceNumber.trim(), firstName: form.firstName.trim(), lastName: form.lastName.trim(), dateEnlisted: form.dateEnlisted.trim() });
    } finally {
      setSubmitting(false);
    }
  }

  return (
    <div className="modal-overlay" onClick={(e) => { if (e.target === e.currentTarget) onClose(); }}>
      <div className="modal">
        <div className="modal-title">{'> ENLIST NEW PERSONNEL'}</div>
        <div className="form-grid">
          <div className="form-group">
            <label className="field-label">SERVICE NUMBER</label>
            <input type="text" value={form.serviceNumber} onChange={(e) => update('serviceNumber', e.target.value)} placeholder="US-123456789" />
          </div>
          <div className="form-group">
            <label className="field-label">RANK</label>
            <select value={form.rank} onChange={(e) => update('rank', e.target.value)}>
              <option value="">-- SELECT --</option>
              <optgroup label="Enlisted">
                {['E1','E2','E3','E4','E5','E6','E7','E8','E9'].map(r => <option key={r}>{r}</option>)}
              </optgroup>
              <optgroup label="Officer">
                {['O1','O2','O3','O4','O5','O6','O7','O8','O9','O10'].map(r => <option key={r}>{r}</option>)}
              </optgroup>
            </select>
          </div>
          <div className="form-group">
            <label className="field-label">FIRST NAME</label>
            <input type="text" value={form.firstName} onChange={(e) => update('firstName', e.target.value)} placeholder="John" />
          </div>
          <div className="form-group">
            <label className="field-label">LAST NAME</label>
            <input type="text" value={form.lastName} onChange={(e) => update('lastName', e.target.value)} placeholder="Doe" />
          </div>
          <div className="form-group">
            <label className="field-label">BRANCH</label>
            <select value={form.branch} onChange={(e) => update('branch', e.target.value)}>
              <option value="">-- SELECT --</option>
              {['ARMY','NAVY','AIR_FORCE','MARINES','COAST_GUARD','SPACE_FORCE'].map(b => <option key={b}>{b}</option>)}
            </select>
          </div>
          <div className="form-group">
            <label className="field-label">CLEARANCE LEVEL</label>
            <select value={form.clearanceLevel} onChange={(e) => update('clearanceLevel', e.target.value)}>
              <option value="">-- SELECT --</option>
              {['UNCLASSIFIED','CONFIDENTIAL','SECRET','TOP_SECRET','TS_SCI'].map(c => <option key={c}>{c}</option>)}
            </select>
          </div>
          <div className="form-group full">
            <label className="field-label">DATE ENLISTED</label>
            <input type="text" value={form.dateEnlisted} onChange={(e) => update('dateEnlisted', e.target.value)} placeholder="YYYY-MM-DD e.g. 2020-06-15" />
          </div>
        </div>
        <div className="modal-footer">
          <button className="btn btn-sm btn-danger" onClick={onClose} disabled={submitting}>CANCEL</button>
          <button className="btn btn-sm" onClick={handleSubmit} disabled={submitting}>
            {submitting ? '> SUBMITTING...' : '> SUBMIT RECORD'}
          </button>
        </div>
      </div>
    </div>
  );
}
