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

*Documento generado por la IA maestra experta para Carlos Javier. Actualizar al final de cada sesión de trabajo.*---

## 📅 Sesión: 23/11/2026 - Fase 1 Completada + Fase 2 Iniciada + Investigación Normativa

### Duración
Aproximadamente 3 horas (mañana del 23/11/2026)

### Participantes
- Carlos Javier (desarrollador)
- Qwen (asistente IA - arquitecta)
- OpenCode (agente de codificación)

### Objetivos de la Sesión
1. Completar la Fase 1 (estructura base del backend)
2. Iniciar la Fase 2 (módulo de habitaciones)
3. Investigar normatividad colombiana para el PMS
4. Actualizar documentos de control con los descubrimientos

### Logros Alcanzados

#### ✅ Fase 1 - Completada
- Base de datos `hotel_pms_boutique` creada en MySQL 9.4
- Usuario `pms_user` creado con permisos específicos
- Configuración JDBC en `application-local.yml` (con credenciales protegidas por .gitignore)
- Flyway configurado con `baseline-on-migrate: true`
- 6 paquetes creados: model, repository, service, controller, dto, exception
- Prueba de conexión exitosa: `mvnw clean test` → BUILD SUCCESS
- Commit atómico: `feat(backend): completar Fase 1 - estructura base, BD, configuración y paquetes` (hash: 95724a4)

#### ✅ Fase 2 - Iniciada
- Migración `V1__create_room.sql` creada (tabla `rooms` con ENUM de estados: DISPONIBLE, OCUPADA, LIMPIEZA, MANTENIMIENTO)
- Entidad `Room.java` creada (con BigDecimal para precio, constructores, getters/setters)
- Repository `RoomRepository.java` creado (interfaz JpaRepository)
- Pendiente: RoomService, RoomDTO, RoomController, tests

#### 🔍 Investigación Normativa (Hallazgos Críticos)
Se investigó la normatividad colombiana aplicable a hoteles:

1. **DIAN - Facturación Electrónica**:
   - Formato UBL 2.1 (XML)
   - Campos obligatorios: CUF, CUFE, resolución DIAN
   - Impuestos: IVA (19%), ICA, Impuesto de Turismo (4%)
   - Se agregó Sección 11 a BUSINESS_RULES.md

2. **TRA - Tarjeta de Registro de Alojamiento (Ley 2068/2020)**:
   - Registro obligatorio de TODOS los huéspedes
   - Se agregó a BUSINESS_RULES.md

3. **ESCNNA - Protección a Menores (Ley 679/2001, Ley 1336/2009)**:
   - Validación de documentos de autorización para menores
   - Bloqueo de check-in si faltan documentos
   - Se agregó a BUSINESS_RULES.md

4. **Medios de Pago**:
   - Nacionales: Efectivo, tarjetas, PSE, Nequi, Daviplata
   - Internacionales: Tarjetas extranjeras, divisas (USD/EUR)
   - Se agregó a BUSINESS_RULES.md

5. **Log de Auditoría**:
   - Registro de todas las acciones importantes
   - Solo lectura, retención 5 años
   - Se agregó a BUSINESS_RULES.md

6. **Módulo de Caja y Tesorería**:
   - Anticipos, pagos parciales, arqueo diario
   - Métricas gerenciales: ADR, RevPAR, GOPPAR, Ocupación%
   - Balances por rango de fechas
   - Se agregó Sección 16 a BUSINESS_RULES.md

### Decisiones Técnicas Tomadas

1. **Nombre de la BD**: `hotel_pms_boutique` (para diferenciar de proyectos anteriores)
2. **Usuario BD**: `pms_user` con contraseña `pms_2026`
3. **Estados de habitación**: ENUM en MySQL con 4 valores en español y mayúsculas
4. **Precio por noche**: BigDecimal en Java, DECIMAL(12,2) en BD
5. **Email del huésped**: OBLIGATORIO (para factura electrónica)
6. **Simulación DIAN**: El sistema se comportará como si fuera real, pero no enviará facturas realmente

### Documentos Actualizados

1. ✅ `docs/BUSINESS_RULES.md`:
   - Sección 11: Facturación Electrónica DIAN
   - Sección 12: Medios de Pago
   - Sección 13: Normativa Legal y de Seguridad
   - Sección 14: Correo Electrónico del Huésped
   - Sección 15: Log de Auditoría
   - Sección 16: Módulo de Caja y Tesorería

2. ✅ `docs/TASKS.md`:
   - Reemplazado completamente con roadmap actualizado (Fases 0-14)
   - Incluye Fase 6-B (Caja y Tesorería)
   - Incluye requisitos legales colombianos

3. ✅ `docs/PROJECT.md`: Actualizado con descripción completa del sistema
4. ✅ `AGENTS.md`: Actualizado con reglas colombianas y comportamiento de OpenCode
5. ✅ `docs/BITACORA.md`: Este registro

### Problemas Encontrados y Soluciones

1. **Advertencias de VS Code** (3 problemas reportados):
   - Falta de salto de línea final en archivos YAML
   - Mezcla de LF y CRLF
   - **Solución**: Se ignoraron (son cosméticas, no afectan funcionalidad)

2. **Permisos de OpenCode**:
   - OpenCode pedía permiso para cada comando
   - **Solución**: Se otorgó "Always allow" para comandos de lectura (find, echo, git log)

### Estado Final de la Sesión

- **Fase 1**: ✅ 100% completada
- **Fase 2**: 🔄 50% completada (3 de 8 tareas)
- **Documentos**: ✅ 5 de 5 actualizados (BUSINESS_RULES.md, TASKS.md, PROJECT.md, BITACORA.md, AGENTS.md)
- **Próximo paso**: Completar Fase 2 (RoomService, RoomDTO, RoomController, tests)

### Lecciones Aprendidas

1. **Investigar antes de codificar**: La investigación normativa nos ahorrará mucho retrabajo.
2. **Documentar reglas de negocio**: BUSINESS_RULES.md es la "biblia" del proyecto.
3. **Regla de Oro funciona**: No rompimos nada en toda la sesión.
4. **OpenCode es eficiente**: Con prompts bien diseñados, trabaja rápido y sin errores.
5. **Pensar como gerente, no solo como programador**: Carlos identificó requisitos críticos (caja, auditoría, menores) que muchos desarrolladores ignoran.

### Pendientes para Próxima Sesión

1. Completar Fase 2:
   - Crear `RoomService.java`
   - Crear `RoomDTO.java`
   - Crear `RoomController.java`
   - Crear tests unitarios
   - Commit de cierre de Fase 2
2. Iniciar Fase 3 (Módulo de Huéspedes con validaciones colombianas)

---
---

## 📍 Checkpoint de retoma (2026-11-23)

### Estado real del backend (basado en estructura actual)
Existe:
- `PmsApplication.java` (clase principal)
- Paquetes base: `model`, `repository`, `service`, `controller`, `dto`, `exception`
- Módulo Habitaciones (Fase 2) completo:
  - `model/Room.java`
  - `repository/RoomRepository.java`
  - `service/RoomService.java`
  - `dto/RoomRequestDTO.java`, `dto/RoomResponseDTO.java`
  - `controller/RoomController.java`
  - Migración `db/migration/V1__create_room.sql`
  - Test `service/RoomServiceTest.java`
- Módulo Huéspedes (Fase 3) iniciado:
  - Migración `db/migration/V2__create_guest.sql`
  - Entidad `model/Guest.java` (con enums internos y lógica de menor de edad)

NO existe aún:
- `repository/GuestRepository.java`
- `service/GuestService.java`
- `dto/GuestRequestDTO.java`, `dto/GuestResponseDTO.java`
- `controller/GuestController.java`
- Tests de huéspedes

### Punto exacto donde quedamos
- Fase 2 (Habitaciones) cerrada en Git.
- Fase 3 (Huéspedes) en progreso: migración V2 y entidad `Guest` creadas.
- Pre-condición cumplida: `Guest.java` existe, por lo que es seguro crear la capa Repository.

### Próxima acción concreta (un solo micro-paso)
Crear únicamente el archivo `backend/src/main/java/com/hotel/pms/repository/GuestRepository.java`
(interfaz que extienda `JpaRepository<Guest, Long>`, anotada con `@Repository`), sin modificar ningún otro archivo.

---

## 📍 Checkpoint Fase 3 Completada

Se completó el módulo de Huéspedes (Fase 3) de forma exitosa: se crearon el repositorio (`GuestRepository`), el servicio (`GuestService` con validación ESCNNA para menores), los DTOs (`GuestRequestDTO`, `GuestResponseDTO`), el controlador (`GuestController`) y los 3 tests de validación ESCNNA (adulto, menor con autorización y menor sin autorización), todos en verde. No se modificó código de otros módulos.


---

## ?? Checkpoint Fase 4 Completada

Se complet� el m�dulo de Reservas (Fase 4) de forma exitosa: se implementaron las validaciones de fechas (check-in no en el pasado, check-out posterior al check-in), el control de traslapes (overbooking) mediante consulta en el repositorio, y la l�gica exacta de transici�n de estados: crear una reserva no bloquea la habitaci�n, el Check-In la pone en OCUPADA y el Check-Out la pasa a LIMPIEZA. Se a�adieron los endpoints de check-in y check-out en el controlador y los tests unitarios correspondientes.


---

## ?? Checkpoint Fase 5 Completada

Se complet� el m�dulo de Folios y Cargos (Fase 5) de forma exitosa: se implementaron las entidades de Folio y Cargo, la l�gica de actualizaci�n autom�tica de saldos al postear cargos, y la regla cr�tica de bloqueo de cargos despu�s del Check-Out (validada con tests unitarios). Se a�adieron los controladores de folios y cargos y los DTOs correspondientes.


---

## ?? Checkpoint Fase 6 Completada

Se complet� el m�dulo de Pagos (Fase 6) de forma exitosa: se implementaron los pagos parciales, la validaci�n matem�tica contra saldos pendientes, y la integraci�n de m�todos de pago globales (incluyendo Bre-B y Pix) mediante Enums. Se a�adieron los controladores y DTOs correspondientes y se valid� el comportamiento con tests unitarios.


---

## ?? Checkpoint Fase 6-B Completada

Se complet� el m�dulo de Caja y Tesorer�a (Fase 6-B) de forma exitosa: se implementaron las entidades de Caja, Transacciones y Anticipos, el arqueo diario, las m�tricas gerenciales (separando ingresos reales de cuentas por cobrar) y la validaci�n matem�tica mediante tests.


---

## ?? Checkpoint Fase 7 Completada

Se complet� el m�dulo de Facturaci�n DIAN (Fase 7) de forma exitosa: se implement� la generaci�n de facturas (simulando CUF/CUFE), el c�lculo de impuestos (IVA, ICA, turismo), la generaci�n de PDFs y la integraci�n con el Check-Out autom�tico (cambio de habitaci�n a LIMPIEZA).


---

## ?? Checkpoint Fase 8 Completada

Se implement� la entidad de auditor�a y el m�dulo de reportes en PDF por rango de fechas, con validaci�n estricta de rol (solo ADMIN).


---

## ?? Checkpoint Fase 9 (Autenticaci�n y Seguridad) - Jornada 23/11/2026

### Objetivo de la sesi�n
Implementar la base de seguridad del backend: entidad y repositorio de usuarios, servicio de usuarios con encriptaci�n BCrypt, autenticaci�n JWT, filtro de validaci�n de token, configuraci�n de seguridad con roles, usuario administrador por defecto y pruebas del controlador de autenticaci�n.

### Archivos creados/modificados en esta jornada
- Creados:
  - backend/src/main/java/com/hotel/pms/model/User.java
  - backend/src/main/java/com/hotel/pms/repository/UserRepository.java
  - backend/src/main/java/com/hotel/pms/service/UserService.java
  - backend/src/main/java/com/hotel/pms/service/CustomUserDetailsService.java
  - backend/src/main/java/com/hotel/pms/service/JwtService.java
  - backend/src/main/java/com/hotel/pms/controller/AuthController.java
  - backend/src/main/java/com/hotel/pms/controller/UserController.java
  - backend/src/main/java/com/hotel/pms/dto/UserRequestDTO.java
  - backend/src/main/java/com/hotel/pms/dto/UserResponseDTO.java
  - backend/src/main/java/com/hotel/pms/config/SecurityConfig.java
  - backend/src/main/java/com/hotel/pms/config/JwtAuthenticationFilter.java
  - backend/src/main/java/com/hotel/pms/config/DataInitializer.java
  - backend/src/main/resources/db/migration/V12__create_user.sql
  - backend/src/test/java/com/hotel/pms/controller/AuthControllerTest.java
- Modificados:
  - backend/pom.xml (dependencias Spring Security y JJWT)
  - backend/src/main/resources/application.yaml (server.port: 9090)

### Verificaci�n
- Compilaci�n: mvn -q compile ? BUILD SUCCESS.
- Pruebas: mvn test -Dtest=AuthControllerTest ? Tests run: 2, Failures: 0, Errors: 0 (login exitoso retorna token; credenciales inv�lidas lanzan BadCredentialsException, mapeada por Spring Security a HTTP 401).

### Observaciones t�cnicas
- La prueba de credenciales inv�lidas valida la excepci�n en unidad; el c�digo HTTP 401 real lo garantiza el filtro/cadena de seguridad de Spring Security en tiempo de ejecuci�n.
- GuestRepository ya exist�a desde la Fase 3 (no es tarea pendiente).
- Quedan sin commitear archivos no relacionados (.opencode/, .vscode/, docs/INFORME_PROYECTO.md) para no mezclar tareas (Regla de Oro).

### Pendientes para la siguiente jornada
- Auditorio, Restaurante/Bar, Night Audit, Frontend e integraci�n (Fases 10-14).
- ~~Ajustar schema Flyway (V6b/V6c no aplicadas por nombres con letras)~~ ✅ RESUELTO (24/11/2026, commit e198fc1) y migraci�n de total_paid.
3. Manejo centralizado de errores (@RestControllerAdvice) - RESUELTO (commit a78843f).

---

## 📅 Sesión: 24/11/2026 - Corrección de Migraciones Flyway (V6b/V6c)

### Duración
Sesión corta (investigación + fix + commit)

### Objetivo de la sesión
Corregir el orden de las migraciones Flyway V6b y V6c, que no eran aplicadas por tener letras en el nombre de versión, renombrándolas a V6_1 y V6_2 con SQL idempotente y habilitando `out-of-order: true`.

### Acciones realizadas
1. Investigación: listado de migraciones, consulta de `flyway_schema_history`, verificación de columnas en BD (`folios.total_paid` pre-existente sin COMMENT; `payments.payment_method` VARCHAR(50) con COMMENT antiguo). Tablas vacías (sin riesgo de datos).
2. Renombrado:
   - `V6b__add_total_paid_to_folio.sql` → `V6_1__add_total_paid_to_folio.sql`
   - `V6c__add_bre_b_and_pix_payment_methods.sql` → `V6_2__add_bre_b_and_pix_payment_methods.sql`
3. SQL idempotente: `V6_1` usa bloque condicional contra `INFORMATION_SCHEMA` (MySQL no soporta `ADD COLUMN IF NOT EXISTS`).
4. Configuración: `spring.flyway.out-of-order: true` en `application.yaml` (necesario porque 6.1/6.2 < 12 ya aplicadas).
5. Reparación de Flyway: eliminado registro fallido de `6.1` (success=0) para reintentar.
6. Verificación: `mvnw clean test` → BUILD SUCCESS (24 tests, 0 fallos/errores).
7. `flyway_schema_history`: `6.1` y `6.2` registradas como exitosas.
8. Commit atómico: `e198fc1` — `fix(flyway): renombrar V6b/V6c a V6_1/V6_2 con SQL idempotente`.

### Resultado
- ✅ Migraciones V6b/V6c resueltas y registradas en Flyway.
- ✅ 24 tests pasando (BUILD SUCCESS).
- ✅ Working tree limpio (excepto archivos no relacionados: .opencode/, .vscode/, docs/INFORME_PROYECTO.md).

### Commits adicionales del dia (24/11/2026)
- a78843f: feat(exception) - Manejo centralizado de errores (@RestControllerAdvice)
- dbf9d64: feat(model) - Validaciones, fechas y capitalizacion en entidades
- 89cd7bc: refactor(model) - Room.status/roomType a enums anidados

### Logros del dia
- Backend blindado con validaciones Bean Validation en entidades.
- Manejo centralizado de errores con @RestControllerAdvice.
- Capitalizacion automatica en campos de texto.
- Room.status y roomType convertidos a enums anidados (consistente con Guest).
- 24 tests pasando en todos los commits (BUILD SUCCESS).

### Pendientes para la próxima sesión
1. Auditorio, Restaurante/Bar, Night Audit, Frontend e integración (Fases 10-14).
2. Sub-tareas de negocio pendientes (TRA, Early Departure Fee, No-Show, Cancelación, medios de pago, reglas contables, XML DIAN, servicio de auditoría).
3. Manejo centralizado de errores (@RestControllerAdvice) - RESUELTO (commit a78843f).
4. [RESUELTO 26/11/2026] Migración `V6_3` aplicada exitosamente para agregar COMMENT faltante en `folios.total_paid` de la BD actual. (Commit: 8252968)

---

## 📅 Sesión: 26/11/2026 - Migración V6_3 exitosa (Victoria Rápida)

**Logros:**
- Migración `V6_3__add_comment_to_total_paid_in_folio.sql` creada y aplicada exitosamente.
- Flyway ejecutó la migración sin errores (schema actualizado a v6.3).
- Spring Boot arrancó correctamente en puerto 9090.
- Commit: `8252968`

**Detalles técnicos:**
- Se agregó COMMENT 'Monto total pagado del folio' a la columna `folios.total_paid`.
- La migración es idempotente (bloque condicional contra INFORMATION_SCHEMA).
- Se respetó la convención de nomenclatura del proyecto (V6_3 en secuencia 6.x).

**Regla de Oro aplicada:**
- Análisis previo antes de crear el archivo.
- Prueba de migración antes de commitear.
- Commits atómicos y separados.

---

## 📅 Sesión: 26/11/2026 - Fase 10: Módulo Auditorio Completada

**Logros:**
- Migración V13 creada y aplicada exitosamente (tabla `auditoriums`).
- Módulo completo creado siguiendo el patrón de `Room`: Entidad, Repository, DTOs, Service y Controller.
- 8 tests unitarios creados y pasando exitosamente (BUILD SUCCESS).
- Commits atómicos y separados para cada archivo, respetando la Regla de Oro.

**Detalles técnicos:**
- Endpoints REST expuestos en `/api/auditoriums`.
- Enum `AuditoriumStatus` con estados: DISPONIBLE, RESERVADO, EN_USO, MANTENIMIENTO.

---

## 📅 Sesión: 26/11/2026 - Fase 10 T4: Reservas de Auditorio + Corrección de estados

**Logros:**
- Migración V18 creada y aplicada (tabla `auditorium_reservations`).
- Migración V19 creada y aplicada (índice `idx_audres_overlap`).
- Entidad `AuditoriumReservation` con máquina de estados (RESERVADA, EN_USO, CANCELADA, COMPLETADA).
- Servicio con validación de solapamiento temporal (strict `<`/`>`) y cálculo de `totalPrice` con BigDecimal (minutos × precio/hora / 60, escala 2, HALF_UP).
- Controlador REST `/api/auditorium-reservations` (GET, POST, PATCH cancel/start/complete).
- Corrección quirúrgica: `complete()` ahora exige estrictamente estado `EN_USO`.
- 6 tests unitarios en `AuditoriumReservationServiceTest` (todos verdes).
- Actualización de `TASKS.md` (Fases 0-10 completadas, T4 cerrada, V18/V19).

**Detalles técnicos:**
- Total de migraciones Flyway: V1 a V19.
- Tests totales: 56 (55 anteriores + 1 nuevo de validación de estados).
- Commit pendiente: `feat(auditorium): implementar reservas de auditorio con validacion de estados`.

---

## 📅 Sesión: 26/11/2026 - Fase 11.5: CRM Core Completada

**Logros:**
- Migración V21 aplicada (tablas: corporate_accounts, guest_profiles, loyalty_tiers, loyalty_accounts, loyalty_transactions).
- Entidades JPA y repositorios CRM Core creados (5 entidades, 5 repos).
- Servicios: CorporateAccountService, GuestProfileService, LoyaltyService.
- Evento FolioClosedEvent y listener @EventListener en LoyaltyService (acumulación de puntos sin acoplamiento).
- Cirugía mínima en FolioService: inyección de ApplicationEventPublisher + closeFolio (publica evento).
- DTOs y controladores REST: CorporateAccountController, GuestProfileController, LoyaltyController.
- 3 tests en LoyaltyServiceTest (acumulación+tier, canje, saldo insuficiente).
- Tests totales: 64 verdes (BUILD SUCCESS).
- Commit: `ebca6d8` — `feat(crm): implementar CRM Core (corporativo, perfil, loyalty, eventos)`.

**Detalles técnicos:**
- Flujo de cierre de folio: único (método `closeFolio` en FolioService). `ReservationService.processCheckOut` e `InvoiceService` no cierran folio.
- Estrategia de puntos: 1 punto por cada 10 unidades monetarias al cerrar folio (vía evento).
- No se modificó la tabla `guests` (corporate_account_id movido a `guest_profiles`).

---

## 📅 Sesión: 26/11/2026 - Fase 11: Restaurante/Bar (en progreso)

**Logros (T1-T11):**
- Migración V20 aplicada (restaurant_products, restaurant_tables, restaurant_orders, order_items).
- Entidades, repositorios, servicios, DTOs, controladores creados.
- Ciclo de vida de órdenes (crear, agregar/quitar ítem, cerrar, cancelar) con BigDecimal.
- Charge to Room (postChargeToRoom) con validación de folio ABIERTO y check-in activo.
- Split bills (calculateSplit) agrupando por assignedGuestId.
- Tests: RestaurantOrderServiceTest (5 tests).
- Commits: `b4f8671` (núcleo) y `bcdc46d` (charge to room + split bills).

**Detalles técnicos:**
- Total de migraciones Flyway: V1 a V21.
- Tests totales: 61 verdes (antes de CRM Core) / 64 verdes (con CRM Core).
- Sin remoto configurado (push pendiente).

---

## 📅 Sesión: 26/11/2026 - Fase 11: Restaurante/Bar Cerrada

**Logros:**
- Migración V20 aplicada (restaurant_products, restaurant_tables, restaurant_orders, order_items).
- Entidades, repositorios, servicios, DTOs y controladores completos.
- RestaurantTableController creado (paridad con RestaurantProductController).
- Tests: RestaurantProductServiceTest (4), RestaurantTableServiceTest (4). Total 76 verdes.
- Charge to Room y Split Bills implementados y commiteados.
- Commits: `b4f8671` (núcleo), `bcdc46d` (charge to room + split bills), `pending` (cierre Fase 11).
- Actualización de TASKS.md (Fase 11 ✅ COMPLETADA) y BITACORA.md.

**Detalles técnicos:**
- Total de migraciones Flyway: V1 a V22.
- Tests totales: 76 verdes (BUILD SUCCESS).
- Sin remoto configurado (push pendiente).

---

## 📅 Sesión: 26/11/2026 - Fase 11.6: CRM Marketing Completada

**Logros:**
- Migración V22 aplicada (communication_logs, campaigns, campaign_recipients).
- Entidades JPA y repositorios CRM Marketing (3 entidades, 3 repos).
- CommunicationService (interfaz) + MockEmailService / MockWhatsAppService / MockSmsService (simulados, @ConditionalOnProperty).
- CampaignService con enrutamiento por canal (Map<String, CommunicationService>) y filtrado por segmento en BD.
- CrmReportService con dashboard (totalGuests, topSpenders, vipCount, revenueBySegment).
- DTOs y controladores REST (CampaignController, CrmReportController).
- Tests: CampaignServiceTest (2), CommunicationServiceTest (2). Total 68 verdes.
- Commit: `pending` — `feat(crm): implementar CRM Marketing (comunicaciones, campañas, reportes)`.

---

## 📅 Sesión: 26/11/2026 - Fase 12: Night Audit Completada

**Logros:**
- Migración V23 aplicada (tabla `night_audit_log`).
- Servicio `NightAuditService` con posteo de cargos de habitación, procesamiento de no-shows (reutilizando `ReservationService.processNoShow`), reseteo de habitaciones (LIMPIEZA → DISPONIBLE), idempotencia y reporte.
- Controlador `NightAuditController` (POST /run, POST /run/{date}, GET /{date}).
- Scheduler `NightAuditSchedulerConfig` (@Scheduled cron 0 0 2 * * *) con guard de idempotencia.
- Repositorios extendidos: `ReservationRepository` (findByStatus, findByStatusAndCheckInDate), `RoomRepository` (findByStatus).
- Tests: NightAuditServiceTest (6 tests). Total 81 verdes (BUILD SUCCESS).
- Commit: `pending` — `feat(nightaudit): implementar night audit (cierre de dia, no-shows, reseteo)`.

**Detalles técnicos:**
- Total de migraciones Flyway: V1 a V23.
- Reconciliación de POS dejada como TODO para Fase 14.
- Sin remoto configurado (push pendiente).
