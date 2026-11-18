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