package interfaces;

import javax.swing.JOptionPane;
import controle.ControladorCadastroPatrocinadores;
import entidade.Patrocinador;
import entidade.Patrocinador.TipoPatrocinador;
import javax.swing.DefaultComboBoxModel;


public class JanelaCadastroPatrocinadores extends javax.swing.JFrame {
    
    ControladorCadastroPatrocinadores controlador;
    Patrocinador[] patrocinadores_cadastrados;
    
    public JanelaCadastroPatrocinadores(ControladorCadastroPatrocinadores controlador) {
        this.controlador = controlador;
        patrocinadores_cadastrados = Patrocinador.getVisões();
        initComponents();
        limparCampos(null);
    }
    
    @SuppressWarnings("unchecked")

    private void informarErro(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem, "Erro", JOptionPane.ERROR_MESSAGE);
    }
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        tipo_patrocinadorButtonGroup = new javax.swing.ButtonGroup();
        patrocinadores_cadastradosComboBox = new javax.swing.JComboBox();
        patrocinadores_cadastradosLabel = new javax.swing.JLabel();
        nomeLabel = new javax.swing.JLabel();
        tipo_patrocinadorLabel = new javax.swing.JLabel();
        tipo_patrocinadorPanel = new javax.swing.JPanel();
        empresaRadioButton = new javax.swing.JRadioButton();
        governoRadioButton = new javax.swing.JRadioButton();
        pessoaRadioButton = new javax.swing.JRadioButton();
        valorLabel = new javax.swing.JLabel();
        valorTextField = new javax.swing.JTextField();
        comandosPanel = new javax.swing.JPanel();
        inserirButton = new javax.swing.JButton();
        consultarButton = new javax.swing.JButton();
        alterarButton = new javax.swing.JButton();
        removerButton = new javax.swing.JButton();
        limparButton = new javax.swing.JButton();
        nomeTextField = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Cadastrar Patrocinadores");
        setSize(new java.awt.Dimension(0, 0));
        getContentPane().setLayout(new java.awt.GridBagLayout());

        patrocinadores_cadastradosComboBox.setModel(new DefaultComboBoxModel (patrocinadores_cadastrados));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(30, 1, 0, 0);
        getContentPane().add(patrocinadores_cadastradosComboBox, gridBagConstraints);

        patrocinadores_cadastradosLabel.setText("Patrocinadores Cadastrados");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(37, 119, 0, 0);
        getContentPane().add(patrocinadores_cadastradosLabel, gridBagConstraints);

        nomeLabel.setText("Nome");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(9, 225, 0, 0);
        getContentPane().add(nomeLabel, gridBagConstraints);

        tipo_patrocinadorLabel.setText("Tipo de Patrocinador");
        tipo_patrocinadorLabel.setToolTipText("");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(13, 156, 0, 0);
        getContentPane().add(tipo_patrocinadorLabel, gridBagConstraints);

        tipo_patrocinadorButtonGroup.add(empresaRadioButton);
        empresaRadioButton.setText("empresa");
        tipo_patrocinadorPanel.add(empresaRadioButton);

        tipo_patrocinadorButtonGroup.add(governoRadioButton);
        governoRadioButton.setMnemonic('\u0001');
        governoRadioButton.setText("governo");
        tipo_patrocinadorPanel.add(governoRadioButton);

        tipo_patrocinadorButtonGroup.add(pessoaRadioButton);
        pessoaRadioButton.setMnemonic('\u0002');
        pessoaRadioButton.setText("pessoa");
        tipo_patrocinadorPanel.add(pessoaRadioButton);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 2, 0, 0);
        getContentPane().add(tipo_patrocinadorPanel, gridBagConstraints);

        valorLabel.setText("Valor");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(10, 231, 0, 0);
        getContentPane().add(valorLabel, gridBagConstraints);

        valorTextField.setColumns(15);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(7, 4, 0, 0);
        getContentPane().add(valorTextField, gridBagConstraints);

        comandosPanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        inserirButton.setText("Inserir");
        inserirButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                inserirPatrocinador(evt);
            }
        });
        comandosPanel.add(inserirButton);

        consultarButton.setText("Consultar");
        consultarButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                consultarPatrocinador(evt);
            }
        });
        comandosPanel.add(consultarButton);

        alterarButton.setText("Alterar");
        alterarButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                alterarPatrocinador(evt);
            }
        });
        comandosPanel.add(alterarButton);

        removerButton.setText("Remover");
        removerButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                removerPatrocinador(evt);
            }
        });
        comandosPanel.add(removerButton);

        limparButton.setText("Limpar");
        limparButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                limparCampos(evt);
            }
        });
        comandosPanel.add(limparButton);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 6;
        gridBagConstraints.insets = new java.awt.Insets(11, 0, 22, 0);
        getContentPane().add(comandosPanel, gridBagConstraints);

        nomeTextField.setColumns(50);
        nomeTextField.setPreferredSize(new java.awt.Dimension(556, 22));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 1, 0, 10);
        getContentPane().add(nomeTextField, gridBagConstraints);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void limparCampos(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_limparCampos
        limparCampos();
    }//GEN-LAST:event_limparCampos

    private void inserirPatrocinador(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_inserirPatrocinador
        Patrocinador patrocinador = obterPatrocinadorInformado();
        String mensagem_erro = null;
        if (patrocinador != null) {
            mensagem_erro = controlador.inserirPatrocinador(patrocinador);
        } else {
            mensagem_erro = "Algum atributo do patrocinador não foi informado";
        }
        if (mensagem_erro == null) {
            Patrocinador visão = patrocinador.getVisão();
            patrocinadores_cadastradosComboBox.addItem(visão);
            patrocinadores_cadastradosComboBox.setSelectedItem(visão);
        } else
            informarErro(mensagem_erro);
    }//GEN-LAST:event_inserirPatrocinador

    private void consultarPatrocinador(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_consultarPatrocinador
        Patrocinador visão = (Patrocinador) patrocinadores_cadastradosComboBox.getSelectedItem();
        Patrocinador patrocinador = null;
        String mensagem_erro = null;
        if (visão != null) {
            patrocinador = Patrocinador.buscarPatrocinador(visão.getNome());
            if (patrocinador == null) {
                mensagem_erro = "Patrocinador não cadastrado";
            }
        } else {
            mensagem_erro = "Nenhum patrocinador selecionado";
        }
        if (mensagem_erro == null) {
            nomeTextField.setText(patrocinador.getNome());
            valorTextField.setText(Double.toString(patrocinador.getValor()));
            selecionarTipoPatrocinadorRadioButton(patrocinador.getTipoPatrocinador().ordinal());
        } else {
            informarErro(mensagem_erro);
        }
    }//GEN-LAST:event_consultarPatrocinador

    private void alterarPatrocinador(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_alterarPatrocinador
        Patrocinador patrocinador = obterPatrocinadorInformado();
        String mensagem_erro = null;
        if (patrocinador != null) {
            mensagem_erro = controlador.alterarPatrocinador(patrocinador);
        } else {
            mensagem_erro = "Algum atributo do patrocinador não foi informado";
        }
        if (mensagem_erro == null) {
            Patrocinador visão = getVisãoAlterada(patrocinador.getNome());
            if (visão != null) {
                visão.setValor(patrocinador.getValor());
                patrocinadores_cadastradosComboBox.updateUI();
                patrocinadores_cadastradosComboBox.setSelectedItem(visão);
            }
        } else {
            informarErro(mensagem_erro);
        };
    }//GEN-LAST:event_alterarPatrocinador

    private void removerPatrocinador(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_removerPatrocinador
        Patrocinador visão = (Patrocinador) patrocinadores_cadastradosComboBox.getSelectedItem();
        String mensagem_erro = null;
        if (visão != null) {
            mensagem_erro = controlador.removerPatrocinador(visão.getNome());
        } else {
            mensagem_erro = "Nenhum patrocinador selecionado";
        }
        if (mensagem_erro == null) {
            patrocinadores_cadastradosComboBox.removeItem(visão);
            limparCampos(null);
        } else {
            informarErro(mensagem_erro);
        };
    }//GEN-LAST:event_removerPatrocinador

    private void limparCampos() {
        nomeTextField.setText("");
        tipo_patrocinadorButtonGroup.clearSelection();
        valorTextField.setText("");
    }

    private Patrocinador obterPatrocinadorInformado() {
        String nome = nomeTextField.getText();
        if (nome.isEmpty()) {
            return null;
        }
        Patrocinador.TipoPatrocinador tipo_patrocinador = null;
        if (tipo_patrocinadorButtonGroup.getSelection() != null) {
            tipo_patrocinador = Patrocinador.TipoPatrocinador.values()[tipo_patrocinadorButtonGroup.getSelection().getMnemonic()];
        } else {
            return null;
        }
        String valor_str = valorTextField.getText();
        double valor = -1.0;
        if (!valor_str.isEmpty())
            valor = Double.parseDouble(valor_str);
        else
            return null;
        return new Patrocinador(nome, tipo_patrocinador, valor);
    }
    
    private void selecionarTipoPatrocinadorRadioButton(int índice_tipo_patrocinador) {
        switch (índice_tipo_patrocinador) {
            case 0:
                empresaRadioButton.setSelected(true);
                break;
            case 1:
                governoRadioButton.setSelected(true);
                break;
            case 2:
                pessoaRadioButton.setSelected(true);
                break;
        }
    }

    private Patrocinador getVisãoAlterada(String nome) {
        for (Patrocinador visão : patrocinadores_cadastrados) {
            if (visão.getNome().equals(nome)) {
                return visão;
            }
        }
        return null;
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton alterarButton;
    private javax.swing.JPanel comandosPanel;
    private javax.swing.JButton consultarButton;
    private javax.swing.JRadioButton empresaRadioButton;
    private javax.swing.JRadioButton governoRadioButton;
    private javax.swing.JButton inserirButton;
    private javax.swing.JButton limparButton;
    private javax.swing.JLabel nomeLabel;
    private javax.swing.JTextField nomeTextField;
    private javax.swing.JComboBox patrocinadores_cadastradosComboBox;
    private javax.swing.JLabel patrocinadores_cadastradosLabel;
    private javax.swing.JRadioButton pessoaRadioButton;
    private javax.swing.JButton removerButton;
    private javax.swing.ButtonGroup tipo_patrocinadorButtonGroup;
    private javax.swing.JLabel tipo_patrocinadorLabel;
    private javax.swing.JPanel tipo_patrocinadorPanel;
    private javax.swing.JLabel valorLabel;
    private javax.swing.JTextField valorTextField;
    // End of variables declaration//GEN-END:variables

}
