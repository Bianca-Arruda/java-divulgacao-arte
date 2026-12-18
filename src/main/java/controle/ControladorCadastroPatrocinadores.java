package controle;

import entidade.Patrocinador;
import interfaces.JanelaCadastroPatrocinadores;

public class ControladorCadastroPatrocinadores {
    
    public ControladorCadastroPatrocinadores() {
        new JanelaCadastroPatrocinadores(this).setVisible(true);
    }
    
    public String inserirPatrocinador(Patrocinador patrocinador) {
        Patrocinador patrocinador1 = Patrocinador.buscarPatrocinador(patrocinador.getNome());
        if (patrocinador1 == null) {
            return Patrocinador.inserirPatrocinador(patrocinador);
        } else {
            return "Nome de patrocinador já cadastrado";
        }
    }
    
    public String alterarPatrocinador(Patrocinador patrocinador) {
        Patrocinador patrocinador1 = Patrocinador.buscarPatrocinador(patrocinador.getNome());
        if (patrocinador1 != null) {
            return Patrocinador.alterarPatrocinador(patrocinador);
        } else {
            return "Nome de patrocinador não cadastrado";
        }
    }
    
    public String removerPatrocinador(String nome) {
        Patrocinador patrocinador1 = Patrocinador.buscarPatrocinador(nome);
        if (patrocinador1 != null) {
            return Patrocinador.removerPatrocinador(nome);
        } else {
            return "Nome do patrocinador não cadastrado";
        }
    }
}