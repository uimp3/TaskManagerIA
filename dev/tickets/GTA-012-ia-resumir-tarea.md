# 🤖 AI task summary — automated task summarization flow

**ID:** GTA-012  
**Priority:** Low  
**Labels:** `ai` · `tasks`  
**Sprint:** 4  
**Status:** Todo  
**Project:** Gestor de Tareas Inteligente  

---

## Description

As an authenticated user, I want the system to generate a short summary of a long task description so that I can quickly understand the essence of a task without reading through all the details.

---

## Acceptance criteria (Gherkin)

```gherkin
Feature: Resumen de tarea

  Scenario: Resumen exitoso
    Given que el usuario ingresa una descripción larga
    When  solicita un resumen
    Then  el sistema devuelve un resumen más corto
```

---

## Subtasks

- [ ] Add a "Summarize" button or trigger in the task detail or edit view
- [ ] Implement server-side endpoint `POST /tasks/:id/summarize` accepting the task description
- [ ] Integrate with the AI model to analyse the description and return a concise summary (1–3 sentences)
- [ ] Display the generated summary to the user with a clear AI indicator (e.g. sparkle icon + "AI summary")
- [ ] Allow the user to accept the summary (replacing or appending to the description) or discard it
- [ ] Handle AI service errors gracefully (fallback message, no broken UI)
- [ ] Write unit and integration tests for the summarization flow, including error scenarios

---

## Notes

- The "Summarize" trigger should only be available when the task description exceeds a minimum length (e.g. 200 characters); hide or disable it for short descriptions.
- The summary is a suggestion only; the user must confirm before any changes are saved to the description.
- Response latency from the AI service should be handled with a loading indicator to avoid a frozen UI.
- This is the last AI feature story. It shares the same integration pattern as GTA-010 and GTA-011 and can reuse existing AI service infrastructure.
- This story depends on GTA-003 (Create task) being completed first.
