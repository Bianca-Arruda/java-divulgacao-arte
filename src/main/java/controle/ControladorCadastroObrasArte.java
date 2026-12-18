package controle;

import entidade.ObraArte;
import interfaces.JanelaCadastroObrasArte;

public class ControladorCadastroObrasArte {
    
    public ControladorCadastroObrasArte() {
        new JanelaCadastroObrasArte(this).setVisible(true);
    }
    
    public String inserirObraArte(ObraArte obra_arte) {
        ObraArte obra_arte1 = ObraArte.buscarObraArte(obra_arte.getTítulo());
        if (obra_arte1 == null) {
            return ObraArte.inserirObraArte(obra_arte);
        } else {
            return "Título de Obra de Arte já cadastrado";
        }
    }
    
    public String alterarObraArte(ObraArte obra_arte) {
        ObraArte obra_arte1 = ObraArte.buscarObraArte(obra_arte.getTítulo());
        if (obra_arte1 != null) {
            return ObraArte.alterarObraArte(obra_arte);
        } else {
            return "Título de Obra de Arte não cadastrado";
        }
    }
    
    public String removerObraArte(String título) {
        ObraArte obra_arte1 = ObraArte.buscarObraArte(título);
        if (obra_arte1 != null) {
            return ObraArte.removerObraArte(obra_arte1);
        } else {
            return "Título de Obra de Arte não cadastrado";
        }
    }
}
