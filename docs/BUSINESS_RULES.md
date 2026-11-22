# 📜 Reglas de Negocio del Hotel Boutique (PMS + CRM)

> Este documento es la fuente oficial de las reglas de negocio.
> Ninguna línea de código puede contradecir lo aquí escrito.
> Última actualización: 22/11/2026

## 1. Horarios Estándar
- Check-in: 15:00 (3:00 PM)
- Check-out: 12:00 (12:00 PM)
- Early check-in (antes de las 15:00): sujeto a disponibilidad, puede tener cargo
- Late check-out (después de las 12:00): se cobra por hora o medio día

## 2. Estados de Habitación (ENUM)
- DISPONIBLE: Lista para asignar a un huésped
- OCUPADA: Tiene un huésped dentro
- LIMPIEZA: El huésped salió, personal de housekeeping la está arreglando
- MANTENIMIENTO: Reparación o adecuación (puede durar días o semanas)

## 3. Early Departure Fee (Salida Anticipada)
- Si el huésped hace check-out antes de la fecha programada, se aplica una penalidad.
- Regla base: 1 noche completa + impuestos, si la salida es el mismo día del check-in.
- Regla general: 1 noche de penalidad por cada 2 noches no usadas (configurable por tarifa).
- La penalidad NO aplica si el huésped avisa con 24 horas de anticipación (depende del tipo de tarifa).
- Las tarifas prepagadas no reembolsables no generan devolución.

## 4. No-Show (Huésped que no llega)
- Se cobra la primera noche + impuestos como penalidad.
- El night audit procesa automáticamente los no-shows al cierre del día.
- Las tarifas prepagadas no reembolsables pierden el monto completo.

## 5. Cancelación
- Más de 24-48 horas antes de la llegada: gratis (tarifas flexibles).
- Dentro de las 24-48 horas: 1 noche + impuestos.
- Después de las 18:00 del día de llegada: se considera No-Show.

## 6. El Folio (Cuenta Corriente del Huésped)
- Cada huésped tiene un folio que acumula TODOS sus cargos.
- Cada cargo DEBE tener:
  1. Número de habitación
  2. Nombre del huésped
  3. Número de cuenta/bill
  4. Ítems, monto e impuestos
  5. Fecha y hora
  6. Outlet (ROOM, RESTAURANT, BAR, MINIBAR, LAUNDRY, SPA, AUDITORIUM)
  7. Referencia del empleado que postea
- No se puede postear un cargo después del check-out del huésped.

## 7. Cargos de Restaurante y Bar
- Se cargan al folio del huésped en tiempo real ("Charge to Room").
- Se debe verificar que el huésped esté check-in activo antes de postear.
- El tax de alimentos/bebidas puede ser diferente al tax de habitación.
- Se permiten split bills (dividir cuenta entre varios huéspedes).

## 8. Night Audit (Cierre de Día)
- Se ejecuta automáticamente entre 00:00 y 06:00.
- Postea el cargo de habitación a TODOS los huéspedes in-house.
- Postea impuestos de habitación y servicio.
- Reconcilia cargos de POS con folios.
- Procesa no-shows y late cancellations.
- Avanza la fecha del sistema.
- Resetea estados de habitaciones para housekeeping.

## 9. Auditorio (Alquiler para Eventos)
- Se gestiona como un "recurso" independiente de las habitaciones.
- Tiene sus propios horarios, tarifas y estados (DISPONIBLE, RESERVADO, EN_USO, MANTENIMIENTO).
- Los cargos de auditorio van al folio del cliente que lo contrató.

## 10. Tipos de Habitación (Room Type)
- INDIVIDUAL: 1 persona
- DOBLE: 2 personas
- SUITE: 2-4 personas, más lujosa
- FAMILIAR: 4+ personas
---

## 16. Módulo de Caja y Tesorería (Cashier)

> Este módulo es el corazón financiero del hotel. Controla TODO el dinero que entra y sale, con trazabilidad contable completa.

### 16.1 Conceptos Contables Fundamentales

El sistema debe manejar correctamente estos conceptos según normas NIIF/IFRS:

| Concepto | Definición | Ejemplo en el hotel |
|----------|-----------|---------------------|
| **Ingresos Devengados** | Dinero ganado por servicio YA prestado | Huésped que ya se hospedó 3 noches |
| **Ingresos Diferidos (Anticipos)** | Dinero recibido pero servicio AÚN NO prestado | Depósito de reserva para próxima semana |
| **Cuentas por Cobrar (CxC)** | Servicio YA prestado pero AÚN NO pagado | Huésped que salió y debe $500.000 |
| **Cuentas por Pagar (CxP)** | Deudas del hotel con proveedores | Lo que le debes al proveedor de licores |

### 16.2 Tipos de Transacciones de Caja

El sistema debe soportar estas transacciones:

1. **Anticipo de reserva**: Pago parcial al reservar (ej. 50% del total)
2. **Pago al check-in**: Liquidación del saldo pendiente
3. **Pago parcial en estancia**: Huésped paga parte de su cuenta durante la estadía
4. **Pago total al check-out**: Liquidación final del folio
5. **Devolución de anticipo**: Huésped cancela reserva y se le devuelve el dinero
6. **Ajuste de caja**: Corrección de errores (requiere autorización de gerente)
7. **Apertura de caja**: Inicio de turno del cajero con fondo inicial
8. **Cierre de caja**: Fin de turno con arqueo

### 16.3 Reglas de Negocio para Anticipos y Pagos Parciales

1. **Un anticipo NO es ingreso**: Se registra como PASIVO ("Anticipo de clientes") hasta que el huésped se hospede.
2. **Al hacer check-in**: El anticipo se "aplica" al folio y se convierte en ingreso devengado.
3. **Pagos parciales**: Se registran contra el folio, reduciendo el saldo pendiente.
4. **Facturación**: La factura electrónica se emite por el VALOR TOTAL del servicio, independientemente de si se pagó total o parcialmente.
5. **Saldo en la factura**: Debe mostrar claramente:
   - Total a pagar
   - Total pagado (anticipos + pagos parciales)
   - Saldo pendiente (cuenta por cobrar)
6. **Devoluciones**: Si un huésped cancela, se genera Nota Crédito y se registra la devolución en caja.

### 16.4 Arqueo Diario de Caja

Cada cierre de turno debe generar un reporte con:

1. **Fondo inicial**: Billetes que había al abrir la caja (ej. $200.000 en denominaciones pequeñas)
2. **Ingresos del día**: Suma de todos los pagos recibidos, desglosados por método de pago
3. **Egresos del día**: Devoluciones y gastos menores autorizados
4. **Saldo teórico**: Fondo inicial + Ingresos - Egresos
5. **Saldo físico**: Lo que REALMENTE hay al contar billetes
6. **Diferencia**: Saldo teórico - Saldo físico (faltante o sobrante)
7. **Observaciones**: Explicación de diferencias (requiere autorización de gerente si es mayor a $50.000)

### 16.5 Balances por Rango de Fechas

El administrador debe poder ingresar:
- Fecha de inicio
- Fecha de fin

Y el sistema debe generar:

1. **Total ingresos por método de pago**:
   - Efectivo (COP)
   - Tarjetas nacionales (Visa, Mastercard, Amex)
   - Tarjetas internacionales (con moneda de origen y TRM)
   - PSE / Transferencias
   - Nequi / Daviplata
   - Divisas (USD, EUR)

2. **Total cuentas por cobrar al final del período**

3. **Total anticipos recibidos (aún no aplicados)**

4. **Total devoluciones realizadas**

5. **Comparativo vs período anterior** (crecimiento o disminución %)

6. **Gráficas de tendencia** (ingresos diarios, semanales, mensuales)

### 16.6 Métricas Gerenciales de Hotel (KPIs)

El sistema debe calcular y mostrar estas métricas en un dashboard:

| Métrica | Fórmula | Interpretación |
|---------|---------|----------------|
| **ADR** (Average Daily Rate) | Ingreso habitaciones ÷ Habitaciones vendidas | Precio promedio por noche |
| **RevPAR** (Revenue Per Available Room) | Ingreso total habitaciones ÷ Habitaciones disponibles | Rentabilidad real del inventario |
| **Ocupación %** | (Habitaciones vendidas ÷ Total habitaciones) × 100 | Uso de la capacidad |
| **GOPPAR** (Gross Operating Profit Per Available Room) | Utilidad operativa ÷ Habitaciones disponibles | Rentabilidad operativa |
| **Tasa de Cuentas por Cobrar** | (CxC ÷ Ingresos totales) × 100 | Qué tan bien cobramos |
| **Tiempo promedio de cobro** | CxC ÷ Ingresos diarios promedio | Cuántos días tardamos en cobrar |
| **Ticket promedio** | Ingresos totales ÷ Número de transacciones | Valor promedio por transacción |
| **Tasa de cancelación** | (Reservas canceladas ÷ Total reservas) × 100 | Calidad de las reservas |

### 16.7 Reglas de Seguridad y Control

1. **Apertura de caja**: Solo usuarios con rol CAJERO, RECEPCIONISTA o superior pueden abrir caja.
2. **Cierre de caja**: Requiere conteo físico y firma digital del responsable.
3. **Ajustes de caja**: Solo GERENTE o ADMINISTRADOR pueden autorizar ajustes mayores a $50.000.
4. **Devoluciones**: Requieren autorización de SUPERVISOR o superior.
5. **El Log de Auditoría** registra TODAS las transacciones de caja sin excepción.
6. **Los reportes de caja** solo son accesibles para roles ADMIN, MANAGER, SUPERVISOR, CAJERO (solo su propio turno).

### 16.8 Integración con Otros Módulos

- **Módulo de Reservas**: Al crear reserva con anticipo, se registra transacción en caja.
- **Módulo de Folios**: Cada pago parcial se registra en caja y actualiza el saldo del folio.
- **Módulo de Facturación**: La factura muestra total, pagado y saldo pendiente.
- **Módulo de Log de Auditoría**: Cada transacción de caja queda registrada.
- **Módulo de Usuarios**: Control de roles y permisos para operaciones de caja.

---
