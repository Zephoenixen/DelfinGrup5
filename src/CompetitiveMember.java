import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CompetitiveMember extends Member {
    private List<Discipline> disciplines;

    public CompetitiveMember(int memberNumber, String name, Address address, String email, int phoneNumber, LocalDate birthday, List<Discipline> disciplines){
        super(name, address, email, phoneNumber, birthday, memberNumber);
        this.disciplines = disciplines;
    }

    public boolean amImposter(){ return disciplines.isEmpty(); }
}
