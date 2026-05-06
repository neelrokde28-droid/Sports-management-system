class Player {
    String name;
    int age;
    String position;

    public Player(String name, int age, String position) {
        this.name = name;
        this.age = age;
        this.position = position;
    }

    public void displayDetails() {
        System.out.println("Player: " + name + " | Age: " + age + " | Position: " + position);
    }
}

class Coach {
    String name;
    int yearsExperience;
    String specialization;

    public Coach(String name, int yearsExperience, String specialization) {
        this.name = name;
        this.yearsExperience = yearsExperience;
        this.specialization = specialization;
    }

    public void displayDetails() {
        System.out.println("Coach: " + name + " | Experience: " + yearsExperience + " years | Specialization: " + specialization);
    }
}

class Match {
    String opponent;
    String date;
    String result;

    public Match(String opponent, String date, String result) {
        this.opponent = opponent;
        this.date = date;
        this.result = result;
    }

    public void displayDetails() {
        System.out.println("Match against: " + opponent + " | Date: " + date + " | Result: " + result);
    }
}

// Main class 
public class SportsSystem {
    public static void main(String[] args) {
        // Creating objects
        Player p1 = new Player("Alex Johnson", 24, "Midfielder");
        Coach c1 = new Coach("Sarah Smith", 12, "Tactical Defense");
        Match m1 = new Match("City FC", "2026-05-15", "Pending");

        // Displaying stored details
        System.out.println("--- Sports Management System Records ---");
        p1.displayDetails();
        c1.displayDetails();
        m1.displayDetails();
    }
}