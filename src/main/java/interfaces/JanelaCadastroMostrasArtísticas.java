package interfaces;

import javax.swing.JOptionPane;
import controle.ControladorCadastroObrasMostradas;
import controle.ControladorCadastroMostrasArtísticas;
import entidade.ObraMostrada;
import entidade.MostraArtística;
import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListModel;

public class JanelaCadastroMostrasArtísticas extends javax.swing.JFrame {

    ControladorCadastroMostrasArtísticas controlador;
    MostraArtística[] mostras_artísticas_cadastradas;
    DefaultListModel modelo_obras_mostradas;
    
    public JanelaCadastroMostrasArtísticas(ControladorCadastroMostrasArtísticas controlador) {
        this.controlador = controlador;
        mostras_artísticas_cadastradas = MostraArtística.getVisões();
        initComponents();
        modelo_obras_mostradas = (DefaultListModel) obras_mostraartísticaList.getModel();
        limparCampos(null);
    }
    
    @SuppressWarnings("unchecked")
    
    private void informarErro(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem, "Erro", JOptionPane.ERROR_MESSAGE);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        mostras_artísticas_cadastradasComboBox = new javax.swing.JComboBox();
        mostras_artísticas_cadastradasLabel = new javax.swing.JLabel();
        sequencialLabel = new javax.swing.JLabel();
        sequencialTextField = new javax.swing.JTextField();
        vários_artistasCheckBox = new javax.swing.JCheckBox();
        vários_tipos_obrasCheckBox = new javax.swing.JCheckBox();
        obras_mostradasLabel = new javax.swing.JLabel();
        obras_mostraartísticaScrollPane = new javax.swing.JScrollPane();
        obras_mostraartísticaList = new javax.swing.JList();
        comandosPanel = new javax.swing.JPanel();
        inserirButton = new javax.swing.JButton();
        consultarButton = new javax.swing.JButton();
        alterarButton = new javax.swing.JButton();
        removerButton = new javax.swing.JButton();
        limparButton = new javax.swing.JButton();
        obras_mostradasButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Cadastrar Mostras Artísticas");
        getContentPane().setLayout(new java.awt.GridBagLayout());

        mostras_artísticas_cadastradasComboBox.setModel(new DefaultComboBoxModel (mostras_artísticas_cadastradas));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(24, 1, 0, 0);
        getContentPane().add(mostras_artísticas_cadastradasComboBox, gridBagConstraints);

        mostras_artísticas_cadastradasLabel.setText("Mostras Artísticas Cadastradas");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(32, 33, 0, 0);
        getContentPane().add(mostras_artísticas_cadastradasLabel, gridBagConstraints);

        sequencialLabel.setText("Idendificador Sequencial");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(13, 65, 0, 0);
        getContentPane().add(sequencialLabel, gridBagConstraints);

        sequencialTextField.setEditable(false);
        sequencialTextField.setColumns(5);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(7, 0, 0, 0);
        getContentPane().add(sequencialTextField, gridBagConstraints);

        vários_artistasCheckBox.setText("Vários Artistas");
        vários_artistasCheckBox.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(7, 81, 0, 0);
        getContentPane().add(vários_artistasCheckBox, gridBagConstraints);

        vários_tipos_obrasCheckBox.setText("Vários Tipos de Obras");
        vários_tipos_obrasCheckBox.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(5, 47, 0, 0);
        getContentPane().add(vários_tipos_obrasCheckBox, gridBagConstraints);

        obras_mostradasLabel.setText("Obras Mostradas");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(11, 94, 0, 0);
        getContentPane().add(obras_mostradasLabel, gridBagConstraints);

        obras_mostraartísticaList.setModel(new DefaultListModel());
        obras_mostraartísticaList.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        obras_mostraartísticaList.setPreferredSize(null);
        obras_mostraartísticaList.setVisibleRowCount(4);
        obras_mostraartísticaScrollPane.setViewportView(obras_mostraartísticaList);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(11, 4, 0, 0);
        getContentPane().add(obras_mostraartísticaScrollPane, gridBagConstraints);

        comandosPanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        inserirButton.setText("Inserir");
        inserirButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                inserirMostraArtísitca(evt);
            }
        });
        comandosPanel.add(inserirButton);

        consultarButton.setText("Consultar");
        consultarButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                consultarMostraArtística(evt);
            }
        });
        comandosPanel.add(consultarButton);

        alterarButton.setText("Alterar");
        alterarButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                alterarMostraArtística(evt);
            }
        });
        comandosPanel.add(alterarButton);

        removerButton.setText("Remover");
        removerButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                removerMostraArtística(evt);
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

        obras_mostradasButton.setText("Obras Mostradas");
        obras_mostradasButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cadastrarObrasMostradas(evt);
            }
        });
        comandosPanel.add(obras_mostradasButton);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 7;
        gridBagConstraints.insets = new java.awt.Insets(11, 4, 21, 49);
        getContentPane().add(comandosPanel, gridBagConstraints);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void inserirMostraArtísitca(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_inserirMostraArtísitca
        MostraArtística mostra_artística = obterMostraArtísticaInformada();
        String mensagem_erro = null;
        if (mostra_artística != null) {
            mensagem_erro = controlador.inserirMostraArtística(mostra_artística);
        } else {
            mensagem_erro = "Algum atributo da mostra artística não foi informada";
        }
        if (mensagem_erro == null) {
            int sequencial = MostraArtística.últimoSequencial();
            mostra_artística.setSequencial(sequencial);
            MostraArtística visão = mostra_artística.getVisão();
            mostras_artísticas_cadastradasComboBox.addItem(visão);
            mostras_artísticas_cadastradasComboBox.setSelectedItem(visão);
            sequencialTextField.setText("" + sequencial);
        } else
            informarErro(mensagem_erro);
    }//GEN-LAST:event_inserirMostraArtísitca

    private void consultarMostraArtística(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_consultarMostraArtística
        MostraArtística visão = (MostraArtística) mostras_artísticas_cadastradasComboBox.getSelectedItem();
        MostraArtística mostra_artística = null;
        String mensagem_erro = null;
        int sequencial = -1;
        if (visão != null) {
            sequencial = visão.getSequencial();
            mostra_artística = MostraArtística.buscarMostraArtística(sequencial);
            if (mostra_artística == null) {
                mensagem_erro = "Mostra Artística não cadastrada";
            }
        } else {
            mensagem_erro = "Nenhum mostra artística selecionada";
        }
        if (mensagem_erro == null) {
            sequencialTextField.setText(sequencial + "");
            vários_artistasCheckBox.setSelected(mostra_artística.isVáriosArtistas());
            vários_tipos_obrasCheckBox.setSelected(mostra_artística.isVáriosTiposObras());
            atualizarListaObrasMostradas(sequencial);
        } else {
            informarErro(mensagem_erro);
        }
    }//GEN-LAST:event_consultarMostraArtística
    
    private void alterarMostraArtística(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_alterarMostraArtística
        MostraArtística mostra_artística = obterMostraArtísticaInformada();
        String mensagem_erro = null;
        if (mostra_artística != null) {
            mensagem_erro = controlador.alterarMostraArtística(mostra_artística);
        } else {
            mensagem_erro = "Algum atributo de mostra artística não foi informado";
        }
        if (mensagem_erro == null) {
           MostraArtística visão = getVisãoAlterada(mostra_artística.getSequencial());
            if (visão != null) {
                visão.setVáriosTiposObras(mostra_artística.getVáriosTiposObras());
                mostras_artísticas_cadastradasComboBox.updateUI();
                mostras_artísticas_cadastradasComboBox.setSelectedItem(visão);
            }
        } else {
            informarErro(mensagem_erro);
        };
    }//GEN-LAST:event_alterarMostraArtística

    private void removerMostraArtística(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_removerMostraArtística
        MostraArtística visão = (MostraArtística) mostras_artísticas_cadastradasComboBox.getSelectedItem();
        String mensagem_erro = null;
        if (visão != null) {
            mensagem_erro = controlador.removerMostraArtística(visão.getSequencial());
        } else {
            mensagem_erro = "Nenhuma mostra artística selecionada";
        }
        if (mensagem_erro == null) {
            mostras_artísticas_cadastradasComboBox.removeItem(visão);
            limparCampos(null);
        } else {
            informarErro(mensagem_erro);;
        }
    }//GEN-LAST:event_removerMostraArtística

    private void limparCampos() {
        sequencialTextField.setText("");
        vários_artistasCheckBox.setSelected(false);
        vários_tipos_obrasCheckBox.setSelected(false);
        modelo_obras_mostradas.clear();
    }
    
    private void limparCampos(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_limparCampos
        limparCampos();
    }//GEN-LAST:event_limparCampos

    private void cadastrarObrasMostradas(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cadastrarObrasMostradas
        String sequencial_str = sequencialTextField.getText();
        int sequencial = 0;
        if (!sequencial_str.isEmpty()) {
            sequencial = Integer.parseInt(sequencial_str);
        }
        if (sequencial > 0)
            new ControladorCadastroObrasMostradas(this, sequencial);
        else
            informarErro("Nenhuma mostra artística selecionada");
    }//GEN-LAST:event_cadastrarObrasMostradas

    private MostraArtística obterMostraArtísticaInformada() {
        String sequencial_str = sequencialTextField.getText();
        int sequencial = 0;
        if (!sequencial_str.isEmpty()) {
            sequencial = Integer.parseInt(sequencial_str);
        }
        boolean vários_artistas = vários_artistasCheckBox.isSelected();
        boolean vários_tipos_obras = vários_tipos_obrasCheckBox.isSelected();
        
        return new MostraArtística(sequencial, vários_artistas, vários_tipos_obras);
    }
    
    private MostraArtística getVisãoAlterada(int sequencial) {
        for (MostraArtística visão : mostras_artísticas_cadastradas) {
            if (visão.getSequencial() == sequencial) {
                return visão;
            }
        }
        return null;
    }
        
    public void atualizarListaObrasMostradas(int sequencial) {
        modelo_obras_mostradas.clear();
        ObraMostrada[] obras_mostradas = ObraMostrada.buscarObrasMostradas(sequencial);
        for (ObraMostrada obra_mostrada : obras_mostradas) {
            modelo_obras_mostradas.addElement(obra_mostrada);
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton alterarButton;
    private javax.swing.JPanel comandosPanel;
    private javax.swing.JButton consultarButton;
    private javax.swing.JButton inserirButton;
    private javax.swing.JButton limparButton;
    private javax.swing.JComboBox mostras_artísticas_cadastradasComboBox;
    private javax.swing.JLabel mostras_artísticas_cadastradasLabel;
    private javax.swing.JList obras_mostraartísticaList;
    private javax.swing.JScrollPane obras_mostraartísticaScrollPane;
    private javax.swing.JButton obras_mostradasButton;
    private javax.swing.JLabel obras_mostradasLabel;
    private javax.swing.JButton removerButton;
    private javax.swing.JLabel sequencialLabel;
    private javax.swing.JTextField sequencialTextField;
    private javax.swing.JCheckBox vários_artistasCheckBox;
    private javax.swing.JCheckBox vários_tipos_obrasCheckBox;
    // End of variables declaration//GEN-END:variables
}
