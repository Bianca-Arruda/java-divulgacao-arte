package interfaces;

import controle.ControladorCadastroObrasMostradas;
import entidade.ObraArte;
import entidade.ObraMostrada;
import entidade.MostraArtística;
import javax.swing.JOptionPane;
import javax.swing.DefaultListModel;
import javax.swing.DefaultComboBoxModel;


public class JanelaCadastroObrasMostradas extends javax.swing.JFrame {
    
    ControladorCadastroObrasMostradas controlador;
    JanelaCadastroMostrasArtísticas janela_mãe;
    int sequencial_mostra_artística;
    ObraArte[] obras_arte_cadastradas;
    DefaultListModel modelo_lista_obras_mostradas;

    public JanelaCadastroObrasMostradas(ControladorCadastroObrasMostradas controlador,
            JanelaCadastroMostrasArtísticas janela_mãe, int sequencial_mostra_artística) {
        this.controlador = controlador;
        this.janela_mãe = janela_mãe;
        this.sequencial_mostra_artística = sequencial_mostra_artística;
        obras_arte_cadastradas = ObraArte.getVisões();
        initComponents();
        atualizarSequencialMostraArtística();
        atualizarListaObrasMostradas();
    }

    private void atualizarSequencialMostraArtística() {
        MostraArtística mostra_artística = MostraArtística.buscarMostraArtística(sequencial_mostra_artística);
        sequencialLabel.setText("Mostra Artística : " + mostra_artística.getSequencial());
    }

    private void atualizarListaObrasMostradas() {
        modelo_lista_obras_mostradas = (DefaultListModel) obras_mostradasList.getModel();
        ObraMostrada[] obras_mostradas = ObraMostrada.buscarObrasMostradas(sequencial_mostra_artística);
        for (ObraMostrada obra_mostrada : obras_mostradas) {
            modelo_lista_obras_mostradas.addElement(obra_mostrada);
        }
    }
    
    @SuppressWarnings("unchecked")
    
    private void informarErro(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem, "Erro", JOptionPane.ERROR_MESSAGE);
    }
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        obras_arte_cadastradasComboBox = new javax.swing.JComboBox();
        obras_arte_cadastradasLabel = new javax.swing.JLabel();
        inserirButton = new javax.swing.JButton();
        removerButton = new javax.swing.JButton();
        mostra_artísticaLabel = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        obras_mostradasList = new javax.swing.JList();
        sequencialLabel = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Cadastro de Obras Mostradas");
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosed(java.awt.event.WindowEvent evt) {
                atualizarJanelaCadastroMostrasArtísticas(evt);
            }
        });
        getContentPane().setLayout(new java.awt.GridBagLayout());

        obras_arte_cadastradasComboBox.setModel(new DefaultComboBoxModel (obras_arte_cadastradas));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(11, 0, 0, 0);
        getContentPane().add(obras_arte_cadastradasComboBox, gridBagConstraints);

        obras_arte_cadastradasLabel.setText("Obras de Arte Cadastradas");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(15, 46, 0, 0);
        getContentPane().add(obras_arte_cadastradasLabel, gridBagConstraints);

        inserirButton.setText("Inserir");
        inserirButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                inserirObraMostrada(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.insets = new java.awt.Insets(18, 125, 11, 0);
        getContentPane().add(inserirButton, gridBagConstraints);

        removerButton.setText("Remover");
        removerButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                removerObraMostrada(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.insets = new java.awt.Insets(18, 2, 11, 0);
        getContentPane().add(removerButton, gridBagConstraints);

        mostra_artísticaLabel.setText("Mostra Artística");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(9, 103, 0, 0);
        getContentPane().add(mostra_artísticaLabel, gridBagConstraints);

        obras_mostradasList.setModel(new DefaultListModel());
        obras_mostradasList.setVisibleRowCount(4);
        jScrollPane1.setViewportView(obras_mostradasList);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(9, 0, 0, 83);
        getContentPane().add(jScrollPane1, gridBagConstraints);

        sequencialLabel.setText("Idendificador Sequencial");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(46, 61, 0, 0);
        getContentPane().add(sequencialLabel, gridBagConstraints);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void inserirObraMostrada(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_inserirObraMostrada
        ObraArte visão_obra_arte = (ObraArte) obras_arte_cadastradasComboBox.getSelectedItem();
        String mensagem_erro = null;
        ObraMostrada obra_mostrada = null;
        if (visão_obra_arte != null) {
            MostraArtística visão_mostra_artística = MostraArtística.buscarMostraArtística(sequencial_mostra_artística);
            obra_mostrada = new ObraMostrada(0, visão_mostra_artística, visão_obra_arte);
            mensagem_erro = controlador.inserirObraMostrada(obra_mostrada);
        } else {
            mensagem_erro = "Nenhuma obra de arte foi selecionada";
        }
        if (mensagem_erro == null) {
            int sequencial = ObraMostrada.últimoSequencial();
            obra_mostrada.setSequencial(sequencial);
            modelo_lista_obras_mostradas.addElement(obra_mostrada);
        } else {
            informarErro(mensagem_erro);
        }
    }//GEN-LAST:event_inserirObraMostrada

    private void removerObraMostrada(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_removerObraMostrada
        ObraMostrada obra_mostrada = (ObraMostrada) obras_mostradasList.getSelectedValue();
            String mensagem_erro = null;
            if (obra_mostrada != null) {
                mensagem_erro = controlador.removerObraMostrada(obra_mostrada.getSequencial());
            } else {
                mensagem_erro = "Nenhuma obra de arte foi selecionada";
            }
            if (mensagem_erro == null)
                modelo_lista_obras_mostradas.removeElement(obra_mostrada);
            else
                informarErro(mensagem_erro);
    }//GEN-LAST:event_removerObraMostrada

    private void atualizarJanelaCadastroMostrasArtísticas(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_atualizarJanelaCadastroMostrasArtísticas
        janela_mãe.atualizarListaObrasMostradas(sequencial_mostra_artística);
    }//GEN-LAST:event_atualizarJanelaCadastroMostrasArtísticas


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton inserirButton;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel mostra_artísticaLabel;
    private javax.swing.JComboBox obras_arte_cadastradasComboBox;
    private javax.swing.JLabel obras_arte_cadastradasLabel;
    private javax.swing.JList obras_mostradasList;
    private javax.swing.JButton removerButton;
    private javax.swing.JLabel sequencialLabel;
    // End of variables declaration//GEN-END:variables
}
