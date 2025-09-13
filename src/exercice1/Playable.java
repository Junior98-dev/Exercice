package exercice1;

//MediaFile -> Class, car il stocke l’état (nom de fichier, taille, durée)
// Playable -> Interface, car c’est un comportement (lecture, pause, arrêt)
// Téléchargeable -> Interface, parce que c’est un rôle (peut être téléchargé

public interface Playable {
    void play();
    void pause();
    void stop();

}
