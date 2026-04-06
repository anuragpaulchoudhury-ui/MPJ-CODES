class Hillstations {
    void famousfood() {
        System.out.println("General hill station food");
    }

    void famousfor() {
        System.out.println("Famous for scenic beauty");
    }
}

// Subclass 1
class Manali extends Hillstations {
    void famousfood() {
        System.out.println("Manali is famous for Siddu");
    }

    void famousfor() {
        System.out.println("Manali is famous for snow mountains");
    }
}

// Subclass 2
class Mussoorie extends Hillstations {
    void famousfood() {
        System.out.println("Mussoorie is famous for Maggi");
    }

    void famousfor() {
        System.out.println("Mussoorie is famous for waterfalls");
    }
}

// Subclass 3
class Darjeeling extends Hillstations {
    void famousfood() {
        System.out.println("Darjeeling is famous for Momos");
    }

    void famousfor() {
        System.out.println("Darjeeling is famous for tea gardens");
    }
}

class HillDemo {
    public static void main(String[] args) {

        // Parent class reference
        Hillstations h;

        // Runtime Polymorphism
        h = new Manali();
        h.famousfood();
        h.famousfor();

        h = new Mussoorie();
        h.famousfood();
        h.famousfor();

        h = new Darjeeling();
        h.famousfood();
        h.famousfor();
    }
}