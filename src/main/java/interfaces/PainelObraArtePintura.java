package interfaces;

import entidade.ObraArtePintura.Suporte;
import entidade.ObraArtePintura.Técnica;
import javax.swing.DefaultComboBoxModel;

public class PainelObraArtePintura extends javax.swing.JPanel {

    public PainelObraArtePintura() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        suporteButtonGroup = new javax.swing.ButtonGroup();
        técnicaLabel = new javax.swing.JLabel();
        técnicaComboBox = new javax.swing.JComboBox<>();
        suporteLabel = new javax.swing.JLabel();
        selicionarSuportePanel = new javax.swing.JPanel();
        telaRadioButton = new javax.swing.JRadioButton();
        madeiraRadioButton = new javax.swing.JRadioButton();
        papelRadioButton = new javax.swing.JRadioButton();
        papelãoRadioButton = new javax.swing.JRadioButton();

        setLayout(new java.awt.GridBagLayout());

        técnicaLabel.setText("Técnica");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(68, 92, 0, 0);
        add(técnicaLabel, gridBagConstraints);

        técnicaComboBox.setModel(new DefaultComboBoxModel (Técnica.values()));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(64, 8, 0, 0);
        add(técnicaComboBox, gridBagConstraints);

        suporteLabel.setText("Suporte");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(6, 92, 0, 0);
        add(suporteLabel, gridBagConstraints);

        suporteButtonGroup.add(telaRadioButton);
        telaRadioButton.setText("tela");
        selicionarSuportePanel.add(telaRadioButton);

        suporteButtonGroup.add(madeiraRadioButton);
        madeiraRadioButton.setMnemonic('\u0001');
        madeiraRadioButton.setText("madeira");
        selicionarSuportePanel.add(madeiraRadioButton);

        suporteButtonGroup.add(papelRadioButton);
        papelRadioButton.setMnemonic('\u0002');
        papelRadioButton.setText("papel");
        selicionarSuportePanel.add(papelRadioButton);

        suporteButtonGroup.add(papelãoRadioButton);
        papelãoRadioButton.setMnemonic('\u0003');
        papelãoRadioButton.setText("papelão");
        selicionarSuportePanel.add(papelãoRadioButton);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(0, 4, 0, 72);
        add(selicionarSuportePanel, gridBagConstraints);
    }// </editor-fold>//GEN-END:initComponents

    public Técnica getSelectedTécnica() {
        Object técnica = técnicaComboBox.getSelectedItem();
        if (técnica != null) {
            return (Técnica) técnica;
        } else {
            return null;
        }
    }

    public void setSelectedTécnica(Técnica técnica) {
        técnicaComboBox.setSelectedItem(técnica);
    }

    public Suporte getSelectedSuporte() {
        Suporte suporte = null;
        if (suporteButtonGroup.getSelection() != null) {
            suporte = Suporte.values()[suporteButtonGroup.getSelection().getMnemonic()];
        }
        return suporte;
    }

    public void setSelectedSuporte(int índice_suporte) {
        switch (índice_suporte) {
            case 0:
                telaRadioButton.setSelected(true);
                break;
            case 1:
                madeiraRadioButton.setSelected(true);
            case 2:
                papelRadioButton.setSelected(true);
            case 3:
                papelãoRadioButton.setSelected(true);
        }
    }

    public void limparCampos() {
        técnicaComboBox.setSelectedIndex(-1);
        suporteButtonGroup.clearSelection();
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JRadioButton madeiraRadioButton;
    private javax.swing.JRadioButton papelRadioButton;
    private javax.swing.JRadioButton papelãoRadioButton;
    private javax.swing.JPanel selicionarSuportePanel;
    private javax.swing.ButtonGroup suporteButtonGroup;
    private javax.swing.JLabel suporteLabel;
    private javax.swing.JRadioButton telaRadioButton;
    private javax.swing.JComboBox<String> técnicaComboBox;
    private javax.swing.JLabel técnicaLabel;
    // End of variables declaration//GEN-END:variables
}
