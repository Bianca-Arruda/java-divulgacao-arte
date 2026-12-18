package controle;

import entidade.MostraArtística;
import interfaces.JanelaCadastroMostrasArtísticas;


public class ControladorCadastroMostrasArtísticas {
    
    public ControladorCadastroMostrasArtísticas() {
        new JanelaCadastroMostrasArtísticas(this).setVisible(true);
    }
    
    public String inserirMostraArtística(MostraArtística mostra_artística) {
        if (!MostraArtística.existeMostraArtísticaMesmosAtributos(mostra_artística)) {
            return MostraArtística.inserirMostraArtística(mostra_artística);
        } else {
            return "Já existe uma mostra artística com os mesmos atributos";
        }
    }
    
    public String alterarMostraArtística(MostraArtística mostra_artística) {
        MostraArtística mostra_artística1 = MostraArtística.buscarMostraArtística(mostra_artística.getSequencial());
        if (mostra_artística1 != null) {
            return MostraArtística.alterarMostraArtística(mostra_artística);
        } else {
            return "Sequencial de mostra artística não cadastrado";
        }
    }
    
    public String removerMostraArtística(int sequencial) {
        MostraArtística mostra_artística1 = MostraArtística.buscarMostraArtística(sequencial);
        if (mostra_artística1 != null) {
            return MostraArtística.removerMostraArtística(sequencial);
        } else {
            return "Sequencial de mostra artística não cadastrado";
        }
    }

}
