package entidade;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import persistência.BD;

public class MostraArtística {
    
    public static String inserirMostraArtística(MostraArtística mostra_artística) {
        String sql = "INSERT INTO MostrasArtísticas (Sequencial, VáriosArtistas,"
                + " VáriosTiposObras) VALUES (?,?,?)";
        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setInt(1, mostra_artística.getSequencial());
            comando.setBoolean(2, mostra_artística.getVáriosArtistas());
            comando.setBoolean(3, mostra_artística.getVáriosTiposObras());
            comando.executeUpdate();
            comando.close();
            return null;
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
            return "Erro na Inserção de Mostra Artística no BD";
        }
    }

    public static MostraArtística buscarMostraArtística(int sequencial) {
        String sql = "SELECT * FROM MostrasArtísticas WHERE Sequencial = ?";
        ResultSet lista_resultados = null;
        MostraArtística mostra_artística = null;
        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setInt(1, sequencial);
            lista_resultados = comando.executeQuery();
            while (lista_resultados.next()) {
                mostra_artística = new MostraArtística(sequencial,
                        lista_resultados.getBoolean("VáriosArtistas"),
                        lista_resultados.getBoolean("VáriosTiposObras"));
            }
            lista_resultados.close();
            comando.close();
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
            mostra_artística = null;
        }
        return mostra_artística;
    }

    public static String alterarMostraArtística(MostraArtística mostra_artística) {
        String sql = "UPDATE MostrasArtísticas SET VáriosArtistas = ?,"
                + " VáriosTiposObras = ? WHERE Sequencial = ?";
        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setBoolean(1, mostra_artística.getVáriosArtistas());
            comando.setBoolean(2, mostra_artística.getVáriosTiposObras());
            comando.setInt(3, mostra_artística.getSequencial());
            comando.executeUpdate();
            comando.close();
            return null;
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
            return "Erro na Alteração da Mostra Artística no BD";
        }
    }

    public static String removerMostraArtística(int sequencial) {
        String sql;

        try {
            sql = "DELETE FROM ObrasMostradas WHERE MostraArtísticaId = ?";
            PreparedStatement comandoObras = BD.conexão.prepareStatement(sql);
            comandoObras.setInt(1, sequencial);
            comandoObras.executeUpdate();
            comandoObras.close();
            
            sql = "DELETE FROM MostrasArtísticas WHERE Sequencial = ?";
            PreparedStatement comandoMostra = BD.conexão.prepareStatement(sql);
            comandoMostra.setInt(1, sequencial);
            comandoMostra.executeUpdate();
            comandoMostra.close();

            return null;
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
            return "Erro na Remoção da Mostra Artística no BD";
        }
    }
    
    public static int últimoSequencial() {
        String sql = "SELECT MAX(Sequencial) FROM MostrasArtísticas";
        ResultSet lista_resultados = null;
        int sequencial = 0;
        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            lista_resultados = comando.executeQuery();
            while (lista_resultados.next()) {
                sequencial = lista_resultados.getInt(1);
            }
            lista_resultados.close();
            comando.close();
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
        }
        return sequencial;
    }

    public static boolean existeMostraArtísticaMesmosAtributos(MostraArtística mostra_artística) {
        String sql = "SELECT COUNT(Sequencial) FROM MostrasArtísticas"
                + " WHERE VáriosTiposObras = ? AND VáriosArtistas = ?";
        ResultSet lista_resultados = null;
        int n_mostras_artísticas_mesmos_atributos = 0;
        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setBoolean(1, mostra_artística.getVáriosArtistas());
            comando.setBoolean(2, mostra_artística.getVáriosTiposObras());
            lista_resultados = comando.executeQuery();
            while (lista_resultados.next()) {
                n_mostras_artísticas_mesmos_atributos = lista_resultados.getInt(1);
            }
            lista_resultados.close();
            comando.close();
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
        }
        if (n_mostras_artísticas_mesmos_atributos > 0) {
            return true;
        } else {
            return false;
        }
    }
    
    public static MostraArtística[] getVisões() {
        String sql = "SELECT Sequencial, VáriosTiposObras FROM MostrasArtísticas";
        ResultSet lista_resultados = null;
        ArrayList<MostraArtística> visões = new ArrayList();
        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            lista_resultados = comando.executeQuery();
            while (lista_resultados.next()) {
                int sequencial = lista_resultados.getInt("Sequencial");
                boolean vários_tipos_obras = lista_resultados.getBoolean("VáriosTiposObras");
                visões.add(new MostraArtística(sequencial, vários_tipos_obras));
            }
            lista_resultados.close();
            comando.close();
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
        }
        return visões.toArray(new MostraArtística[visões.size()]);
    }

    private int sequencial;
    private Boolean vários_artistas, vários_tipos_obras;
    
    public MostraArtística(int sequencial, Boolean vários_artistas, Boolean vários_tipos_obras) {
        this.sequencial = sequencial;
        this.vários_artistas = vários_artistas;
        this.vários_tipos_obras = vários_tipos_obras;
    }

    public MostraArtística(int sequencial, Boolean vários_tipos_obras) {
        this.sequencial = sequencial;
        this.vários_tipos_obras = vários_tipos_obras;
    }

    public MostraArtística getVisão() {
        return new MostraArtística(sequencial, vários_tipos_obras);
    }
   
    public String getDescriçãoVáriosTiposObras() {
        return vários_tipos_obras ? "Vários Tipos de Obras" : "Único Tipo de Obra";
    }

    public String toString() {
        return "[" + sequencial + "]" + " (" + getDescriçãoVáriosTiposObras() + ")";
    }

    public int getSequencial() {
        return sequencial;
    }

    public void setSequencial(int sequencial) {
        this.sequencial = sequencial;
    }
    
    
    public Boolean getVáriosArtistas() {
        return vários_artistas;
    }

    public void setVáriosArtistas(Boolean vários_artistas) {
        this.vários_artistas = vários_artistas;
    }
    
    public boolean isVáriosArtistas() {
        return vários_artistas;
    }
    
    public Boolean getVáriosTiposObras() {
        return vários_tipos_obras;
    }

    public void setVáriosTiposObras(Boolean vários_tipos_obras) {
        this.vários_tipos_obras = vários_tipos_obras;
    }
    
    public boolean isVáriosTiposObras() {
        return vários_tipos_obras;
    }
}
