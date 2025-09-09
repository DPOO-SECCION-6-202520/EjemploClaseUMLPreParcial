import java.util.Date;

public class Reserva {
	
	private AbstractVehiculo vehiculoR;
	
	private ICliente clienteR;
	
	private Date fechaInicial;

	public Reserva(AbstractVehiculo vehiculoR, ICliente clienteR, Date fechaInicial) {
		super();
		this.vehiculoR = new Moto("Mazda","RX77",2014);
		this.clienteR = new ClienteNatural("1000000");
		
		this.fechaInicial = fechaInicial;
		
	}

	public AbstractVehiculo getVehiculoR() {
		return vehiculoR;
	}

	public void setVehiculoR(AbstractVehiculo vehiculoR) {
		this.vehiculoR = vehiculoR;
	}

	public ICliente getClienteR() {
		return clienteR;
	}

	public void setClienteR(ICliente clienteR) {
		this.clienteR = clienteR;
	}

	public Date getFechaInicial() {
		return fechaInicial;
	}

	public void setFechaInicial(Date fechaInicial) {
		this.fechaInicial = fechaInicial;
	}

	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return super.toString();
	}
	
	

}
