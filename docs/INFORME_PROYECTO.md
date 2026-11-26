# 📊 Informe de Estado del Proyecto — Hotel PMS + CRM

> Generado por análisis del repositorio `hotel-pms`. Fecha de referencia: 22/11/2026.
> Fuentes: `pom.xml`, `application.yaml`, `application-local.yml`, `docs/*`, código fuente Java.

---

## 1. Resumen Ejecutivo

Sistema **PMS + CRM para hotel boutique de 50 habitaciones** (restaurante, bar, auditorio) con cumplimiento de normativa colombiana (DIAN, TRA, ESCNNA, Ley 1581/2012). Es un proyecto de simulación educativa que debe comportarse como producción.

Estado actual: **Fase 2 (Habitaciones) cerrada** y **Fase 3 (Huéspedes) en progreso** (migración V2 + entidad `Guest` + `GuestRepository` creados). No existe frontend. Backend compila y los tests pasan (`mvnw test` → BUILD SUCCESS, 2 migraciones Flyway aplicadas, 2 repositorios JPA detectados).

---

## 2. Stack Tecnológico

### Backend
- **Lenguaje**: Java 21 (LTS) — JDK 24 instalado en la máquina, ejecuta código Java 21.
- **Framework**: Spring Boot 4.1.2 (`spring-boot-starter-parent`).
- **Build**: Maven (wrapper `mvnw`/`mvnw.cmd`).
- **BD**: MySQL 9.4 (instalado) — BD `hotel_pms_boutique`, usuario `pms_user`. `application-local.yml` (gitignored) contiene credenciales.
- **ORM**: Spring Data JPA / Hibernate 7.4.13 (dialecto MySQL).
- **Migraciones**: Flyway (`flyway-mysql`), `baseline-on-migrate: true`, `ddl-auto: validate`.
- **Validación**: Bean Validation (starter-webmvc + starter-validation).
- **Seguridad**: NO implementada aún (Fase 9).
- **Testing**: JUnit 5, Mockito, Spring Boot Test.

### Frontend
- **No existe carpeta `frontend/`**. Planificada: React 18+ + TypeScript + Vite + React Router + TanStack Query (Fase 13).

### Infraestructura
- Git (rama `master`), OpenCode (agente), VS Code, Windows 11.

---

## 3. Arquitectura

Patrón: **controller → service → repository**. Lógica de negocio solo en services. Entidades JPA nunca expuestas directamente (DTOs en API).

### Paquetes (`com.hotel.pms.*`)
| Paquete | Estado |
|---|---|
| `model` | `Room`, `Guest` (con enums internos `DocumentType`, `AuthorizationType`) |
| `repository` | `RoomRepository`, `GuestRepository` (JpaRepository) |
| `service` | `RoomService` (CRUD básico) |
| `controller` | `RoomController` (REST `/api/rooms`) |
| `dto` | `RoomRequestDTO` (Bean Validation), `RoomResponseDTO` |
| `exception` | Vacío (solo `.gitkeep`) — sin `@RestControllerAdvice` aún |

### Entidades y tablas
- **Room** → tabla `rooms` (V1): `id`, `room_number` (unique), `room_type`, `floor`, `capacity`, `price_per_night` DECIMAL(12,2), `status` ENUM (DISPONIBLE, OCUPADA, LIMPIEZA, MANTENIMIENTO), `description`, timestamps.
- **Guest** → tabla `guests` (V2): documento (7 tipos), nombre, nacionalidad, email (obligatorio, unique), teléfono, fecha nacimiento, `is_minor`, datos de acompañante adulto, tipo de autorización, URL de autorización notariada, timestamps. Validación de menor de edad calculada en entidad (`updateMinorStatus()`).

### Endpoints expuestos
- `GET/POST /api/rooms`, `GET/PUT/DELETE /api/rooms/{id}` (con validación `@Valid` en request).

### Tests
- `PmsApplicationTests` (context loads, requiere MySQL local).
- `RoomServiceTest` (10 tests unitarios con Mockito, todos verdes).

---

## 4. Reglas de Negocio (resumen)

Fuente oficial: `docs/BUSINESS_RULES.md` (16 secciones). Destacados:

- **Horarios**: check-in 15:00, check-out 12:00.
- **Estados de habitación**: DISPONIBLE, OCUPADA, LIMPIEZA, MANTENIMIENTO.
- **Early Departure Fee**: 1 noche + impuestos si sale antes; no aplica con 24h de aviso (según tarifa).
- **No-Show**: primera noche + impuestos (procesado por night audit).
- **Cancelación**: gratis >24-48h; 1 noche dentro de 24-48h; no-show después de las 18:00 del día de llegada.
- **Folio**: acumula todos los cargos (habitación, restaurante, bar, auditorio, etc.); no se postea cargo tras check-out.
- **Anticipos**: NO son ingresos (pasivo "Anticipo de clientes"); se aplican al folio en check-in.
- **Facturación**: por valor total, mostrando total/pagado/saldo pendiente.
- **Arqueo de caja**: fondo inicial + ingresos − egresos = saldo teórico vs físico; diferencia > $50.000 requiere autorización de gerente.
- **KPIs**: ADR, RevPAR, Ocupación %, GOPPAR, tasa de CxC, ticket promedio, tasa de cancelación.
- **Roles**: ADMIN, MANAGER, SUPERVISOR, RECEPCIONISTA, CAJERO, HOUSEKEEPING, MESERO.
- **Auditoría**: log de solo lectura, retención 5 años (solo ADMIN/MANAGER/SUPERVISOR consultan).

### Normativa colombiana obligatoria
- **DIAN**: facturación electrónica UBL 2.1, CUF/CUFE, resolución DIAN, IVA 19%, ICA, impuesto de turismo 4%.
- **TRA** (Ley 2068/2020): registro de todos los huéspedes.
- **ESCNNA** (Ley 679/2001, 1336/2009): validación de autorización para menores; bloqueo de check-in si falta.
- **Ley 1581/2012**: protección de datos personales.
- **Policía de Turismo**: reporte de huéspedes nacionales/extranjeros.

### Validación de documentos (Guest)
Tipos: `CEDULA_CIUDADANIA`, `TARJETA_IDENTIDAD`, `REGISTRO_CIVIL`, `CEDULA_EXTRANJERIA`, `PASAPORTE`, `PEP`, `PPT`. Si es menor (<18): exigir `adultCompanionName` + documento, `authorizationType` (CON_AMBOS_PADRES, CON_UN_PADRE, CON_TERCERO) y, si es con un padre o tercero, `authorizationDocumentUrl` (PDF). Email obligatorio (NOT NULL) para factura DIAN.

---

## 5. Estado de Módulos

| Módulo | Fase | Estado |
|---|---|---|
| Preparación / Estructura base | 0–1 | ✅ Completa |
| Habitaciones | 2 | ✅ Completa (migración, entidad, repo, service, DTOs, controller, tests) |
| Huéspedes | 3 | 🔄 En progreso (migración V2 + entidad + repo listos; faltan service, DTOs, controller, validaciones, tests) |
| Reservas | 4 | ⏳ Pendiente |
| Folio y Cargos | 5 | ⏳ Pendiente |
| Pagos | 6 | ⏳ Pendiente |
| Caja y Tesorería | 6-B | ⏳ Pendiente |
| Facturación DIAN | 7 | ⏳ Pendiente |
| Log de Auditoría | 8 | ⏳ Pendiente |
| Usuarios / Seguridad | 9 | ⏳ Pendiente |
| Auditorio | 10 | ⏳ Pendiente |
| Restaurante / Bar | 11 | ⏳ Pendiente |
| Night Audit | 12 | ⏳ Pendiente |
| Frontend | 13 | ⏳ Pendiente (sin carpeta) |
| Integración | 14 | ⏳ Pendiente |

> Nota: `docs/TASKS.md` figura Fase 2 como "en progreso", pero el código y los commits (`0e0760e`, `a7fc259`) confirman que la Fase 2 está cerrada y la Fase 3 iniciada. El checkpoint de `docs/BITACORA.md` (2026-11-23) refleja el estado real.

---

## 6. Próximos Pasos

1. Completar **Fase 3 (Huéspedes)**: `GuestService` (con validaciones de documentos y menor de edad), `GuestRequestDTO`/`GuestResponseDTO`, `GuestController`, tests unitarios/integración, commit atómico.
2. Iniciar **Fase 4 (Reservas)**: migración V3, entidad, repo, service con reglas (early departure, no-show, cancelación), DTOs, controller, tests.
3. Agregar manejo de errores centralizado (`@RestControllerAdvice`) y excepciones de dominio (actualmente se lanza `RuntimeException`).
4. Implementar seguridad (Fase 9) antes de exponer endpoints sensibles.
5. Crear carpeta `frontend/` (Fase 13) cuando el backend esté estable.

---

## 7. Observaciones / Riesgos

- `exception` package vacío: errores se lanzan como `RuntimeException` sin mapeo HTTP centralizado.
- `Room.status` y `Room.roomType` son `String` (no enums) en la entidad, aunque la BD usa ENUM; inconsistencia menor, sin validación en dominio.
- `createdAt`/`updatedAt` no se populan automáticamente (sin `@PrePersist`/`@PreUpdate` ni auditoría JPA).
- Tests de integración (`PmsApplicationTests`) requieren MySQL local levantado; en CI sin BD fallarán.
- `docs/TASKS.md` desactualizado respecto al estado real del código (ver nota en sección 5).
- Frontend inexistente: todo el trabajo de UI queda por hacer (Fase 13).
- Seguridad no implementada: endpoints abiertos (riesgo alto para producción).

---

*Informe generado a partir del estado real del repositorio. No modifica código ni migraciones.*