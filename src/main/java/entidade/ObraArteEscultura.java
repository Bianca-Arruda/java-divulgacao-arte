package entidade;

import entidade.ObraArte;
import entidade.ObraArte.Uf;

public class ObraArteEscultura extends ObraArte {

    public enum Material {
        gesso, pedra, madeira, resinas_sintéticas {
            public String toString() {
                return "resinas sintéticas";
            }
        }, aço, ferro, mármore;
    };
    private double peso;

    private Material material;

    public ObraArteEscultura(String título, int ano, String autor, boolean modernista, Uf uf,
            Material material, double peso) {
        super(título, ano, autor, modernista, uf);
        this.material = material;
        this.peso = peso;
    }
    
    public ObraArteEscultura(String título, int ano,
            Material material, double peso) {
        super(título, ano);
        this.material = material;
        this.peso = peso;
    }

    public ObraArteEscultura getVisão() {
        return new ObraArteEscultura(título, ano, material, peso);
    }

    public String toString() {
        String str = título + "(" + ano + ")" + " - " + material + " " + peso + " kg";
        return str;
    }

    public ObraArteEscultura.Material getMaterial() {
        return material;
    }

    public void setMaterial(ObraArteEscultura.Material material) {
        this.material = material;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }
}
