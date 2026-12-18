package entidade;

import java.awt.List;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import persistência.BD;

import java.util.ArrayList;

public class ObraMostrada {
    
    public static String inserirObraMostrada(ObraMostrada obra_mostrada) {
        String sql = "INSERT INTO ObrasMostradas (Sequencial, MostraArtísticaId,"
                + " ObraArteId) VALUES (?,?,?)";
        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setInt(1, obra_mostrada.getSequencial());
            comando.setInt(2, (obra_mostrada.getMostraArtística().getSequencial()));
            comando.setString(3, obra_mostrada.getObraArte().getTítulo());
            comando.executeUpdate();
            comando.close();
            return null;
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
            return "Erro na Inserção de Obra Mostrada no BD";
        }
    }
    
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
    
    public static ObraMostrada[] buscarObrasMostradas(int sequencial) {
        String sql = "SELECT Sequencial, MostraArtísticaId, ObraArteId FROM ObrasMostradas WHERE MostraArtísticaId = ?";
        ResultSet listaResultados = null;
        ArrayList<ObraMostrada> modelo_lista_obras_mostradas = new ArrayList<>();

        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setInt(1, sequencial);
            listaResultados = comando.executeQuery();

            while (listaResultados.next()) {
                int mostra_artísticaId = listaResultados.getInt("MostraArtísticaId");
                String obra_arteId = listaResultados.getString("ObraArteId");

                int sequencial_obra_mostrada = listaResultados.getInt("Sequencial");
                
                MostraArtística mostra_artística = MostraArtística.buscarMostraArtística(mostra_artísticaId);
                ObraArte obra_arte = ObraArte.buscarObraArte(obra_arteId);

                ObraMostrada obra_mostrada = new ObraMostrada(sequencial_obra_mostrada, mostra_artística, obra_arte);
                modelo_lista_obras_mostradas.add(obra_mostrada);
            }

            listaResultados.close();
            comando.close();
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
        }

        ObraMostrada[] arrayObrasMostradas = new ObraMostrada[modelo_lista_obras_mostradas.size()];
        return modelo_lista_obras_mostradas.toArray(arrayObrasMostradas);

    }


    public static String alterarObraMostrada(ObraMostrada obra_mostrada) {
        String sql = "UPDATE ObrasMostradas SET MostraArtísticaId = ?, ObraArteId = ? WHERE Sequencial = ?";
        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setInt(1, obra_mostrada.getMostraArtística().getSequencial());
            comando.setString(2, obra_mostrada.getObraArte().getTítulo());
            comando.setInt(3, obra_mostrada.getSequencial());
            comando.executeUpdate();
            comando.close();
            return null;
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
            return "Erro na Alteração da Mostra Artística no BD";
        }
    }

    public static String removerObraMostrada(int sequencial) {
        String sql = "DELETE FROM ObrasMostradas WHERE Sequencial = ?";
        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setInt(1, sequencial);
            comando.executeUpdate();
            comando.close();
            return null;
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
            return "Erro na Remoção da Obra Mostrada no BD";
        }
    }
    
    public static boolean existeObraMostrada(int chave_mostra_artística, String chave_obra_arte) {
        String sql = "SELECT Sequencial FROM ObrasMostradas WHERE MostraArtísticaId = ? AND ObraArteId = ?";
        ResultSet lista_resultados = null;
        boolean existe = false;
        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setInt(1, chave_mostra_artística);
            comando.setString(2, chave_obra_arte);
            lista_resultados = comando.executeQuery();
            while (lista_resultados.next()) {
                existe = true;
            }
            lista_resultados.close();
            comando.close();
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
        }
        return existe;
    }
    
    public static boolean existeObraMostrada(int sequencial) {
        String sql = "SELECT COUNT(Sequencial) FROM ObrasMostradas WHERE Sequencial = ?";
        ResultSet lista_resultados = null;
        boolean existe = false;
        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setInt(1, sequencial);
            lista_resultados = comando.executeQuery();
            while (lista_resultados.next()) {
                existe = true;
            }
            lista_resultados.close();
            comando.close();
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
        }
        return existe;
    }
    
    public static int últimoSequencial() {
        String sql = "SELECT MAX(Sequencial) FROM ObrasMostradas";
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
    
    public static ObraMostrada[] getVisões() {
        String sql = "SELECT Sequencial, MostraArtísticaId, ObraArteId FROM ObrasMostradas";
        ResultSet lista_resultados = null;
        ArrayList<ObraMostrada> visões = new ArrayList();
        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            lista_resultados = comando.executeQuery();
            while (lista_resultados.next()) {
                visões.add(new ObraMostrada(lista_resultados.getInt("Sequencial"),
                MostraArtística.buscarMostraArtística(lista_resultados.getInt("MostraArtísticaId")).getVisão(),
                ObraArte.buscarObraArte(lista_resultados.getString("ObraArteId")).getVisão()));
            }
            lista_resultados.close();
            comando.close();
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
        }
        return visões.toArray(new ObraMostrada[visões.size()]);
    }
    
    public static ArrayList<String> pesquisarObrasMostradas(
        Boolean vários_artistas,
        Integer ano_mínimo,
        ObraArtePintura.Técnica técnica,
        ObraArteEscultura.Material material) {

        String sql = "SELECT OM.Sequencial, M.Sequencial AS MostraId, "
                + "M.VáriosArtistas, M.VáriosTiposObras, "
                + "OA.Título, OA.Ano, OA.Autor, OA.Modernista, OA.Uf, "
                + "P.Técnica, P.Suporte, E.Material, E.Peso "
                + "FROM ObrasMostradas OM "
                + "INNER JOIN MostrasArtísticas M "
                + "ON OM.MostraArtísticaId = M.Sequencial "
                + "INNER JOIN ObrasArte OA "
                + "ON OM.ObraArteId = OA.Título "
                + "LEFT JOIN ObrasArtePinturas P "
                + "ON OA.Título = P.ObraArteId "
                + "LEFT JOIN ObrasArteEsculturas E "
                + "ON OA.Título = E.ObraArteId "
                + "WHERE 1 = 1";

        if (vários_artistas != null) {
            sql += " AND M.VáriosArtistas = ?";
        }

        if (ano_mínimo != null) {
            sql += " AND OA.Ano >= ?";
        }

        if (técnica != null) {
            sql += " AND P.Técnica = ?";
        }

        if (material != null) {
            sql += " AND E.Material = ?";
        }

        sql += " ORDER BY M.Sequencial, OA.Título";

        ArrayList<String> resultados = new ArrayList<>();

        try (PreparedStatement comando = BD.conexão.prepareStatement(sql)) {
            int índice = 0;

            if (vários_artistas != null) {
                comando.setBoolean(++índice, vários_artistas);
            }

            if (ano_mínimo != null) {
                comando.setInt(++índice, ano_mínimo);
            }

            if (técnica != null) {
                comando.setInt(++índice, técnica.ordinal());
            }

            if (material != null) {
                comando.setInt(++índice, material.ordinal());
            }

            try (ResultSet rs = comando.executeQuery()) {
                while (rs.next()) {
                    StringBuilder texto = new StringBuilder();

                    texto.append("Mostra artística: ")
                            .append(rs.getInt("MostraId"))
                            .append("\n");

                    texto.append("Vários artistas: ")
                            .append(rs.getBoolean("VáriosArtistas") ? "Sim" : "Não")
                            .append("\n");

                    texto.append("Vários tipos de obras: ")
                            .append(rs.getBoolean("VáriosTiposObras") ? "Sim" : "Não")
                            .append("\n");

                    texto.append("Obra: ")
                            .append(rs.getString("Título"))
                            .append("\n");

                    texto.append("Ano: ")
                            .append(rs.getInt("Ano"))
                            .append("\n");

                    texto.append("Autor: ")
                            .append(rs.getString("Autor"))
                            .append("\n");

                    texto.append("Modernista: ")
                            .append(rs.getBoolean("Modernista") ? "Sim" : "Não")
                            .append("\n");

                    texto.append("UF: ")
                            .append(ObraArte.Uf.values()[rs.getInt("Uf")])
                            .append("\n");

                    Object técnicaResultado = rs.getObject("Técnica");
                    Object materialResultado = rs.getObject("Material");

                    if (técnicaResultado != null) {
                        texto.append("Tipo: Pintura\n");
                        texto.append("Técnica: ")
                                .append(ObraArtePintura.Técnica.values()[
                                        rs.getInt("Técnica")])
                                .append("\n");
                        texto.append("Suporte: ")
                                .append(ObraArtePintura.Suporte.values()[
                                        rs.getInt("Suporte")])
                                .append("\n");
                    } else if (materialResultado != null) {
                        texto.append("Tipo: Escultura\n");
                        texto.append("Material: ")
                                .append(ObraArteEscultura.Material.values()[
                                        rs.getInt("Material")])
                                .append("\n");
                        texto.append("Peso: ")
                                .append(rs.getDouble("Peso"))
                                .append(" kg\n");
                    }

                    texto.append("----------------------------------------");

                    resultados.add(texto.toString());
                }
            }
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
        }

        return resultados;
    }
    
    private int sequencial;
    private MostraArtística mostra_artística;
    private ObraArte obra_arte;
    
    public ObraMostrada(int sequencial, MostraArtística mostra_artística, ObraArte obra_arte) {
        this.sequencial = sequencial;
        this.mostra_artística = mostra_artística;
        this.obra_arte = obra_arte;
    }
    
    public ObraMostrada getVisao() {
        return new ObraMostrada(sequencial, mostra_artística, obra_arte);
    }

    public ObraMostrada(int sequencial) {
        this.sequencial = sequencial;
    }
    
    public int getSequencial() {
        return sequencial;
    }

    public void setSequencial(int sequencial) {
        this.sequencial = sequencial;
    }

    public ObraArte getObraArte() {
        return obra_arte;
    }

    public void setObraArte(ObraArte obra_arte) {
        this.obra_arte = obra_arte;
    }

    public MostraArtística getMostraArtística() {
        return mostra_artística;
    }

    public void setMostraArtística(MostraArtística mostra_artística) {
        this.mostra_artística = mostra_artística;
    }
    
    public String toString() {
        return obra_arte.getTítulo() + " [" + obra_arte.getAno() + "]";
    }

    
}
