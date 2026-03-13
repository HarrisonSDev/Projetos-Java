package charityforlife;

import java.awt.Color;
import java.awt.Font;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class GUICadastroVoluntarios extends javax.swing.JFrame {

    DefaultTableModel tableModel;
    
    public GUICadastroVoluntarios() {
        initComponents();
        this.setLocationRelativeTo(null);
        tableModel = (DefaultTableModel) tabelaVoluntarios.getModel();
        aplicarCoresEstilo();
        carregarVoluntarios();
    }
    
    private void aplicarCoresEstilo() {
        Color fundoPrincipal = new Color(240, 245, 250);
        Color corPrincipal = new Color(25, 118, 210);
        Color corBotao = new Color(255, 193, 7);
        
        panelPrincipal.setBackground(fundoPrincipal);
        panelFormulario.setBackground(Color.WHITE);
        panelBotoes.setBackground(Color.WHITE);
        
        lblTitulo.setForeground(corPrincipal);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 28));
        
        // Botão Voltar (Estilo Seta)
        btnVoltar.setBackground(fundoPrincipal);
        btnVoltar.setForeground(corPrincipal);
        btnVoltar.setFont(new Font("Arial", Font.BOLD, 24));
        btnVoltar.setBorder(null);
        btnVoltar.setFocusPainted(false);
        btnVoltar.setContentAreaFilled(false); // Transparente
        
        btnSalvar.setBackground(corBotao);
        btnSalvar.setForeground(Color.BLACK);
        btnAtualizar.setBackground(corBotao);
        btnAtualizar.setForeground(Color.BLACK);
        btnExcluir.setBackground(new Color(211, 47, 47));
        btnExcluir.setForeground(Color.WHITE);
        btnLimpar.setBackground(new Color(120, 120, 120));
        btnLimpar.setForeground(Color.WHITE);
        
        tabelaVoluntarios.getTableHeader().setBackground(corPrincipal);
        tabelaVoluntarios.getTableHeader().setForeground(Color.WHITE);
    }

    private String mascararCpf(String cpfReal) {
        if (cpfReal != null && cpfReal.length() >= 3) {
            return cpfReal.substring(0, 3) + ".***.***-**";
        }
        return "***";
    }

    private void carregarVoluntarios() {
        tableModel.setRowCount(0);
        String sql = "SELECT id, nome, email, telefone, endereco, tipo_interesse, disponibilidade, cpf FROM voluntarios";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                String cpfReal = rs.getString("cpf");
                String cpfSeguro = mascararCpf(cpfReal);
                
                tableModel.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("nome"),
                    cpfSeguro,
                    rs.getString("email"),
                    rs.getString("telefone"), 
                    rs.getString("endereco"), 
                    rs.getString("tipo_interesse"),
                    rs.getString("disponibilidade")
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar: " + e.getMessage());
        }
    }

    private void limparCampos() {
        txtId.setText("");
        txtNome.setText("");
        txtCpf.setText("");
        txtEmail.setText("");
        txtTelefone.setText("");
        txtEndereco.setText("");
        comboInteresse.setSelectedIndex(0);
        comboDisponibilidade.setSelectedIndex(0);
        
        txtCpf.setEditable(true);
        btnSalvar.setEnabled(true);
        btnAtualizar.setEnabled(false);
        btnExcluir.setEnabled(false);
    }

    // --- EVENTOS ---
    
    private void btnVoltarActionPerformed(java.awt.event.ActionEvent evt) {
        // Volta para a tela de login
        new GUILogin().setVisible(true);
        this.dispose();
    }

    private void btnSalvarActionPerformed(java.awt.event.ActionEvent evt) {
        String cpf = txtCpf.getText();
        String sql = "INSERT INTO voluntarios (nome, email, telefone, endereco, tipo_interesse, disponibilidade, cpf) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, txtNome.getText());
            pstmt.setString(2, txtEmail.getText());
            pstmt.setString(3, txtTelefone.getText());
            pstmt.setString(4, txtEndereco.getText());
            pstmt.setString(5, (String) comboInteresse.getSelectedItem());
            pstmt.setString(6, (String) comboDisponibilidade.getSelectedItem());
            pstmt.setString(7, cpf);
            
            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "Salvo com sucesso!");
            carregarVoluntarios();
            limparCampos();
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro: " + e.getMessage());
        }
    }

    private void btnAtualizarActionPerformed(java.awt.event.ActionEvent evt) {
        String sql = "UPDATE voluntarios SET nome=?, email=?, telefone=?, endereco=?, tipo_interesse=?, disponibilidade=? WHERE id=?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, txtNome.getText());
            pstmt.setString(2, txtEmail.getText());
            pstmt.setString(3, txtTelefone.getText());
            pstmt.setString(4, txtEndereco.getText());
            pstmt.setString(5, (String) comboInteresse.getSelectedItem());
            pstmt.setString(6, (String) comboDisponibilidade.getSelectedItem());
            pstmt.setInt(7, Integer.parseInt(txtId.getText()));
            
            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "Atualizado com sucesso!");
            carregarVoluntarios();
            limparCampos();
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao atualizar: " + e.getMessage());
        }
    }

    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {
        String sql = "DELETE FROM voluntarios WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
             
            pstmt.setInt(1, Integer.parseInt(txtId.getText()));
            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "Excluído!");
            carregarVoluntarios();
            limparCampos();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    private void btnLimparActionPerformed(java.awt.event.ActionEvent evt) {
        limparCampos();
    }

    private void tabelaVoluntariosMouseClicked(java.awt.event.MouseEvent evt) {
        int row = tabelaVoluntarios.getSelectedRow();
        if (row >= 0) {
            txtId.setText(tableModel.getValueAt(row, 0).toString());
            txtNome.setText(tableModel.getValueAt(row, 1).toString());
            txtCpf.setText(tableModel.getValueAt(row, 2).toString()); 
            txtCpf.setEditable(false);
            txtEmail.setText(tableModel.getValueAt(row, 3).toString());
            
            Object tel = tableModel.getValueAt(row, 4);
            txtTelefone.setText(tel != null ? tel.toString() : "");
            
            Object end = tableModel.getValueAt(row, 5);
            txtEndereco.setText(end != null ? end.toString() : "");
            
            comboInteresse.setSelectedItem(tableModel.getValueAt(row, 6).toString());
            comboDisponibilidade.setSelectedItem(tableModel.getValueAt(row, 7).toString());
            
            btnSalvar.setEnabled(false);
            btnAtualizar.setEnabled(true);
            btnExcluir.setEnabled(true);
        }
    }

    // --- INIT COMPONENTS ---
    @SuppressWarnings("unchecked")
    private void initComponents() {

        panelPrincipal = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        
        // Botão Voltar (Novo)
        btnVoltar = new javax.swing.JButton();
        btnVoltar.setText("←");
        btnVoltar.setToolTipText("Sair / Voltar ao Login");
        btnVoltar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnVoltar.addActionListener(evt -> btnVoltarActionPerformed(evt));

        jScrollPane1 = new javax.swing.JScrollPane();
        tabelaVoluntarios = new javax.swing.JTable();
        panelFormulario = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtId = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        txtNome = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtTelefone = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        comboInteresse = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
        comboDisponibilidade = new javax.swing.JComboBox<>();
        jLabelCpf = new javax.swing.JLabel();
        txtCpf = new javax.swing.JTextField();
        jLabelEnd = new javax.swing.JLabel();
        txtEndereco = new javax.swing.JTextField();

        panelBotoes = new javax.swing.JPanel();
        btnSalvar = new javax.swing.JButton();
        btnAtualizar = new javax.swing.JButton();
        btnExcluir = new javax.swing.JButton();
        btnLimpar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Admin - Gerenciamento");

        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitulo.setText("Gerenciamento de Voluntários");

        tabelaVoluntarios.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] { "ID", "Nome", "CPF", "Email", "Telefone", "Endereço", "Interesse", "Disp." }
        ) {
            boolean[] canEdit = new boolean [] { false, false, false, false, false, false, false, false };
            public boolean isCellEditable(int rowIndex, int columnIndex) { return canEdit [columnIndex]; }
        });
        tabelaVoluntarios.setRowHeight(25);
        tabelaVoluntarios.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tabelaVoluntariosMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tabelaVoluntarios);

        panelFormulario.setBorder(javax.swing.BorderFactory.createTitledBorder("Dados"));

        jLabel1.setText("ID:");
        txtId.setEditable(false);
        jLabel2.setText("Nome:");
        jLabel3.setText("Email:");
        jLabel4.setText("Tel:");
        jLabel5.setText("Interesse:");
        comboInteresse.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecione...", "Casa de Repouso", "Orfanato", "Ambos" }));
        jLabel6.setText("Disp:");
        comboDisponibilidade.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecione...", "Manhã", "Tarde", "Noite", "Fim de Semana" }));
        jLabelCpf.setText("CPF:");
        jLabelEnd.setText("Endereço:");

        // Layout do Formulário
        javax.swing.GroupLayout panelFormularioLayout = new javax.swing.GroupLayout(panelFormulario);
        panelFormulario.setLayout(panelFormularioLayout);
        panelFormularioLayout.setHorizontalGroup(
            panelFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFormularioLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelFormularioLayout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabelCpf)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtCpf, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelFormularioLayout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtNome, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelFormularioLayout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtTelefone, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabelEnd)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtEndereco))
                    .addGroup(panelFormularioLayout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(comboInteresse, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(comboDisponibilidade, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelFormularioLayout.setVerticalGroup(
            panelFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFormularioLayout.createSequentialGroup()
                .addGroup(panelFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtId)
                    .addComponent(jLabel1)
                    .addComponent(jLabelCpf)
                    .addComponent(txtCpf))
                .addGap(10)
                .addGroup(panelFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNome)
                    .addComponent(jLabel2)
                    .addComponent(txtEmail)
                    .addComponent(jLabel3))
                .addGap(10)
                .addGroup(panelFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtTelefone)
                    .addComponent(jLabel4)
                    .addComponent(txtEndereco)
                    .addComponent(jLabelEnd))
                .addGap(10)
                .addGroup(panelFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(comboInteresse)
                    .addComponent(jLabel5)
                    .addComponent(comboDisponibilidade)
                    .addComponent(jLabel6))
            )
        );

        panelBotoes.setLayout(new java.awt.GridLayout(1, 0, 20, 0));
        btnSalvar.setText("Salvar");
        btnSalvar.addActionListener(evt -> btnSalvarActionPerformed(evt));
        panelBotoes.add(btnSalvar);
        
        btnAtualizar.setText("Atualizar");
        btnAtualizar.setEnabled(false);
        btnAtualizar.addActionListener(evt -> btnAtualizarActionPerformed(evt));
        panelBotoes.add(btnAtualizar);
        
        btnExcluir.setText("Excluir");
        btnExcluir.setEnabled(false);
        btnExcluir.addActionListener(evt -> btnExcluirActionPerformed(evt));
        panelBotoes.add(btnExcluir);
        
        btnLimpar.setText("Limpar");
        btnLimpar.addActionListener(evt -> btnLimparActionPerformed(evt));
        panelBotoes.add(btnLimpar);

        // Layout Principal
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(panelPrincipal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE));
        layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(panelPrincipal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE));
        
        javax.swing.GroupLayout panelPrincipalLayout = new javax.swing.GroupLayout(panelPrincipal);
        panelPrincipal.setLayout(panelPrincipalLayout);
        panelPrincipalLayout.setHorizontalGroup(
            panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelPrincipalLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    // Linha do Título e Botão Voltar
                    .addGroup(panelPrincipalLayout.createSequentialGroup()
                        .addComponent(btnVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblTitulo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(jScrollPane1)
                    .addComponent(panelFormulario, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panelBotoes, javax.swing.GroupLayout.DEFAULT_SIZE, 800, Short.MAX_VALUE))
                .addContainerGap())
        );
        panelPrincipalLayout.setVerticalGroup(
            panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelPrincipalLayout.createSequentialGroup()
                .addGap(20)
                .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE) // Título e Botão na mesma linha
                    .addComponent(lblTitulo)
                    .addComponent(btnVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18)
                .addComponent(panelFormulario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18)
                .addComponent(panelBotoes, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }
    
    private javax.swing.JButton btnVoltar; // Declaração do botão novo
    private javax.swing.JButton btnAtualizar;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnLimpar;
    private javax.swing.JButton btnSalvar;
    private javax.swing.JComboBox<String> comboDisponibilidade;
    private javax.swing.JComboBox<String> comboInteresse;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabelCpf;
    private javax.swing.JLabel jLabelEnd;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel panelBotoes;
    private javax.swing.JPanel panelFormulario;
    private javax.swing.JPanel panelPrincipal;
    private javax.swing.JTable tabelaVoluntarios;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtNome;
    private javax.swing.JTextField txtTelefone;
    private javax.swing.JTextField txtCpf;
    private javax.swing.JTextField txtEndereco;
}