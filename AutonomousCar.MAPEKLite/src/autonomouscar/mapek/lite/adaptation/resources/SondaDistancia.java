package autonomouscar.mapek.lite.adaptation.resources;

import org.osgi.framework.BundleContext;
import org.osgi.framework.InvalidSyntaxException;
import org.osgi.framework.ServiceEvent;
import org.osgi.framework.ServiceListener;
import sua.autonomouscar.devices.interfaces.IDistanceSensor;
import sua.autonomouscar.interfaces.ERoadType;
import es.upv.pros.tatami.adaptation.mapek.lite.artifacts.components.Probe;
import autonomouscar.mapek.lite.adaptation.resources.MonitorTipo;



// ROAD SENSOR

public class SondaDistancia extends Probe implements ServiceListener{
	
	public static String ID = "Sonda_Distancia";

	public SondaDistancia(BundleContext context) {
		super(context, ID);
		MonitorDistancia m = new MonitorDistancia(context);
		super.addTheMonitor(m);
		// aañadir filtro que escuche a road sensor
		String filter = "(ObjectClass="+ IDistanceSensor.class.getName()+")";
		
		try {
			context.addServiceListener(this, filter);
		} catch (InvalidSyntaxException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	
	public void reportarMedicion(String tipo) {
		this.reportMeasure(tipo.toUpperCase());
	}


	@Override
	public void serviceChanged(ServiceEvent event) {
		// TODO Auto-generated method stub
		IDistanceSensor r = (IDistanceSensor) context.getService(event.getServiceReference());
		System.out.println(r.getDistance());
		this.reportMeasure(String.valueOf(r.getDistance()));
	}

}
