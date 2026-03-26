# 🤖 AI subtask generation — automated subtask creation flow

**ID:** GTA-011  
**Priority:** Medium  
**Labels:** `ai` · `tasks`  
**Sprint:** 4  
**Status:** Todo  
**Project:** Gestor de Tareas Inteligente  

---

## Description

As an authenticated user, I want the system to automatically generate a list of subtasks based on my task description so that I can break down complex work into actionable steps without having to think them up manually.

---

## Acceptance criteria (Gherkin)

```gherkin
Feature: Generación de subtareas

  Scenario: Generación exitosa
    Given que el usuario tiene una tarea con descripción
    When  solicita generar subtareas
    Then  el sistema devuelve una lista de subtareas
```

---

## Subtasks

- [ ] Add a "Generate subtasks" button or trigger in the task detail or edit view
- [ ] Implement server-side endpoint `POST /tasks/:id/generate-subtasks` accepting the task description
- [ ] Integrate with the AI model to analyse the description and return a structured list of subtasks
- [ ] Display the suggested subtasks to the user with a clear AI indicator (e.g. sparkle icon + "AI generated")
- [ ] Allow the user to accept all, discard all, or cherry-pick individual subtasks before saving
- [ ] Persist the accepted subtasks and display them nested under the parent task in the UI
- [ ] Handle AI service errors gracefully (fallback message, no broken UI)
- [ ] Write unit and integration tests for the subtask generation flow, including error scenarios

---

## Notes

- The task must have a description before the generation can be triggered; the button should be disabled or hidden otherwise.
- Generated subtasks are suggestions only; the user must confirm before they are saved.
- Response latency from the AI service should be handled with a loading indicator to avoid a frozen UI.
- This story depends on GTA-003 (Create task) being completed first.
- GTA-012 (AI task summary) follows a similar AI integration pattern and can reuse parts of this implementation.
