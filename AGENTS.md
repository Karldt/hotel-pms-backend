# AGENTS.md — PMS + CRM Hotel (50 hab · Restaurante · Auditorio)

## Contexto
- Backend: Java 21 LTS, Spring Boot 4.x, Spring Data JPA, Flyway, MySQL 8.4 LTS.
- Frontend: React 19 + TypeScript + Vite, TanStack Query, React Router.
- Arquitectura: controller → service → repository. Lógica de negocio SOLO en services.
- Docs y commits en español; identificadores de código en inglés.

## ⚠️ REGLA DE ORO — CIRUGÍA, NO DEMOLICIÓN
Toda intervención debe ser QUIRÚRGICA Y MÍNIMA. Lo que funciona NO se toca.
Antes de editar cualquier archivo:
1. LEE el archivo completo y su contexto (quién lo llama, qué dependencias tiene).
2. ANÁLISIS DE IMPACTO obligatorio: lista archivos afectados, contratos de API,
   tablas/esquema de BD, tests existentes y posibles efectos secundarios.
3. PLANIFICA: describe el cambio exacto y ESPERA aprobación explícita antes de ejecutar.
4. DIFF MÍNIMO: solo las líneas necesarias. Prohibido reformatear archivos completos,
   renombrar en masa, "mejorar" código no solicitado o subir dependencias sin orden.
5. UNA TAREA = UN OBJETIVO. Si detectas otro problema, REPÓRTALO; no lo arregles.

## Prohibiciones absolutas
- Borrar o reescribir código funcional sin aprobación explícita.
- Borrar, desactivar o saltar tests para que el build pase.
- Editar migraciones Flyway ya aplicadas (solo migraciones nuevas y aditivas).
- Cambios destructivos en BD (DROP, ALTER con pérdida de datos) sin aprobación + respaldo.
- Secretos en el repo: usar variables de entorno o application-local.yml (gitignored).
- git push --force, reset --hard, o commits que mezclen tareas distintas.

## Convenciones innegociables
- Dinero: BigDecimal (Java) / DECIMAL(12,2) (MySQL). NUNCA double/float.
- Fechas de estadía/evento: LocalDate. Timestamps en UTC.
- Bean Validation en DTOs; las entidades JAMÁS se exponen directamente en la API.
- Errores centralizados con @RestControllerAdvice.
- Todo endpoint nuevo: documentado (OpenAPI) y con test.

## Definición de HECHO (cada tarea)
1. Compila: `mvn -q verify` / `npm run build`.
2. Tests existentes + nuevos en verde: `mvn test` / `npm test`.
3. Reporte final: qué archivos tocó, por qué, riesgos y cómo probarlo.
4. Commit atómico en rama propia: `tipo(alcance): descripción`.

## Si hay duda
DETENTE y pregunta. Es más barato preguntar que reconstruir.

---

## 🇨🇴 Reglas Específicas de Validación Colombiana (CRÍTICAS)

> Estas reglas son OBLIGATORIAS. Ningún código puede violarlas.

### 1. Validación de Documentos de Identidad

Cuando se cree o modifique un huésped (`Guest`), el sistema DEBE validar:

#### Tipos de documento aceptados (ENUM):
- `CEDULA_CIUDADANIA` (colombianos mayores de 18)
- `TARJETA_IDENTIDAD` (colombianos 14-17 años)
- `REGISTRO_CIVIL` (colombianos menores de 14)
- `CEDULA_EXTRANJERIA` (extranjeros residentes)
- `PASAPORTE` (extranjeros no residentes)
- `PEP` (Permiso Especial de Permanencia)
- `PPT` (Permiso por Protección Temporal)

#### Validación de menor de edad:
- Si `fechaNacimiento` indica que el huésped tiene < 18 años:
  - EXIGIR campo `acompanianteAdulto` (nombre y documento)
  - EXIGIR campo `tipoAutorizacion` (CON_AMBOS_PADRES, CON_UN_PADRE, CON_TERCERO)
  - Si es CON_UN_PADRE o CON_TERCERO: EXIGIR campo `autorizacionNotariadaUrl` (archivo PDF)
  - Si NO se cumplen estos requisitos → BLOQUEAR check-in y mostrar alerta roja

### 2. Validación de Email (Obligatorio para Factura DIAN)

- El campo `email` en `Guest` es OBLIGATORIO (NOT NULL)
- Validar formato: debe contener `@` y dominio válido
- Sin email válido → NO permitir check-in

### 3. Validación de Facturación Electrónica (Simulación DIAN)

Cuando se genere una factura (`Invoice`):

#### Campos obligatorios del emisor (hotel):
- NIT con dígito de verificación
- Razón social
- Régimen fiscal (Responsable de IVA)
- Código CIIU: 5511 (Hoteles)
- Resolución DIAN vigente (con rango desde/hasta)

#### Campos obligatorios del adquirente (huésped):
- NIT o cédula
- Nombre o razón social
- Dirección
- Teléfono
- Email (para envío)

#### Cálculo de impuestos:
- IVA: 19% sobre base gravable
- ICA: 9.68‰ (Bogotá) - configurable por municipio
- Impuesto de Turismo: 4% (solo ciudades turísticas) - configurable

#### Validaciones antes de emitir:
1. Verificar que el huésped tenga NIT/cédula válido
2. Verificar que la resolución DIAN tenga numeración disponible
3. Calcular correctamente todos los impuestos
4. Generar CUF y CUFE (hash SHA-384)
5. "Firmar" digitalmente (simulación)
6. "Enviar" a DIAN (simulación)
7. Guardar XML firmado
8. "Enviar" al email del huésped (simulación)

### 4. Reglas de Negocio para Reservas y Estancias

#### Early Departure Fee:
- Si el huésped hace check-out antes de la fecha programada:
  - Calcular noches no usadas
  - Aplicar penalidad: 1 noche completa + IVA
  - Registrar en el folio como cargo "Early Departure Fee"

#### No-Show:
- Si el huésped no llega en la fecha de check-in:
  - Marcar reserva como NO_SHOW
  - Cobrar 1 noche + IVA como penalidad
  - Liberar la habitación para venta

#### Cancelación:
- Más de 48h antes: sin cargo
- Entre 24-48h antes: 1 noche + IVA
- Menos de 24h o mismo día: 1 noche + IVA (o total si es tarifa no reembolsable)

### 5. Reglas de Caja y Tesorería

#### Anticipos:
- NO son ingresos (son pasivos: "Anticipo de clientes")
- Al hacer check-in: se aplican al folio y se convierten en ingreso devengado
- Si se cancela la reserva: se devuelven (con autorización de gerente)

#### Pagos Parciales:
- Se registran contra el folio
- Reducen el saldo pendiente
- La factura se emite por el VALOR TOTAL (no por lo pagado)

#### Arqueo de Caja:
- Cada cierre de turno debe generar reporte con:
  - Fondo inicial
  - Ingresos del día (desglosados por método de pago)
  - Egresos del día
  - Saldo teórico vs saldo físico
  - Diferencia (faltante o sobrante)
- Si la diferencia es > $50.000 → requiere autorización de gerente

### 6. Log de Auditoría (Obligatorio)

TODAS estas acciones DEBEN registrarse en el log:

- Check-in y check-out de huéspedes
- Creación, modificación y cancelación de reservas
- Cambios de estado de habitaciones
- Cargos y descargos en folios
- Generación y anulación de facturas
- Pagos y devoluciones
- Inicios y cierres de sesión
- Cambios en configuraciones críticas

Cada registro debe incluir:
- Timestamp (UTC)
- Usuario que realizó la acción
- Tipo de acción (CREATE, UPDATE, DELETE, etc.)
- Entidad afectada y su ID
- Datos antes y después del cambio (JSON)
- Dirección IP (opcional)
- Módulo (Front Desk, Restaurant, etc.)

### 7. Roles y Permisos

El sistema debe tener estos roles:

- **ADMIN**: Acceso total, puede modificar configuraciones críticas
- **MANAGER (Gerente)**: Puede autorizar ajustes de caja > $50.000, ver reportes gerenciales
- **SUPERVISOR**: Puede autorizar devoluciones, ver log de auditoría
- **RECEPCIONISTA**: Check-in/out, crear reservas, cobrar
- **CAJERO**: Operaciones de caja (apertura, cierre, arqueo)
- **HOUSEKEEPING**: Cambiar estado de habitaciones
- **MESERO**: Crear pedidos de restaurante/bar, charge to room

#### Restricciones:
- Solo ADMIN, MANAGER, SUPERVISOR pueden ver el log de auditoría completo
- Solo ADMIN puede modificar configuraciones de impuestos y resolución DIAN
- Solo GERENTE puede autorizar ajustes de caja > $50.000
- El log de auditoría es de SOLO LECTURA (nadie puede modificar/borrar registros)

---

## ⚠️ Reglas de Comportamiento para OpenCode

> Estas reglas son para el agente de codificación (OpenCode). Deben seguirse SIEMPRE.

### 1. Antes de Codificar
- LEER el archivo `docs/BUSINESS_RULES.md` completo
- LEER el archivo `docs/TASKS.md` para saber en qué fase estamos
- Identificar qué tarea específica se va a realizar
- Hacer análisis de impacto: ¿qué archivos se van a tocar? ¿qué se puede romper?

### 2. Durante la Codificación
- Crear SOLO los archivos necesarios para la tarea actual
- NO modificar archivos que no estén relacionados con la tarea
- Usar los tipos de datos correctos (BigDecimal para dinero, LocalDate para fechas)
- Seguir las convenciones de código (camelCase, PascalCase, etc.)
- Agregar comentarios solo cuando sea necesario (código auto-explicativo es mejor)

### 3. Después de Codificar
- Verificar que el código compile: `mvnw clean compile`
- Verificar que los tests pasen: `mvnw clean test`
- NO ejecutar `spring-boot:run` sin aprobación explícita
- Reportar el resultado: ¿qué se creó? ¿qué se modificó? ¿hay errores?

### 4. Si Hay Errores
- NO intentar "arreglar" modificando archivos no relacionados
- Identificar la causa raíz del error
- Proponer una solución quirúrgica (mínima intervención)
- Esperar aprobación antes de implementar la solución

### 5. Commits
- Hacer commits atómicos: un cambio lógico = un commit
- Usar el formato: `tipo(alcance): descripción en español`
- Ejemplo: `feat(guest): crear entidad Guest con validación de documentos`
- NO hacer commits con mensajes genéricos como "actualización" o "cambios"

---

## Protocolo Imperativo de Control de Versiones y Respaldo en GitHub

> Estas reglas son OBLIGATORIAS para el agente de codificación (OpenCode). Deben cumplirse sin excepción.

### 1. Repositorio oficial
- Repositorio: https://github.com/Karldt/hotel-pms-backend.git
- Rama principal: `master`

### 2. Regla de Oro (Gate de Calidad)
- NUNCA ejecutar `git commit` ni `git push` sobre código sin probar o con errores.
- Únicamente después de ejecutar las pruebas correspondientes (compilación Maven `mvnw test` / `mvnw compile`, verificación de arranque de Spring Boot y validación funcional de los endpoints/cambios) y confirmar que todo funciona perfectamente sin errores, se procederá a preservar los cambios.

### 3. Auditoría previa
- Antes de confirmar cambios, ejecutar `git status` para verificar que no se incluyan credenciales reales, archivos `.env` ni carpetas compiladas (`target/`).

### 4. Preservación automática tras validación
- Una vez superadas todas las pruebas al 100%, ejecutar `git add .`, crear un commit atómico usando Conventional Commits en español (`feat:`, `fix:`, `docs:`, `refactor:`, `chore:`) y ejecutar `git push` hacia `origin master` para respaldar el trabajo funcional en GitHub.

### 5. Prohibición de comandos destructivos
- Nunca usar `git push --force` ni `git reset --hard` sin autorización explícita.
