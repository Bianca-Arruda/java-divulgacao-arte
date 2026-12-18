package controle;

import entidade.MostraArtística;
import entidade.ObraMostrada;
import entidade.ObraArte;
import interfaces.JanelaCadastroObrasMostradas;
import interfaces.JanelaCadastroMostrasArtísticas;
import javax.swing.DefaultListModel;

public class ControladorCadastroObrasMostradas {
    
    public ControladorCadastroObrasMostradas(JanelaCadastroMostrasArtísticas janela_cadastro_mostras_artísticas,
            int sequencial_mostra_artística) {
        new JanelaCadastroObrasMostradas(this, janela_cadastro_mostras_artísticas, sequencial_mostra_artística).setVisible(true);
    }

    public String inserirObraMostrada(ObraMostrada obra_mostrada) {
        boolean existe_obra_mostrada = ObraMostrada.existeObraMostrada(obra_mostrada.getMostraArtística().getSequencial(), obra_mostrada.getObraArte().getTítulo());
        if (!existe_obra_mostrada) {
            return ObraMostrada.inserirObraMostrada(obra_mostrada);
        } else {
            return "Sequencial de obra mostrada já cadastrado";
        }
    }
    
    public String removerObraMostrada(int sequencial) {
        boolean existe_obra_mostrada = ObraMostrada.existeObraMostrada(sequencial);
        if (existe_obra_mostrada) {
            return ObraMostrada.removerObraMostrada(sequencial);
        } else {
            return "Não existe obra mostrada com este sequencial";
        }
    }
}
