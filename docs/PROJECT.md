# 🏨 Hotel PMS + CRM - Proyecto Master

> Sistema de Gestión Hotelera (Property Management System) + CRM para hotel boutique de 50 habitaciones con restaurante, bar y auditorio para eventos.
> Última actualización: 23/11/2026

## 🎯 Objetivo del Proyecto

Construir un sistema PMS + CRM profesional, seguro y conforme con la normatividad colombiana para gestionar todas las operaciones de un hotel boutique de 50 habitaciones:

- Gestión de habitaciones y estados (DISPONIBLE, OCUPADA, LIMPIEZA, MANTENIMIENTO)
- Registro de huéspedes (con cumplimiento de TRA y protección a menores ESCNNA)
- Reservas con políticas de cancelación, early departure fee y no-show
- Folios de huéspedes con cargos múltiples (habitación, restaurante, bar, auditorio)
- Pagos nacionales e internacionales (efectivo, tarjetas, PSE, Nequi, Daviplata, divisas)
- Caja y tesorería con control contable NIIF/IFRS (anticipos, pagos parciales, arqueo diario)
- Facturación electrónica (simulación DIAN Colombia - UBL 2.1)
- Log de auditoría completo (solo lectura, retención 5 años)
- Night audit automático (cierre de día)
- Módulo de restaurante/bar con "charge to room" en tiempo real
- Alquiler de auditorio para eventos
- Reportes gerenciales y métricas (ADR, RevPAR, GOPPAR, Ocupación%)

## 🏗️ Stack Tecnológico

### Backend
- **Lenguaje**: Java 21
- **Framework**: Spring Boot 4.1.2
- **Build Tool**: Maven (con wrapper)
- **Base de Datos**: MySQL 9.4 (BD: hotel_pms_boutique, usuario: pms_user)
- **Migraciones**: Flyway
- **ORM**: Spring Data JPA (Hibernate)
- **Seguridad**: Spring Security (pendiente - Fase 9)
- **Testing**: JUnit 5, Spring Boot Test

### Frontend (Fase 13)
- **Framework**: React 18+ con TypeScript
- **Build Tool**: Vite
- **Routing**: React Router
- **State Management**: TanStack Query

### Infraestructura
- **Control de versiones**: Git
- **Agente de codificación**: OpenCode (extensión VS Code)
- **IDE**: Visual Studio Code
- **OS**: Windows 11

## 📂 Estructura del Repositorio hotel-pms/
├── backend/
│   ├── src/main/java/com/hotel/pms/
│   │   ├── model/              # Entidades JPA
│   │   ├── repository/         # Repositorios JPA
│   │   ├── service/            # Lógica de negocio
│   │   ├── controller/         # Endpoints REST
│   │   ├── dto/                # Objetos de transferencia
│   │   └── exception/          # Manejo de errores
│   ├── src/main/resources/
│   │   ├── db/migration/       # Migraciones Flyway
│   │   ├── application.yaml    # Configuración principal
│   │   └── application-local.yml  # Configuración local (gitignored)
│   └── pom.xml
├── frontend/                   # Proyecto React (Fase 13)
├── docs/
│   ├── PROJECT.md              # Este archivo
│   ├── TASKS.md                # Roadmap por fases (Fases 0-14)
│   ├── BUSINESS_RULES.md       # Reglas de negocio oficiales (16 secciones)
│   └── BITACORA.md             # Bitácora de sesiones
├── AGENTS.md                   # Reglas para agentes IA
├── opencode.json               # Configuración de OpenCode
└── ClassDiagram.liveclass      # Diagrama de clases ## 🇨🇴 Normativa Colombiana Obligatoria

El sistema DEBE cumplir con:

1. **DIAN - Facturación Electrónica**: Formato UBL 2.1, firma digital, CUF, CUFE, resolución DIAN. Impuestos: IVA (19%), ICA (variable), Impuesto de Turismo (4% en ciudades turísticas). Ver sección 11 de BUSINESS_RULES.md.

2. **TRA - Tarjeta de Registro de Alojamiento (Ley 2068/2020)**: Registro obligatorio de TODOS los huéspedes (principales y acompañantes) al MinCIT. Ver sección 13 de BUSINESS_RULES.md.

3. **ESCNNA - Protección a Menores (Ley 679/2001, Ley 1336/2009)**: Validación de documentos de autorización para menores. Bloqueo de check-in si faltan documentos. Ver sección 13.3 de BUSINESS_RULES.md.

4. **Ley 1581/2012 - Protección de Datos Personales**: Política de tratamiento de datos y autorización del huésped.

5. **Policía de Turismo**: Reporte de huéspedes nacionales y extranjeros.

## 📊 Módulos del Sistema (Fases 0-14)

| Módulo | Fase | Estado |
|--------|------|--------|
| Habitaciones | Fase 2 | 🔄 En progreso |
| Huéspedes | Fase 3 | ⏳ Pendiente |
| Reservas | Fase 4 | ⏳ Pendiente |
| Folio y Cargos | Fase 5 | ⏳ Pendiente |
| Pagos | Fase 6 | ⏳ Pendiente |
| Caja y Tesorería | Fase 6-B | ⏳ Pendiente |
| Facturación DIAN | Fase 7 | ⏳ Pendiente |
| Log de Auditoría | Fase 8 | ⏳ Pendiente |
| Usuarios | Fase 9 | ⏳ Pendiente |
| Auditorio | Fase 10 | ⏳ Pendiente |
| Restaurante/Bar | Fase 11 | ⏳ Pendiente |
| Night Audit | Fase 12 | ⏳ Pendiente |
| Frontend | Fase 13 | ⏳ Pendiente |
| Integración | Fase 14 | ⏳ Pendiente |

Ver roadmap completo en `docs/TASKS.md`.

## 📏 Convenciones de Código

- **Commits**: `tipo(alcance): descripción en español` (ej: `feat(guest): crear entidad Guest con validación de documentos`)
- **Identificadores**: Clases PascalCase, métodos/variables camelCase, constantes UPPER_SNAKE_CASE
- **Paquetes**: `com.hotel.pms.*`
- **Dinero**: `BigDecimal` en Java, `DECIMAL(12,2)` en MySQL
- **Fechas**: `LocalDate` para fechas, `LocalDateTime` para timestamps (UTC en BD)
- **Regla de Oro**: Intervenciones quirúrgicas y mínimas, análisis de impacto previo, no romper lo que funciona, commits atómicos

## 🔗 Documentos de Referencia

- **Reglas de negocio completas**: `docs/BUSINESS_RULES.md` (16 secciones)
- **Roadmap detallado**: `docs/TASKS.md` (Fases 0-14)
- **Bitácora de sesiones**: `docs/BITACORA.md`
- **Reglas para agentes IA**: `AGENTS.md`

## 👥 Equipo del Proyecto

- **Desarrollador**: Carlos Javier
- **Asistente IA**: Qwen (arquitecta y supervisora)
- **Agente de codificación**: OpenCode (extensión VS Code)

## ⚠️ Notas Importantes

1. Este es un proyecto de **simulación educativa** pero debe comportarse como un sistema real en producción.
2. La facturación electrónica es una **simulación** (no se envía realmente a la DIAN), pero debe cumplir todos los requisitos técnicos.
3. El sistema debe ser **escalable**: aunque empieza con 50 habitaciones, debe poder crecer.
4. La **seguridad** es crítica: datos de huéspedes, pagos y facturación deben estar protegidos.
5. El **log de auditoría** es obligatorio: todas las acciones importantes deben quedar registradas.
