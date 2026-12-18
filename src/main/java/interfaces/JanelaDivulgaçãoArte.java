package interfaces;

import controle.ControladorCadastroObrasArte;
import controle.ControladorCadastroPatrocinadores;
import controle.ControladorCadastroMostrasArtísticas;
import javax.swing.JOptionPane;
import persistência.BD;


public class JanelaDivulgaçãoArte extends javax.swing.JFrame {

    public JanelaDivulgaçãoArte() {
        BD.criaConexão();
        initComponents();
    }

    
    @SuppressWarnings("unchecked")
    
    private void informarServiçoIndisponível() {
        JOptionPane.showMessageDialog(this, "Serviço Indisponível", "Informação",JOptionPane.INFORMATION_MESSAGE);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        divulgação_arteMenuBar = new javax.swing.JMenuBar();
        obra_arteMenu = new javax.swing.JMenu();
        cadastrar_obra_arteItemMenu = new javax.swing.JMenuItem();
        patrocinadorMenu = new javax.swing.JMenu();
        cadastrar_patrocinadorItemMenu = new javax.swing.JMenuItem();
        mostra_artísticaMenu = new javax.swing.JMenu();
        cadastrar_mostra_artísticaItemMenu = new javax.swing.JMenuItem();
        exposiçãoMenu = new javax.swing.JMenu();
        cadastrar_exposiçãoItemMenu = new javax.swing.JMenuItem();
        pesquisar_exposiçãoItemMenu = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Divulgação de Novos Artistas Brasileiros ");
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosed(java.awt.event.WindowEvent evt) {
                terminarSistema(evt);
            }
        });

        obra_arteMenu.setText("Obra de Arte");

        cadastrar_obra_arteItemMenu.setText("Cadastrar");
        cadastrar_obra_arteItemMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cadastrarObraArte(evt);
            }
        });
        obra_arteMenu.add(cadastrar_obra_arteItemMenu);

        divulgação_arteMenuBar.add(obra_arteMenu);

        patrocinadorMenu.setText("Patrocinador");

        cadastrar_patrocinadorItemMenu.setText("Cadastrar");
        cadastrar_patrocinadorItemMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cadastrarPatrocinador(evt);
            }
        });
        patrocinadorMenu.add(cadastrar_patrocinadorItemMenu);

        divulgação_arteMenuBar.add(patrocinadorMenu);

        mostra_artísticaMenu.setText("Mostra Artística");

        cadastrar_mostra_artísticaItemMenu.setText("Cadastrar");
        cadastrar_mostra_artísticaItemMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cadastrarMostraArtística(evt);
            }
        });
        mostra_artísticaMenu.add(cadastrar_mostra_artísticaItemMenu);

        divulgação_arteMenuBar.add(mostra_artísticaMenu);

        exposiçãoMenu.setText("Exposição");

        cadastrar_exposiçãoItemMenu.setText("Cadastrar");
        cadastrar_exposiçãoItemMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cadastrarExposição(evt);
            }
        });
        exposiçãoMenu.add(cadastrar_exposiçãoItemMenu);

        pesquisar_exposiçãoItemMenu.setText("Pesquisar");
        pesquisar_exposiçãoItemMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pesquisarExposição(evt);
            }
        });
        exposiçãoMenu.add(pesquisar_exposiçãoItemMenu);

        divulgação_arteMenuBar.add(exposiçãoMenu);

        setJMenuBar(divulgação_arteMenuBar);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 278, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cadastrarObraArte(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cadastrarObraArte
        new ControladorCadastroObrasArte();
    }//GEN-LAST:event_cadastrarObraArte

    private void cadastrarMostraArtística(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cadastrarMostraArtística
        new ControladorCadastroMostrasArtísticas();
    }//GEN-LAST:event_cadastrarMostraArtística

    private void cadastrarPatrocinador(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cadastrarPatrocinador
        new ControladorCadastroPatrocinadores();
    }//GEN-LAST:event_cadastrarPatrocinador

    private void cadastrarExposição(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cadastrarExposição
        informarServiçoIndisponível();
    }//GEN-LAST:event_cadastrarExposição

    private void pesquisarExposição(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pesquisarExposição
        new JanelaPesquisaObrasMostradas().setVisible(true);
//informarServiçoIndisponível();
    }//GEN-LAST:event_pesquisarExposição

    
    private void terminarSistema(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_terminarSistema
        BD.fechaConexão();
        System.exit(0);
    }//GEN-LAST:event_terminarSistema

    public static void main(String args[]) {
       
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new JanelaDivulgaçãoArte().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuItem cadastrar_exposiçãoItemMenu;
    private javax.swing.JMenuItem cadastrar_mostra_artísticaItemMenu;
    private javax.swing.JMenuItem cadastrar_obra_arteItemMenu;
    private javax.swing.JMenuItem cadastrar_patrocinadorItemMenu;
    private javax.swing.JMenuBar divulgação_arteMenuBar;
    private javax.swing.JMenu exposiçãoMenu;
    private javax.swing.JMenu mostra_artísticaMenu;
    private javax.swing.JMenu obra_arteMenu;
    private javax.swing.JMenu patrocinadorMenu;
    private javax.swing.JMenuItem pesquisar_exposiçãoItemMenu;
    // End of variables declaration//GEN-END:variables
}
