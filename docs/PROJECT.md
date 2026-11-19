# PROJECT.md — Hotel PMS + CRM

## ¿Qué es este proyecto?
Sistema de gestión hotelera (PMS) y relación con clientes (CRM) para un hotel boutique de 50 habitaciones, con restaurante, bar y auditorio para eventos.

## Módulos principales
1. **Habitaciones (PMS)**: Check-in, check-out, reservas, disponibilidad, tarifas.
2. **Restaurante**: Menú de comidas, órdenes, mesas, turnos (desayuno/almuerzo/cena), cuentas.
3. **Bar**: Carta de bebidas, coctelería, happy hour, consumo en barra y room service de bebidas.
4. **Auditorio/Eventos**: Reservación de salones, paquetes de eventos, catering.
5. **CRM**: Gestión de huéspedes, historial, fidelización, marketing.

## Stack tecnológico
- **Backend**: Java 21 LTS + Spring Boot 4.1.2 + Spring Data JPA + Flyway + MySQL 9.4
- **Frontend**: React 19 + TypeScript + Vite + TanStack Query + React Router
- **Arquitectura**: REST API (controller → service → repository)
- **Build tool**: Maven 3.9.9

## Reglas de negocio clave
- Dinero siempre en `BigDecimal` (Java) / `DECIMAL(12,2)` (MySQL).
- Fechas de estadía/evento en `LocalDate`. Timestamps en UTC.
- DTOs para la API; las entidades JPA nunca se exponen directamente.
- Errores centralizados con `@RestControllerAdvice`.
- Todo endpoint nuevo debe tener test y documentación OpenAPI.

## Estructura del repositorio
hotel-pms/
├── AGENTS.md              ← Reglas del agente IA
├── opencode.json          ← Configuración de OpenCode
├── ClassDiagram.liveclass ← Diagrama de clases
├── docs/
│   ├── PROJECT.md         ← Este archivo
│   └── TASKS.md           ← Lista de tareas
├── backend/               ← Proyecto Spring Boot (Java)
│   ├── pom.xml            ← Dependencias Maven
│   └── src/               ← Código fuente Java
└── (próximamente: frontend/)  ← Proyecto React (Fase 7)

## ⚠️ Nota sobre versiones
- **Backend**: Desarrollado con Java 21 LTS (compatible con JDK 24 instalado en la máquina de desarrollo).
- **Base de datos**: MySQL 9.4 (non-LTS). Al llevar a producción, evaluar migración a MySQL 8.4 LTS.
- **Spring Boot**: 4.1.2 (versión estable más reciente disponible en Spring Initializr).