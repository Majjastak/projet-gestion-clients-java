package clients;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.Blob;
import java.sql.Statement;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.*;
import javax.imageio.*;
import java.sql.*;



public class EnregistrementClient extends JFrame {
	
	//Déclaration de variables
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -1874923218738687693L;
	ConnectionClients con = new ConnectionClients();
	String path = null;
	byte[] userimage = null;
	Statement pst;
	ResultSet rs;
	ResultSet rs2;
	JLabel lblTitre, lblCode, lblNom, lblClasse, lblSexe, image1;
	JTextField txtCode, txtNom;
	JComboBox<String> comboSexe, comboClasse;
	JButton btnEnregistrer, btnSupprimer, btnTelecharger;
	JTable table, table1;
	JScrollPane scroll, scroll1;
	
	public void init() {
		table1 = new JTable();
		scroll1 = new JScrollPane();
		scroll1.setBounds(10,280,770,130);
		scroll1.setViewportView(table1);
	}

	public EnregistrementClient()  {
		//Initialisation de la fenêtre
		super.setTitle("Enregistrement des clients");
		super.setSize(800, 450);
		super.setLocationRelativeTo(null);
		super.setResizable(false);
		super.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		JPanel pn = new JPanel();
		pn.setLayout(null);
		add(pn);
		pn.setBackground(new Color(220,210,220));
		
		lblTitre = new JLabel("Enregistrement des clients.");
		lblTitre.setBounds(250,10,800,30);
		lblTitre.setFont(new Font("Arial",Font.BOLD,24));
		lblTitre.setForeground(new Color(0,0,205));
		pn.add(lblTitre);
		
		//Code client
		lblCode = new JLabel("Numéro Client");
		lblCode.setBounds(60,60,800,30);
		lblCode.setFont(new Font("Arial",Font.BOLD,16));
		lblCode.setForeground(new Color(0,0,0));
		pn.add(lblCode);
		
		txtCode = new JTextField();
		txtCode.setBounds(200,60,150,30);
		txtCode.setFont(new Font("Arial", Font.PLAIN, 14));
		pn.add(txtCode);
		
		//Nom client
		lblNom = new JLabel("Nom et Prénom");
		lblNom.setBounds(60,100,800,30);
		lblNom.setFont(new Font("Arial",Font.BOLD,16));
		lblNom.setForeground(new Color(0,0,0));
		pn.add(lblNom);
		
		txtNom = new JTextField();
		txtNom.setBounds(200,100,310,30);
		txtNom.setFont(new Font("Arial", Font.PLAIN, 16));
		pn.add(txtNom);
		
		//Genre Client
		lblSexe = new JLabel("Genre");
		lblSexe.setBounds(60,140,800,30);
		lblSexe.setFont(new Font("Arial",Font.BOLD,16));
		lblSexe.setForeground(new Color(0,0,0));
		pn.add(lblSexe);
		
		comboSexe = new JComboBox<String>();
		comboSexe.setBounds(200,140,100,30);
		comboSexe.setFont(new Font("Arial", Font.PLAIN, 14));
		comboSexe.addItem("");
		comboSexe.addItem("Masculin");
		comboSexe.addItem("Féminin");
		comboSexe.addItem("Non-binaire");
		comboSexe.addItem("Autre");
		pn.add(comboSexe);
		
		//Classe Client
		lblClasse = new JLabel("Classe");
		lblClasse.setBounds(60,180,800,30);
		lblClasse.setFont(new Font("Arial",Font.BOLD,14));
		lblClasse.setForeground(new Color(0,0,0));
		pn.add(lblClasse);
		
		comboClasse = new JComboBox<String>();
		comboClasse.setBounds(200,180,100,30);
		comboClasse.setFont(new Font("Arial", Font.PLAIN, 14));
		comboClasse.addItem("");
		comboClasse.addItem("Bronze");
		comboClasse.addItem("Silver");
		comboClasse.addItem("Gold");
		comboClasse.addItem("Platinum");
		comboClasse.addItem("VIP");
		comboClasse.addItem("Entreprise");
		comboClasse.addItem("En Attente");
		pn.add(comboClasse);
		
		image1 = new JLabel();
		image1.setBounds(530,60,150,150);
		image1.setFont(new Font("Arial", Font.BOLD,16));
		image1.setBackground(new java.awt.Color(255,0,0));
		image1.setFont(new java.awt.Font("Yu Gothic Light",0,18));
		image1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
		image1.setBorder(javax.swing.BorderFactory.createEtchedBorder());
		image1.addMouseListener(new java.awt.event.MouseAdapter() {
			public void mouseClicked(java.awt.event.MouseEvent evt) {
				image1MouseClicked(evt);
			}
			
			private void image1MouseClicked(MouseEvent evt) {
				JFileChooser pic = new JFileChooser();
				pic.showOpenDialog(null);
				
				File picture = pic.getSelectedFile();
				
				path = picture.getAbsolutePath();
				BufferedImage img;
				try {
					img = ImageIO.read(pic.getSelectedFile());
					ImageIcon imageic = new ImageIcon(new ImageIcon(img).getImage().getScaledInstance(150, 150, Image.SCALE_DEFAULT));
					image1.setIcon(imageic);
					File image = new File(path);
					FileInputStream fis = new FileInputStream(image);
					ByteArrayOutputStream bos = new ByteArrayOutputStream();
					byte[] buff = new byte[1024];
					
					for(int i; (i=fis.read(buff)) != -1;) {
						bos.write(buff,0,i);
					}
					
					
					userimage = bos.toByteArray();
					fis.close();
				}
				catch (Exception e) {
					e.printStackTrace();
				}
					
			}
			
		});
		
		pn.add(image1);
		
		//bouton enregistrement du client
		btnEnregistrer = new JButton("ENREGISTRER");
		btnEnregistrer.setBounds(200,230,150,30);
		btnEnregistrer.setFont(new Font("Arial", Font.BOLD,15));
		btnEnregistrer.setForeground(Color.BLACK);
		btnEnregistrer.setBackground(new Color(173,216,230));
		
		btnEnregistrer.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent ev) {
				String num,nom,sexe,classe;
				
				num = txtCode.getText();
				nom = txtNom.getText();
				sexe = comboSexe.getSelectedItem().toString();
				classe = comboClasse.getSelectedItem().toString();
				
				String rq = "insert into clients(code,nom,sexe,classe,photo) values(?,?,?,?,?)";
				
				try {
					String rq2 = "select * from clients where code =?";
					PreparedStatement ps2 = con.maConnection().prepareStatement(rq2);
					ps2.setString(1, num);
					rs2 = ps2.executeQuery();
					if(rs2.next() == false) {
						PreparedStatement ps = con.maConnection().prepareStatement(rq);
						ps.setString(1, num);
						ps.setString(2, nom);
						ps.setString(3, sexe);
						ps.setString(4, classe);
						ps.setBytes(5, userimage);
						ps.executeUpdate();
						JOptionPane.showMessageDialog(null, "Client Enregistré !",null, JOptionPane.INFORMATION_MESSAGE);
						con.maConnection().close();
					} else {
						JOptionPane.showMessageDialog(null,"Ce Matricule existe déjà !", null, JOptionPane.ERROR_MESSAGE);
						txtCode.setText("");
					}
				}
				catch(SQLException ex) {
					JOptionPane.showMessageDialog(null,"Erreur ! " + ex.getMessage(), null, JOptionPane.ERROR_MESSAGE);
				}
				dispose();
				EnregistrementClient cli = new EnregistrementClient();
				cli.setVisible(true);
			}
		});
		
		pn.add(btnEnregistrer);
		
		btnSupprimer = new JButton("SUPPRIMER");
		btnSupprimer.setBounds(370,230,150,30);
		btnSupprimer.setFont(new Font("Arial", Font.BOLD,15));
		btnSupprimer.setForeground(Color.BLACK);
		btnSupprimer.setBackground(new Color(173,216,230));
		
		btnSupprimer.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent ev) {
				String num,nom,sexe,classe;
				
				num = txtCode.getText();
				
				String rq = "delete from clients where code ='" + num + "'";
				
				try {
					pst = con.maConnection().createStatement();
					pst.executeUpdate(rq);
					JOptionPane.showMessageDialog(null, "Client supprimé !", null, JOptionPane.INFORMATION_MESSAGE);
					
					
				}
				catch(SQLException ex) {
					JOptionPane.showMessageDialog(null,"Erreur ! " + ex.getMessage(), null, JOptionPane.ERROR_MESSAGE);
				}
				dispose();
				EnregistrementClient cli = new EnregistrementClient();
				cli.setVisible(true);
			}
		});
		
		pn.add(btnSupprimer);
		
		//bouton pour charger l'image d'un compte
		btnTelecharger = new JButton("RECHERCHE");
		btnTelecharger.setBounds(360,60,150,30);
		btnTelecharger.setFont(new Font("Arial", Font.BOLD,14));
		btnTelecharger.setForeground(Color.BLACK);
		btnTelecharger.setBackground(new Color(173,216,230));
		
		btnTelecharger.addActionListener(new ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent evt) {
				btnTelechargerActionPerformed(evt);
			}
			
			public void btnTelechargerActionPerformed(ActionEvent ev) {
				String num;
				num = txtCode.getText();
				
				
				try {
					String rq = "select * from clients where code =?";
					PreparedStatement ps = con.maConnection().prepareStatement(rq);
					ps.setString(1, num);
					rs = ps.executeQuery();
					if (rs.next() == false) {
						JOptionPane.showMessageDialog(null,"Ce Matricule n'existe pas !", null, JOptionPane.ERROR_MESSAGE);
						txtCode.setText("");
					} else {
						txtNom.setText(rs.getString(2).trim());
						comboSexe.setSelectedItem(rs.getString(3).trim());
						comboClasse.setSelectedItem(rs.getString(4).trim());
						try {
							
						    Blob blob1 = rs.getBlob("photo");
						    byte[] imageByte = blob1.getBytes(1, (int) blob1.length());

						    ImageIcon imag = new ImageIcon(
						        new ImageIcon(imageByte).getImage().getScaledInstance(150, 150, Image.SCALE_DEFAULT)
						    );
						    image1.setIcon(imag);

						    userimage = imageByte;
						}
						catch (Exception e) {
							JOptionPane.showMessageDialog(null,"Erreur ! " + e.getMessage(), null, JOptionPane.ERROR_MESSAGE);
						}
					}
					
				}
				catch(SQLException ex) {
					JOptionPane.showMessageDialog(null,"Erreur ! " + ex.getMessage(), null, JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		
		pn.add(btnTelecharger);
		
		//Tableau pour afficher les clients dans la base de données
		DefaultTableModel model = new DefaultTableModel();
		init();
		pn.add(scroll1);
		model.addColumn("Code");
		model.addColumn("Nom et Prénom");
		model.addColumn("Sexe");
		model.addColumn("Classe");
		
		table1.setModel(model);
		String sql = "select * from clients order by code desc";
		try {
			pst = con.maConnection().createStatement();
			rs = pst.executeQuery(sql);
			while (rs.next()) {
				model.addRow(new Object[] {
						rs.getString("code"),
						rs.getString("nom"),
						rs.getString("sexe"),
						rs.getString("classe")
				});
			}
			
		}
		catch(SQLException ex) {
			JOptionPane.showMessageDialog(null,"Erreur ! " + ex.getMessage(), null, JOptionPane.ERROR_MESSAGE);
		}
		
		table1.addMouseListener(new java.awt.event.MouseAdapter() {
			public void mouseReleased(java.awt.event.MouseEvent evt) {
				table1MouseReleased(evt);
			}
			
			private void table1MouseReleased(MouseEvent evt) {
				int selectionner = table1.getSelectedRow();
				DefaultTableModel model = (DefaultTableModel) table1.getModel();
				txtCode.setText(model.getValueAt(selectionner, 0).toString());
				txtNom.setText(model.getValueAt(selectionner, 1).toString());
				comboSexe.setSelectedItem(model.getValueAt(selectionner, 2).toString());
				comboClasse.setSelectedItem(model.getValueAt(selectionner, 3).toString());
			}
		});
		
		
	};
	
	public static void main(String[] args) {
		EnregistrementClient en = new EnregistrementClient();
		en.setVisible(true);
	}
}
