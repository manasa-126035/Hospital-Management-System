const modules = {
  patient: { title: 'Patients', endpoint: '/patient', icon: '♙', columns: ['PatientCode','Name','Age','Gender','BloodGroup','Email','MobileNumber'] },
  doctor: { title: 'Doctors', endpoint: '/doctor', icon: '✚', columns: ['DoctorCode','Name','Age','Gender','Specialization','Qualification','Experience','ConsultationFee','Email'] },
  appointment: { title: 'Appointments', endpoint: '/appointment', icon: '◷', columns: ['AppointmentCode','PatientId','DoctorId','AppointmentDate','AppointmentTime','Status','Description'] },
  department: { title: 'Departments', endpoint: '/department', icon: '▦', columns: ['DepartmentCode','DepartmentName','Description','Location'] },
  staff: { title: 'Staff', endpoint: '/staff', icon: '◉', columns: ['StaffCode','Name','Age','Gender','Email','PhoneNumber','Role','Salary'] },
  billing: { title: 'Billing', endpoint: '/billing', icon: '₨', columns: ['BillCode','PatientId','DoctorId','ConsultationFee','MedicineCharges','TotalAmount','PaymentMode','PaymentStatus','PaymentDate'] },
  medicine: { title: 'Medicine', endpoint: '/medicine', icon: '▣', columns: ['MedicineCode','MedicineName','Category','Manufacturer','Price','Quantity','ExpiryDate','Description'] },
  medicalReport: { title: 'Medical Reports', endpoint: '/medicalReport', icon: '≡', columns: ['ReportCode','PatientId','DoctorId','ReportName','ReportType','TestDate','Result','Remarks','ReportStatus'] }
};

let activeView = 'dashboard';
let activeData = [];
let editingId = null;

const cache = {};
const tableBody = document.querySelector('#tableBody');
const tableHead = document.querySelector('#tableHead');
const modalBackdrop = document.querySelector('#modalBackdrop');

function initials(value) {
  return String(value || 'Record').split(/\s+/).map(part => part[0]).join('').slice(0, 2).toUpperCase();
}

function formatLabel(value) {
  return value.replace(/([A-Z])/g, ' $1').replace(/^./, first => first.toUpperCase()).trim();
}

function formatValue(key, value) {
  if (value === null || value === undefined || value === '') return '—';
  if (key.toLowerCase().includes('fee') || key === 'Salary' || key === 'Price' || key === 'TotalAmount' || key === 'MedicineCharges') {
    const number = Number(value);
    if (!Number.isNaN(number)) return `₹${number.toLocaleString('en-IN')}`;
  }
  if (key === 'Quantity' || key === 'Age' || key === 'Experience') return String(value);
  return String(value);
}

async function apiGet(path) {
  const response = await fetch(path);
  if (!response.ok) throw new Error(`Request failed (${response.status})`);
  return response.json();
}

async function loadModule(key, force = false) {
  if (cache[key] && !force) return cache[key];
  try {
    const data = await apiGet(`${modules[key].endpoint}/getall`);
    cache[key] = Array.isArray(data) ? data : [];
  } catch (error) {
    cache[key] = [];
  }
  return cache[key];
}

async function loadDashboard() {
  const entries = await Promise.all(Object.keys(modules).map(async key => [key, await loadModule(key)]));
  const counts = Object.fromEntries(entries);
  const metricKeys = ['patient', 'doctor', 'appointment', 'billing'];
  const labels = { patient: 'Total patients', doctor: 'Active doctors', appointment: 'Appointments', billing: 'Outstanding bills' };
  document.querySelector('#metricsGrid').innerHTML = metricKeys.map(key => {
    const count = counts[key].length;
    return `<article class="metric-card"><div class="metric-top"><span class="metric-label">${labels[key]}</span><span class="metric-icon">${modules[key].icon}</span></div><div class="metric-value"><strong>${count}</strong><span>Live data</span></div></article>`;
  }).join('');

  const appointments = counts.appointment.slice(-3).reverse();
  document.querySelector('#appointmentPreview').innerHTML = appointments.length ? appointments.map(item => {
    const status = String(item.Status || 'Scheduled');
    const date = item.AppointmentDate ? new Date(`${item.AppointmentDate}T00:00:00`).toLocaleDateString('en-IN', { day: '2-digit', month: 'short' }) : 'TBD';
    return `<div class="appointment-row"><div class="appointment-avatar">${initials(item.Description)}</div><div class="appointment-info"><strong>Patient #${item.PatientId || '—'}</strong><span>Dr. ID ${item.DoctorId || '—'} · ${date} · ${item.AppointmentTime || ''}</span></div><span class="badge ${status.toLowerCase() === 'pending' ? 'pending' : ''}">${status}</span></div>`;
  }).join('') : '<div class="empty-state"><h3>No appointments yet</h3></div>';

  const isAvailable = Object.values(counts).every(() => true);
  document.querySelector('#statusPercent').textContent = isAvailable ? '100%' : '—';
}

function setView(view) {
  activeView = view;
  document.querySelectorAll('.nav-item').forEach(button => button.classList.toggle('active', button.dataset.view === view));
  if (view === 'dashboard') {
    document.querySelector('#dashboardView').classList.add('active');
    document.querySelector('#tableView').classList.remove('active');
    document.querySelector('#pageTitle').textContent = 'Overview';
    loadDashboard();
  } else {
    document.querySelector('#dashboardView').classList.remove('active');
    document.querySelector('#tableView').classList.add('active');
    document.querySelector('#pageTitle').textContent = modules[view].title;
    loadTable(view);
  }
}

async function loadTable(key) {
  activeData = await loadModule(key);
  renderTable(key);
}

function renderTable(key) {
  const module = modules[key];
  const search = document.querySelector('#globalSearch').value.trim().toLowerCase();
  const filtered = search ? activeData.filter(row => Object.values(row).some(value => String(value).toLowerCase().includes(search))) : activeData;
  tableHead.innerHTML = `<tr>${module.columns.map(column => `<th>${formatLabel(column)}</th>`).join('')}<th>Actions</th></tr>`;
  tableBody.innerHTML = filtered.map(row => `<tr>${module.columns.map(column => `<td>${formatValue(column, row[column])}</td>`).join('')}<td><div class="row-actions"><button class="row-button edit" data-id="${row.id}" title="Edit">✎</button><button class="row-button delete" data-id="${row.id}" title="Delete">×</button></div></td></tr>`).join('');
  document.querySelector('#emptyState').classList.toggle('hidden', filtered.length !== 0);
  document.querySelector('.table-scroll').classList.toggle('hidden', filtered.length === 0);
  document.querySelector('#filterTabs').innerHTML = `<button class="active">All ${module.title}</button><button>${module.title.slice(0, -1)} records</button>`;
}

function inferInputType(key) {
  const lower = key.toLowerCase();
  if (lower.includes('date')) return 'date';
  if (lower.includes('time')) return 'time';
  if (/(age|number|id|fee|salary|price|quantity|experience|amount|charges)/.test(lower)) return 'number';
  if (/(email)/.test(lower)) return 'email';
  if (/(description|remarks|result)/.test(lower)) return 'textarea';
  return 'text';
}

function openModal(record = null) {
  if (!modules[activeView]) return;
  editingId = record?.id || null;
  document.querySelector('#modalEyebrow').textContent = editingId ? 'Update record' : 'New record';
  document.querySelector('#modalTitle').textContent = editingId ? `Edit ${modules[activeView].title.slice(0, -1)}` : `Add ${modules[activeView].title.slice(0, -1)}`;
  document.querySelector('#formGrid').innerHTML = modules[activeView].columns.map(key => {
    const type = inferInputType(key);
    const value = record?.[key] ?? '';
    const control = type === 'textarea' ? `<textarea name="${key}" placeholder="Enter ${formatLabel(key).toLowerCase()}">${value}</textarea>` : `<input name="${key}" type="${type}" value="${value}" required>`;
    return `<div class="field ${type === 'textarea' ? 'full' : ''}"><label for="${key}">${formatLabel(key)}</label>${control}</div>`;
  }).join('');
  modalBackdrop.classList.remove('hidden');
}

function closeModal() {
  modalBackdrop.classList.add('hidden');
  editingId = null;
  document.querySelector('#recordForm').reset();
}

function serializeForm(form) {
  const data = Object.fromEntries(new FormData(form).entries());
  modules[activeView].columns.forEach(key => {
    const type = inferInputType(key);
    if (type === 'number' && data[key] !== '') data[key] = Number(data[key]);
  });
  return data;
}

async function saveRecord(event) {
  event.preventDefault();
  const key = activeView;
  const module = modules[key];
  const data = serializeForm(event.currentTarget);
  const url = editingId ? `${module.endpoint}/update/${editingId}` : `${module.endpoint}/add`;
  const method = editingId ? 'PUT' : 'POST';
  try {
    const response = await fetch(url, { method, headers: { 'Content-Type': 'application/json' }, body: JSON.stringify(data) });
    if (!response.ok) throw new Error(`Request failed (${response.status})`);
    const savedExistingRecord = editingId !== null;
    closeModal();
    await loadModule(key, true);
    await loadTable(key);
    showToast(savedExistingRecord ? 'Record updated' : 'Record added');
  } catch (error) {
    showToast('Could not save record');
  }
}

async function deleteRecord(id) {
  if (!confirm('Delete this record?')) return;
  const key = activeView;
  try {
    const response = await fetch(`${modules[key].endpoint}/delete/${id}`, { method: 'DELETE' });
    if (!response.ok) throw new Error(`Request failed (${response.status})`);
    await loadModule(key, true);
    await loadTable(key);
    showToast('Record deleted');
  } catch (error) {
    showToast('Could not delete record');
  }
}

function showToast(message) {
  const toast = document.querySelector('#toast');
  toast.textContent = message;
  toast.classList.add('show');
  setTimeout(() => toast.classList.remove('show'), 2200);
}

document.querySelectorAll('.nav-item').forEach(button => button.addEventListener('click', () => setView(button.dataset.view)));
document.querySelectorAll('[data-open-view]').forEach(button => button.addEventListener('click', () => setView(button.dataset.openView)));
document.querySelector('#quickAddButton').addEventListener('click', () => { setView('patient'); openModal(); });
document.querySelector('#addRecordButton').addEventListener('click', () => openModal());
document.querySelector('#closeModal').addEventListener('click', closeModal);
document.querySelector('#cancelModal').addEventListener('click', closeModal);
document.querySelector('#recordForm').addEventListener('submit', saveRecord);
document.querySelector('#modalBackdrop').addEventListener('click', event => { if (event.target === modalBackdrop) closeModal(); });
document.querySelector('#globalSearch').addEventListener('input', () => activeView === 'dashboard' ? null : renderTable(activeView));
tableBody.addEventListener('click', event => {
  const button = event.target.closest('.row-button');
  if (!button) return;
  const id = Number(button.dataset.id);
  if (button.classList.contains('delete')) deleteRecord(id);
  else openModal(activeData.find(row => row.id === id));
});

document.querySelector('#todayLabel').textContent = new Date().toLocaleDateString('en-IN', { weekday: 'long', day: '2-digit', month: 'long', year: 'numeric' });
setView('dashboard');
