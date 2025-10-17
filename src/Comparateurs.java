import java.util.Comparator;

public class Comparateurs {
    public static final Comparator<Media> mediaComparator = Comparator
            .comparingInt(Media::getAnneePublication).reversed()
            .thenComparing(Media::getTitre);

    public static final Comparator<Livre> livreComparator = Comparator
            .comparing(Livre::getAuteur)
            .thenComparing(Livre::getTitre);
}
