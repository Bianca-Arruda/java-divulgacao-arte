package interfaces;

import javax.swing.JOptionPane;
import controle.ControladorCadastroObrasArte;
import entidade.ObraArte;
import entidade.ObraArte.Uf;
import entidade.ObraArteEscultura;
import entidade.ObraArteEscultura.Material;
import entidade.ObraArtePintura;
import entidade.ObraArtePintura.Suporte;
import entidade.ObraArtePintura.Técnica;
import javax.swing.DefaultComboBoxModel;

public class JanelaCadastroObrasArte extends javax.swing.JFrame {
    
    ControladorCadastroObrasArte controlador;
    ObraArte[] obras_arte_cadastradas;
    PainelObraArtePintura obra_arte_pinturaPainel;
    PainelObraArteEscultura obra_arte_esculturaPainel;
    
    public JanelaCadastroObrasArte(ControladorCadastroObrasArte controlador) {
        this.controlador = controlador;
        obras_arte_cadastradas = ObraArte.getVisões();
        initComponents();
        obra_arte_pinturaPainel = new PainelObraArtePintura();
        obra_arte_esculturaPainel = new PainelObraArteEscultura();
        especialização_obra_arteTabbedPane.addTab("Obra de Arte de Pintura",
                obra_arte_pinturaPainel);
        especialização_obra_arteTabbedPane.addTab("Obra de Arte de Escultura",
                obra_arte_esculturaPainel);
        limparCampos(null);
    }
    
    @SuppressWarnings("unchecked")
    
    private void informarErro(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem, "Erro", JOptionPane.ERROR_MESSAGE);
    }
    
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        obras_arte_cadastradasLabel = new javax.swing.JLabel();
        obras_arte_cadastradasComboBox = new javax.swing.JComboBox();
        títuloLabel = new javax.swing.JLabel();
        títuloTextField = new javax.swing.JTextField();
        anoLabel = new javax.swing.JLabel();
        anoTextField = new javax.swing.JTextField();
        autorLabel = new javax.swing.JLabel();
        autorTextField = new javax.swing.JTextField();
        modernistaCheckBox = new javax.swing.JCheckBox();
        ufLabel = new javax.swing.JLabel();
        ufComboBox = new javax.swing.JComboBox();
        comandosPanel = new javax.swing.JPanel();
        inserirButton = new javax.swing.JButton();
        consultarButton = new javax.swing.JButton();
        alterarButton = new javax.swing.JButton();
        removerButton = new javax.swing.JButton();
        limparButton = new javax.swing.JButton();
        especialização_obra_arteTabbedPane = new javax.swing.JTabbedPane();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Cadastrar Obras de Arte");

        obras_arte_cadastradasLabel.setText("Obras de Arte Cadastradas");

        obras_arte_cadastradasComboBox.setModel(new DefaultComboBoxModel (obras_arte_cadastradas));

        títuloLabel.setText("Título");

        títuloTextField.setColumns(45);

        anoLabel.setText("Ano");

        anoTextField.setColumns(9);

        autorLabel.setText("Autor");

        autorTextField.setColumns(11);

        modernistaCheckBox.setText("Modernista");
        modernistaCheckBox.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);

        ufLabel.setText("UF");

        ufComboBox.setModel(new DefaultComboBoxModel (Uf.values()));

        comandosPanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        inserirButton.setText("Inserir");
        inserirButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                inserirObraArte(evt);
            }
        });
        comandosPanel.add(inserirButton);

        consultarButton.setText("Consultar");
        consultarButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                consultarObraArte(evt);
            }
        });
        comandosPanel.add(consultarButton);

        alterarButton.setText("Alterar");
        alterarButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                alterarObraArte(evt);
            }
        });
        comandosPanel.add(alterarButton);

        removerButton.setText("Remover");
        removerButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                removerObraArte(evt);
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

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(52, 52, 52)
                        .addComponent(obras_arte_cadastradasLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(4, 4, 4)
                        .addComponent(obras_arte_cadastradasComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(170, 170, 170)
                        .addComponent(anoLabel)
                        .addGap(4, 4, 4)
                        .addComponent(anoTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(110, 110, 110)
                        .addComponent(modernistaCheckBox))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(162, 162, 162)
                        .addComponent(autorLabel)
                        .addGap(3, 3, 3)
                        .addComponent(autorTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(192, 192, 192)
                        .addComponent(comandosPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(176, 176, 176)
                        .addComponent(ufLabel)
                        .addGap(3, 3, 3)
                        .addComponent(ufComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(163, 163, 163)
                        .addComponent(títuloLabel)
                        .addGap(4, 4, 4)
                        .addComponent(títuloTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(especialização_obra_arteTabbedPane, javax.swing.GroupLayout.PREFERRED_SIZE, 549, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(49, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(7, 7, 7)
                        .addComponent(obras_arte_cadastradasLabel))
                    .addComponent(obras_arte_cadastradasComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(11, 11, 11)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(5, 5, 5)
                        .addComponent(títuloLabel))
                    .addComponent(títuloTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(7, 7, 7)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(5, 5, 5)
                        .addComponent(anoLabel))
                    .addComponent(anoTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(4, 4, 4)
                .addComponent(modernistaCheckBox)
                .addGap(2, 2, 2)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(5, 5, 5)
                        .addComponent(autorLabel))
                    .addComponent(autorTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(7, 7, 7)
                        .addComponent(ufLabel))
                    .addComponent(ufComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(11, 11, 11)
                .addComponent(especialização_obra_arteTabbedPane, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(comandosPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void inserirObraArte(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_inserirObraArte
        ObraArte obra_arte = obterObraArteInformada();
        String mensagem_erro = null;
        if (obra_arte != null) {
            mensagem_erro = controlador.inserirObraArte(obra_arte);
        } else {
            mensagem_erro = "Algum atributo da obra de arte não foi informado";
        }
        if (mensagem_erro == null) {
            ObraArte visão = obra_arte.getVisão();
            obras_arte_cadastradasComboBox.addItem(visão);
            obras_arte_cadastradasComboBox.setSelectedItem(visão);
        } else
            informarErro(mensagem_erro);
    }//GEN-LAST:event_inserirObraArte

    private void consultarObraArte(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_consultarObraArte
        ObraArte visão = (ObraArte) obras_arte_cadastradasComboBox.getSelectedItem();
        ObraArte obra_arte = null;
        String mensagem_erro = null;
        String título = null;
        if (visão != null) {
            título = visão.getTítulo();
            obra_arte = ObraArte.buscarObraArte(título);
            if (obra_arte == null) {
                mensagem_erro = "Obra de Arte não cadastrada";
            }
        } else {
            mensagem_erro = "Nenhuma Obra de Arte selecionada";
        }
        if (mensagem_erro == null) {
            títuloTextField.setText(obra_arte.getTítulo());
            anoTextField.setText(obra_arte.getAno() + "");
            autorTextField.setText(obra_arte.getAutor());
            modernistaCheckBox.setSelected(obra_arte.isModernista());
            ufComboBox.setSelectedItem(obra_arte.getUf());
            if (obra_arte instanceof ObraArtePintura) {
                especialização_obra_arteTabbedPane.setSelectedIndex(0);
                ObraArtePintura obra_arte_pintura
                        = (ObraArtePintura) obra_arte;
                obra_arte_pinturaPainel.setSelectedTécnica(obra_arte_pintura.getTécnica());
                obra_arte_pinturaPainel.setSelectedSuporte(obra_arte_pintura.getSuporte().ordinal());
            } else if (obra_arte instanceof ObraArteEscultura) {
                especialização_obra_arteTabbedPane.setSelectedIndex(1);
                ObraArteEscultura obra_arte_escultura = (ObraArteEscultura) obra_arte;
                obra_arte_esculturaPainel.setSelectedMaterial(obra_arte_escultura.getMaterial());
                obra_arte_esculturaPainel.setPeso(obra_arte_escultura.getPeso());
            }
        } else
            informarErro(mensagem_erro);
    }//GEN-LAST:event_consultarObraArte

    private void alterarObraArte(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_alterarObraArte
        ObraArte obra_arte = obterObraArteInformada();
        String mensagem_erro = null;
        if (obra_arte != null) {
            mensagem_erro = controlador.alterarObraArte(obra_arte);
        } else {
            mensagem_erro = "Algum atributo da obra de arte não foi informada";
        }
        if (mensagem_erro == null) {
            ObraArte visão = getVisãoAlterada(obra_arte.getTítulo());
            if (visão != null) {
                visão.setAno(obra_arte.getAno());
                if (obra_arte instanceof ObraArtePintura) {
                    ObraArtePintura obra_arte_pintura
                            = (ObraArtePintura) obra_arte;
                    ObraArtePintura visão_pintura
                            = (ObraArtePintura) visão;
                    visão_pintura.setSuporte(obra_arte_pintura.getSuporte());
                } else if (obra_arte instanceof ObraArteEscultura) {
                    ObraArteEscultura obra_arte_escultura = (ObraArteEscultura) obra_arte;
                    ObraArteEscultura visão_escultura = (ObraArteEscultura) visão;
                    visão_escultura.setMaterial(obra_arte_escultura.getMaterial());
                }
                obras_arte_cadastradasComboBox.updateUI();
            }
        } else {
            informarErro(mensagem_erro);
        }
    }//GEN-LAST:event_alterarObraArte

    private void removerObraArte(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_removerObraArte
        ObraArte visão = (ObraArte) obras_arte_cadastradasComboBox.getSelectedItem();
        String mensagem_erro = null;
        if (visão != null) {
            mensagem_erro = controlador.removerObraArte(visão.getTítulo());
        } else {
            mensagem_erro = "Nenhuma obra de arte selecionada";
        }
        if (mensagem_erro == null) {
            obras_arte_cadastradasComboBox.removeItem(visão);
            limparCampos(null);
        }else {
            informarErro(mensagem_erro);;}
    }//GEN-LAST:event_removerObraArte

    private void limparCampos() {
        títuloTextField.setText("");
        anoTextField.setText("");
        autorTextField.setText("");
        modernistaCheckBox.setSelected(false);
        ufComboBox.setSelectedIndex(-1);
        obra_arte_pinturaPainel.limparCampos();
        obra_arte_esculturaPainel.limparCampos();
    }
    
    private void limparCampos(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_limparCampos
        limparCampos();
    }//GEN-LAST:event_limparCampos

    private ObraArte obterObraArteInformada() {
        String título = títuloTextField.getText();
        if (título.isEmpty()) {
            return null;
        }
        
        String ano_str = anoTextField.getText();
        int ano = -1;
        if (!ano_str.isEmpty()) {
            ano = Integer.parseInt(ano_str);
        } else {
            return null;
        }
        
        String autor = autorTextField.getText();
        if (autor.isEmpty()) {
            return null;
        }
        
        boolean modernista = modernistaCheckBox.isSelected();
        
        Uf uf = null;
        if (ufComboBox.getSelectedItem() != null) {
            uf = (Uf) ufComboBox.getSelectedItem();
        } else {
            return null;
        }
        
        ObraArte obra_arte = null;
        int índice_aba_secionada = especialização_obra_arteTabbedPane.getSelectedIndex();
        switch (índice_aba_secionada) {
            case 0:
                Técnica técnica
                        = obra_arte_pinturaPainel.getSelectedTécnica();
                if (técnica == null) {
                    return null;
                }
                Suporte suporte = obra_arte_pinturaPainel.getSelectedSuporte();
                if (suporte == null) {
                    return null;
                }
                obra_arte = new ObraArtePintura(título, ano, autor, modernista, 
                         uf, técnica, suporte);
                break;
            case 1:
                Material material
                        = obra_arte_esculturaPainel.getSelectedMaterial();
                if (material == null) {
                    return null;
                }
                double peso = obra_arte_esculturaPainel.getPeso();
                if (peso == -1) {
                    return null;
                }
                obra_arte = new ObraArteEscultura(título, ano, autor, modernista, 
                        uf, material, peso);
        }
        return obra_arte;
    }
    

    private ObraArte getVisãoAlterada(String título) {
        for (ObraArte visão : obras_arte_cadastradas) {
            if (visão.getTítulo().equals(título)) {
                return visão;
            }
        }
        return null;
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton alterarButton;
    private javax.swing.JLabel anoLabel;
    private javax.swing.JTextField anoTextField;
    private javax.swing.JLabel autorLabel;
    private javax.swing.JTextField autorTextField;
    private javax.swing.JPanel comandosPanel;
    private javax.swing.JButton consultarButton;
    private javax.swing.JTabbedPane especialização_obra_arteTabbedPane;
    private javax.swing.JButton inserirButton;
    private javax.swing.JButton limparButton;
    private javax.swing.JCheckBox modernistaCheckBox;
    private javax.swing.JComboBox obras_arte_cadastradasComboBox;
    private javax.swing.JLabel obras_arte_cadastradasLabel;
    private javax.swing.JButton removerButton;
    private javax.swing.JLabel títuloLabel;
    private javax.swing.JTextField títuloTextField;
    private javax.swing.JComboBox ufComboBox;
    private javax.swing.JLabel ufLabel;
    // End of variables declaration//GEN-END:variables
    
}
