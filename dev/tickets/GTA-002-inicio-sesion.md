# 🔐 User Login — Authentication flow

**ID:** GTA-002  
**Priority:** High  
**Labels:** `auth` · `security`  
**Sprint:** 1  
**Status:** Todo  
**Project:** Gestor de Tareas Inteligente  

---

## Description

As a registered user, I want to log in with my credentials so that I can securely access my tasks and personal data within the application.

---

## Acceptance criteria (Gherkin)

```gherkin
Feature: Inicio de sesión

  Scenario: Login exitoso
    Given que el usuario está registrado
    When  ingresa credenciales válidas
    Then  accede a la aplicación

  Scenario: Login fallido
    Given que el usuario está registrado
    When  ingresa credenciales incorrectas
    Then  recibe un mensaje de error
```

---

## Subtasks

- [ ] Design and implement the login form (email + password)
- [ ] Add client-side validation (required fields, email format)
- [ ] Implement server-side endpoint `POST /auth/login`
- [ ] Verify hashed password against stored value (bcrypt)
- [ ] Generate and return a session token (JWT or session cookie)
- [ ] Redirect authenticated user to the task dashboard
- [ ] Display a clear error message on invalid credentials (without revealing which field is wrong)
- [ ] Implement basic brute-force protection (rate limiting / lockout after N attempts)
- [ ] Write unit and integration tests for both login scenarios

---

## Notes

- Error messages should be generic (e.g. "Invalid email or password") to prevent user enumeration.
- Token expiry and refresh strategy should be aligned with the security decisions made in GTA-001.
- Consider adding a "Remember me" option in a future iteration.
