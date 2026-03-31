const API_BASE = '/api';
let currentUser = null;

const loginSection = document.getElementById('loginSection');
const appSection = document.getElementById('appSection');
const welcomeText = document.getElementById('welcomeText');

const projectsTable = document.getElementById('projectsTable');
const tasksTable = document.getElementById('tasksTable');
const materialsTable = document.getElementById('materialsTable');
const expensesTable = document.getElementById('expensesTable');
const progressTable = document.getElementById('progressTable');

const projectSelectors = ['taskProject', 'materialProject', 'expenseProject', 'progressProject'];

const request = async (url, options = {}) => {
    const res = await fetch(url, {
        headers: { 'Content-Type': 'application/json' },
        ...options
    });
    if (!res.ok) {
        const text = await res.text();
        throw new Error(text || 'Request failed');
    }
    return res.json();
};

const showTab = (tabId) => {
    document.querySelectorAll('.tabs button').forEach(btn => {
        btn.classList.toggle('active', btn.dataset.tab === tabId);
    });
    document.querySelectorAll('.tab-content').forEach(section => {
        section.classList.toggle('active', section.id === tabId);
    });
};

document.querySelectorAll('.tabs button').forEach(btn => {
    btn.addEventListener('click', () => showTab(btn.dataset.tab));
});

document.getElementById('loginForm').addEventListener('submit', async (e) => {
    e.preventDefault();
    const username = document.getElementById('username').value;
    const password = document.getElementById('password').value;
    const loginMessage = document.getElementById('loginMessage');

    try {
        currentUser = await request(`${API_BASE}/auth/login`, {
            method: 'POST',
            body: JSON.stringify({ username, password })
        });

        loginMessage.textContent = 'Login successful';
        welcomeText.textContent = `Welcome ${currentUser.username} (${currentUser.role})`;
        loginSection.classList.add('hidden');
        appSection.classList.remove('hidden');

        await loadAllData();
    } catch (err) {
        loginMessage.textContent = 'Login failed. Please check username/password.';
    }
});

document.getElementById('logoutBtn').addEventListener('click', () => {
    currentUser = null;
    appSection.classList.add('hidden');
    loginSection.classList.remove('hidden');
});

async function loadAllData() {
    await Promise.all([
        loadProjects(),
        loadUsersForAssignments(),
        loadTasks(),
        loadMaterials(),
        loadExpenses(),
        loadProgress(),
        loadDashboard()
    ]);
}

async function loadProjects() {
    const projects = await request(`${API_BASE}/projects`);
    projectsTable.innerHTML = projects.map(p => `
        <tr>
            <td>${p.id}</td>
            <td>${p.name}</td>
            <td>${p.location}</td>
            <td>${p.startDate || ''} to ${p.endDate || ''}</td>
            <td>${p.budget}</td>
        </tr>
    `).join('');

    projectSelectors.forEach(id => {
        const select = document.getElementById(id);
        select.innerHTML = '<option value="">Select Project</option>' + projects
            .map(p => `<option value="${p.id}">${p.name}</option>`)
            .join('');
    });
}

async function loadUsersForAssignments() {
    const users = await request(`${API_BASE}/auth/workers`);
    const assignSelect = document.getElementById('taskAssignedTo');
    assignSelect.innerHTML = '<option value="">Unassigned</option>' + users
        .map(u => `<option value="${u.id}">${u.username} (${u.role})</option>`)
        .join('');
}

async function loadTasks() {
    const tasks = await request(`${API_BASE}/tasks`);
    tasksTable.innerHTML = tasks.map(t => `
        <tr>
            <td>${t.id}</td>
            <td>${t.title}</td>
            <td>${t.project?.name || ''}</td>
            <td>${t.assignedTo?.username || 'N/A'}</td>
            <td>${t.deadline || ''}</td>
            <td>${t.status}</td>
            <td>
                <select onchange="updateTaskStatus(${t.id}, this.value)">
                    <option ${t.status === 'PENDING' ? 'selected' : ''} value="PENDING">Pending</option>
                    <option ${t.status === 'IN_PROGRESS' ? 'selected' : ''} value="IN_PROGRESS">In Progress</option>
                    <option ${t.status === 'COMPLETED' ? 'selected' : ''} value="COMPLETED">Completed</option>
                </select>
            </td>
        </tr>
    `).join('');
}

window.updateTaskStatus = async (taskId, status) => {
    await request(`${API_BASE}/tasks/${taskId}/status?status=${status}`, { method: 'PUT' });
    await loadTasks();
    await loadDashboard();
};

async function loadMaterials() {
    const materials = await request(`${API_BASE}/materials`);
    materialsTable.innerHTML = materials.map(m => `
        <tr>
            <td>${m.id}</td>
            <td>${m.name}</td>
            <td>${m.project?.name || ''}</td>
            <td>${m.quantity}</td>
            <td>${m.usedQuantity}</td>
        </tr>
    `).join('');
}

async function loadExpenses() {
    const expenses = await request(`${API_BASE}/expenses`);
    expensesTable.innerHTML = expenses.map(ex => `
        <tr>
            <td>${ex.id}</td>
            <td>${ex.title}</td>
            <td>${ex.project?.name || ''}</td>
            <td>${ex.expenseDate || ''}</td>
            <td>${ex.amount}</td>
        </tr>
    `).join('');
}

async function loadProgress() {
    const progress = await request(`${API_BASE}/progress`);
    progressTable.innerHTML = progress.map(p => `
        <tr>
            <td>${p.id}</td>
            <td>${p.project?.name || ''}</td>
            <td>${p.updatedBy?.username || ''}</td>
            <td>${p.updateDate || ''}</td>
            <td>${p.updateText}</td>
            <td>${p.imageUrl ? `<a href="${p.imageUrl}" target="_blank">View</a>` : 'N/A'}</td>
        </tr>
    `).join('');
}

async function loadDashboard() {
    const data = await request(`${API_BASE}/dashboard`);
    const cards = document.getElementById('dashboardCards');
    cards.innerHTML = `
        <div class="metric"><strong>Total Projects:</strong> ${data.totalProjects}</div>
        <div class="metric"><strong>Total Tasks:</strong> ${data.totalTasks}</div>
        <div class="metric"><strong>Completed Tasks:</strong> ${data.completedTasks}</div>
        <div class="metric"><strong>Pending Tasks:</strong> ${data.pendingTasks}</div>
        <div class="metric"><strong>Total Expenses:</strong> ${data.totalExpenses}</div>
    `;

    const alerts = document.getElementById('deadlineAlerts');
    alerts.innerHTML = (data.deadlineAlerts || []).length
        ? data.deadlineAlerts.map(t => `<li>${t.title} (${t.deadline}) - ${t.project?.name || ''}</li>`).join('')
        : '<li>No upcoming deadlines in next 2 days.</li>';
}

document.getElementById('projectForm').addEventListener('submit', async (e) => {
    e.preventDefault();
    const payload = {
        name: document.getElementById('projectName').value,
        location: document.getElementById('projectLocation').value,
        startDate: document.getElementById('projectStartDate').value,
        endDate: document.getElementById('projectEndDate').value,
        budget: parseFloat(document.getElementById('projectBudget').value)
    };
    await request(`${API_BASE}/projects`, { method: 'POST', body: JSON.stringify(payload) });
    e.target.reset();
    await loadProjects();
    await loadDashboard();
});

document.getElementById('taskForm').addEventListener('submit', async (e) => {
    e.preventDefault();
    const projectId = document.getElementById('taskProject').value;
    const userId = document.getElementById('taskAssignedTo').value;

    const payload = {
        title: document.getElementById('taskTitle').value,
        description: document.getElementById('taskDescription').value,
        deadline: document.getElementById('taskDeadline').value,
        status: 'PENDING'
    };

    let url = `${API_BASE}/tasks?projectId=${projectId}`;
    if (userId) {
        url += `&userId=${userId}`;
    }

    await request(url, { method: 'POST', body: JSON.stringify(payload) });
    e.target.reset();
    await loadTasks();
    await loadDashboard();
});

document.getElementById('materialForm').addEventListener('submit', async (e) => {
    e.preventDefault();
    const projectId = document.getElementById('materialProject').value;
    const payload = {
        name: document.getElementById('materialName').value,
        quantity: parseFloat(document.getElementById('materialQty').value),
        usedQuantity: parseFloat(document.getElementById('materialUsed').value)
    };

    await request(`${API_BASE}/materials?projectId=${projectId}`, {
        method: 'POST',
        body: JSON.stringify(payload)
    });

    e.target.reset();
    await loadMaterials();
});

document.getElementById('expenseForm').addEventListener('submit', async (e) => {
    e.preventDefault();
    const projectId = document.getElementById('expenseProject').value;
    const payload = {
        title: document.getElementById('expenseTitle').value,
        amount: parseFloat(document.getElementById('expenseAmount').value),
        expenseDate: document.getElementById('expenseDate').value
    };

    await request(`${API_BASE}/expenses?projectId=${projectId}`, {
        method: 'POST',
        body: JSON.stringify(payload)
    });

    e.target.reset();
    await loadExpenses();
    await loadDashboard();
});

document.getElementById('progressForm').addEventListener('submit', async (e) => {
    e.preventDefault();
    const projectId = document.getElementById('progressProject').value;

    const payload = {
        updateText: document.getElementById('progressText').value,
        updateDate: document.getElementById('progressDate').value,
        imageUrl: document.getElementById('progressImage').value
    };

    await request(`${API_BASE}/progress?projectId=${projectId}&userId=${currentUser.userId}`, {
        method: 'POST',
        body: JSON.stringify(payload)
    });

    e.target.reset();
    await loadProgress();
});
