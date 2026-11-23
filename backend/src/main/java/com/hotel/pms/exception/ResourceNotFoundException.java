package com.hotel.pms.exception;

/**
 * Excepción lanzada cuando no se encuentra una entidad por su identificador.
 *
 * <p>Extiende {@link RuntimeException} para no obligar a declararla en las
 * firmas de los métodos de servicio, manteniendo la compatibilidad con el
 * código existente.</p>
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
