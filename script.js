let tasks = JSON.parse(localStorage.getItem('tasks') || '[]');
let nextId = parseInt(localStorage.getItem('nextId') || '1');
let editingId = null;

function save() {
  localStorage.setItem('tasks', JSON.stringify(tasks));
  localStorage.setItem('nextId', nextId);
}

function addTask() {
  const title    = document.getElementById('titleInput').value.trim();
  const priority = parseInt(document.getElementById('priorityInput').value);
  const dueDate  = document.getElementById('dueDateInput').value;

  if (!title)   { alert('Please enter a title!'); return; }
  if (!dueDate) { alert('Please select a due date!'); return; }

  tasks.push({ id: nextId++, title, priority, dueDate, status: 'Incomplete' });
  save();

  document.getElementById('titleInput').value   = '';
  document.getElementById('dueDateInput').value = '';
  renderTasks();
}

function deleteTask(id) {
  tasks = tasks.filter(t => t.id !== id);
  save();
  renderTasks();
}

function toggleStatus(id) {
  const t = tasks.find(t => t.id === id);
  if (t) {
    t.status = t.status === 'Incomplete' ? 'Completed' : 'Incomplete';
    save();
    renderTasks();
  }
}

function openModal(id) {
  const t = tasks.find(t => t.id === id);
  if (!t) return;
  editingId = id;
  document.getElementById('editTitle').value    = t.title;
  document.getElementById('editPriority').value = t.priority;
  document.getElementById('editDueDate').value  = t.dueDate;
  document.getElementById('modalOverlay').classList.add('active');
}

function closeModal() {
  editingId = null;
  document.getElementById('modalOverlay').classList.remove('active');
}

function saveUpdate() {
  const t = tasks.find(t => t.id === editingId);
  if (!t) return;
  const newTitle    = document.getElementById('editTitle').value.trim();
  const newPriority = parseInt(document.getElementById('editPriority').value);
  const newDueDate  = document.getElementById('editDueDate').value;

  if (!newTitle)   { alert('Title cannot be empty!'); return; }
  if (!newDueDate) { alert('Please select a due date!'); return; }

  t.title    = newTitle;
  t.priority = newPriority;
  t.dueDate  = newDueDate;
  save();
  closeModal();
  renderTasks();
}

function bubbleSortByDate(arr) {
  let a = [...arr];
  for (let i = 0; i < a.length - 1; i++)
    for (let j = 0; j < a.length - i - 1; j++)
      if (a[j].dueDate > a[j+1].dueDate) {
        let tmp = a[j]; a[j] = a[j+1]; a[j+1] = tmp;
      }
  return a;
}

function bubbleSortByPriority(arr) {
  let a = [...arr];
  for (let i = 0; i < a.length - 1; i++)
    for (let j = 0; j < a.length - i - 1; j++)
      if (a[j].priority < a[j+1].priority) {
        let tmp = a[j]; a[j] = a[j+1]; a[j+1] = tmp;
      }
  return a;
}

function renderTasks() {
  const keyword = document.getElementById('searchInput').value.toLowerCase();
  const sortBy  = document.getElementById('sortSelect').value;

  let filtered = tasks.filter(t => t.title.toLowerCase().includes(keyword));

  if (sortBy === 'date')     filtered = bubbleSortByDate(filtered);
  if (sortBy === 'priority') filtered = bubbleSortByPriority(filtered);

  const list = document.getElementById('taskList');

  if (filtered.length === 0) {
    list.innerHTML = '<p class="empty">No tasks found.</p>';
    return;
  }

  list.innerHTML = filtered.map(t => `
    <div class="task-card ${t.status === 'Completed' ? 'completed' : ''}">
      <div class="task-info">
        <div class="task-title">#${t.id} ${t.title}</div>
        <div class="task-meta">
          <span class="priority-badge p${t.priority}">P${t.priority}</span>
          <span> ${t.dueDate}</span>
          <span>${t.status === 'Completed' ? ' Completed' : ' Incomplete'}</span>
        </div>
      </div>
      <div class="task-actions">
        <button class="btn-success" onclick="toggleStatus(${t.id})">${t.status === 'Incomplete' ? 'Complete' : 'Undo'}
        </button>
        <button class="btn-warning" onclick="openModal(${t.id})">Edit</button>
        <button class="btn-danger"  onclick="deleteTask(${t.id})">Delete</button>
      </div>
    </div>
  `).join('');
}

renderTasks();