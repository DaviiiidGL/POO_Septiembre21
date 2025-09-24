package Info;

public class Jugador {
    private String fullName;
    private int age;
    private int goalsThisSeason;
    private Equipo team;

    public Jugador(String name, int age, int goalsThisSeason, Equipo team) {
        this.fullName = name;
        this.age = age;
        this.goalsThisSeason = goalsThisSeason;
        this.team = team;
    }

    public String getFullName() {
        return fullName;
    }

    public void setName(String name) {
        this.fullName = name;
    }

    public int getAge() {
        return age;
    }

    public int getGoalsThisSeason() {
        return goalsThisSeason;
    }

    public Equipo getTeam() {
        return team;
    }

    public void setTeam(Equipo team) {
        this.team = team;
    }
}
