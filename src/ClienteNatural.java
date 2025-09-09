import java.util.Collection;

public class ClienteNatural implements ICliente {
	
	private String cedula;

	public ClienteNatural(String cedula) {
		super();
		this.cedula = cedula;
	}

	@Override
	public String darIdentificador() {
		// TODO Auto-generated method stub
		return cedula;
	}
	
	

}
