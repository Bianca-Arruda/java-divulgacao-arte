package entidade;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import persistência.BD;

public class Patrocinador {
    
    public static String inserirPatrocinador(Patrocinador patrocinador) {
        String sql = "INSERT INTO Patrocinadores (Nome, TipoPatrocinador,"
                + " Valor) VALUES (?,?,?)";
        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setString(1, patrocinador.getNome());
            comando.setInt(2, patrocinador.getTipoPatrocinador().ordinal());
            comando.setDouble(3, patrocinador.getValor());
            comando.executeUpdate();
            comando.close();
            return null;
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
            return "Erro na Inserção do Patrocinador no BD";
        }
    }

    public static Patrocinador buscarPatrocinador(String nome) {
        String sql = "SELECT * FROM Patrocinadores WHERE Nome = ?";
        ResultSet lista_resultados = null;
        Patrocinador patrocinador = null;
        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setString(1, nome);
            lista_resultados = comando.executeQuery();
            while (lista_resultados.next()) {
                patrocinador = new Patrocinador(nome,
                        TipoPatrocinador.values()[lista_resultados.getInt("TipoPatrocinador")],
                        lista_resultados.getDouble("Valor"));
            }
            lista_resultados.close();
            comando.close();
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
            patrocinador = null;
        }
        return patrocinador;
    }
    
    public static String alterarPatrocinador(Patrocinador patrocinador) {
        String sql = "UPDATE Patrocinadores SET TipoPatrocinador = ?,"
                + " Valor = ? WHERE Nome = ?";
        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setInt(1, patrocinador.getTipoPatrocinador().ordinal());
            comando.setDouble(2, patrocinador.getValor());
            comando.setString(3, patrocinador.getNome());
            comando.executeUpdate();
            comando.close();
            return null;
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
            return "Erro na Alteração do Patrocinador no BD";
        }
    }

    public static String removerPatrocinador(String nome) {
        String sql = "DELETE FROM Patrocinadores WHERE Nome = ?";
        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setString(1, nome);
            comando.executeUpdate();
            comando.close();
            return null;
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
            return "Erro na Remoção do Patrocinador no BD";
        }
    }
    
    public static Patrocinador[] getVisões() {
        String sql = "SELECT Nome, Valor FROM Patrocinadores";
        ResultSet lista_resultados = null;
        ArrayList<Patrocinador> visões = new ArrayList();
        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            lista_resultados = comando.executeQuery();
            while (lista_resultados.next()) {
                String nome = lista_resultados.getString("Nome");
                Double valor = lista_resultados.getDouble("Valor");
                visões.add(new Patrocinador(nome, valor));
            }
            lista_resultados.close();
            comando.close();
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
        }
        return visões.toArray(new Patrocinador[visões.size()]);
    }
    
    public static ArrayList<String> pesquisarPatrocinadores(
        TipoPatrocinador tipo) {

        String sql = "SELECT Nome, TipoPatrocinador, Valor FROM Patrocinadores";

        if (tipo != null) {
            sql += " WHERE TipoPatrocinador = ?";
        }

        sql += " ORDER BY Nome";

        ArrayList<String> resultados = new ArrayList<>();

        try (PreparedStatement comando = BD.conexão.prepareStatement(sql)) {

            if (tipo != null) {
                comando.setInt(1, tipo.ordinal());
            }

            try (ResultSet rs = comando.executeQuery()) {
                while (rs.next()) {
                    String texto = "Patrocinador: " + rs.getString("Nome")
                            + "\nTipo: "
                            + TipoPatrocinador.values()[
                                    rs.getInt("TipoPatrocinador")]
                            + "\nValor: R$ "
                            + String.format("%.2f", rs.getDouble("Valor"))
                            + "\n----------------------------------------";

                    resultados.add(texto);
                }
            }

        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
        }

        return resultados;
    }
    
   public enum TipoPatrocinador {
        empresa, governo, pessoa
    };
    
    private String nome;
    private TipoPatrocinador tipo_patrocinador;
    private double valor;

    public Patrocinador(String nome, TipoPatrocinador tipo_patrocinador, double valor) {
        this.nome = nome;
        this.tipo_patrocinador = tipo_patrocinador;
        this.valor = valor;
    }

    public Patrocinador(String nome, double valor){
        this.nome = nome;
        this.valor = valor;
    }

    public Patrocinador getVisão() {
        return new Patrocinador(nome, valor);
    }

    public String toString() {
        return nome + " (" + valor + ")";
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public TipoPatrocinador getTipoPatrocinador() {
        return tipo_patrocinador;
    }

    public void setTipoPatrocinador(TipoPatrocinador tipo_patrocinador) {
        this.tipo_patrocinador = tipo_patrocinador;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }
}
