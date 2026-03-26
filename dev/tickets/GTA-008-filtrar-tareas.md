# 🔎 Filter tasks — task filtering flow

**ID:** GTA-008  
**Priority:** Medium  
**Labels:** `tasks` · `ux`  
**Sprint:** 3  
**Status:** Todo  
**Project:** Gestor de Tareas Inteligente  

---

## Description

As an authenticated user, I want to filter my tasks by status so that I can focus on a specific subset of tasks, such as only completed or only pending ones.

---

## Acceptance criteria (Gherkin)

```gherkin
Feature: Filtrar tareas

  Scenario: Filtrar por estado
    Given que existen tareas con diferentes estados
    When  el usuario filtra por estado "completada"
    Then  solo se muestran tareas completadas
```

---

## Subtasks

- [ ] Add a filter control (tabs, dropdown, or button group) to the task list UI
- [ ] Support at minimum the following filter options: All, Pending, Completed
- [ ] Apply the filter client-side if all tasks are already loaded, or via query param `GET /tasks?status=completed` for server-side filtering
- [ ] Update the task list immediately when the user changes the active filter
- [ ] Persist the selected filter during the session (no reset on page refresh)
- [ ] Handle the empty state gracefully when no tasks match the active filter
- [ ] Write unit and integration tests for the filtering flow

---

## Notes

- Filter state should be reflected in the URL (e.g. `?status=completed`) to allow sharing and browser navigation.
- This story depends on GTA-006 (List tasks) and GTA-007 (Mark as completed) being completed first, as filtering is only meaningful when tasks have different statuses.
- Priority and due date filters can be considered in a future iteration.
