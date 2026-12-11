import roles.*;
import shows.Ballet;
import shows.Opera;
import shows.Show;

import java.util.ArrayList;

public class Theatre {

    public static void main(String[] args) {
        Actor actor1 = new Actor("Жорж", "Милославский", Gender.MALE, 1.82);
        Actor actor2 = new Actor("Екатерина", "Яковлева", Gender.FEMALE, 1.69);
        Actor actor3 = new Actor("Михаил", "Боярский", Gender.MALE, 1.77);

        ArrayList<Actor> actorsShow = new ArrayList<>();
        ArrayList<Actor> actorsOpera = new ArrayList<>();
        ArrayList<Actor> actorsBallet = new ArrayList<>();

        Director director1 = new Director("Константин", "Станиславский", Gender.MALE, 5);
        Director director2 = new Director("Марк", "Захаров", Gender.MALE, 4);

        MusicAuthor musicAuthor1 = new MusicAuthor("Харольд", "Принс", Gender.MALE);
        Choreographer choreographer1 = new Choreographer("Иван", "Иванов", Gender.MALE);

        Show show1 = new Show("Щелкунчик", 60, director1, actorsShow);

        Opera opera1 = new Opera("Евгений Онегин", 120, director2, actorsOpera,
                "libretto 1", musicAuthor1, 5);

        Ballet ballet1 = new Ballet("Лебединое Озеро", 110, director1, actorsBallet,
                "libretto 2", musicAuthor1, choreographer1);

        System.out.println("Представление 1: ");
        show1.addActorToShow(actor1);
        show1.addActorToShow(actor3);
        show1.printActors();

        System.out.println("Представление 2: ");
        opera1.addActorToShow(actor1);
        opera1.printActors();

        System.out.println("Представление 3: ");
        ballet1.addActorToShow(actor1);
        ballet1.addActorToShow(actor2);
        ballet1.printActors();

        System.out.println("Смена актеров в представлении 1: ");
        show1.swapActor(actor2, "Боярский");
        show1.printActors();

        System.out.println("Смена актеров в представлении 2: ");
        opera1.swapActor(actor3, "Менянетов");

        System.out.println("Либретто: ");
        opera1.printLibrettoText();
        ballet1.printLibrettoText();

        System.out.println("Режиссер представления 1: ");
        show1.printDirector();
    }
}
