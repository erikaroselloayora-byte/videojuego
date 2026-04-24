package videojuegosJDBC;

//TERMINAR TABLA2

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;


import javax.swing.JComboBox;
import javax.swing.JCheckBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;


class ConnectionSingleton {
	private static Connection con;

	public static Connection getConnection() throws SQLException {
		String url = "jdbc:mysql://192.168.1.212:3306/tiendaVideo";
		String user = "alumno";
		String password = "alumno";
		if (con == null || con.isClosed()) {
			con = DriverManager.getConnection(url, user, password);
		}
		return con;
	}
}


public class Videojuego {

	private JFrame frame;
	private JTable table;
	private JTextField txtId;
	private JTextField txtNombre;
	private JTextField txtFecha;
	private JTable table_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Videojuego window = new Videojuego();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Videojuego() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 * 
	 */
	private void actualizarSinStock(int id, boolean disponibilidad) throws SQLException {
	    Connection con = ConnectionSingleton.getConnection();

	    if (!disponibilidad) {
	        PreparedStatement ps = con.prepareStatement(
	            "INSERT INTO sin_stock (idvideojuegos) VALUES (?)"
	        );
	        ps.setInt(1, id);
	        ps.executeUpdate();
	        ps.close();
	    } else {
	        PreparedStatement ps = con.prepareStatement(
	            "DELETE FROM sin_stock WHERE idvideojuegos = ?"
	        );
	        ps.setInt(1, id);
	        ps.executeUpdate();
	        ps.close();
	    }
	}
	
	private void cargarSinStock(DefaultTableModel model2) {
	    try {
	        Connection con = ConnectionSingleton.getConnection();
	        Statement stmt = con.createStatement();

	        ResultSet rs = stmt.executeQuery("SELECT * FROM sin_stock");

	        model2.setRowCount(0);

	        while (rs.next()) {
	            Object[] row = new Object[1];
	            row[0] = rs.getInt("idvideojuegos");
	            model2.addRow(row);
	        }

	        rs.close();
	        stmt.close();

	    } catch (SQLException ex) {
	        ex.printStackTrace();
	    }
	}
	
	private boolean validarFecha(String fec) {

	    return fec.matches("(ENE|FEB|MAR|ABR|MAY|JUN|JUL|AGO|SEP|OCT|NOV|DIC)(2[4-6])");
	}
	
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 677, 371);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		DefaultTableModel model = new DefaultTableModel();
		model.addColumn("id");
		model.addColumn("Nombre");
		model.addColumn("Plataforma");
		model.addColumn("Clasificación");
		model.addColumn("Lanzamiento");
		model.addColumn("Disponibilidad");

		try {
			Connection con = ConnectionSingleton.getConnection();
			Statement stmt = con.createStatement();
			ResultSet rs = stmt.executeQuery("SELECT * FROM videojuegos");
			while (rs.next()) {
				Object[] row = new Object[6];
				row[0] = rs.getInt("idvideojuegos");
				row[1] = rs.getString("nombre");
				row[2] = rs.getString("plataforma");
				row[3] = rs.getString("clasificacion");
				row[4] = rs.getString("lanzamiento");
				row[5] = rs.getBoolean("disponibilidad");
				model.addRow(row);
			}
			rs.close();
			stmt.close();
		} catch (SQLException ex) {
			ex.printStackTrace();
		}

		
		table = new JTable(model);
		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBounds(26, 12, 215, 112);
		frame.getContentPane().add(scrollPane);
		
		//TABLA 2
		
		DefaultTableModel model2 = new DefaultTableModel();
		model2.addColumn("id");
		
		table_1 = new JTable(model2);
		JScrollPane scrollPane_1 = new JScrollPane(table_1);
		scrollPane_1.setBounds(271, 200, 350, 113);
		frame.getContentPane().add(scrollPane_1);
		
		JLabel lblId = new JLabel("Id:");
		lblId.setBounds(12, 139, 60, 17);
		frame.getContentPane().add(lblId);
		
		txtId = new JTextField();
		txtId.setBounds(37, 137, 114, 21);
		frame.getContentPane().add(txtId);
		txtId.setColumns(10);
		
		JLabel lblNombre = new JLabel("Nombre:");
		lblNombre.setBounds(12, 166, 60, 17);
		frame.getContentPane().add(lblNombre);
		
		txtNombre = new JTextField();
		txtNombre.setBounds(71, 164, 114, 21);
		frame.getContentPane().add(txtNombre);
		txtNombre.setColumns(10);
		
		JLabel lblClasifiacin = new JLabel("Clasifiación:");
		lblClasifiacin.setBounds(12, 223, 80, 17);
		frame.getContentPane().add(lblClasifiacin);
		
		
		
		JComboBox comboBoxClas = new JComboBox();
		 comboBoxClas.setModel(new DefaultComboBoxModel(new String[] { "PEGI 3", "PEGI 7", "PEGI 12", "PEGI 16", "PEGI 18" }));

			comboBoxClas.addMouseListener(new MouseAdapter() {
				@Override
				public void mouseClicked(MouseEvent e) {
				}
			});
		comboBoxClas.setBounds(91, 218, 114, 26);
		frame.getContentPane().add(comboBoxClas);
		
		JLabel lblPlataforma = new JLabel("Plataforma:");
		lblPlataforma.setBounds(12, 194, 80, 17);
		frame.getContentPane().add(lblPlataforma);
		
		JComboBox comboBox = new JComboBox();
		 comboBox.setModel(new DefaultComboBoxModel(new String[] { "PC", "PlayStation", "Xbox", "Nintendo" }));

			comboBox.addMouseListener(new MouseAdapter() {
				@Override
				public void mouseClicked(MouseEvent e) {
				}
			});
		comboBox.setBounds(91, 189, 114, 26);
		frame.getContentPane().add(comboBox);
		
		JLabel lblFecha = new JLabel("Fecha:");
		lblFecha.setBounds(12, 252, 60, 17);
		frame.getContentPane().add(lblFecha);
		
		txtFecha = new JTextField();
		txtFecha.setBounds(54, 252, 114, 21);
		frame.getContentPane().add(txtFecha);
		txtFecha.setColumns(10);
		
		JCheckBox check = new JCheckBox("Disponible para comprar");
		check.setBounds(22, 282, 193, 31);
		frame.getContentPane().add(check);
		

		table.addMouseListener(new MouseAdapter() {
		    public void mouseClicked(MouseEvent e) {
		        int fila = table.getSelectedRow();
		        txtId.setText(table.getValueAt(fila, 0).toString());
		        txtNombre.setText(table.getValueAt(fila, 1).toString());
		        comboBox.setSelectedItem(table.getValueAt(fila, 2).toString());
		        comboBoxClas.setSelectedItem(table.getValueAt(fila, 3).toString());
		        txtFecha.setText(table.getValueAt(fila, 4).toString());
		        check.setSelected((Boolean) table.getValueAt(fila, 5));
		    }
		});
		
		JButton btnMostrar = new JButton("Mostrar");
		btnMostrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				try {
					Connection con = ConnectionSingleton.getConnection();
					Statement stmt = con.createStatement();
					ResultSet rs = stmt.executeQuery("SELECT * FROM videojuegos");
					model.setRowCount(0);
					while (rs.next()) {
						Object[] row = new Object[6];
						row[0] = rs.getInt("idvideojuegos");
						row[1] = rs.getString("nombre");
						row[2] = rs.getString("plataforma");
						row[3] = rs.getString("clasificacion");
						row[4] = rs.getString("lanzamiento");
						row[5] = rs.getBoolean("disponibilidad");
						model.addRow(row);

					}
					
					cargarSinStock(model2);
					rs.close();
					stmt.close();
				} catch (SQLException ex) {
					JOptionPane.showMessageDialog(null, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		btnMostrar.setBounds(227, 134, 105, 27);
		frame.getContentPane().add(btnMostrar);
		
		JButton btnAadir = new JButton("Añadir");
		btnAadir.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {

		        try {

		            // 1. VALIDACIONES PRIMERO
		            if (txtNombre.getText().isEmpty() || txtFecha.getText().isEmpty()) {
		                JOptionPane.showMessageDialog(null, "Rellena todos los campos");
		                return;
		            }

		            if (!validarFecha(txtFecha.getText())) {
		                JOptionPane.showMessageDialog(null, "Caducidad incorrecta (ENE24 - DIC26)");
		                return;
		            }

		            // 2. CONEXIÓN Y SQL
		            Connection con = ConnectionSingleton.getConnection();

		            PreparedStatement ins_pstmt = con.prepareStatement( "INSERT INTO videojuegos (nombre, plataforma, clasificacion, lanzamiento, disponibilidad) VALUES (?,?,?,?,?)",
		                Statement.RETURN_GENERATED_KEYS
		            );

		            ins_pstmt.setString(1, txtNombre.getText());
		            ins_pstmt.setString(2, comboBox.getSelectedItem().toString());
		            ins_pstmt.setString(3, comboBoxClas.getSelectedItem().toString());
		            ins_pstmt.setString(4, txtFecha.getText());
		            ins_pstmt.setBoolean(5, check.isSelected());

		            ins_pstmt.executeUpdate();

		            // 3. OBTENER ID
		            ResultSet rs = ins_pstmt.getGeneratedKeys();
		            int idGenerado = -1;

		            if (rs.next()) {
		                idGenerado = rs.getInt(1);
		            }

		            rs.close();
		            ins_pstmt.close();

		            // 4. SIN STOCK
		            if (idGenerado != -1) {
		                actualizarSinStock(idGenerado, check.isSelected());
		            }

		            // 5. UI
		            btnMostrar.doClick();
		            cargarSinStock(model2);

		            JOptionPane.showMessageDialog(null, "Videojuego añadido");

		        } catch (SQLException ex) {
		            JOptionPane.showMessageDialog(null, "Error SQL: " + ex.getMessage());
		        }
		    }
		});
			
		btnAadir.setBounds(344, 134, 105, 27);
		frame.getContentPane().add(btnAadir);
		
		JButton btnBorrar = new JButton("Borrar");
		btnBorrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					Connection con = ConnectionSingleton.getConnection();
					PreparedStatement dele_pstmt = con.prepareStatement("DELETE FROM videojuegos WHERE idvideojuegos = ?");
					dele_pstmt.setInt(1, Integer.parseInt(txtId.getText()));
					dele_pstmt.executeUpdate();
					dele_pstmt.close();
					
					cargarSinStock(model2);
					btnMostrar.doClick();
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "Selecciona un juego válido", "Error", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		btnBorrar.setBounds(461, 134, 105, 27);
		frame.getContentPane().add(btnBorrar);
		
		JButton btnActualizar = new JButton("Actualizar");
		btnActualizar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					if (txtNombre.getText().isEmpty()) {
						JOptionPane.showMessageDialog(null, "El nombre no puede estar vacío", "Error", JOptionPane.ERROR_MESSAGE);
					if (!validarFecha(txtFecha.getText())) {
						JOptionPane.showMessageDialog(null, "Fecha incorrecta");
						return;
					}
					
					} else {
						Connection con = ConnectionSingleton.getConnection();
						PreparedStatement upd_pstmt = con.prepareStatement("UPDATE videojuegos SET nombre = ?, plataforma = ?, clasificacion = ?, lanzamiento = ?, disponibilidad = ? WHERE idmedicamentos = ?");
						upd_pstmt.setString(1, txtNombre.getText());
						upd_pstmt.setString(2, comboBox.getSelectedItem().toString());
						upd_pstmt.setString(3, comboBox.getSelectedItem().toString());
						upd_pstmt.setString(4, txtFecha.getText());
						upd_pstmt.setBoolean(5, check.isSelected());
						upd_pstmt.setInt(6, Integer.parseInt(txtId.getText()));
						upd_pstmt.executeUpdate();
						upd_pstmt.close();
						
						actualizarSinStock(
							    Integer.parseInt(txtId.getText()),
							    check.isSelected()
							);
						cargarSinStock(model2);
						btnMostrar.doClick();
					}
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "Error al actualizar: verifique los datos", "Error", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		btnActualizar.setBounds(572, 134, 105, 27);
		frame.getContentPane().add(btnActualizar);
		
		
	}

}
