# TASKS.md — Lista de tareas del proyecto

## Fase 0: Preparación del terreno ✅
- [x] Crear repositorio Git
- [x] Instalar y configurar OpenCode en VSCode
- [x] Crear AGENTS.md con reglas del agente
- [x] Crear carpeta docs/ con PROJECT.md y TASKS.md
- [x] Actualizar versiones reales (Java 21 LTS, MySQL 9.4, Spring Boot 4.1.2)

## Fase 1: Backend — Estructura base ⬜
- [x ] Inicializar proyecto Spring Boot (Java 21) ← GENERADO CON SPRING INITIALIZR
- [ ] Configurar MySQL y conexión JDBC
- [ ] Configurar Flyway para migraciones
- [ ] Crear estructura de paquetes (controller, service, repository, model, dto)

## Fase 2: Backend — Módulo Habitaciones ⬜
- [ ] Entidad `Room` y migración Flyway
- [ ] Entidad `Reservation` y migración Flyway
- [ ] CRUD de habitaciones (API REST)
- [ ] Lógica de disponibilidad y reservas

## Fase 3: Backend — Módulo Restaurante ⬜
- [ ] Entidades: `Menu`, `MenuItem`, `Order`, `OrderItem`, `Table`, `MealShift`
- [ ] CRUD y lógica de órdenes por turno (desayuno/almuerzo/cena)

## Fase 4: Backend — Módulo Bar ⬜
- [ ] Entidades: `DrinkMenu`, `DrinkItem`, `BarOrder`, `BarOrderItem`, `HappyHour`
- [ ] CRUD y lógica de órdenes de bebidas (barra y room service)

## Fase 5: Backend — Módulo Auditorio/Eventos ⬜
- [ ] Entidades: `EventHall`, `EventBooking`, `EventPackage`
- [ ] CRUD y lógica de reservaciones

## Fase 6: Backend — Módulo CRM ⬜
- [ ] Entidad `Guest` y historial
- [ ] Lógica de fidelización

## Fase 7: Frontend — Estructura base ⬜
- [ ] Inicializar proyecto React + TypeScript + Vite
- [ ] Configurar React Router y TanStack Query
- [ ] Layout principal y navegación

## Fase 8: Frontend — Módulos ⬜
- [ ] Pantalla de habitaciones y reservas
- [ ] Pantalla de restaurante
- [ ] Pantalla de bar
- [ ] Pantalla de eventos
- [ ] Pantalla de CRM (huéspedes)

## Fase 9: Integración y pruebas ⬜
- [ ] Conectar frontend con backend
- [ ] Pruebas end-to-end
- [ ] Despliegue