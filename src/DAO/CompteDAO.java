
package DAO;

  import config.Connexion;
  import model.compte;

  import java.sql.Connection;
  import java.sql.PreparedStatement;
  import java.sql.ResultSet;
  import java.sql.SQLException;
  import java.util.ArrayList;

    public class CompteDAO {
        public ArrayList<compte> getComptes() {
            ArrayList<compte> comptes = new ArrayList<>();
            String sql = "SELECT numero, solde, id_proprietare FROM compte";
            try (Connection cn = Connexion.ouvrir();
                 PreparedStatement ps = cn.prepareStatement(sql)) {
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    String numero = rs.getString("numero");
                    double solde = rs.getDouble("solde");
                    int id_proprietare = rs.getInt("id_proprietare");
                    compte c = new compte(numero, solde, id_proprietare);
                    comptes.add(c);
                }
            } catch (SQLException ex) {
                System.out.println("Erreur : " + ex.getMessage());
            }
            return comptes;
        }

        public compte rechercherCompte(String numero) {
            String sql = "SELECT numero, solde, id_proprietare FROM compte WHERE numero = ?";
            try (Connection cn = Connexion.ouvrir();
                 PreparedStatement ps = cn.prepareStatement(sql)) {
                ps.setString(1, numero);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    double solde = rs.getDouble("solde");
                    int id_proprietare = rs.getInt("id_proprietare");
                    compte c = new compte(numero, solde, id_proprietare);
                    return c;
                }
            } catch (SQLException ex) {
                System.out.println("Erreur : " + ex.getMessage());
            }
            return null;
        }
        public void ajouter(compte c) {
            String sql = "INSERT INTO compte(numero, solde, id_proprietare) VALUES(?,?,?)";
            try (Connection cn = Connexion.ouvrir();
                 PreparedStatement ps = cn.prepareStatement(sql)) {
                ps.setString(1, c.getNumero());
                ps.setDouble(2, c.getSolde());
                ps.setInt(3, c.getId_proprietare());
                ps.executeUpdate();
            } catch (SQLException ex) {
                System.out.println("Erreur : " + ex.getMessage());
            }
        }

        public void modifier(compte c) {
            String sql = "UPDATE compte SET solde=?, id_proprietare=? WHERE numero=?";
            try (Connection cn = Connexion.ouvrir();
                 PreparedStatement ps = cn.prepareStatement(sql)) {
                ps.setDouble(1, c.getSolde());
                ps.setInt(2, c.getId_proprietare());
                ps.setString(3, c.getNumero());
                ps.executeUpdate();
            } catch (SQLException ex) {
                System.out.println("Erreur : " + ex.getMessage());
            }
        }

        public void supprimer(compte c) {
            String sql = "DELETE FROM compte WHERE numero=?";
            try (Connection cn = Connexion.ouvrir();
                 PreparedStatement ps = cn.prepareStatement(sql)) {
                ps.setString(1, c.getNumero());
                ps.executeUpdate();
            } catch (SQLException ex) {
                System.out.println("Erreur : " + ex.getMessage());
            }
        }
    }
