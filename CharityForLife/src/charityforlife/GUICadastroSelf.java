package charityforlife;

import java.awt.Color;
import java.awt.Font;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class GUICadastroSelf extends javax.swing.JFrame {

    public GUICadastroSelf() {
        initComponents();
        // Define o tamanho fixo da janela para evitar que ela abra "encolhida"
        this.setSize(550, 650); 
        this.setLocationRelativeTo(null); // Centraliza na tela
        aplicarEstilo();
    }

    private void aplicarEstilo() {
        Color fundo = new Color(240, 245, 250);
        Color azulForte = new Color(25, 118, 210);
        Color amarelo = new Color(255, 193, 7);
        
        // Fundo do painel
        jPanel1.setBackground(fundo);
        
        // Título
        lblTitulo.setForeground(azulForte);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 24));
        
        // Botões
        btnCadastrar.setBackground(amarelo);
        btnCadastrar.setForeground(Color.BLACK);
        btnCadastrar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        // Botão Voltar (Estilo Seta)
        btnVoltar.setBackground(fundo); // Mesma cor do fundo para parecer transparente
        btnVoltar.setForeground(azulForte);
        btnVoltar.setFont(new Font("Arial", Font.BOLD, 24));
        btnVoltar.setBorder(null); // Remove a borda padrão
        btnVoltar.setFocusPainted(false); // Remove o foco visual ao clicar
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        
        // Botão Voltar (Seta)
        btnVoltar = new javax.swing.JButton();

        // Labels e Campos
        jLabel2 = new javax.swing.JLabel(); // Nome
        txtNome = new javax.swing.JTextField();
        
        jLabel7 = new javax.swing.JLabel(); // CPF
        txtCpf = new javax.swing.JTextField();
        
        jLabel3 = new javax.swing.JLabel(); // Email
        txtEmail = new javax.swing.JTextField();
        
        jLabel4 = new javax.swing.JLabel(); // Telefone
        txtTelefone = new javax.swing.JTextField();
        
        jLabelEnd = new javax.swing.JLabel(); // Endereço
        txtEndereco = new javax.swing.JTextField();
        
        jLabel5 = new javax.swing.JLabel(); // Interesse
        comboInteresse = new javax.swing.JComboBox<>();
        
        jLabel6 = new javax.swing.JLabel(); // Disponibilidade
        comboDisponibilidade = new javax.swing.JComboBox<>();
        
        btnCadastrar = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Junte-se a nós!");
        setResizable(false);
        
        // --- CONFIGURAÇÃO DO LAYOUT MANUAL (ABSOLUTO) ---
        jPanel1.setLayout(null); 

        // Botão Voltar (Seta no topo esquerdo)
        btnVoltar.setText("←"); // Seta Unicode
        btnVoltar.setToolTipText("Voltar para o Login");
        btnVoltar.setBounds(10, 10, 50, 40); // Posição no canto superior esquerdo
        btnVoltar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnVoltar.addActionListener(evt -> btnVoltarActionPerformed(evt));
        jPanel1.add(btnVoltar);

        // Título
        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitulo.setText("Seja um Voluntário");
        lblTitulo.setBounds(0, 20, 530, 40); // x, y, largura, altura
        jPanel1.add(lblTitulo);

        // Nome
        jLabel2.setText("Nome Completo:");
        jLabel2.setBounds(40, 80, 150, 20);
        jPanel1.add(jLabel2);
        
        txtNome.setBounds(40, 100, 450, 30);
        jPanel1.add(txtNome);

        // CPF
        jLabel7.setText("CPF (Obrigatório):");
        jLabel7.setBounds(40, 140, 150, 20);
        jPanel1.add(jLabel7);
        
        txtCpf.setBounds(40, 160, 450, 30);
        jPanel1.add(txtCpf);

        // Email e Telefone (Lado a Lado)
        jLabel3.setText("Email:");
        jLabel3.setBounds(40, 200, 100, 20);
        jPanel1.add(jLabel3);
        
        txtEmail.setBounds(40, 220, 240, 30);
        jPanel1.add(txtEmail);
        
        jLabel4.setText("Telefone:");
        jLabel4.setBounds(290, 200, 100, 20);
        jPanel1.add(jLabel4);
        
        txtTelefone.setBounds(290, 220, 200, 30);
        jPanel1.add(txtTelefone);

        // Endereço
        jLabelEnd.setText("Endereço:");
        jLabelEnd.setBounds(40, 260, 100, 20);
        jPanel1.add(jLabelEnd);
        
        txtEndereco.setBounds(40, 280, 450, 30);
        jPanel1.add(txtEndereco);

        // Interesse e Disponibilidade
        jLabel5.setText("Interesse:");
        jLabel5.setBounds(40, 320, 100, 20);
        jPanel1.add(jLabel5);
        
        comboInteresse.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecione...", "Casa de Repouso", "Orfanato", "Ambos" }));
        comboInteresse.setBounds(40, 340, 210, 30);
        jPanel1.add(comboInteresse);
        
        jLabel6.setText("Disponibilidade:");
        jLabel6.setBounds(270, 320, 100, 20);
        jPanel1.add(jLabel6);
        
        comboDisponibilidade.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecione...", "Manhã", "Tarde", "Noite", "Fim de Semana" }));
        comboDisponibilidade.setBounds(270, 340, 220, 30);
        jPanel1.add(comboDisponibilidade);

        // Botão Cadastrar
        btnCadastrar.setText("Confirmar Cadastro");
        btnCadastrar.setBounds(40, 400, 450, 45);
        btnCadastrar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnCadastrar.addActionListener(evt -> btnCadastrarActionPerformed(evt));
        jPanel1.add(btnCadastrar);

        // Rodapé
        jLabel8.setForeground(new java.awt.Color(102, 102, 102));
        jLabel8.setText("Seus dados estarão seguros conosco.");
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setBounds(0, 460, 530, 20);
        jPanel1.add(jLabel8);

        // Configuração final do Frame
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 550, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 600, Short.MAX_VALUE)
        );

        pack();
    }

    private void btnVoltarActionPerformed(java.awt.event.ActionEvent evt) {
        new GUILogin().setVisible(true);
        this.dispose();
    }

    private void btnCadastrarActionPerformed(java.awt.event.ActionEvent evt) {
        String nome = txtNome.getText();
        String cpf = txtCpf.getText();
        String email = txtEmail.getText();
        String telefone = txtTelefone.getText();
        String endereco = txtEndereco.getText();
        String interesse = (String) comboInteresse.getSelectedItem();
        String disp = (String) comboDisponibilidade.getSelectedItem();

        if (nome.isEmpty() || cpf.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nome, CPF e Email são obrigatórios!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String sql = "INSERT INTO voluntarios (nome, cpf, email, telefone, endereco, tipo_interesse, disponibilidade) VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, nome);
            pstmt.setString(2, cpf);
            pstmt.setString(3, email);
            pstmt.setString(4, telefone);
            pstmt.setString(5, endereco);
            pstmt.setString(6, interesse);
            pstmt.setString(7, disp);
            
            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "Cadastro realizado com sucesso!");
            
            new GUILogin().setVisible(true);
            this.dispose();
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro no banco: " + e.getMessage());
        }
    }
    
    // Declaração de Variáveis
    private javax.swing.JButton btnCadastrar;
    private javax.swing.JButton btnVoltar; // Agora é a seta
    private javax.swing.JComboBox<String> comboDisponibilidade;
    private javax.swing.JComboBox<String> comboInteresse;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabelEnd;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JTextField txtCpf;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtNome;
    private javax.swing.JTextField txtTelefone;
    private javax.swing.JTextField txtEndereco;
}