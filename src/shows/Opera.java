package shows;

import roles.Actor;
import roles.Director;
import roles.MusicAuthor;

import java.util.ArrayList;

public class Opera extends MusicalShow {
    private int choirSize;


    public Opera(String title, int duration, Director director,
                 ArrayList<Actor> listOfActors, String librettoText, MusicAuthor musicAuthor, int choirSize) {
        super(title, duration, director, listOfActors, librettoText, musicAuthor);
        this.choirSize = choirSize;
    }

    public int getChoirSize() {
        return choirSize;
    }
}
