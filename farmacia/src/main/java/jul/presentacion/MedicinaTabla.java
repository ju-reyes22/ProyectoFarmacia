package jul.presentacion; 

import jul.dominio.Medicina; 
import java.util.List; 
import javax.swing.JTable; 
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel; 

public class MedicinaTabla{
	//Atributos
	private JScrollPane panel; 
	//Constructores
	public MedicinaTabla(List<Medicina> lista){
		//Configurar las columnas para tabla 
			String[] columnas = {
				"Laboratorio",
				"Id",
				"Nombre",
				"Precio",
				"Stock",
				"Vencimiento"
			};
		//Configuracion del modelo de datos para la tabla 
			DefaultTableModel modelo = new DefaultTableModel(columnas,0);
			for(Medicina medicina:lista){
				Object[] fila = {
					medicina.getLaboratorio(),
					medicina.getId(),
					medicina.getNombre(),
					medicina.getPrecio(),
					medicina.getStock(),
					medicina.getFechaVencimiento()
				};
				modelo.addRow(fila);
			}
			//Creacion de la tabla
			JTable tabla =  new JTable(modelo);
			panel = new JScrollPane(tabla);
	}	
		//Metodos
		public JScrollPane getPanel(){return panel;}
}