## Linear update — GTA-003 (Crear tarea)

### Ajuste de enfoque (fase inicial)
Para simplificar sin login real, el backend usa un usuario fijo hardcoded (sin JWT/sesión).

### Estado actual (implementado)
- [x] Endpoint `POST /tasks` crea la tarea con `title` válido
- [x] Priority por defecto `none` si no se envía
- [x] Asociación de la tarea al usuario fijo
- [x] Validación del `title` (requerido, max length) vía Bean Validation
- [x] Tests de integración para el flujo de creación (`TaskCreationIntegrationTest`)

