package jul; 

import jul.dominio.Medicina;
import jul.dominio.Configuracion;
import jul.presentacion.MedicinaVentana;
import jul.infraestructura.MedicinaRepositorio;
import jul.aplicacion.MedicinaRepositorioFactory;
import java.util.List; 
import java.util.ArrayList; 

public class App {
    public static void main(String[] args) {
		Configuracion config = new Configuracion();
		MedicinaRepositorio repo = MedicinaRepositorioFactory.get(config.getTipoArchivo(), config.getNombreArchivo()); 
		List<Medicina> lista = repo.getAll();
		MedicinaVentana ventana = new MedicinaVentana("Tabla de Medicinas",800,600);
		ventana.show(lista);
	}
}

