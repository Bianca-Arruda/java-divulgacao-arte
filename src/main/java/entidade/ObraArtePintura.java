package entidade;

import entidade.ObraArte.Uf;

public class ObraArtePintura extends ObraArte {

    public enum Técnica {
        óleo, acrílico, aquarela, guache, tinta_óleo {
            public String toString() {
                return "Tinta a óleo";
            }
        };
    };

    public enum Suporte {
        tela, madeira, papel, papelão;
    };

    private Técnica técnica;
    private Suporte suporte;

    public ObraArtePintura(String título, int ano, String autor, boolean modernista, Uf uf, Técnica técnica,
            Suporte suporte) {
        super(título, ano, autor, modernista, uf);
        this.técnica = técnica;
        this.suporte = suporte;
    }
    
    public ObraArtePintura(String título, int ano, Técnica técnica,
            Suporte suporte) {
        super(título, ano);
        this.técnica = técnica;
        this.suporte = suporte;
    }

    public ObraArtePintura getVisão() {
        return new ObraArtePintura(título, ano, técnica, suporte);
    }

    public String toString() {
        String str = título + "(" + ano + ")" + " - " + técnica + " sobre " + suporte;
        return str;
    }

    public ObraArtePintura.Técnica getTécnica() {
        return técnica;
    }

    public void setTécnica(ObraArtePintura.Técnica técnica) {
        this.técnica = técnica;
    }

    public ObraArtePintura.Suporte getSuporte() {
        return suporte;
    }

    public void setSuporte(ObraArtePintura.Suporte suporte) {
        this.suporte = suporte;
    }
}
