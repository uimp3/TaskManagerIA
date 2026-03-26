# 📋 Requerimientos - Gestor de Tareas Inteligente

## 🧪 Criterios de Aceptación (Gherkin)

---

## 👤 Registro de usuario
```gherkin
Feature: Registro de usuario

Scenario: Registro exitoso
Given que el usuario ingresa datos válidos
When envía el formulario de registro
Then la cuenta es creada correctamente
And el usuario puede iniciar sesión
```

---

## 🔐 Inicio de sesión
```gherkin
Feature: Inicio de sesión

Scenario: Login exitoso
Given que el usuario está registrado
When ingresa credenciales válidas
Then accede a la aplicación

Scenario: Login fallido
Given que el usuario está registrado
When ingresa credenciales incorrectas
Then recibe un mensaje de error
```

---

## ✅ Crear tarea
```gherkin
Feature: Crear tarea

Scenario: Creación exitosa
Given que el usuario está autenticado
When crea una tarea con título válido
Then la tarea se guarda en el sistema
And aparece en la lista de tareas
```

---

## ✏️ Editar tarea
```gherkin
Feature: Editar tarea

Scenario: Edición exitosa
Given que existe una tarea
When el usuario modifica su contenido
Then la tarea se actualiza correctamente
```

---

## ❌ Eliminar tarea
```gherkin
Feature: Eliminar tarea

Scenario: Eliminación exitosa
Given que existe una tarea
When el usuario la elimina
Then la tarea deja de existir en la lista
```

---

## 📋 Listar tareas
```gherkin
Feature: Listar tareas

Scenario: Visualización de tareas
Given que el usuario tiene tareas registradas
When accede a la lista de tareas
Then visualiza todas sus tareas
```

---

## ✔️ Marcar como completada
```gherkin
Feature: Completar tarea

Scenario: Marcar tarea como completada
Given que existe una tarea pendiente
When el usuario la marca como completada
Then su estado cambia a completada
```

---

## 🔎 Filtrar tareas
```gherkin
Feature: Filtrar tareas

Scenario: Filtrar por estado
Given que existen tareas con diferentes estados
When el usuario filtra por estado "completada"
Then solo se muestran tareas completadas
```

---

## 🏷️ Asignar prioridad
```gherkin
Feature: Prioridad de tareas

Scenario: Asignar prioridad manual
Given que existe una tarea
When el usuario asigna una prioridad
Then la tarea guarda la prioridad asignada
```

---

## 🤖 IA - Sugerir prioridad
```gherkin
Feature: Sugerencia de prioridad con IA

Scenario: Sugerencia exitosa
Given que el usuario ingresa una descripción de tarea
When solicita sugerencia de prioridad
Then el sistema devuelve una prioridad sugerida
```

---

## 🤖 IA - Generar subtareas
```gherkin
Feature: Generación de subtareas

Scenario: Generación exitosa
Given que el usuario tiene una tarea con descripción
When solicita generar subtareas
Then el sistema devuelve una lista de subtareas
```

---

## 🤖 IA - Resumir tarea
```gherkin
Feature: Resumen de tarea

Scenario: Resumen exitoso
Given que el usuario ingresa una descripción larga
When solicita un resumen
Then el sistema devuelve un resumen más corto
```

---

## 🎯 Nota
Estos criterios representan el conjunto mínimo necesario para validar el correcto funcionamiento del sistema en sus principales funcionalidades.

