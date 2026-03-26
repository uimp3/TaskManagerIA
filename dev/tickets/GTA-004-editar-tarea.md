# ✏️ Edit task — task update flow

**ID:** GTA-004  
**Priority:** Medium  
**Labels:** `tasks` · `core`  
**Sprint:** 2  
**Status:** Todo  
**Project:** Gestor de Tareas Inteligente  

---

## Description

As an authenticated user, I want to edit the content of an existing task so that I can keep my task information accurate and up to date.

---

## Acceptance criteria (Gherkin)

```gherkin
Feature: Editar tarea

  Scenario: Edición exitosa
    Given que existe una tarea
    When  el usuario modifica su contenido
    Then  la tarea se actualiza correctamente
```

---

## Subtasks

- [ ] Add an edit action (button or inline trigger) to each task in the list
- [ ] Pre-populate the edit form with the task's current values
- [ ] Add client-side validation (title required, max length)
- [ ] Implement server-side endpoint `PUT /tasks/:id`
- [ ] Verify the task belongs to the authenticated user before allowing edits
- [ ] Reflect the updated values immediately in the UI after a successful response
- [ ] Show a success confirmation (toast or inline message) after saving
- [ ] Display a meaningful error message if the update fails
- [ ] Write unit and integration tests for the task edit flow

---

## Notes

- Only the task owner should be able to edit their own tasks (authorization check required).
- Partial updates are acceptable; only modified fields need to be sent in the request body.
- This story depends on GTA-003 (Create task) being completed first.
