import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Media> medias = new ArrayList<>(Arrays.asList(
                new Livre("Le Petit Prince", 1943, "Antoine de Saint-Exupéry ", 120),
                new Livre("Don Quichotte", 1615, "Miguel de Cervantes ", 150),
                new CD("Destin", 2019, "Ninho", 50),
                new CD("Deux Freres", 2019, "PNL", 47)
        ));

        Set<Membre> membres = new HashSet<>(Arrays.asList(
                new Membre("Younes", 1),
                new Membre("Nazim", 2)
        ));

        Map<Membre, List<Media>> emprunts = new HashMap<>();

        emprunter(emprunts, membres, "Younes", medias.get(0));
        emprunter(emprunts, membres, "Younes", medias.get(2));
        emprunter(emprunts, membres, "Nazim", medias.get(1));
        emprunter(emprunts, membres, "Nazim", medias.get(3));
        emprunter(emprunts, membres, "Nazim", medias.get(2));

        MethodeGen.afficherListe(medias);

        List<Media> mediasFiltres = MethodeGen.filtrer(medias, m -> m.getAnneePublication() > 1940);
        MethodeGen.afficherListe(mediasFiltres);

        medias.sort(Comparateurs.mediaComparator);
        MethodeGen.afficherListe(medias);

        Set<Media> empruntsUniques = new HashSet<>();
        for (List<Media> list : emprunts.values()) empruntsUniques.addAll(list);
        MethodeGen.afficherListe(new ArrayList<>(empruntsUniques));

        List<Media> livres = MethodeGen.filtrer(medias, m -> m instanceof Livre);
        MethodeGen.afficherListe(livres);
    }

    private static void emprunter(Map<Membre, List<Media>> emprunts, Set<Membre> membres, String nom, Media media) {
        for (Membre m : membres) {
            if (m.getNom().equals(nom)) {
                emprunts.computeIfAbsent(m, k -> new ArrayList<>()).add(media);
                m.emprunterMedia(media);
                break;
            }
        }
    }
}
