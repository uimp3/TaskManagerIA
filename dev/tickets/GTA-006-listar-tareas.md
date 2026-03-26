# 📋 List tasks — task listing flow

**ID:** GTA-006  
**Priority:** High  
**Labels:** `tasks` · `core`  
**Sprint:** 2  
**Status:** Todo  
**Project:** Gestor de Tareas Inteligente  

---

## Description

As an authenticated user, I want to see all my registered tasks in a list so that I can have a clear overview of everything I need to do.

---

## Acceptance criteria (Gherkin)

```gherkin
Feature: Listar tareas

  Scenario: Visualización de tareas
    Given que el usuario tiene tareas registradas
    When  accede a la lista de tareas
    Then  visualiza todas sus tareas
```

---

## Subtasks

- [ ] Implement server-side endpoint `GET /tasks` returning all tasks for the authenticated user
- [ ] Display tasks in a list/card layout on the main dashboard
- [ ] Show key task details in each row (title, status, priority, due date)
- [ ] Handle the empty state gracefully (show a message when the user has no tasks yet)
- [ ] Ensure only the authenticated user's tasks are returned (no data leakage between users)
- [ ] Add basic pagination or infinite scroll if the task count is large
- [ ] Write unit and integration tests for the task listing flow

---

## Notes

- This story is a prerequisite for GTA-007 (Mark as completed) and GTA-008 (Filter tasks), as both require a visible task list to operate on.
- Default sort order should be by creation date descending (newest first).
- This story depends on GTA-003 (Create task) being completed first.
