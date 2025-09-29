package classesandobjects;



public class gravatia {
    public static void main(String[] args) {
    Neopet gravatia = new Neopet();

    gravatia.name = "Gravatia";
    gravatia.species = "Eyrie";
    gravatia.color = "Blue";
    gravatia.gender = 'F';
    gravatia.hasScarf = false;

    System.out.println("Your new Neopet is named " + gravatia.name + " of the " + gravatia.species + " species");

    }

}
