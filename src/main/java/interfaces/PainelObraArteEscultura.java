package interfaces;

import entidade.ObraArteEscultura.Material;
import javax.swing.DefaultComboBoxModel;


public class PainelObraArteEscultura extends javax.swing.JPanel {

    public PainelObraArteEscultura() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        materialLabel = new javax.swing.JLabel();
        materialComboBox = new javax.swing.JComboBox<>();
        pesoLabel = new javax.swing.JLabel();
        pesoTextField = new javax.swing.JTextField();

        setLayout(new java.awt.GridBagLayout());

        materialLabel.setText("Material");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(70, 77, 0, 0);
        add(materialLabel, gridBagConstraints);

        materialComboBox.setModel(new DefaultComboBoxModel (Material.values()));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(66, 4, 0, 0);
        add(materialComboBox, gridBagConstraints);

        pesoLabel.setText("Peso");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(9, 77, 0, 0);
        add(pesoLabel, gridBagConstraints);

        pesoTextField.setColumns(15);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(0, 4, 0, 170);
        add(pesoTextField, gridBagConstraints);
    }// </editor-fold>//GEN-END:initComponents

    public Material getSelectedMaterial() {
        Object material = materialComboBox.getSelectedItem();
        if (material != null) {
            return (Material) material;
        } else {
            return null;
        }
    }

    public void setSelectedMaterial(Material material) {
        materialComboBox.setSelectedItem(material);
    }

    public double getPeso() {
        String peso_str = pesoTextField.getText();
        if (!peso_str.isEmpty()) {
            return Double.parseDouble(peso_str);
        } else {
            return -1.0;
        }
    }
    

    public void setPeso(double peso) {
        pesoTextField.setText(peso + "");
    }

    public void limparCampos() {
        materialComboBox.setSelectedIndex(-1);
        pesoTextField.setText("");
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> materialComboBox;
    private javax.swing.JLabel materialLabel;
    private javax.swing.JLabel pesoLabel;
    private javax.swing.JTextField pesoTextField;
    // End of variables declaration//GEN-END:variables
}
