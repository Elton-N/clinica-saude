package Telas;

import java.awt.Color;
import java.awt.Container;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.Box;
import javax.swing.ButtonGroup;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.border.EmptyBorder;
import javax.swing.text.JTextComponent;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JCheckBox;

public class Cliente extends JFrame {

	private static final long serialVersionUID = 1L;
	private static final Container JmenuBar = null;
	private JPanel contentPane;
	private JTextField txtnome;
	private JTextField txtemail;
	private JTextField txttelefone;
	private final ButtonGroup buttonGroup = new ButtonGroup();
	private JTextField txtcpf;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Cliente frame = new Cliente();
					frame.setVisible(true);
					frame.setLocationRelativeTo(null); // centralizar
					
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Cliente() {
		setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\elton\\Downloads\\client (1).png"));
		setTitle("CADASTRAMENTO DE CLIENTES");
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 858, 475);
        
		
		JMenuBar menuBar = new JMenuBar();
		
		JMenu mnNewMenu_1 = new JMenu("CLINICA SAÚDE");
		mnNewMenu_1.setFont(new Font("Segoe UI", Font.BOLD, 14));
		menuBar.add(mnNewMenu_1);
		menuBar.add(Box.createHorizontalGlue());
		
		JMenuItem mntmNewMenuItem_1 = new JMenuItem("CLIENTES");
		mnNewMenu_1.add(mntmNewMenuItem_1);
		
		JMenu mnNewMenu_2 = new JMenu("CLINICA SAÚDE");
		mnNewMenu_2.setFont(new Font("Segoe UI", Font.BOLD, 14));
		menuBar.add(mnNewMenu_2);
	
		
		JMenuItem mntmNewMenuItem_2 = new JMenuItem("CLIENTES");
		mnNewMenu_2.add(mntmNewMenuItem_2);
		menuBar.add(Box.createHorizontalGlue()); // COLOCAR N OUTRO CANTO
		menuBar.setToolTipText("CLINICA SAÚDE");
		setJMenuBar(menuBar);

		JMenu mnNewMenu = new JMenu("CLINICA SAÚDE");
		mnNewMenu.setFont(new Font("Segoe UI", Font.BOLD, 14));
		menuBar.add(mnNewMenu);

		JMenuItem mntmNewMenuItem = new JMenuItem("CLIENTES");
		mnNewMenu.add(mntmNewMenuItem);
		

		contentPane = new JPanel();
		contentPane.setBackground(new Color(197, 197, 226));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);

		JLabel lblNewLabel = new JLabel("CPF:");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblNewLabel.setForeground(new Color(255, 0, 0));
		lblNewLabel.setBackground(new Color(255, 0, 0));
		JLabel lblNewLabel_1 = new JLabel("NOME:");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblNewLabel_1.setForeground(new Color(255, 0, 0));
		lblNewLabel_1.setBackground(new Color(255, 0, 0));
		JLabel lblNewLabel_2 = new JLabel("E-MAIL:");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblNewLabel_2.setForeground(new Color(255, 0, 0));
		lblNewLabel_2.setBackground(new Color(255, 0, 0));
		JLabel lblNewLabel_3 = new JLabel("TELEFONE:");
		lblNewLabel_3.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblNewLabel_3.setForeground(new Color(255, 0, 0));
		lblNewLabel_3.setBackground(new Color(255, 0, 0));

		JRadioButton radioMasculino = new JRadioButton("Masculino");
		buttonGroup.add(radioMasculino);

		JRadioButton radioFeminino = new JRadioButton("Feminino");
		buttonGroup.add(radioFeminino);

		JComboBox comboestado_civil = new JComboBox();
		
        JCheckBox checksus = new JCheckBox("Sus");
		
		JCheckBox checkplano = new JCheckBox("Palno de Saúde");
		
		JCheckBox checkparticular = new JCheckBox("Particular");
		
		
		
		JButton btnSalvar = new JButton("CADASTRAR");
		btnSalvar.setForeground(new Color(255, 255, 255));
		btnSalvar.setBackground(new Color(0, 128, 128));
		btnSalvar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				try {
					// INVOCAR O CONECTOR DO BANCO DE DADOS:
					Class.forName("com.mysql.cj.jdbc.Driver");

					// REALIZAR A CONEXÃO COM BANCO DE DADOS:
					Connection conexao = DriverManager.getConnection("jdbc:mysql://localhost:3306/clinica_saude",
							"root", "123456789");

					// PEGAR VALORES DAS CAIXAS DE TEXTOS:
					String cpf = txtcpf.getText();
					String nome = txtnome.getText();
					String email = txtemail.getText();
					String telefone = txttelefone.getText();
					
					// radium buttom
					String sexo = "";
					
					//capturar os valores do JComboBox
					String estado_civil = comboestado_civil.getSelectedItem().toString();
					
					//capturar os valores do JCheckBox
					String atendimento = "";//valor inicial
					
					if (checksus.isSelected()) atendimento += "sus ";
					if (checkplano.isSelected()) atendimento += "plano_de_saúde ";
					if (checkparticular.isSelected()) atendimento += "particular ";
                    
					// radium buttom
					if (radioMasculino.getModel() == buttonGroup.getSelection()) {
						sexo = "Masculino";
					} else if (radioFeminino.getModel() == buttonGroup.getSelection()) {
						sexo = "Feminino";
					} else {
						JOptionPane.showMessageDialog(null, "Selecione o sexo!");
						return; // Impede o cadastro se nenhum sexo for selecionado
					}

					// INSERIR DADOS ATRAVÉS DE LINGUAGEM SQL:
					String inserir = "INSERT INTO cliente (cpf, nome, email, telefone, sexo, estado_civil, atendimento) VALUES (?, ?, ?, ?, ?, ?, ?)";

					// PREPARANDO PARA ENVIAR:
					PreparedStatement statement = conexao.prepareStatement(inserir);
					statement.setString(1, cpf);
					statement.setString(2, nome);
					statement.setString(3, email);
					statement.setString(4, telefone);
					statement.setString(5, sexo);
					statement.setString(6, estado_civil);
					statement.setString(7, atendimento.trim());//O método .trim() serve para remover espaços em branco do início e do fim de uma String

					int resultado = statement.executeUpdate();

					// TRATANDO CONDIÇÃO PARA SABER SE A LINHA DO CADASTRO SERÁ PREENCHIDA:
					if (resultado > 0) {
						JOptionPane.showMessageDialog(null, " PACIENTE CADASTRADO COM SUCESSO!");
					} else {
						JOptionPane.showMessageDialog(null, "ERRO DE CADASTRO, CONFIRA OS DADOS E TENTE NOVAMENTE!");
					}

					// TRATANDO CONEXÃO COM BANCO DE DADOS SIM OU NÃO:
				} catch (Exception erro) {
					erro.printStackTrace();
					JOptionPane.showMessageDialog(null, "ERRO DE CONEXÃO COM BANCO DE DADOS");
				}
			}
		});

		JButton btnLimpar = new JButton("LIMPAR");
		btnLimpar.setForeground(new Color(255, 255, 255));
		btnLimpar.setBackground(new Color(0, 128, 128));
		btnLimpar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				txtcpf.setText("");
				txtnome.setText("");
				txttelefone.setText("");
				txtemail.setText("");
				buttonGroup.clearSelection(); // limpar o masculino ou feminino
				comboestado_civil.setSelectedIndex(0);
				checksus.setSelected(false);
				checkplano.setSelected(false);
				checkparticular.setSelected(false);
			}
		});

		JButton btnSair = new JButton("SAIR");
		btnSair.setForeground(new Color(255, 255, 255));
		btnSair.setBackground(new Color(255, 0, 0));
		btnSair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		
		txtnome = new JTextField();
		txtnome.setBackground(new Color(128, 255, 255));
		txtnome.setFont(new Font("Tahoma", Font.BOLD, 15));
		txtnome.setColumns(10);
	
		txtemail = new JTextField();
		txtemail.setBackground(new Color(106, 106, 255));
		txtemail.setFont(new Font("Tahoma", Font.BOLD, 15));
		txtemail.setColumns(10);

		txttelefone = new JTextField();
		txttelefone.setBackground(new Color(128, 255, 255));
		txttelefone.setFont(new Font("Tahoma", Font.BOLD, 15));
		txttelefone.setColumns(10);

		JLabel lblNewLabel_4 = new JLabel("");
		lblNewLabel_4
				.setIcon(new ImageIcon("C:\\Users\\Java\\eclipse-workspace\\Clinica_Saude\\src\\IMAGEM\\client.png"));

		JLabel lblNewLabel_4_1 = new JLabel("");
		lblNewLabel_4_1.setIcon(new ImageIcon("C:\\Users\\elton\\Downloads\\client.png"));

		JButton btnExcluir = new JButton("EXCLUIR");
		btnExcluir.setForeground(new Color(255, 255, 255));
		btnExcluir.setBackground(new Color(255, 0, 0));
		btnExcluir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				try {
					// INVOCAR O CONECTOR DO BANCO DE DADOS:
					Class.forName("com.mysql.cj.jdbc.Driver");

					// REALIZAR A CONEXÃO COM BANCO DE DADOS:
					Connection conexao = DriverManager.getConnection("jdbc:mysql://localhost:3306/clinica_saude",
							"root", "123456789");

					// PEGAR VALORES DAS CAIXAS DE TEXTOS:
					
					// int idalunos=Integer.parseInt(txtidalunos.getText());

					String cpf = (txtcpf.getText());

					// EXCLUIR DADOS ATRAVÉS DE LINGUAGEM SQL:
					String delete = "delete from cliente where cpf=?";

					// PREPARANDO PARA EXCLUIR:
					PreparedStatement statement = conexao.prepareStatement(delete);
					statement.setString(1, cpf);
					txtcpf.setText("");
					txtnome.setText("");
					txtemail.setText("");
					txttelefone.setText("");
				    buttonGroup.clearSelection(); // excluir n banco masculino / feminino
				    comboestado_civil.setSelectedIndex(0);
				    checksus.setSelected(false);
				    checkplano.setSelected(false);
				    checkparticular.setSelected(false);
					
					
                    int resultado = statement.executeUpdate();

					// TRATANDO CONDIÇÃO PARA SABER A LINHA DO CADASTRO FOI EXCLUIDA:
					if (resultado > 0) {
						JOptionPane.showMessageDialog(null, "Cliente excluido COM SUCESSO!");
					} else {
						JOptionPane.showMessageDialog(null, "ERRO DE CADASTRO, CONFIRA OS DADOS E TENTE NOVAMENTE!");
					}

					// TRATANDO CONEXÃO COM BANCO DE DADOS SIM OU NÃO:
				} catch (Exception erro) {
					erro.printStackTrace();
					JOptionPane.showMessageDialog(null, "ERRO DE CONEXÃO COM BANCO DE DADOS");
				}
			}
		});

		JButton btnAlterar = new JButton("ALTERAR");
		btnAlterar.setBackground(new Color(255, 255, 0));
		btnAlterar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				try {

					// INVOCAR O CONECTOR DO BANCO DE DADOS:
					Class.forName("com.mysql.cj.jdbc.Driver");

					// REALIZAR A CONEXÃO COM BANCO DE DADOS:
					Connection conexao = DriverManager.getConnection("jdbc:mysql://localhost:3306/clinica_saude",
							"root", "123456789");

					// PEGAR VALORES DAS CAIXAS DE TEXTOS:
					String cpf = (txtcpf.getText());

					String nome = txtnome.getText();

					String telefone = txttelefone.getText();

					String email = txtemail.getText();

					String sexo = "";

					String estado_civil = comboestado_civil.getSelectedItem().toString();
					
					String atendimento = "";
					
					if (checksus.isSelected()) atendimento += "sus ";
					if (checkplano.isSelected()) atendimento += "plano_de_saúde ";
					if (checkparticular.isSelected()) atendimento += "particular ";

					// RADIO BUTTON
					if (radioMasculino.getModel() == buttonGroup.getSelection()) {
						sexo = "Masculino";
					} else if (radioFeminino.getModel() == buttonGroup.getSelection()) {
						sexo = "Feminino";
					} else {
						JOptionPane.showMessageDialog(null, "Selecione o sexo!");
						return; // Impede o cadastro se nenhum sexo for selecionado
					}

					// ATUALIZAR DADOS ATRAVÉS DE LINGUAGEM SQL:
					String atualizar = "UPDATE cliente SET nome = ?,  telefone = ?,  email = ?, sexo = ?, estado_civil = ?, atendimento = ? WHERE cpf = ?";

					// PREPARANDO PARA ENVIAR:
					PreparedStatement statement = conexao.prepareStatement(atualizar);

					statement.setString(1, nome);
					statement.setString(2, telefone);
					statement.setString(3, email);
					statement.setString(4, sexo);
					statement.setString(5 , estado_civil);
					statement.setString(6 , atendimento.trim());
					statement.setString(7, cpf);

					int resultado = statement.executeUpdate();

					// TRATANDO CONDIÇÃO PARA SABER SE A ATUALIZAÇÃO FOI BEM-SUCEDIDA:

					if (resultado > 0) {
						JOptionPane.showMessageDialog(null, "DADOS ATUALIZADOS COM SUCESSO!");
					} else {
						JOptionPane.showMessageDialog(null,
								"ERRO AO ATUALIZAR DADOS, CONFIRA OS DADOS E TENTE NOVAMENTE!");
					}

					// FECHAR CONEXÃO COM BANCO DE DADOS:
					conexao.close();

				} catch (Exception erro) {
					erro.printStackTrace();
					JOptionPane.showMessageDialog(null, "ERRO DE CONEXÃO COM BANCO DE DADOS");
				}
			}

		});
		JButton btnConsultar = new JButton("CONSULTAR");
		btnConsultar.setBackground(new Color(255, 255, 0));
		btnConsultar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					Class.forName("com.mysql.cj.jdbc.Driver");
					Connection conexao = DriverManager.getConnection("jdbc:mysql://localhost:3306/clinica_saude",
							"root", "123456789");

					String consulta = txtcpf.getText();
					
					PreparedStatement pesquisa = conexao.prepareStatement("SELECT * FROM cliente WHERE cpf = ?");
					pesquisa.setString(1, consulta);
					ResultSet resultado = pesquisa.executeQuery();

					if (resultado.next()) {
						String cpf = resultado.getString("cpf");
						String nome = resultado.getString("nome");
						String email = resultado.getString("email");
						String telefone = resultado.getString("telefone");
						String sexo = resultado.getString("sexo"); // Valor do banco (ex: "Masculino" ou "Feminino")
						String estado_civil = resultado.getString("estado_civil");
						String atendimento = resultado.getString("atendimento");
						
						
						
						// Preenche campos de texto
						txtcpf.setText(cpf);
						txtnome.setText(nome);
						txtemail.setText(email);
						txttelefone.setText(telefone);
						
						// ComboBox - Estado Civil
						comboestado_civil.setSelectedItem(estado_civil);
						

					    // CheckBox - Atendimento
					    String atendimentoLower = (atendimento != null) ? atendimento.toLowerCase() : "";
					    
					    // consultar o check box
					    checksus.setSelected(atendimentoLower.contains("sus"));
					    checkplano.setSelected(atendimentoLower.contains("plano_de_saúde") || atendimentoLower.contains("plano_de_saúde"));
					    checkparticular.setSelected(atendimentoLower.contains("particular") || atendimentoLower.contains("particular"));
						
						
						
						// Remove o bloco else de erro e permite múltiplas seleções
						if (atendimento.contains("Word")) {
						    checksus.setSelected(true);
						}
						if (atendimento.contains("Ingês")) {
						    checkplano.setSelected(true);
						}
						if (atendimento.contains("Programação")) {
						    checkparticular.setSelected(true);
						}
			
		
                         // radium button
						if (sexo.equals("Masculino")) {
						    radioMasculino.setSelected(true);
						} else if (sexo.equals("Feminino")) {
						    radioFeminino.setSelected(true);
						} else {
						    JOptionPane.showMessageDialog(null, "Selecione o sexo!");
						    return; // Impede o cadastro se nenhum sexo for selecionado
						}

						} else {
						    JOptionPane.showMessageDialog(null, "CLIENTE NÃO ENCONTRADO!");
						}
					
					
                        conexao.close();

						} catch (Exception erro) {
						    erro.printStackTrace();
						    JOptionPane.showMessageDialog(null, "ERRO DE CONEXÃO COM BANCO DE DADOS");
						}
						}
	
						    
							});

		txtcpf = new JTextField();
		txtcpf.setColumns(10);
		txtcpf.setFont(new Font("Tahoma", Font.BOLD, 15));
		txtcpf.setBackground(new Color(106, 106, 255));
		
		
		comboestado_civil.setModel(new DefaultComboBoxModel(new String[] {"Solteiro(a)", "Casado(a)"}));
		
		JLabel lblNewLabel_5 = new JLabel("ESTADO CIVIL:");
		lblNewLabel_5.setFont(new Font("Tahoma", Font.BOLD, 15));
		
		
		
		JLabel lblNewLabel_6 = new JLabel("ATENDIMENTO:");
		lblNewLabel_6.setFont(new Font("Tahoma", Font.BOLD, 15));
		GroupLayout gl_contentPane = new GroupLayout(contentPane);
		gl_contentPane.setHorizontalGroup(
			gl_contentPane.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_contentPane.createSequentialGroup()
					.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_contentPane.createSequentialGroup()
							.addGap(23)
							.addComponent(lblNewLabel)
							.addGap(126)
							.addComponent(txtcpf, GroupLayout.PREFERRED_SIZE, 424, GroupLayout.PREFERRED_SIZE)
							.addGap(68)
							.addComponent(lblNewLabel_5))
						.addGroup(gl_contentPane.createSequentialGroup()
							.addGap(20)
							.addComponent(lblNewLabel_1)
							.addGap(614)
							.addComponent(comboestado_civil, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_contentPane.createSequentialGroup()
							.addGroup(gl_contentPane.createParallelGroup(Alignment.TRAILING, false)
								.addGroup(gl_contentPane.createSequentialGroup()
									.addGap(23)
									.addComponent(lblNewLabel_3)
									.addGap(85)
									.addComponent(txttelefone, GroupLayout.PREFERRED_SIZE, 424, GroupLayout.PREFERRED_SIZE))
								.addGroup(gl_contentPane.createSequentialGroup()
									.addGap(20)
									.addComponent(lblNewLabel_4_1)
									.addGap(85)
									.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
										.addGroup(gl_contentPane.createSequentialGroup()
											.addGap(7)
											.addComponent(lblNewLabel_4))
										.addComponent(btnSalvar)
										.addComponent(btnLimpar, GroupLayout.PREFERRED_SIZE, 91, GroupLayout.PREFERRED_SIZE)
										.addComponent(radioMasculino, GroupLayout.PREFERRED_SIZE, 103, GroupLayout.PREFERRED_SIZE))
									.addGap(19)
									.addGroup(gl_contentPane.createParallelGroup(Alignment.TRAILING)
										.addGroup(gl_contentPane.createSequentialGroup()
											.addGroup(gl_contentPane.createParallelGroup(Alignment.TRAILING)
												.addComponent(btnConsultar, GroupLayout.PREFERRED_SIZE, 188, GroupLayout.PREFERRED_SIZE)
												.addComponent(btnAlterar, GroupLayout.PREFERRED_SIZE, 188, GroupLayout.PREFERRED_SIZE))
											.addGap(28)
											.addGroup(gl_contentPane.createParallelGroup(Alignment.TRAILING)
												.addComponent(btnExcluir, GroupLayout.PREFERRED_SIZE, 89, GroupLayout.PREFERRED_SIZE)
												.addComponent(btnSair, GroupLayout.PREFERRED_SIZE, 89, GroupLayout.PREFERRED_SIZE)))
										.addComponent(radioFeminino, GroupLayout.PREFERRED_SIZE, 103, GroupLayout.PREFERRED_SIZE)))
								.addGroup(gl_contentPane.createSequentialGroup()
									.addGap(23)
									.addComponent(lblNewLabel_2)
									.addPreferredGap(ComponentPlacement.RELATED, 101, Short.MAX_VALUE)
									.addGroup(gl_contentPane.createParallelGroup(Alignment.TRAILING)
										.addGroup(gl_contentPane.createSequentialGroup()
											.addComponent(txtnome, GroupLayout.PREFERRED_SIZE, 424, GroupLayout.PREFERRED_SIZE)
											.addGap(3))
										.addComponent(txtemail, GroupLayout.PREFERRED_SIZE, 427, GroupLayout.PREFERRED_SIZE))))
							.addGap(64)
							.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING, false)
								.addComponent(checkparticular, GroupLayout.PREFERRED_SIZE, 102, GroupLayout.PREFERRED_SIZE)
								.addComponent(lblNewLabel_6, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
								.addComponent(checksus, GroupLayout.PREFERRED_SIZE, 93, GroupLayout.PREFERRED_SIZE)
								.addComponent(checkplano, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
					.addGap(48))
		);
		gl_contentPane.setVerticalGroup(
			gl_contentPane.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_contentPane.createSequentialGroup()
					.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_contentPane.createSequentialGroup()
							.addGap(35)
							.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
								.addGroup(gl_contentPane.createSequentialGroup()
									.addGap(5)
									.addComponent(lblNewLabel))
								.addComponent(txtcpf, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)))
						.addGroup(gl_contentPane.createSequentialGroup()
							.addGap(38)
							.addComponent(lblNewLabel_5)))
					.addGap(30)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
						.addComponent(lblNewLabel_1)
						.addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
							.addComponent(comboestado_civil, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
							.addComponent(txtnome, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)))
					.addGap(32)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.TRAILING)
						.addGroup(gl_contentPane.createSequentialGroup()
							.addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
								.addComponent(lblNewLabel_6)
								.addComponent(txtemail, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
							.addGap(18))
						.addGroup(gl_contentPane.createSequentialGroup()
							.addComponent(lblNewLabel_2)
							.addGap(20)))
					.addGroup(gl_contentPane.createParallelGroup(Alignment.TRAILING)
						.addGroup(gl_contentPane.createSequentialGroup()
							.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
								.addGroup(gl_contentPane.createSequentialGroup()
									.addGap(5)
									.addComponent(lblNewLabel_3))
								.addComponent(txttelefone, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
							.addGap(7))
						.addGroup(gl_contentPane.createSequentialGroup()
							.addComponent(checksus)
							.addGap(18)))
					.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_contentPane.createSequentialGroup()
							.addGap(25)
							.addComponent(lblNewLabel_4_1))
						.addGroup(gl_contentPane.createSequentialGroup()
							.addGap(21)
							.addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
								.addComponent(radioMasculino)
								.addComponent(radioFeminino))
							.addPreferredGap(ComponentPlacement.UNRELATED)
							.addComponent(lblNewLabel_4)
							.addGap(20)
							.addComponent(btnSalvar))
						.addGroup(gl_contentPane.createSequentialGroup()
							.addGap(68)
							.addComponent(btnConsultar))
						.addGroup(gl_contentPane.createSequentialGroup()
							.addGap(11)
							.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
								.addGroup(gl_contentPane.createSequentialGroup()
									.addGap(57)
									.addComponent(btnExcluir))
								.addGroup(gl_contentPane.createSequentialGroup()
									.addPreferredGap(ComponentPlacement.RELATED)
									.addComponent(checkplano)
									.addGap(27)
									.addComponent(checkparticular)))))
					.addGap(28)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
							.addComponent(btnLimpar)
							.addComponent(btnAlterar))
						.addComponent(btnSair)))
		);
		contentPane.setLayout(gl_contentPane);
	}
}