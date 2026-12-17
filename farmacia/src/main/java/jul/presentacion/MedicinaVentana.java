package jul.presentacion;

import jul.dominio.Medicina;
import jul.presentacion.MedicinaTabla;
import javax.swing.*; 
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class MedicinaVentana{
	//Atributos
	private String titulo;
	private int ancho; 
	private int alto;
	
	//constructor
	public MedicinaVentana(String titulo, int ancho,int alto){
		this.titulo = titulo;
		this.ancho = ancho; 
		this.alto = alto; 
	}
	//Métodos
	public void show(List<Medicina> lista){
		SwingUtilities.invokeLater(() -> dibujar(lista ));
	}
	//Dibuja la ventana y su composicion
	private void dibujar(List<Medicina> lista){
		//creacion de la ventana
		JFrame ventana = new JFrame(titulo);
		//Configuracion de su geometria 
		ventana.setSize(ancho,alto);
		ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		ventana.setLocationRelativeTo(null);
		//Crear la MedicinaTabla
		MedicinaTabla tabla = new MedicinaTabla(lista); 
		//Agregacion de la tabla  a la ventana 
		ventana.add(tabla.getPanel()); 
		ventana.setVisible(true);
	}
}