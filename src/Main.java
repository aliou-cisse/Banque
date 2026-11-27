
import DAO.ProprietaireDAO;
import model.proprietaire;
import DAO.CompteDAO;
import model.compte;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    ProprietaireDAO pDAo = new ProprietaireDAO();
    proprietaire p = pDAo.rechercherProprietair(3);
    if (p!= null) {
        pDAo.supprimer(p);
    }

//    proprietaire p = pDAo.rechercherProprietair(3);
//    p.setAdresse("Keur Ndiaye Lo");
//    pDAo.modifier(p);
//    proprietaire p = new proprietaire("Faye", "Absa","Mboa");
//    pDAo.ajouter(p);
//    proprietaire p = pDAo.rechercherProprietair(1);
//    if (p != null) {
//        System.out.println(p);
//    }
//    ArrayList<proprietaire> proprietaires = pDAo.getProprietair();
//    for (proprietaire p : proprietaires) {
//        System.out.println(p);
//    }
}
