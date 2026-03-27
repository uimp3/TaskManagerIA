# 📋 Historias de Usuario - Gestor de Tareas Inteligente

Este documento contiene la definición de requisitos para el desarrollo del Gestor de Tareas Inteligente, organizado por módulos funcionales.

---

## 👤 Gestión de Usuario
| ID | Historia de Usuario | Criterios de Aceptación |
| :--- | :--- | :--- |
| **HU-01** | **COMO** usuario, **QUIERO** registrarme en la aplicación, **PARA** poder gestionar mis tareas de forma personalizada. | El sistema debe validar el formato del correo y requerir una contraseña segura (min. 8 caracteres). |
| **HU-02** | **COMO** usuario, **QUIERO** iniciar sesión, **PARA** acceder a mis tareas guardadas. | Acceso mediante correo y contraseña; manejo de errores por credenciales incorrectas. |
| **HU-03** | **COMO** usuario, **QUIERO** cerrar sesión, **PARA** proteger mi información. | Al cerrar sesión, el token de acceso debe invalidarse y redirigir al Login. |

---

## ✅ Gestión de tareas (CRUD)
| ID | Historia de Usuario | Criterios de Aceptación |
| :--- | :--- | :--- |
| **HU-04** | **COMO** usuario, **QUIERO** crear una tarea, **PARA** organizar mis actividades. | El usuario puede asignar Título, Descripción y Fecha. |
| **HU-05** | **COMO** usuario, **QUIERO** editar una tarea, **PARA** actualizar su información. | Permite modificar cualquier campo de una tarea ya existente. |
| **HU-06** | **COMO** usuario, **QUIERO** eliminar una tarea, **PARA** quitar actividades que ya no necesito. | Se debe mostrar un mensaje de confirmación antes de borrar. |
| **HU-07** | **COMO** usuario, **QUIERO** ver la lista de mis tareas, **PARA** tener una visión general de mis pendientes. | Listado limpio con visualización de estado y prioridad. |

---

## 🏷️ Estados y Organización
| ID | Historia de Usuario | Criterios de Aceptación |
| :--- | :--- | :--- |
| **HU-08** | **COMO** usuario, **QUIERO** marcar una tarea como completada, **PARA** llevar control de lo que ya hice. | La tarea cambia visualmente y se mueve al grupo de "Completadas". |
| **HU-09** | **COMO** usuario, **QUIERO** filtrar tareas por estado (pendiente/completada), **PARA** encontrar fácilmente lo que busco. | Filtros de un solo clic en la barra de navegación lateral o superior. |
| **HU-10** | **COMO** usuario, **QUIERO** asignar una prioridad a mis tareas, **PARA** enfocarme en lo más importante. | Selector con niveles: Baja, Media, Alta. |

---

## 🤖 Funcionalidades con IA
| ID | Historia de Usuario | Criterios de Aceptación |
| :--- | :--- | :--- |
| **HU-11** | **COMO** usuario, **QUIERO** que la IA me sugiera una prioridad para una tarea, **PARA** organizar mejor mi tiempo. | El sistema analiza el texto y sugiere el nivel de prioridad adecuado. |
| **HU-12** | **COMO** usuario, **QUIERO** que la IA genere subtareas automáticamente, **PARA** dividir tareas grandes en partes manejables. | Generación de una lista de pasos lógicos basados en el título de la tarea. |
| **HU-13** | **COMO** usuario, **QUIERO** que la IA resuma una tarea larga, **PARA** entenderla rápidamente. | Creación de un "Tooltip" o resumen breve de descripciones extensas. |

---

## 📊 Organización Avanzada y Datos
| ID | Historia de Usuario | Criterios de Aceptación |
| :--- | :--- | :--- |
| **HU-14** | **COMO** usuario, **QUIERO** ver mis tareas ordenadas por prioridad, **PARA** atender primero las más importantes. | Orden automático: Alta > Media > Baja. |
| **HU-15** | **COMO** usuario, **QUIERO** ver mis tareas ordenadas por fecha, **PARA** planificar mejor mi tiempo. | Orden ascendente o descendente por fecha de vencimiento. |
| **HU-16** | **COMO** usuario, **QUIERO** que mis tareas se guarden automáticamente, **PARA** no perder información. | Guardado en segundo plano (Auto-save) cada vez que se detecta un cambio. |
| **HU-17** | **COMO** usuario, **QUIERO** consultar el historial de tareas creadas, **PARA** hacer seguimiento de mi productividad. | Acceso a un registro histórico de todas las acciones realizadas. |

---
