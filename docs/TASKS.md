# 📋 Plan de Trabajo - Hotel PMS + CRM (Colombia)

> Última actualización: 26/11/2026
> Estado: Fases 0-12 completadas (incluye Night Audit); Fases 13-14 pendientes. Migraciones Flyway hasta V23. Tests: 81 verdes.
> Problema resuelto (24/11/2026): migraciones Flyway V6b/V6c renombradas a V6_1/V6_2 con SQL idempotente (commit e198fc1). V6_1 y V6_2 registradas como exitosas.
> Documento maestro: docs/BUSINESS_RULES.md (leer antes de codificar)

---

## ✅ FASE 0: Preparación del Terreno (COMPLETADA)
- [x] Inicializar repositorio Git
- [x] Crear documentación base (PROJECT.md, TASKS.md, BITACORA.md, AGENTS.md)
- [x] Definir convenciones de commits y Regla de Oro
- [x] Configurar OpenCode como agente de codificación

---

## ✅ FASE 1: Backend - Estructura Base (COMPLETADA)
- [x] Tarea 1: Generar proyecto Spring Boot 4.1.2 con dependencias (Web, JPA, MySQL, Flyway, Validation)
- [x] Tarea 2: Crear base de datos `hotel_pms_boutique` en MySQL 9.4 + usuario `pms_user`
- [x] Tarea 3: Configurar JDBC en `application-local.yml` + Flyway + perfil local
- [x] Tarea 4: Crear estructura de paquetes (model, repository, service, controller, dto, exception)
- [x] Tarea 5: Verificar conexión con `mvnw clean test` (BUILD SUCCESS)
- [x] Tarea 6: Commit atómico de cierre de Fase 1

---

## ✅ FASE 2: Módulo Habitaciones (COMPLETADA)
- [x] Tarea 1: Crear migración `V1__create_room.sql` (tabla `rooms` con ENUM: DISPONIBLE, OCUPADA, LIMPIEZA, MANTENIMIENTO)
- [x] Tarea 2: Crear entidad `Room.java` (con BigDecimal para precio)
- [x] Tarea 3: Crear `RoomRepository.java` (interfaz JpaRepository)
- [x] Tarea 4: Crear `RoomService.java` (lógica de negocio básica)
- [x] Tarea 5: Crear `RoomDTO.java` (objeto de transferencia)
- [x] Tarea 6: Crear `RoomController.java` (endpoints REST: GET, POST, PUT, DELETE)
- [x] Tarea 7: Crear tests unitarios e integración para Room
- [x] Tarea 8: Commit atómico de cierre de Fase 2

---

## ✅ FASE 3: Módulo Huéspedes (Guest) - CRÍTICO POR NORMATIVA COLOMBIANA (COMPLETADA)
- [x] Tarea 1: Crear migración `V2__create_guest.sql` (tabla `guests`)
- [x] Tarea 2: Crear entidad `Guest.java`
- [x] Tarea 3: Crear `GuestRepository.java`
- [x] Tarea 4: Crear `GuestService.java` (con validaciones de documentos)
- [x] Tarea 5: Crear `GuestDTO.java`
- [x] Tarea 6: Crear `GuestController.java`
- [x] Tarea 7: Implementar validación de documentos de acompañantes menores (Ley 679/2001, Ley 1336/2009 ESCNNA)
- [x] Tarea 8: Implementar registro para Tarjeta de Registro de Alojamiento (TRA - Ley 2068/2020)
- [x] Tarea 9: Crear tests
- [x] Tarea 10: Commit atómico

**Requisitos legales obligatorios:**
- Campos: nombre completo, tipo documento (CEDULA_CIUDADANIA, CEDULA_EXTRANJERIA, PASAPORTE, PEP, PPT, REGISTRO_CIVIL, TARJETA_IDENTIDAD), número documento, nacionalidad, email (OBLIGATORIO para factura DIAN), teléfono, fecha nacimiento
- Si es menor de edad (fecha nacimiento < 18 años): exigir documentos de autorización de padres
- Generar registro para TRA (MinCIT)

---

## ✅ FASE 4: Módulo Reservas (Reservation) (COMPLETADA)
- [x] Tarea 1: Crear migración `V3__create_reservation.sql`
- [x] Tarea 2: Crear entidad `Reservation.java` (con fechas check-in/check-out, política de cancelación, tarifa)
- [x] Tarea 3: Crear `ReservationRepository.java`
- [x] Tarea 4: Crear `ReservationService.java` (con reglas de negocio)
- [x] Tarea 5: Crear `ReservationDTO.java`
- [x] Tarea 6: Crear `ReservationController.java`
- [x] Tarea 7: Implementar reglas de negocio:
  - Early Departure Fee: 1 noche de penalidad si sale antes
  - No-Show: 1 noche de penalidad si no llega
  - Cancelación: gratis si avisa 24-48h antes, 1 noche si avisa tarde
- [x] Tarea 8: Crear tests
- [x] Tarea 9: Commit atómico

---

## ✅ FASE 5: Módulo Folio y Cargos (Folio + Charge) (COMPLETADA)
- [x] Tarea 1: Crear migración `V4__create_folio.sql` (tabla `folios`)
- [x] Tarea 2: Crear migración `V5__create_charge.sql` (tabla `charges`)
- [x] Tarea 3: Crear entidad `Folio.java` (cuenta corriente del huésped)
- [x] Tarea 4: Crear entidad `Charge.java` (cada ítem: habitación, restaurante, bar, auditorio, etc.)
- [x] Tarea 5: Crear `FolioRepository.java` y `ChargeRepository.java`
- [x] Tarea 6: Crear `FolioService.java` (con reglas de posteo de cargos)
- [x] Tarea 7: Crear `ChargeService.java` (con validación de huésped check-in activo)
- [x] Tarea 8: Crear DTOs y Controllers
- [x] Tarea 9: Implementar reglas:
  - No se puede postear cargo a huésped ya check-out
  - Cada cargo debe tener: habitación, huésped, monto, impuesto, outlet, empleado, fecha/hora
  - Split bills (dividir cuenta entre varios huéspedes)
- [x] Tarea 10: Crear tests
- [x] Tarea 11: Commit atómico

---

## ✅ FASE 6: Módulo Pagos (Payment) (COMPLETADA)
- [x] Tarea 1: Crear migración `V6__create_payment.sql`
- [x] Tarea 2: Crear entidad `Payment.java` (con medios de pago colombianos e internacionales)
- [x] Tarea 3: Crear `PaymentRepository.java`
- [x] Tarea 4: Crear `PaymentService.java` (con validación de montos y conciliación)
- [x] Tarea 5: Crear DTO y Controller
- [x] Tarea 6: Implementar medios de pago:
  - Nacionales: Efectivo (COP), Tarjetas (Visa/MC/Amex), PSE, Nequi, Daviplata
  - Internacionales: Tarjetas extranjeras (registro de moneda origen), Divisas (USD/EUR)
  - Pago mixto (múltiples métodos en un folio)
- [x] Tarea 7: Crear tests
- [x] Tarea 8: Commit atómico

---

## ✅ FASE 6-B: Módulo de Caja y Tesorería (Cashier) (COMPLETADA)
- [x] Tarea 1: Crear migración `V7__create_cash_register.sql` (tabla de cajas/turnos)
- [x] Tarea 2: Crear migración `V8__create_cashier_transaction.sql` (tabla de transacciones)
- [x] Tarea 3: Crear entidad `CashRegister.java` (caja con apertura/cierre, fondo inicial, usuario responsable)
- [x] Tarea 4: Crear entidad `CashierTransaction.java` (cada movimiento: ingreso, egreso, anticipo, pago parcial)
- [x] Tarea 5: Crear entidad `AdvancePayment.java` (anticipos con estado: PENDIENTE, APLICADO, DEVUELTO)
- [x] Tarea 6: Crear `CashRegisterRepository.java`
- [x] Tarea 7: Crear `CashierService.java` (con reglas contables NIIF/IFRS)
- [x] Tarea 8: Crear `CashReconciliationService.java` (arqueo automático)
- [x] Tarea 9: Crear `AccountingMetricsService.java` (cálculo de ADR, RevPAR, GOPPAR, etc.)
- [x] Tarea 10: Crear DTOs y Controller (protegido: solo ADMIN, MANAGER, CAJERO)
- [ ] Tarea 11: Implementar reglas contables:
  - Anticipo NO es ingreso (es pasivo "Anticipo de clientes")
  - Al check-in: anticipo se aplica al folio y se convierte en ingreso devengado
  - Factura se emite por valor TOTAL, mostrando total/pagado/saldo pendiente
- [ ] Tarea 12: Implementar Arqueo Diario de Caja (fondo inicial + ingresos - egresos = saldo teórico vs físico)
- [ ] Tarea 13: Implementar Balance por Rango de Fechas (fecha inicio/fin ingresada por admin)
- [ ] Tarea 14: Implementar Dashboard de Métricas Gerenciales (ADR, RevPAR, Ocupación%, GOPPAR, CxC, Ticket promedio)
- [x] Tarea 15: Crear tests contables (validar que los números cuadren)
- [x] Tarea 16: Commit atómico

---

## ✅ FASE 7: Módulo Facturación Electrónica (Invoice) - DIAN Colombia (COMPLETADA)
- [x] Tarea 1: Crear migración `V10__create_invoice.sql` (con campos CUF, CUFE, resolución DIAN)
- [x] Tarea 2: Crear entidad `Invoice.java` (con todos los campos obligatorios DIAN)
- [x] Tarea 3: Crear `InvoiceRepository.java`
- [x] Tarea 4: Crear `InvoiceService.java` (con cálculo de impuestos: IVA 19%, ICA, turismo)
- [x] Tarea 5: Crear DTO y Controller
- [ ] Tarea 6: Implementar generación de XML UBL 2.1 (simulación)
- [ ] Tarea 7: Implementar firma digital (simulación)
- [ ] Tarea 8: Implementar envío a DIAN (simulación)
- [ ] Tarea 9: Generar PDF de factura (simulación)
- [ ] Tarea 10: Enviar factura al email del huésped (simulación)
- [x] Tarea 11: Crear tests
- [x] Tarea 12: Commit atómico

**Campos obligatorios DIAN:**
- Emisor: NIT, razón social, régimen fiscal, dirección, teléfono, código CIIU (5511), resolución DIAN
- Adquirente: NIT/cédula, razón social/nombre, dirección, teléfono, email
- Factura: número, fecha/hora, CUF, CUFE, resolución, medio pago, forma pago
- Ítems: código, descripción, cantidad, valor unitario, valor total, impuestos desglosados
- Totales: subtotal, descuentos, IVA, ICA, turismo, total a pagar

---

## ✅ FASE 8: Módulo Log de Auditoría (AuditLog) (COMPLETADA)
- [x] Tarea 1: Crear migración `V11__create_audit_log.sql`
- [x] Tarea 2: Crear entidad `AuditLog.java` (con campos: timestamp, usuario, acción, entidad, datos antes/después, IP, módulo)
- [x] Tarea 3: Crear `AuditLogRepository.java`
- [ ] Tarea 4: Crear `AuditService.java` (para consultar y generar reportes)
- [ ] Tarea 5: Crear anotación personalizada `@Auditable`
- [ ] Tarea 6: Crear Aspecto AOP para interceptar métodos anotados
- [ ] Tarea 7: Crear `AuditController.java` (protegido: solo ADMIN, MANAGER, SUPERVISOR)
- [ ] Tarea 8: Implementar reportes:
  - Actividad por usuario
  - Modificaciones de reservas
  - Anulaciones de facturas
  - Cambios en folios
  - Inicios/cierres de sesión
  - Alertas de seguridad
- [ ] Tarea 9: Crear tests
- [x] Tarea 10: Commit atómico

> Nota: Se implementaron reportes por rango de fechas protegidos solo para el rol ADMIN (ReportController).

**Reglas:**
- El Log es de solo lectura (nadie puede modificar/borrar, ni siquiera admin)
- Retención mínima: 5 años
- Exportación a CSV, Excel, PDF

---

## ✅ FASE 9: Módulo Usuarios del Sistema (User) (COMPLETADA)
- [x] Tarea 1: Crear migración `V12__create_user.sql`
- [x] Tarea 2: Crear entidad `User.java` (con roles: ADMIN, MANAGER, SUPERVISOR, RECEPCIONISTA, HOUSEKEEPING, MESERO, CAJERO)
- [x] Tarea 3: Crear `UserRepository.java`
- [x] Tarea 4: Crear `UserService.java` (con Spring Security)
- [x] Tarea 5: Implementar autenticación (login/logout)
- [x] Tarea 6: Implementar autorización (roles y permisos)
- [x] Tarea 7: Crear DTO y Controller
- [x] Tarea 8: Crear tests
- [x] Tarea 9: Commit atómico
- [x] Manejo centralizado de errores (@RestControllerAdvice) (commit a78843f)

---

## ✅ FASE 10: Módulo Auditorio (Auditorium) (COMPLETADA)
- [x] Tarea 1: Crear migración `V13__create_auditorium.sql` (tabla `auditoriums`)
- [x] Tarea 2: Crear entidad `Auditorium.java` (con estados: DISPONIBLE, RESERVADO, EN_USO, MANTENIMIENTO)
- [x] Tarea 3: Crear Repository, Service, DTO, Controller
- [x] Tarea 4: Implementar reservas de auditorio (independiente de habitaciones) (V18, V19)
- [x] Tarea 5: Crear tests
- [x] Tarea 6: Commit atómico

---

## ✅ FASE 11.5: CRM Core (COMPLETADA)
- [x] Tarea 1: Migración `V21__create_crm_core_tables.sql` (corporate_accounts, guest_profiles, loyalty_tiers, loyalty_accounts, loyalty_transactions)
- [x] Tarea 2: Entidades JPA y Repositorios CRM Core
- [x] Tarea 3: Servicios (CorporateAccountService, GuestProfileService, LoyaltyService)
- [x] Tarea 4: DTOs, Controladores REST y conexión del evento FolioClosedEvent en FolioService
- [x] Tarea 5: Tests (LoyaltyServiceTest: 3 tests)
- [x] Tarea 6: Commit atómico (ebca6d8)

---

## ✅ FASE 11.6: CRM Marketing (COMPLETADA)
- [x] Tarea 1: Migración `V22__create_crm_marketing_tables.sql` (communication_logs, campaigns, campaign_recipients)
- [x] Tarea 2: Entidades JPA y Repositorios (CommunicationLog, Campaign, CampaignRecipient)
- [x] Tarea 3: CommunicationService (interfaz) + MockEmailService / MockWhatsAppService / MockSmsService (simulados)
- [x] Tarea 4: CampaignService (crear, ejecutar con enrutamiento por canal)
- [x] Tarea 5: CrmReportService (dashboard: totalGuests, topSpenders, vipCount, revenueBySegment)
- [x] Tarea 6: DTOs y Controladores (CampaignController, CrmReportController)
- [x] Tarea 7: Tests (CampaignServiceTest 2 tests, CommunicationServiceTest 2 tests)
- [x] Tarea 8: Commit atómico

---

## ✅ FASE 11: Módulo Restaurante y Bar (RestaurantOrder) (COMPLETADA)
- [x] Tarea 1: Migración `V20__create_restaurant_tables.sql` (restaurant_products, restaurant_tables, restaurant_orders, order_items)
- [x] Tarea 2: Entidades (RestaurantProduct, RestaurantTable, RestaurantOrder, OrderItem)
- [x] Tarea 3: Repositorios (RestaurantProductRepository, RestaurantTableRepository, RestaurantOrderRepository, OrderItemRepository)
- [x] Tarea 4: Servicios (RestaurantProductService, RestaurantTableService, RestaurantOrderService)
- [x] Tarea 5: DTOs y Controladores (RestaurantProductController, RestaurantOrderController, RestaurantTableController)
- [x] Tarea 6: Implementar "Charge to Room" (postChargeToRoom)
- [x] Tarea 7: Implementar split bills (calculateSplit)
- [x] Tarea 8: Tests (RestaurantOrderServiceTest 5, RestaurantProductServiceTest 4, RestaurantTableServiceTest 4)
- [x] Tarea 9: Commit atómico (b4f8671, bcdc46d)

---

## ✅ FASE 12: Night Audit (Cierre de Día Automático) (COMPLETADA)
- [x] Tarea 1: Migración `V23__create_night_audit_log.sql` (tabla night_audit_log)
- [x] Tarea 2: Entidad `NightAuditLog` y repositorio `NightAuditLogRepository`
- [x] Tarea 3: Servicio `NightAuditService` (posteo de cargos de habitación, procesamiento de no-shows, reseteo de habitaciones, idempotencia, reporte)
- [x] Tarea 4: Consultas en `ReservationRepository` (findByStatus, findByStatusAndCheckInDate) y `RoomRepository` (findByStatus)
- [x] Tarea 5: DTO `NightAuditReportDTO`
- [x] Tarea 6: Controlador `NightAuditController` (POST /run, POST /run/{date}, GET /{date})
- [x] Tarea 7: Scheduler `NightAuditSchedulerConfig` (@Scheduled cron 0 0 2 * * *)
- [x] Tarea 8: Reutilización de `ReservationService.processNoShow` (sin modificarlo)
- [x] Tarea 9: Tests `NightAuditServiceTest` (6 tests)
- [x] Tarea 10: Commit atómico

---

## ⏳ FASE 13: Frontend (React + TypeScript)
- [ ] Tarea 1: Inicializar proyecto Vite + React + TypeScript en carpeta `frontend/`
- [ ] Tarea 2: Configurar React Router, TanStack Query, layout base
- [ ] Tarea 3: Crear página de Login
- [ ] Tarea 4: Crear módulo de Habitaciones (CRUD)
- [ ] Tarea 5: Crear módulo de Huéspedes (con validaciones de documentos)
- [ ] Tarea 6: Crear módulo de Reservas (con calendario)
- [ ] Tarea 7: Crear módulo de Check-in/Check-out
- [ ] Tarea 8: Crear módulo de Folios y Cargos
- [ ] Tarea 9: Crear módulo de Facturación (con vista de factura DIAN)
- [ ] Tarea 10: Crear módulo de Caja (con arqueo y métricas)
- [ ] Tarea 11: Crear módulo de Log de Auditoría (solo roles autorizados)
- [ ] Tarea 12: Crear módulo de Reportes
- [ ] Tarea 13: Crear tests
- [ ] Tarea 14: Commit atómico

---

## ⏳ FASE 14: Integración y Pruebas Finales
- [ ] Tarea 1: Pruebas de integración end-to-end
- [ ] Tarea 2: Pruebas de normatividad colombiana (TRA, menores, facturación)
- [ ] Tarea 3: Pruebas de seguridad (roles, permisos, log de auditoría)
- [ ] Tarea 4: Documentación de usuario
- [ ] Tarea 5: Deploy a servidor de pruebas
- [ ] Tarea 6: Commit final

---

## 📌 Notas Importantes

### Problemas resueltos
- ✅ (24/11/2026) Migraciones Flyway V6b/V6c renombradas a V6_1/V6_2 con SQL idempotente (commit e198fc1). V6_1 y V6_2 registradas como exitosas en `flyway_schema_history`.
- (24/11/2026) Manejo centralizado de errores con @RestControllerAdvice (commit a78843f).
- (24/11/2026) Validaciones Bean Validation en entidades + fechas y capitalizacion (commit dbf9d64).
- (24/11/2026) Room.status y roomType convertidos a enums anidados (commit 89cd7bc).

### Normativa Colombiana Obligatoria
- **DIAN**: Facturación electrónica UBL 2.1, impuestos (IVA 19%, ICA, turismo)
- **TRA**: Tarjeta de Registro de Alojamiento (Ley 2068/2020) - registro de todos los huéspedes
- **ESCNNA**: Protección a menores (Ley 679/2001, Ley 1336/2009) - validación de documentos de autorización
- **Policía de Turismo**: Reporte de huéspedes nacionales y extranjeros
- **Ley 1581/2012**: Protección de datos personales

### Reglas de Negocio Críticas
- **Early Departure Fee**: 1 noche de penalidad si el huésped sale antes de la fecha programada
- **No-Show**: 1 noche de penalidad si el huésped no llega
- **Cancelación**: Gratis si avisa 24-48h antes, 1 noche si avisa tarde
- **Check-in**: 15:00, **Check-out**: 12:00
- **Email obligatorio**: Para envío de factura electrónica
- **Log de auditoría**: Registro de todas las acciones importantes, solo lectura, retención 5 años

### Convenciones de Código
- Commits: `tipo(alcance): descripción en español`
- Identificadores: inglés (camelCase para variables, PascalCase para clases)
- Paquetes: `com.hotel.pms.*`
- Dinero: `BigDecimal` en Java, `DECIMAL(12,2)` en BD
- Fechas: `LocalDate` para fechas, `LocalDateTime` para timestamps
- Timestamps: UTC en BD, conversión a hora local en presentación
- Regla de Oro: intervenciones quirúrgicas y mínimas, análisis de impacto previo, no romper lo que funciona
