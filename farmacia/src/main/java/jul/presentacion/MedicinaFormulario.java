package jul.presentacion; 

import javax.swing.JLabel; 
import javax.swing.JTextField; 
import javax.swing.JPanel; 
import javax.swing.JButton; 
import javax.swing.GridLayout; 

public class MedicinaFormulario{
	//Atributos
	private JPanel panel; 
	//Constructorres
	public MedicinaFormulario(){
		//Crear el par de etiqueta-campo para cada atributo
		JLabel lblLaboratorio = new JLabel("Laboratorio:");
		JLabel lblId = new JLabel("Id:");
		JLabel lblNombre = new JLabel("Medicina:");
		JLabel lblPrecio = new JLabel("Precio:");
		JLabel lblStock = new JLabel("Stock:");
		JLabel lblFechaVencimiento = new JLabel("Fecha Vencimiento:");
		
		JTextField txtLaboratorio = new JTextField(12);
		JTextField txtId = new JTextField(12);
		JTextField txtNombre = new JTextField(12);
		JTextField txtPrecio = new JTextField(12);
		JTextField txtStock = new JTextField(12);
		JTextField txtFechaVencimiento = new JTextField(12);
		
		//Crear botones
		JButton btnGrabar = new JButton("Grabar"); 
		JButton btnBorrar = new JButton("Borrar"); 
		
		//Crear y configurar el panel del formulario
		this.panel = new JPanel (new GridlLayout (0, 2, 5, 5) );
		
		//Agregar los campos y los botones al panel 
		panel.add(lblLaboratorio);
		panel.add(txtLaboratorio); 
		
		panel.add(lblId);
		panel.add(txtId); 
		
		panel.add(lblNombre);
		panel.add(txtNombre); 
		
		panel.add(lblPrecio);
		panel.add(txtPrecio); 
		
		panel.add(lblStock);
		panel.add(txtStock); 
		
		panel.add(lblFechaVencimiento);
		panel.add(txtFechaVencimiento); 
		
		panel.add(btnGrabar);
		panel.add(btnBorrar); 
	}
	
	//Métodos
	public JPanel getPanel(){return panel; }
}