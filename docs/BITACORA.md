# 📖 BITÁCORA — Proyecto Hotel PMS + CRM

> **Propósito:** Este documento registra el estado exacto del proyecto en cada sesión de trabajo. Al iniciar una nueva sesión, el usuario pega este archivo a la IA para que se ubique de inmediato y continúe sin perder contexto.

---

## 🗓️ Última actualización
**Fecha:** 18 de noviembre de 2026
**Hora:** 7:15 p.m.
**Sesión:** Inicio del proyecto + Fase 0 completa + Fase 1 tarea 1 completa
**Duración:** ~4 horas (mañana + tarde)

---

## 👤 Usuario
- **Nombre:** Carlos Javier
- **Nivel:** Principiante en programación
- **Rol:** Estudiante / Desarrollador junior
- **Rol de la IA:** Maestra experta que guía paso a paso con explicaciones sencillas (nivel niño de 12 años)

---

## 🎯 Contexto del Proyecto

**Qué es:** PMS + CRM para un hotel boutique de 50 habitaciones, con restaurante, bar y auditorio para eventos.

**Stack confirmado:**
- Backend: Java 21 LTS + Spring Boot 4.1.2 + Spring Data JPA + Flyway + MySQL 9.4
- Frontend (próximamente): React 19 + TypeScript + Vite + TanStack Query + React Router
- Build: Maven 3.9.9
- Base de datos: MySQL 9.4 (non-LTS)
- JDK instalado en máquina: Java 24 (ejecuta código Java 21 sin problemas)
- OS: Windows 11 (versión 10.0.26200.9974)
- IDE: VSCode con OpenCode configurado

---

## ⚠️ REGLA DE ORO (innegociable)

Toda intervención debe ser **QUIRÚRGICA Y MÍNIMA**. Lo que funciona NO se toca.
1. LEE el archivo completo antes de editar.
2. ANÁLISIS DE IMPACTO obligatorio antes de ejecutar.
3. PLANIFICA y ESPERA aprobación explícita.
4. DIFF MÍNIMO. Prohibido reformatear o "mejorar" sin pedido.
5. UNA TAREA = UN OBJETIVO. Reporta problemas, no los arregles sin permiso.

---

## 📊 Estado de Fases

| Fase | Descripción | Estado |
|------|-------------|--------|
| **0** | Preparación del terreno | ✅ COMPLETA |
| **1** | Backend — Estructura base | 🟡 EN CURSO (1 de 4 tareas) |
| **2** | Backend — Módulo Habitaciones | ⬜ PENDIENTE |
| **3** | Backend — Módulo Restaurante | ⬜ PENDIENTE |
| **4** | Backend — Módulo Bar | ⬜ PENDIENTE |
| **5** | Backend — Módulo Auditorio/Eventos | ⬜ PENDIENTE |
| **6** | Backend — Módulo CRM | ⬜ PENDIENTE |
| **7** | Frontend — Estructura base | ⬜ PENDIENTE |
| **8** | Frontend — Módulos | ⬜ PENDIENTE |
| **9** | Integración y pruebas | ⬜ PENDIENTE |

### Detalle Fase 1:
- [x] Tarea 1: Inicializar proyecto Spring Boot (Java 21) ✅
- [ ] **Tarea 2: Configurar MySQL y conexión JDBC** ← SIGUIENTE 🎯
- [ ] Tarea 3: Configurar Flyway para migraciones
- [ ] Tarea 4: Crear estructura de paquetes (controller, service, repository, model, dto)

---

## 🏗️ Estructura actual del repositorio

**Rama actual:** `master`
**Working tree:** limpio ✅

---

## 🧠 Decisiones técnicas clave tomadas

| Decisión | Razón |
|----------|-------|
| **Java 21 LTS** en lugar de Java 24 | Spring Initializr no ofrece Java 24; Java 21 es LTS (soporte hasta 2031) y JDK 24 instalado lo ejecuta sin problemas |
| **Spring Boot 4.1.2** | Versión estable más reciente en Spring Initializr |
| **MySQL 9.4** (non-LTS) | Ya está instalado en la máquina. No desinstalar (Regla de Oro). Se evaluará migrar a 8.4 LTS en producción |
| **YAML** en lugar de Properties | Estándar moderno, más legible |
| **Solo 5 dependencias** (Web, JPA, MySQL, Flyway, Validation) | Regla de Oro: agregar solo lo necesario. Lombok, DevTools, Security se agregan cuando hagan falta |
| **Separación Restaurante / Bar** como módulos distintos | Son áreas operativas diferentes con reglas de negocio distintas |
| **Carpeta `backend/` plana** (sin subcarpeta `pms/` anidada) | Estructura limpia, OpenCode la entiende mejor |

---

## 🚀 Punto exacto donde quedamos

**La última acción completada:**
- Commit `5d19a24` registrado ✅
- Working tree limpio ✅

**La siguiente acción a ejecutar (Tarea 2):**
1. Verificar que MySQL está corriendo ejecutando: `mysql -u root -p`
2. Según el resultado:
   - Si entra a `mysql>` → continuar con crear la base de datos `hotel_pms` y configurar `application.yaml`
   - Si error 2003 → encender el servicio MySQL
   - Si error 1045 → recuperar contraseña de root

**⚠️ Nota:** La contraseña de MySQL root de Carlos Javier aún NO se ha verificado en esta sesión. Es el primer paso de la próxima.

---

## 📌 Convenciones establecidas

### Commits:
- Formato: `tipo(alcance): descripción` en español
- Tipos usados: `chore`, `docs`, `feat`
- Alcances usados: `proyecto`, `backend`, `tareas`

### Archivos:
- Documentación y commits en **español**
- Identificadores de código (variables, clases, métodos) en **inglés**
- Paquetes Java: `com.hotel.pms.*`

### Reglas de negocio:
- Dinero: `BigDecimal` (Java) / `DECIMAL(12,2)` (MySQL)
- Fechas: `LocalDate`. Timestamps en UTC
- DTOs en API, entidades JPA nunca expuestas
- Errores con `@RestControllerAdvice`
- Todo endpoint nuevo: OpenAPI + test

---

## 🎓 Cómo retomar la próxima sesión

**Paso 1:** Abrir VSCode en la carpeta `hotel-pms`

**Paso 2:** Pegar este mensaje a la IA:

> "Hola, retomamos el proyecto hotel-pms. Aquí está la bitácora: [pegar contenido de docs/BITACORA.md]. Continuamos con la Fase 1, Tarea 2: Configurar MySQL y conexión JDBC."

**Paso 3:** La IA leerá la bitácora, se ubicará, y ejecutará el primer comando: `mysql -u root -p`

---

## 📝 Notas para la próxima sesión

- Verificar que MySQL esté corriendo como servicio de Windows
- Crear la base de datos `hotel_pms` con charset `utf8mb4` y collation `utf8mb4_unicode_ci`
- Configurar `application.yaml` con la conexión JDBC
- **Nunca** guardar la contraseña de MySQL en el repo. Usar variables de entorno o `application-local.yml` (gitignored)
- Después de Tarea 2, hacer commit y marcar `[x]` en `TASKS.md`

---

## 🏁 Resumen de logros de esta sesión

✅ Repositorio Git con 5 commits limpios
✅ Documentación completa (AGENTS.md, PROJECT.md, TASKS.md, BITACORA.md)
✅ OpenCode configurado en VSCode
✅ Proyecto Spring Boot 4.1.2 generado y organizado
✅ 5 dependencias clave instaladas (Web, JPA, MySQL, Flyway, Validation)
✅ Estructura de carpetas limpia y profesional
✅ Carlos Javier aprendió el flujo Git completo: status → add → commit → log

---

*Documento generado por la IA maestra experta para Carlos Javier. Actualizar al final de cada sesión de trabajo.*