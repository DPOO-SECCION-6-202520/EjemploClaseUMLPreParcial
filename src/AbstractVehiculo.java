
public abstract class AbstractVehiculo {
	
	protected String marca;
	protected String modelo;
	protected Integer anio;
	
	
	public AbstractVehiculo(String marca, String modelo, Integer anio) {
		this.marca = marca;
		this.modelo = modelo;
		this.anio = anio;
	}
	
	public abstract void pitar();
	
	
	
	
	
	

}
