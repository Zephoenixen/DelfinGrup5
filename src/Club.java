import java.time.LocalDate;
import java.util.ArrayList;

public class Club {
    
    final private ArrayList<Member> members = new ArrayList<>();
    final private ArrayList<CompetitiveMember> competitiveMembers = new ArrayList<>();
    final private ArrayList<Competition> competitions = new ArrayList<>();

    final private TeamManager teamManager = new TeamManager();
    final private ScoreManager scoreManager = new ScoreManager();

    public Club() {
        members.addAll(FileHandler.loadMembers());
    }

    public void addMember(Member member) {
        if (findMember(member.getMemberID()) != null) {
            throw new IllegalArgumentException("Medlemsnummer findes allerede: " + member.getMemberID());
        }
        members.add(member);
        FileHandler.saveMembers(members);
    }

    public ArrayList<Member> getMembers() {
        return members;
    }
    public ArrayList<CompetitiveMember> getCompetitiveMembers(){
        return competitiveMembers;
    }

    public Member findMember(int memberNumber) {
        for (Member member : members) {
            if (member.getMemberID() == memberNumber) {
                return member;
            }
        }
        return null;
    }

    public boolean registerPayment(int memberNumber) {
        Member member = findMember(memberNumber);
        if (member == null || member.hasPaid()) {
            return false;
        }
        member.setHasPaid(true);
        FileHandler.saveMembers(members);
        return true;
    }

    public ArrayList<Member> getUnpaidMembers() {
        ArrayList<Member> unpaidMembers = new ArrayList<>();
        for (Member member : members) {
            if (!member.hasPaid()) {
                unpaidMembers.add(member);
            }
        }
        return unpaidMembers;
    }

    public int calculateTotalIncome(LocalDate date) {
        FeeCalculator calculator = new FeeCalculator();
        int total = 0;
        for (Member member : members) {
            total += calculator.calculateFee(member, date);
        }
        return total;
    }

    public Competition addCompetition(String name, LocalDate date, Address location) {
        Competition c = new Competition(name,date,location);

        for (Competition competition : competitions) {
            if (competition.equals(c)) {
                return null;
            }
        }
        competitions.add(c);
        return c;
    }

    public ArrayList<CompetitionResult> getTop(int num, Discipline discipline){
        ArrayList<CompetitionResult> cList = scoreManager.getCompetitionResultsOrdered(discipline);
        ArrayList<CompetitionResult> finList = new ArrayList<>();
        for (int i = 0; i < num; i++) {
            finList.add(cList.get(i)); 
        }
        return finList;
        
    }

    public boolean addResult(Member member, Discipline discipline, int time, Competition competition) {
         var result = new CompetitionResult(discipline, time, member, competition);
        return scoreManager.addCompetitive(result);
    }

    public boolean addResult(Member member, Discipline discipline, int time) {
        var result = new DisciplineResult(discipline, time, member);
        return scoreManager.addCasual(result);
    }

    public int nextMemberNumber() {
        int highestNumber = 0;
        for (Member member : members) {
            if (member.getMemberID() > highestNumber) {
                highestNumber = member.getMemberID();
            }
        }
        return highestNumber + 1;
    }
    public void replaceMember(Member oldMember, Member newMember){
        int i = members.indexOf(oldMember);
        if(i != -1){
            members.set(i, newMember);
        }
    }
}
