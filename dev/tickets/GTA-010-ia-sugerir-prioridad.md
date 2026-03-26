# 🤖 AI priority suggestion — automated priority recommendation flow

**ID:** GTA-010  
**Priority:** Medium  
**Labels:** `ai` · `tasks`  
**Sprint:** 3  
**Status:** Todo  
**Project:** Gestor de Tareas Inteligente  

---

## Description

As an authenticated user, I want the system to suggest a priority level for my task based on its description so that I can save time and make better prioritization decisions without having to think about it manually.

---

## Acceptance criteria (Gherkin)

```gherkin
Feature: Sugerencia de prioridad con IA

  Scenario: Sugerencia exitosa
    Given que el usuario ingresa una descripción de tarea
    When  solicita sugerencia de prioridad
    Then  el sistema devuelve una prioridad sugerida
```

---

## Subtasks

- [ ] Add a "Suggest priority" button or trigger in the task creation and edit forms
- [ ] Implement server-side endpoint `POST /tasks/suggest-priority` accepting the task description
- [ ] Integrate with the AI model to analyse the description and return a priority level (None, Low, Medium, High)
- [ ] Display the suggested priority to the user with a clear AI indicator (e.g. sparkle icon + "AI suggested")
- [ ] Allow the user to accept or override the suggestion before saving
- [ ] Handle AI service errors gracefully (fallback message, no broken UI)
- [ ] Write unit and integration tests for the suggestion flow, including error scenarios

---

## Notes

- The suggestion is non-binding; the user always has the final say on the assigned priority.
- The AI prompt should be concise and focused: send only the task description, not the full task object.
- This story depends on GTA-009 (Assign priority) being completed first, as the suggestion maps to the same priority field.
- Response latency from the AI service should be handled with a loading indicator to avoid a frozen UI.
