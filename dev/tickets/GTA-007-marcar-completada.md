# ✔️ Mark task as completed — task status update flow

**ID:** GTA-007  
**Priority:** Medium  
**Labels:** `tasks` · `core`  
**Sprint:** 2  
**Status:** Todo  
**Project:** Gestor de Tareas Inteligente  

---

## Description

As an authenticated user, I want to mark a pending task as completed so that I can track my progress and keep my task list up to date.

---

## Acceptance criteria (Gherkin)

```gherkin
Feature: Completar tarea

  Scenario: Marcar tarea como completada
    Given que existe una tarea pendiente
    When  el usuario la marca como completada
    Then  su estado cambia a completada
```

---

## Subtasks

- [ ] Add a "mark as completed" control (checkbox or button) to each task in the list
- [ ] Implement server-side endpoint `PATCH /tasks/:id/status`
- [ ] Verify the task belongs to the authenticated user before allowing the status change
- [ ] Update the task's status to `completed` and reflect the change immediately in the UI
- [ ] Apply a visual distinction to completed tasks (e.g. strikethrough, muted color, checkmark)
- [ ] Allow toggling back to pending in case the user marks a task as completed by mistake
- [ ] Show a success confirmation (toast or inline message) after the status change
- [ ] Write unit and integration tests for the status update flow

---

## Notes

- The status toggle (completed ↔ pending) should be a single interaction, not a separate action.
- Completed tasks should still appear in the list unless filtered out (see GTA-008).
- This story depends on GTA-006 (List tasks) being completed first.
