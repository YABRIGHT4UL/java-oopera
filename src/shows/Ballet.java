package shows;

import roles.Actor;
import roles.Choreographer;
import roles.Director;
import roles.MusicAuthor;

import java.util.ArrayList;

public class Ballet extends  MusicalShow {
    private final Choreographer choreographer;

    public Ballet(String title, int duration, Director director,
                  ArrayList<Actor> listOfActors, String librettoText, MusicAuthor musicAuthor, Choreographer choreographer) {
        super(title, duration, director, listOfActors, librettoText, musicAuthor);
        this.choreographer = choreographer;
    }

    public Choreographer getChoreographer() {
        return choreographer;
    }
}
