package shows;

import roles.Actor;
import roles.Director;
import roles.MusicAuthor;

import java.util.ArrayList;

public class MusicalShow extends Show {
    private final MusicAuthor musicAuthor;
    private final String librettoText;

    public MusicalShow(String title, int duration, Director director,
                       ArrayList<Actor> listOfActors, String librettoText, MusicAuthor musicAuthor) {
        super(title, duration, director, listOfActors);
        this.librettoText = librettoText;
        this.musicAuthor = musicAuthor;
    }

    public void printLibrettoText() {
        System.out.println(librettoText);
    }

    public MusicAuthor getMusicAuthor() {
        return musicAuthor;
    }

    public String getLibrettoText() {
        return librettoText;
    }
}
