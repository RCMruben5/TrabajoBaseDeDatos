package dto;

public class UsuarioDTO {
	private String usuario;
	private String password;
	
	public UsuarioDTO(String usuario, String password) {
		this.usuario = usuario;
		this.password = password;
	}
	
	public String getUsuario() {
		return usuario;
	}
	
	public String getPassword() {
		return password;
	}

}
