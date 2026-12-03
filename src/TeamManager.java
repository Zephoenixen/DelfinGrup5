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
    public static void assignToTeam(Club club){
        IO.println("\n -- Tildel konkurrencesvømmer til hold --");

        int memberNumber = parseInt("Indtast medlemsnummer på konkurrencesvømmeren (0 for at annullere):");
        if(memberNumber == 0) return;
        Member member = club.findMember(memberNumber);
        if(member == null){
            IO.println("! Intent medlem fundet med nummer " + memberNumber);
            return;
        }
        if(!(member instanceof CompetitiveMember)){
            IO.println("! Dette er en almindelig motionist, ikke en konkurrencesvømmer.");
            return;
        }
        CompetitiveMember swimmer = (CompetitiveMember) member;
        club.getTeamManager().assignSwimmer(swimmer);
        IO.println(swimmer.getName() + "er nu tildelt" + swimmer.getTeamType(LocalDate.now()) + "holdet" );
        IO.println("\n -- Junior Holdet --");
        for(CompetitiveMember cm: club.getTeamManager().getJuniorTeam().getTeamMembers()){
            IO.println(" #" + cm.getMemberNumber() + "|" + cm.getName());
        }
        IO.println("\n -- Senior Holdet --");
        for (CompetitiveMember cm: club.getTeamManager().getSeniorTeam().getTeamMembers())
        {
            IO.println("#" + cm.getMemberNumber() + "|" + cm.getName());
        }
    }
    private static int parseInt(String prompt){
        while (true){
            try{
                return Integer.parseInt(IO.readln(prompt).trim());
            }
            catch (NumberFormatException e){
                IO.println(" ! Indtast venligst et heltal.");
            }
        }
    }
}
