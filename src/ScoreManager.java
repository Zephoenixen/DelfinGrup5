import java.util.ArrayList;
import java.util.Comparator;

public class ScoreManager {

    Comparator<DisciplineResult> sorter = new SortByTime();

    private ArrayList<DisciplineResult> casualResults;
    private ArrayList<CompetitionResults> competitionResults;

    public ScoreManager(){

    }

    public ArrayList<DisciplineResult> getCasualResultsOrdered(Discipline disciplineWanted){
        ArrayList<DisciplineResult> tmpList = new ArrayList<>();
        for (DisciplineResult result : casualResults){
            if(result.getDiscipline() == disciplineWanted){
                tmpList.add(result);
            }
        }
        if(tmpList.isEmpty()) return null;

        // we sort it if it ain't empty
        return (ArrayList<DisciplineResult>) tmpList.stream().sorted(sorter).toList();
    }

    public ArrayList<CompetitionResults> getCompetitionResultsOrdered(Discipline disciplineWanted){
        ArrayList<CompetitionResults> tmpList = new ArrayList<>();
        for (CompetitionResults results : competitionResults){
            if(results.getDiscipline() == disciplineWanted){
                tmpList.add(results);
            }
        }
        if(tmpList.isEmpty()) return null;

        // we sort it if it ain't empty
        return (ArrayList<CompetitionResults>) tmpList.stream().sorted(sorter).toList();
    }


}
