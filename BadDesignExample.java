class AnimalBad {
    String name;
    void makeSound() {
        System.out.println("Generic animal sound");
    }
}

class RobotDogBad extends AnimalBad {
    // ❌ Wrong: overloaded method instead of overridden
    void makeSound(String sound) {
        System.out.println(sound);
    }
}

class AnimalFixed {
    String name;
    void makeSound() {
        System.out.println("Generic animal sound");
    }
}

class RobotDogFixed extends AnimalFixed {
    @Override
    void makeSound() {
        System.out.println("Beep! Woof! (Robot Dog Sound)");
    }
}

public class BadDesignExample {
    public static void main(String[] args) {
        System.out.println("❌ Bad Design:");
        RobotDogBad bad = new RobotDogBad();
        bad.makeSound(); // Calls parent version only

        System.out.println("\n✅ Fixed Design:");
        AnimalFixed good = new RobotDogFixed();
        good.makeSound(); // Calls overridden version
    }
}
