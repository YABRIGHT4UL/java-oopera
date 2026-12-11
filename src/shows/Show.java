package shows;

import roles.Actor;
import roles.Director;

import java.util.ArrayList;
import java.util.Objects;

public class Show {
    private final String title;
    private final int duration;
    private final Director director;
    private ArrayList<Actor> listOfActors;

    public Show(String title, int duration, Director director, ArrayList<Actor> listOfActors) {
        this.title = title;
        this.duration = duration;
        this.director = director;
        this.listOfActors = listOfActors;
    }

    public void printActors() {
        for (Actor a : listOfActors) {
            System.out.println(a);
        }
    }

    public void printDirector() {
        System.out.println(director);
    }

    public void addActorToShow(Actor actor) {
            if (listOfActors.contains(actor)) {
                System.out.println("Такой актёр уже есть. Попробуйте ещё раз!");
            } else {
                listOfActors.add(actor);
            }
    }

    public void swapActor(Actor newActor, String oldSurname) {
        for (int i = 0; i < listOfActors.size(); i++) {
            Actor oldActor = listOfActors.get(i);
            if (Objects.equals(oldActor.getSurname(), oldSurname)) {
                listOfActors.set(i, newActor);
                return;
            }
        }
        System.out.println("В списке не найдена фамилия актёра, которого нужно заменить. Попробуйте ещё раз! ");
    }

    public String getTitle() {
        return title;
    }

    public int getDuration() {
        return duration;
    }

    public Director getDirector() {
        return director;
    }
}
