package controladores;

import dto.UsuarioDTO;
import servicios.AccesoServicio;

public class AccesoControlador {
    
    private AccesoServicio servicio = new AccesoServicio();

    // Recibe los datos de la vista, crea el DTO y le pide al servicio que valide y registre
    public boolean procesarLogin(String usuario, String password) {
        UsuarioDTO dto = new UsuarioDTO(usuario, password);
        
        if (servicio.validarUsuario(dto)) {
            servicio.registrarAcceso(dto); // Si es válido, guardamos la hora de acceso
            return true;
        }
        return false;
    }

    // Pide al servicio la hora del último acceso
    public String obtenerUltimoAcceso(String usuario) {
        return servicio.obtenerHoraUltimoAcceso(usuario);
    }
}