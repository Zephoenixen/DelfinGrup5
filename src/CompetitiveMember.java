import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CompetitiveMember extends Member {
    private List<DisciplineType> disciplines;
    private ArrayList<DisciplineResult> disciplineResult;
    private ArrayList<CompetitionResults> competitionResults;

    public CompetitiveMember(List<DisciplineType> disciplines, String name, Address address, String email, int phoneNumber, LocalDate birthday ,int memberNumber){
        super(name, address, email, phoneNumber, birthday, memberNumber);
        this.disciplines = disciplines;
        this.disciplineResult = new ArrayList<>();
        this.competitionResults = new ArrayList<>();
    }
    public List<DisciplineType> getDisciplines(){
        return disciplines;
    }
    public void addDiscipline(DisciplineType discipline){
        if(!disciplines.contains(discipline)){
            disciplines.add(discipline);
        }
    }

}
