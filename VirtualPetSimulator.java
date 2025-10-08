import java.util.*;

public class VirtualPetSimulator {
    public static void main(String[] args) {
        System.out.println("=== 🐾 VIRTUAL PET DAYCARE 🐾 ===");

        // Create multiple pets using different constructors
        VirtualPet pet1 = new VirtualPet(); // mysterious egg
        VirtualPet pet2 = new VirtualPet("Fluffy"); // baby
        VirtualPet pet3 = new VirtualPet("Zappy", "Electric Fox"); // child
        VirtualPet pet4 = new VirtualPet("Drako", "Fire Dragon", 3, 80, 60); // teen or adult

        // Add to daycare
        VirtualPet[] daycare = { pet1, pet2, pet3, pet4 };

        // Simulate several days
        for (int day = 1; day <= 5; day++) {
            System.out.println("\n📅 Day " + day);
            for (VirtualPet pet : daycare) {
                pet.simulateDay();
                pet.evolvePet();
                pet.getPetStatus();
            }
        }

        System.out.println("\nTotal Pets Created: " + VirtualPet.getTotalPetsCreated());
    }
}

// ===============================
// 🌟 VIRTUAL PET CLASS
// ===============================
class VirtualPet {
    private final String petId;
    private String petName;
    private String species;
    private int age;
    private int happiness;
    private int health;
    private int evolutionStageIndex;
    private boolean isGhost = false;

    private static final String[] EVOLUTION_STAGES = { "Egg", "Baby", "Child", "Teen", "Adult", "Elder", "Ghost" };
    private static int totalPetsCreated = 0;
    private static final String[] RANDOM_SPECIES = { "Fluffball", "Leafy", "ElectroPup", "Rocky", "BubbleCat" };

    // === Main constructor ===
    public VirtualPet(String name, String species, int age, int happiness, int health) {
        this.petId = generatePetId();
        this.petName = name;
        this.species = species;
        this.age = age;
        this.happiness = happiness;
        this.health = health;
        this.evolutionStageIndex = determineInitialStage();
        totalPetsCreated++;
    }

    // === Constructor: name + species ===
    public VirtualPet(String name, String species) {
        this(name, species, 1, 70, 80);
    }

    // === Constructor: name only ===
    public VirtualPet(String name) {
        this(name, getRandomSpecies(), 0, 60, 70);
    }

    // === Default constructor: mysterious egg ===
    public VirtualPet() {
        this("???", getRandomSpecies(), 0, 50, 50);
    }

    // === Determine initial stage based on age ===
    private int determineInitialStage() {
        if (age <= 0) return 0; // Egg
        else if (age == 1) return 1; // Baby
        else if (age == 2) return 2; // Child
        else if (age == 3) return 3; // Teen
        else if (age == 4) return 4; // Adult
        else return 5; // Elder
    }

    // === Static: Generate unique pet ID ===
    public static String generatePetId() {
        return UUID.randomUUID().toString();
    }

    public static int getTotalPetsCreated() {
        return totalPetsCreated;
    }

    private static String getRandomSpecies() {
        return RANDOM_SPECIES[new Random().nextInt(RANDOM_SPECIES.length)];
    }

    // === Simulate one day ===
    public void simulateDay() {
        if (isGhost) {
            System.out.println("👻 " + petName + " (Ghost) floats silently...");
            return;
        }

        age++;
        happiness -= new Random().nextInt(10);
        health -= new Random().nextInt(10);

        // Actions to care for pet
        if (happiness < 60) playWithPet();
        if (health < 60) feedPet();

        if (health <= 0) becomeGhost();
    }

    // === Care methods ===
    public void feedPet() {
        if (!isGhost) {
            health += 10;
            System.out.println(petName + " was fed. 🍖 Health is now " + health);
        }
    }

    public void playWithPet() {
        if (!isGhost) {
            happiness += 10;
            System.out.println(petName + " played happily. 🎾 Happiness is now " + happiness);
        }
    }

    public void healPet() {
        if (!isGhost) {
            health += 15;
            System.out.println(petName + " received healing. 💉 Health is now " + health);
        }
    }

    // === Evolve pet based on age and care ===
    public void evolvePet() {
        if (isGhost || evolutionStageIndex >= 5) return;

        int nextStage = determineInitialStage();
        if (nextStage > evolutionStageIndex && happiness >= 50 && health >= 50) {
            evolutionStageIndex = nextStage;
            System.out.println("✨ " + petName + " has evolved into " + EVOLUTION_STAGES[evolutionStageIndex] + "!");
        }
    }

    // === Pet dies and becomes a ghost ===
    private void becomeGhost() {
        isGhost = true;
        evolutionStageIndex = 6; // Ghost
        System.out.println("💀 " + petName + " has died and become a GHOST!");
    }

    // === Get current status ===
    public void getPetStatus() {
        String stage = EVOLUTION_STAGES[evolutionStageIndex];
        System.out.println("\n📌 " + petName + " | ID: " + petId);
        System.out.println("Species: " + species + " | Stage: " + stage);
        System.out.println("Age: " + age + " | Happiness: " + happiness + " | Health: " + health);
    }
}