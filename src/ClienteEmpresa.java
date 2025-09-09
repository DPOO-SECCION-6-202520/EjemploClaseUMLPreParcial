
public class ClienteEmpresa implements ICliente {
	
	private String nit;

	public ClienteEmpresa(String nit) {
		super();
		this.nit = nit;
	}

	@Override
	public String darIdentificador() {
		// TODO Auto-generated method stub
		return nit;
	}
	
	
	
	

}
