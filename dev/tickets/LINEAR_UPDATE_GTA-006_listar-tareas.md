## Linear update — GTA-006 (Listar tareas)

### Estado actual (implementado)
- [x] Implement server-side endpoint `GET /tasks` returning all tasks for the (fixed) authenticated user
- [x] Display tasks in a list/card layout (Angular)
- [x] Show key task details: title, status, priority, due date
- [x] Handle empty state (mensaje cuando no hay tareas)
- [x] Ensure only the fixed-user tasks are returned (no data leakage)
- [x] Return tasks sorted by creation date descending (newest first)
- [x] Write integration tests for the task listing flow (`TaskListingIntegrationTest`)
- [x] Enable CORS for `http://localhost:4200` on `/tasks` (para consumir desde Angular en dev)

### Pendiente (por ahora)
- [ ] Pagination / infinite scroll (si aplica en UX futuro)

