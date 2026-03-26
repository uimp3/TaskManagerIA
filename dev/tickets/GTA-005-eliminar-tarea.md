# ❌ Delete task — task removal flow

**ID:** GTA-005  
**Priority:** Medium  
**Labels:** `tasks` · `core`  
**Sprint:** 2  
**Status:** Todo  
**Project:** Gestor de Tareas Inteligente  

---

## Description

As an authenticated user, I want to delete an existing task so that it is permanently removed from my task list and no longer clutters my workspace.

---

## Acceptance criteria (Gherkin)

```gherkin
Feature: Eliminar tarea

  Scenario: Eliminación exitosa
    Given que existe una tarea
    When  el usuario la elimina
    Then  la tarea deja de existir en la lista
```

---

## Subtasks

- [ ] Add a delete action (button or context menu option) to each task in the list
- [ ] Show a confirmation dialog before proceeding with deletion
- [ ] Implement server-side endpoint `DELETE /tasks/:id`
- [ ] Verify the task belongs to the authenticated user before allowing deletion
- [ ] Remove the task from the UI immediately after a successful response
- [ ] Show a success confirmation (toast or inline message) after deletion
- [ ] Display a meaningful error message if the deletion fails
- [ ] Write unit and integration tests for the task deletion flow

---

## Notes

- A confirmation step is required to prevent accidental deletions.
- Only the task owner should be able to delete their own tasks (authorization check required).
- Deletion is permanent; no soft-delete or recovery mechanism is required at this stage.
- This story depends on GTA-003 (Create task) being completed first.
