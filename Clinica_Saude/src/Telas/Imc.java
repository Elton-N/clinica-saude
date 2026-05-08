package Telas;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.ImageIcon;
import java.awt.Toolkit;

public class Imc extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane; // Painel principal que conterá os outros componentes
	private JTextField txtaltura; // Campo de texto para inserir a altura
	private JTextField txtpeso; // Campo de texto para inserir o peso
	private JTextField txtresultado; // Campo de texto para exibir o resultado do IMC
	private JTextField txtsituacao; // Campo de texto para exibir a situação do IMC

	public static void main(String[] args) {
		// Método principal que inicia a aplicação Swing
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Imc frame = new Imc(); // Cria uma instância da tela de IMC
					frame.setVisible(true); // Torna a janela visível
					frame.setLocationRelativeTo(null); // Centraliza a janela na tela
				} catch (Exception e) {
					e.printStackTrace(); // Imprime qualquer erro que ocorra
				}
			}
		});
	}

	// Construtor da classe Imc
	public Imc() {
		setBackground(new Color(0, 128, 0));
		setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\elton\\Downloads\\scale (1).png"));
		setTitle("TABELA IMC"); // Define o título da janela
		setResizable(false); // Impede que o usuário redimensione a janela
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Define a operação padrão ao fechar a janela
		setBounds(100, 100, 906, 412); // Define as dimensões e a posição inicial da janela
		contentPane = new JPanel(); // Cria um novo painel
		contentPane.setForeground(new Color(138, 138, 0));
		contentPane.setBackground(new Color(149, 202, 255)); // Define a cor de fundo do painel para azul
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5)); // Define uma borda vazia ao redor do painel

		setContentPane(contentPane); // Define o painel como o content pane da janela

		JLabel lblNewLabel = new JLabel("Altura: (ex: 1.77)"); // Cria um rótulo para o campo de altura
		lblNewLabel.setForeground(new Color(113, 0, 0));
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 15)); // Define a fonte do rótulo

		JLabel lblNewLabel_1 = new JLabel("IMC"); // Cria um rótulo para o título IMC
		lblNewLabel_1.setForeground(new Color(255, 0, 0));
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 15)); // Define a fonte do rótulo

		JLabel lblPesoExe = new JLabel("Peso: (ex: 77.2)"); // Cria um rótulo para o campo de peso
		lblPesoExe.setForeground(new Color(113, 0, 0));
		lblPesoExe.setFont(new Font("Tahoma", Font.BOLD, 15)); // Define a fonte do rótulo

		txtaltura = new JTextField(); // Cria um campo de texto para a altura
		txtaltura.setBackground(new Color(211, 211, 211));
		txtaltura.setFont(new Font("Tahoma", Font.BOLD, 15));
		txtaltura.setForeground(new Color(0, 0, 255));
		txtaltura.setColumns(10); // Define o número de colunas do campo de texto

		txtpeso = new JTextField(); // Cria um campo de texto para o peso
		txtpeso.setBackground(new Color(211, 211, 211));
		txtpeso.setFont(new Font("Tahoma", Font.BOLD, 15));
		txtpeso.setForeground(new Color(0, 0, 255));
		txtpeso.setColumns(10); // Define o número de colunas do campo de texto

		txtresultado = new JTextField(); // Cria um campo de texto para o resultado do IMC
		txtresultado.setFont(new Font("Tahoma", Font.BOLD, 15));
		txtresultado.setColumns(10); // Define o número de colunas do campo de texto
		txtresultado.setEditable(false); // Impede que o usuário edite o campo de resultado

		JButton btnCalcular = new JButton("CALCULAR:"); // Cria um botão para calcular o IMC
		btnCalcular.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnCalcular.setBackground(new Color(151, 255, 203));
		btnCalcular.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// Evento ao clicar no botão Calcular
				
				try {
					double altura = Double.parseDouble(txtaltura.getText()); // Obtém e converte a altura para double
					double peso = Double.parseDouble(txtpeso.getText()); // Obtém e converte o peso para double

					// Verifica se a altura ou o peso são valores não positivos
					if (altura <= 0 || peso <= 0) {
						JOptionPane.showMessageDialog(null,
								"<html><font color='#D32F2F' size='4'>Por favor, insira valores positivos para altura e peso.</font></html>",
								"<html><font color='#D32F2F'>Erro</font></html>", JOptionPane.ERROR_MESSAGE);
						return; // Sai do método se os valores não forem válidos
					}

					double imc = peso / (altura * altura); // Calcula o IMC
					imc = Math.round(imc * 100.0) / 100.0; // Arredonda o IMC para duas casas decimais

					txtresultado.setFont(new Font("Segoe UI", Font.BOLD, 14)); // Define a fonte do campo de resultado
					txtresultado.setForeground(new Color(0, 77, 64)); // Define a cor do texto do campo de resultado
					txtresultado.setText(String.valueOf(imc)); // Exibe o valor do IMC no campo de resultado

					String situacao; // Variável para armazenar a situação do IMC
					Color corSituacao; // Variável para armazenar a cor da situação

					// Determina a situação do IMC e a cor correspondente
					if (imc < 18.5) {
						situacao = "Abaixo do peso";
						corSituacao = new Color(2, 136, 209); // Azul
					
					} else if (imc < 25) {
						situacao = "Peso normal";
						corSituacao = new Color(46, 125, 50); // Verde
					
					} else if (imc < 30) {
						situacao = "Sobrepeso";
						corSituacao = new Color(245, 127, 23); // Laranja
					
					} else if (imc < 35) {
						situacao = "Obesidade grau I";
						corSituacao = new Color(211, 47, 47); // Vermelho
					} else if (imc < 40) {
						situacao = "Obesidade grau II";
						corSituacao = new Color(194, 24, 91); // Rosa
					
					} else {
						situacao = "Obesidade grau III";
						corSituacao = new Color(123, 31, 162); // Roxo
					}

					txtsituacao.setFont(new Font("Segoe UI", Font.BOLD, 14)); // Define a fonte do campo de situação
					txtsituacao.setForeground(corSituacao); // Define a cor do texto do campo de situação
					txtsituacao.setText(situacao); // Exibe a situação do IMC no campo de situação

				} catch (NumberFormatException ex) {
					// Captura erro se o usuário inserir um valor não numérico
					JOptionPane.showMessageDialog(null,
							"<html><font color='#D32F2F' size='4'>Por favor, insira valores numéricos válidos.</font></html>",
							"<html><font color='#D32F2F'>Erro</font></html>", JOptionPane.ERROR_MESSAGE);
				}
			}
		});

		JButton btnLimpar = new JButton("LIMPAR:"); // Cria um botão para limpar os campos
		btnLimpar.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnLimpar.setForeground(new Color(255, 0, 0));
		btnLimpar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				// Evento ao clicar no botão Limpar
				txtaltura.setText(""); // Limpa o campo de altura
				txtpeso.setText(""); // Limpa o campo de peso
				txtsituacao.setText(""); // Limpa o campo de situação
				txtresultado.setText(""); // Limpa o campo de resultado
			}
		});

		JLabel lblResultado = new JLabel("Resultado"); // Cria um rótulo para o resultado
		lblResultado.setFont(new Font("Tahoma", Font.BOLD, 15)); // Define a fonte do rótulo

		JLabel lblSituao = new JLabel("Situação"); // Cria um rótulo para a situação
		lblSituao.setForeground(new Color(0, 0, 206));
		lblSituao.setBackground(new Color(247, 247, 0));
		lblSituao.setFont(new Font("Tahoma", Font.BOLD, 15)); // Define a fonte do rótulo

		txtsituacao = new JTextField(); // Cria um campo de texto para a situação
		txtsituacao.setFont(new Font("Tahoma", Font.BOLD, 15));
		txtsituacao.setForeground(new Color(213, 213, 213));
		txtsituacao.setColumns(10); // Define o número de colunas do campo de texto
		txtsituacao.setEditable(false); // Impede que o usuário edite o campo de situação

		JButton btnLegenda = new JButton("LEGENDA"); // Cria um botão para exibir a legenda do IMC
		btnLegenda.setBackground(new Color(247, 247, 0));
		btnLegenda.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnLegenda.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				// Evento ao clicar no botão Legenda
				String legenda = "IMC:                                  Classificação:\n\n"
						+ "Abaixo de 18,5                     Abaixo do peso\n\n"
						+ "Entre 18,6 e 24,9                  Peso ideal (Parabéns)\n\n"
						+ "Entre 25,0 e 29,9                  Levemente acima do peso\n\n"
						+ "Entre 30,0 e 34,9                  Obesidade grau 1\n\n"
						+ "Entre 35,0 e 39,9                  Obesidade grau 2 (Severa)\n\n"
						+ "Acima de 40                        Obesidade 3 (Mórbida)";

				// Exibe a legenda em uma caixa de diálogo
				JOptionPane.showMessageDialog(null, legenda, "Legenda IMC", JOptionPane.INFORMATION_MESSAGE);
			}

		});
		
		JLabel lblNewLabel_2 = new JLabel("");
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setIcon(new ImageIcon("C:\\Users\\elton\\Downloads\\scale.png"));
		
		JLabel lblNewLabel_3_1 = new JLabel("");
		lblNewLabel_3_1.setIcon(new ImageIcon("C:\\Users\\elton\\Downloads\\scale.png"));
		// Define o layout da contentPane usando GroupLayout para organizar os
		// componentes
		GroupLayout gl_contentPane = new GroupLayout(contentPane);
		gl_contentPane.setHorizontalGroup(
			gl_contentPane.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_contentPane.createSequentialGroup()
					.addGap(42)
					.addComponent(lblNewLabel)
					.addGap(107)
					.addComponent(lblPesoExe)
					.addPreferredGap(ComponentPlacement.RELATED, 305, Short.MAX_VALUE)
					.addComponent(lblSituao, GroupLayout.PREFERRED_SIZE, 138, GroupLayout.PREFERRED_SIZE)
					.addGap(35))
				.addGroup(gl_contentPane.createSequentialGroup()
					.addContainerGap(557, Short.MAX_VALUE)
					.addComponent(lblNewLabel_2, GroupLayout.PREFERRED_SIZE, 45, GroupLayout.PREFERRED_SIZE)
					.addGap(280))
				.addGroup(gl_contentPane.createSequentialGroup()
					.addGap(220)
					.addComponent(lblNewLabel_1)
					.addContainerGap(631, Short.MAX_VALUE))
				.addGroup(gl_contentPane.createSequentialGroup()
					.addGroup(gl_contentPane.createParallelGroup(Alignment.TRAILING, false)
						.addGroup(Alignment.LEADING, gl_contentPane.createSequentialGroup()
							.addGap(33)
							.addComponent(btnCalcular)
							.addGap(18)
							.addComponent(txtresultado, GroupLayout.PREFERRED_SIZE, 148, GroupLayout.PREFERRED_SIZE)
							.addGap(18)
							.addComponent(btnLimpar)
							.addPreferredGap(ComponentPlacement.RELATED, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
							.addComponent(lblNewLabel_3_1, GroupLayout.PREFERRED_SIZE, 72, GroupLayout.PREFERRED_SIZE))
						.addGroup(Alignment.LEADING, gl_contentPane.createSequentialGroup()
							.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING, false)
								.addGroup(gl_contentPane.createSequentialGroup()
									.addGap(42)
									.addComponent(txtaltura, GroupLayout.PREFERRED_SIZE, 148, GroupLayout.PREFERRED_SIZE)
									.addGap(97)
									.addComponent(txtpeso, GroupLayout.PREFERRED_SIZE, 148, GroupLayout.PREFERRED_SIZE)
									.addGap(83))
								.addGroup(Alignment.TRAILING, gl_contentPane.createSequentialGroup()
									.addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
									.addComponent(lblResultado, GroupLayout.PREFERRED_SIZE, 148, GroupLayout.PREFERRED_SIZE)
									.addGap(176)))
							.addComponent(lblNewLabel_3, GroupLayout.PREFERRED_SIZE, 72, GroupLayout.PREFERRED_SIZE)))
					.addPreferredGap(ComponentPlacement.RELATED, 78, Short.MAX_VALUE)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.TRAILING)
						.addGroup(gl_contentPane.createSequentialGroup()
							.addComponent(btnLegenda, GroupLayout.PREFERRED_SIZE, 104, GroupLayout.PREFERRED_SIZE)
							.addGap(71))
						.addGroup(gl_contentPane.createSequentialGroup()
							.addComponent(txtsituacao, GroupLayout.PREFERRED_SIZE, 168, GroupLayout.PREFERRED_SIZE)
							.addGap(46))))
		);
		gl_contentPane.setVerticalGroup(
			gl_contentPane.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_contentPane.createSequentialGroup()
					.addComponent(lblNewLabel_1)
					.addGap(32)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
						.addComponent(lblNewLabel)
						.addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
							.addComponent(lblPesoExe)
							.addComponent(lblSituao, GroupLayout.PREFERRED_SIZE, 19, GroupLayout.PREFERRED_SIZE)))
					.addPreferredGap(ComponentPlacement.RELATED)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
						.addComponent(lblNewLabel_3)
						.addGroup(gl_contentPane.createSequentialGroup()
							.addComponent(lblNewLabel_2)
							.addGap(23)
							.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
								.addComponent(txtaltura, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
								.addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
									.addComponent(txtpeso, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
									.addComponent(txtsituacao, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)))
							.addGap(71)
							.addComponent(lblResultado, GroupLayout.PREFERRED_SIZE, 19, GroupLayout.PREFERRED_SIZE)))
					.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_contentPane.createSequentialGroup()
							.addPreferredGap(ComponentPlacement.RELATED, 32, Short.MAX_VALUE)
							.addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
								.addComponent(btnCalcular)
								.addComponent(txtresultado, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
								.addComponent(btnLimpar))
							.addGap(94))
						.addGroup(gl_contentPane.createSequentialGroup()
							.addGap(5)
							.addGroup(gl_contentPane.createParallelGroup(Alignment.TRAILING)
								.addComponent(btnLegenda)
								.addComponent(lblNewLabel_3_1, GroupLayout.PREFERRED_SIZE, 64, GroupLayout.PREFERRED_SIZE))
							.addContainerGap())))
		);
		contentPane.setLayout(gl_contentPane); // Define o layout do painel principal
	}
}