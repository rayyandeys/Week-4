import java.util.*;

// ===== ENUM FOR CREW RANK =====
enum CrewRank {
    CADET(1), OFFICER(2), COMMANDER(3), CAPTAIN(4), ADMIRAL(5);

    private final int level;

    CrewRank(int level) {
        this.level = level;
    }

    public int getLevel() {
        return level;
    }

    public boolean isHigherThan(CrewRank other) {
        return this.level > other.level;
    }
}

// ===== BASE CLASS: SPACE CREW =====
class SpaceCrew {
    public static final String STATION_NAME = "Stellar Odyssey";
    public static final int MAX_CREW_CAPACITY = 50;

    private final String crewId;
    private final String homeplanet;
    private final CrewRank initialRank;

    protected CrewRank currentRank;
    protected int skillLevel;
    protected int missionCount;
    protected double spaceHours;

    private static final String[] PLANETS = {"Earth", "Mars", "Venus", "Europa", "Titan"};

    // Emergency recruitment
    public SpaceCrew(CrewRank rank) {
        this.crewId = UUID.randomUUID().toString();
        this.homeplanet = getRandomPlanet();
        this.initialRank = rank;
        this.currentRank = rank;
        this.skillLevel = 1;
        this.missionCount = 0;
        this.spaceHours = 0.0;
    }

    // Standard recruitment
    public SpaceCrew(String homeplanet, CrewRank rank) {
        this.crewId = UUID.randomUUID().toString();
        this.homeplanet = homeplanet;
        this.initialRank = rank;
        this.currentRank = rank;
        this.skillLevel = 1;
        this.missionCount = 0;
        this.spaceHours = 0.0;
    }

    // Experienced transfer
    public SpaceCrew(String homeplanet, CrewRank rank, int skillLevel, int missionCount, double spaceHours) {
        this.crewId = UUID.randomUUID().toString();
        this.homeplanet = homeplanet;
        this.initialRank = rank;
        this.currentRank = rank;
        this.skillLevel = skillLevel;
        this.missionCount = missionCount;
        this.spaceHours = spaceHours;
    }

    // Full constructor
    public SpaceCrew(String crewId, String homeplanet, CrewRank initialRank, CrewRank currentRank,
                     int skillLevel, int missionCount, double spaceHours) {
        this.crewId = crewId;
        this.homeplanet = homeplanet;
        this.initialRank = initialRank;
        this.currentRank = currentRank;
        this.skillLevel = skillLevel;
        this.missionCount = missionCount;
        this.spaceHours = spaceHours;
    }

    private String getRandomPlanet() {
        return PLANETS[new Random().nextInt(PLANETS.length)];
    }

    public final String getCrewIdentification() {
        return "ID: " + crewId + " | Homeplanet: " + homeplanet;
    }

    public final boolean canBePromoted() {
        return currentRank.getLevel() < CrewRank.ADMIRAL.getLevel() && skillLevel > 5;
    }

    public final int calculateSpaceExperience() {
        return (int)(missionCount * 10 + spaceHours * 0.5 + skillLevel * 20);
    }

    public void displayProfile() {
        System.out.println("=== CREW PROFILE ===");
        System.out.println(getCrewIdentification());
        System.out.println("Initial Rank: " + initialRank);
        System.out.println("Current Rank: " + currentRank);
        System.out.println("Skill Level: " + skillLevel);
        System.out.println("Mission Count: " + missionCount);
        System.out.println("Space Hours: " + spaceHours);
        System.out.println("Experience Score: " + calculateSpaceExperience());
        System.out.println("Eligible for Promotion: " + (canBePromoted() ? "Yes" : "No"));
    }
}

// ===== SPECIALIZED CREW TYPES =====
class PilotCrew extends SpaceCrew {
    private final String flightCertification;

    public PilotCrew(String homeplanet, CrewRank rank, String certification) {
        super(homeplanet, rank);
        this.flightCertification = certification;
    }

    public void displayPilotInfo() {
        displayProfile();
        System.out.println("Flight Certification: " + flightCertification);
    }
}

class ScienceCrew extends SpaceCrew {
    private final String researchField;

    public ScienceCrew(String homeplanet, CrewRank rank, String researchField) {
        super(homeplanet, rank);
        this.researchField = researchField;
    }

    public void displayScienceInfo() {
        displayProfile();
        System.out.println("Research Field: " + researchField);
    }
}

class EngineerCrew extends SpaceCrew {
    private final String engineeringType;

    public EngineerCrew(String homeplanet, CrewRank rank, String type) {
        super(homeplanet, rank);
        this.engineeringType = type;
    }

    public void displayEngineerInfo() {
        displayProfile();
        System.out.println("Engineering Type: " + engineeringType);
    }
}

// ===== FINAL CLASS FOR REGISTRY =====
final class SpaceStationRegistry {
    private static final ArrayList<SpaceCrew> crewList = new ArrayList<>();

    public static void assignCrew(SpaceCrew crew) {
        if (crewList.size() < SpaceCrew.MAX_CREW_CAPACITY) {
            crewList.add(crew);
            System.out.println("✅ Crew assigned to station.");
        } else {
            System.out.println("🚫 Station full! Cannot assign more crew.");
        }
    }

    public static void displayAllCrew() {
        System.out.println("\n=== ALL CREW MEMBERS ===");
        for (SpaceCrew c : crewList) {
            c.displayProfile();
            System.out.println("-----------------------------");
        }
    }

    public static void handleEmergency() {
        System.out.println("\n🚨 SPACE EMERGENCY IN PROGRESS 🚨");
        for (SpaceCrew c : crewList) {
            if (c.canBePromoted() && c.calculateSpaceExperience() > 150) {
                System.out.println("🚀 Eligible Responder: " + c.getCrewIdentification());
            }
        }
    }
}

// ===== MAIN METHOD =====
public class SpaceStationApp {
    public static void main(String[] args) {
        System.out.println("=== WELCOME TO " + SpaceCrew.STATION_NAME + " ===");

        // Emergency recruitment
        SpaceCrew recruit1 = new SpaceCrew(CrewRank.CADET);
        SpaceStationRegistry.assignCrew(recruit1);

        // Standard recruitment
        PilotCrew pilot = new PilotCrew("Mars", CrewRank.OFFICER, "Level-2 Intergalactic Flight");
        SpaceStationRegistry.assignCrew(pilot);

        // Science Crew
        ScienceCrew scientist = new ScienceCrew("Venus", CrewRank.COMMANDER, "Astrobiology");
        SpaceStationRegistry.assignCrew(scientist);

        // Engineer Crew
        EngineerCrew engineer = new EngineerCrew("Europa", CrewRank.CAPTAIN, "Structural Systems");
        SpaceStationRegistry.assignCrew(engineer);

        // Experienced transfer
        SpaceCrew veteran = new SpaceCrew("Earth", CrewRank.CADET, 6, 15, 250.5);
        SpaceStationRegistry.assignCrew(veteran);

        // Display all crew
        SpaceStationRegistry.displayAllCrew();

        // Handle emergency scenario
        SpaceStationRegistry.handleEmergency();
    }
}