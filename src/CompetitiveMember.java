import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CompetitiveMember extends Member {
    private List<DisciplineType> disciplines;

    public CompetitiveMember(List<DisciplineType> disciplines, String name, Address address, String email, int phoneNumber, LocalDate birthday ,int memberNumber){
        super(name, address, email, phoneNumber, birthday, memberNumber);
        this.disciplines = disciplines;
    }
    public List<DisciplineType> getDisciplines(){
        return disciplines;
    }
    public void addDiscipline(DisciplineType discipline){
        if(!disciplines.contains(discipline)){
            disciplines.add(discipline);
        }
    }
    
    public boolean amImposter(){ return disciplines.isEmpty(); }

}
