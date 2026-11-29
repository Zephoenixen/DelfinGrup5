import java.time.LocalDate;
public class TeamManager {
    private Team juniorTeam;
    private Team seniorTeam;

    public TeamManager(){
        juniorTeam = new Team(TeamType.JUNIOR);
        seniorTeam = new Team(TeamType.SENIOR);
    }
    public void assignSwimmer(CompetitiveMember swimmer){
        if(swimmer.getTeamType(LocalDate.now()) == TeamType.JUNIOR){
            juniorTeam.addMember(swimmer);
        }
        else {
            seniorTeam.addMember(swimmer);
        }
    }
    public Team getJuniorTeam(){
        return juniorTeam;
    }
    public Team getSeniorTeam(){
        return seniorTeam;
    }
}
