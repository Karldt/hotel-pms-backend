package com.hotel.pms.exception;

import java.time.LocalDateTime;

/**
 * Formato estándar de respuesta de error para toda la API.
 *
 * <p>Se devuelve en el cuerpo de las respuestas HTTP de error (4xx/5xx)
 * generadas por {@link GlobalExceptionHandler}.</p>
 *
 * @param timestamp fecha y hora (UTC) en que se produjo el error
 * @param status    código HTTP del error
 * @param error     descripción corta del estado HTTP (ej. "Not Found")
 * @param message   mensaje detallado del error
 * @param path      URI de la petición que originó el error
 */
public record ErrorResponse(
        LocalDateTime timestamp,
        int status,
        String error,
        String message,
        String path
) {
}
