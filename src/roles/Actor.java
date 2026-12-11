package roles;

import java.util.Objects;

public class Actor extends Person{

    private final double height;

    public Actor(String name, String surname, Gender gender, double height) {
        super(name, surname, gender);
        this.height = height;
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Actor actor = (Actor) o;
        return (Double.compare(height, actor.height) == 0) && Objects.equals(getName(), actor.getName())
                && Objects.equals(getSurname(), actor.getSurname());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getName(), getSurname(), height);
    }

    @Override
    public String toString() {
        return  getName() + " " + getSurname() + " (" + height + ')';
    }
}
