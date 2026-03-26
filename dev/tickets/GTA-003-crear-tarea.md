# ✅ Create task — task creation flow

**ID:** GTA-003  
**Priority:** High  
**Labels:** `tasks` · `core`  
**Sprint:** 1  
**Status:** Todo  
**Project:** Gestor de Tareas Inteligente  

---

## Description

As an authenticated user, I want to create a new task with a valid title so that it is saved in the system and appears in my task list immediately.

---

## Acceptance criteria (Gherkin)

```gherkin
Feature: Crear tarea

  Scenario: Creación exitosa
    Given que el usuario está autenticado
    When  crea una tarea con título válido
    Then  la tarea se guarda en el sistema
    And   aparece en la lista de tareas
```

---

## Subtasks

- [ ] Design and implement the task creation form (title, optional description, priority, due date)
- [ ] Add client-side validation (title required, max length)
- [ ] Implement server-side endpoint `POST /tasks`
- [ ] Associate the new task with the authenticated user's account
- [ ] Return the created task and prepend it to the task list in the UI
- [ ] Show a success confirmation (toast or inline message) after creation
- [ ] Display a meaningful error message if the request fails
- [ ] Write unit and integration tests for the task creation flow

---

## Notes

- Title is the only required field; all other fields (description, priority, due date) are optional at creation time.
- Priority defaults to "none" unless the user assigns one manually or uses the AI suggestion feature (GTA-009).
- This story is a prerequisite for GTA-004 (Edit task), GTA-005 (Delete task), and GTA-006 (List tasks).
