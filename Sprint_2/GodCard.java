package Sprint2;

public class GodCard {
    private String name;
    private String description;
    private IGodAbility ability;

    public GodCard(String name, String description, IGodAbility ability) {
        this.name = name;
        this.description = description;
        this.ability = ability;
    }


    public String getName() { return name; }
    public String getDescription() { return description; }
    public IGodAbility getAbility() {
        return ability;
    }
}

