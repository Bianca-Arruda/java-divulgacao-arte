package entidade;

import entidade.ObraArteEscultura.Material;
import entidade.ObraArtePintura.Suporte;
import entidade.ObraArtePintura.Técnica;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import persistência.BD;

public class ObraArte {

    public static String inserirObraArte(ObraArte obra_arte) {
        String sql = "INSERT INTO ObrasArte (Título, Ano, Autor, Modernista, Uf) "
                + "VALUES (?, ?, ?, ?, ?)";
        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setString(1, obra_arte.getTítulo());
            comando.setInt(2, obra_arte.getAno());
            comando.setString(3, obra_arte.getAutor());
            comando.setBoolean(4, obra_arte.getModernista());
            comando.setInt(5, (obra_arte.getUf().ordinal()));
            comando.executeUpdate();
            comando.close();
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
            return "Erro na Inserção da Obra de Arte no BD";
        }
        if (obra_arte instanceof ObraArtePintura) {
            ObraArtePintura obra_arte_pintura
                    = (ObraArtePintura) obra_arte;
            sql = "INSERT INTO ObrasArtePinturas"
                    + " (Técnica, Suporte, ObraArteId) VALUES (?, ?, ?)";
            try {
                PreparedStatement comando = BD.conexão.prepareStatement(sql);
                comando.setInt(1, obra_arte_pintura.getTécnica().ordinal());
                comando.setInt(2, obra_arte_pintura.getSuporte().ordinal());
                comando.setString(3, obra_arte_pintura.getTítulo());
                comando.executeUpdate();
                comando.close();
            } catch (SQLException exceção_sql) {
                exceção_sql.printStackTrace();
                return "Erro na Inserção do ObraArtePintura no BD";
            }
        } else if (obra_arte instanceof ObraArteEscultura) {
            ObraArteEscultura obra_arte_escultura = (ObraArteEscultura) obra_arte;
            sql = "INSERT INTO ObrasArteEsculturas"
                    + " (Material, Peso, ObraArteId) VALUES (?, ?, ?)";
            try {
                PreparedStatement comando = BD.conexão.prepareStatement(sql);
                comando.setInt(1, obra_arte_escultura.getMaterial().ordinal());
                comando.setDouble(2, obra_arte_escultura.getPeso());
                comando.setString(3, obra_arte_escultura.getTítulo());
                comando.executeUpdate();
                comando.close();
            } catch (SQLException exceção_sql) {
                exceção_sql.printStackTrace();
                return "Erro na Inserção do ObraArteEscultura no BD";
            }
        }
        return null;

    }

    public static ObraArte buscarObraArte(String título) {
        String sql = null;
        ResultSet lista_resultados = null;
        sql = "SELECT Ano, Autor, Modernista, Uf FROM ObrasArte WHERE Título = ?";
        String autor = null;
        int ano = 0;
        boolean modernista = false;
        Uf uf = null;

        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setString(1, título);
            lista_resultados = comando.executeQuery();
            while (lista_resultados.next()) {
                ano = lista_resultados.getInt("Ano");
                autor = lista_resultados.getString("Autor");
                modernista = lista_resultados.getBoolean("Modernista");
                uf = Uf.values()[lista_resultados.getInt("Uf")];
            }
            lista_resultados.close();
            comando.close();
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
        }
        if (ano == 0) {
            return null;
        }
        sql = "SELECT Técnica, Suporte From ObrasArtePinturas"
                + " WHERE ObraArteId = ?";
        lista_resultados = null;
        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setString(1, título);
            lista_resultados = comando.executeQuery();
            while (lista_resultados.next()) {
                return new ObraArtePintura(título, ano, autor, modernista, uf,
                        Técnica.values()[lista_resultados.getInt("Técnica")],
                        Suporte.values()[lista_resultados.getInt("Suporte")]);
            }
            lista_resultados.close();
            comando.close();
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
        }
        sql = "SELECT Material, Peso FROM ObrasArteEsculturas"
                + " WHERE ObraArteId = ?";
        lista_resultados = null;
        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setString(1, título);
            lista_resultados = comando.executeQuery();
            while (lista_resultados.next()) {
                return (new ObraArteEscultura(título, ano, autor, modernista, uf,
                        Material.values()[lista_resultados.getInt("Material")],
                        lista_resultados.getDouble("Peso")));
            }
            lista_resultados.close();
            comando.close();
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
        }
        return null;
    }

    public static String alterarObraArte(ObraArte obra_arte) {
        String sql = "UPDATE ObrasArte SET Ano = ?, Autor = ?, Modernista = ?, "
                + " Uf = ? WHERE Título = ?";
        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setInt(1, obra_arte.getAno());
            comando.setString(2, obra_arte.getAutor());
            comando.setBoolean(3, obra_arte.getModernista());
            comando.setInt(4, obra_arte.getUf().ordinal());
            comando.setString(5, obra_arte.getTítulo());
            comando.executeUpdate();
            comando.close();
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
            return "Erro na Alteração da Obra de Arte no BD";
        }
        if (obra_arte instanceof ObraArtePintura) {
            ObraArtePintura obra_arte_pintura
                    = (ObraArtePintura) obra_arte;
            sql = "UPDATE ObrasArtePinturas"
                    + " SET Técnica = ?, Suporte = ? WHERE ObraArteId = ?";
            try {
                PreparedStatement comando = BD.conexão.prepareStatement(sql);
                comando.setInt(1, obra_arte_pintura.getTécnica().ordinal());
                comando.setInt(2, obra_arte_pintura.getSuporte().ordinal());
                comando.setString(3, obra_arte_pintura.getTítulo());
                comando.executeUpdate();
                comando.close();
            } catch (SQLException exceção_sql) {
                exceção_sql.printStackTrace();
                return "Erro na Inserção de ObraArtePintura no BD";
            }
        } else if (obra_arte instanceof ObraArteEscultura) {
            ObraArteEscultura obra_arte_escultura = (ObraArteEscultura) obra_arte;
            sql = "UPDATE ObrasArteEsculturas SET Material = ?, Peso = ?"
                    + "  WHERE ObraArteId = ?";
            try {
                PreparedStatement comando = BD.conexão.prepareStatement(sql);
                comando.setInt(1, obra_arte_escultura.getMaterial().ordinal());
                comando.setDouble(2, obra_arte_escultura.getPeso());
                comando.setString(3, obra_arte_escultura.getTítulo());
                comando.executeUpdate();
                comando.close();
            } catch (SQLException exceção_sql) {
                exceção_sql.printStackTrace();
                return "Erro na Alteração da Obra Arte no BD";
            }
        }
        return null;
    }

    public static String removerObraArte(ObraArte obra_arte) {
        String título = obra_arte.getTítulo();

        if (obra_arte instanceof ObraArtePintura) {
            String sql = "DELETE FROM ObrasArtePinturas WHERE ObraArteId = ?";
            try {
                PreparedStatement comando = BD.conexão.prepareStatement(sql);
                comando.setString(1, título);
                comando.executeUpdate();
                comando.close();
            } catch (SQLException exceção_sql) {
                exceção_sql.printStackTrace();
                return "Erro na Remoção da Pintura do BD";
            }
        } else if (obra_arte instanceof ObraArteEscultura) {
            String sql = "DELETE FROM ObrasArteEsculturas WHERE ObraArteId = ?";
            try {
                PreparedStatement comando = BD.conexão.prepareStatement(sql);
                comando.setString(1, título);
                comando.executeUpdate();
                comando.close();
            } catch (SQLException exceção_sql) {
                exceção_sql.printStackTrace();
                return "Erro na Remoção da Escultura do BD";
            }
        }
        String sql = "DELETE FROM ObrasArte WHERE Título = ?";
        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setString(1, título);
            comando.executeUpdate();
            comando.close();
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
            return "Erro na Remoção da Obra de Arte do BD";
        }
        return null;
    }

    public static ObraArte[] getVisões() {
        String sql = "SELECT Título FROM ObrasArte";
        ResultSet lista_resultados = null;
        ArrayList<ObraArte> visões = new ArrayList();
        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            lista_resultados = comando.executeQuery();
            while (lista_resultados.next()) {
                visões.add(buscarObraArte(lista_resultados.getString("Título")).getVisão());
            }
            lista_resultados.close();
            comando.close();
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
        }
        return visões.toArray(new ObraArte[visões.size()]);

    }

    public enum Uf {
        SP, MG, GO, RJ, RS, BA, PE
    };

    String título;
    String autor;
    int ano;
    Boolean modernista;
    Uf uf;

    public ObraArte(String título, int ano, String autor, Boolean modernista, Uf uf) {
        this.título = título;
        this.ano = ano;
        this.autor = autor;
        this.modernista = modernista;
        this.uf = uf;
    }

    public ObraArte(String título, int ano) {
        this.título = título;
        this.ano = ano;
    }

    public ObraArte getVisão() {
        return new ObraArte(título, ano);
    }

    public String toString() {
        return título + " (" + ano + ")";
    }

    public String getTítulo() {
        return título;
    }

    public void setTítulo(String título) {
        this.título = título;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public Boolean getModernista() {
        return modernista;
    }

    public void setModernista(Boolean modernista) {
        this.modernista = modernista;
    }

    public boolean isModernista() {
        return modernista;
    }

    public Uf getUf() {
        return uf;
    }

    public void setUf(Uf uf) {
        this.uf = uf;
    }
}
