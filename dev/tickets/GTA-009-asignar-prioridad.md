# 🏷️ Assign priority — manual priority assignment flow

**ID:** GTA-009  
**Priority:** Medium  
**Labels:** `tasks` · `ux`  
**Sprint:** 3  
**Status:** Todo  
**Project:** Gestor de Tareas Inteligente  

---

## Description

As an authenticated user, I want to manually assign a priority level to a task so that I can organize my work by importance and focus on what matters most.

---

## Acceptance criteria (Gherkin)

```gherkin
Feature: Prioridad de tareas

  Scenario: Asignar prioridad manual
    Given que existe una tarea
    When  el usuario asigna una prioridad
    Then  la tarea guarda la prioridad asignada
```

---

## Subtasks

- [ ] Add a priority selector (dropdown or button group) to the task creation and edit forms
- [ ] Support at minimum the following priority levels: None, Low, Medium, High
- [ ] Implement server-side support for the `priority` field on `POST /tasks` and `PUT /tasks/:id`
- [ ] Display the assigned priority visually on each task card (e.g. colored badge or icon)
- [ ] Allow changing the priority of an existing task directly from the task list (inline edit)
- [ ] Persist the selected priority and reflect the change immediately in the UI
- [ ] Write unit and integration tests for the priority assignment flow

---

## Notes

- Priority defaults to "None" if not explicitly set by the user.
- This story is a prerequisite for GTA-010 (AI priority suggestion), which builds on top of the manual priority field.
- Consider using priority as a secondary sort criterion in the task list (after creation date) in a future iteration.
