import java.util.ArrayList;
import java.util.Comparator;

public class ScoreManager {

    Comparator<DisciplineResult> sorter = new SortByTime();

    private ArrayList<DisciplineResult> casualResults;
    private ArrayList<CompetitionResult> competitionResults;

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

    public ArrayList<CompetitionResult> getCompetitionResultsOrdered(Discipline disciplineWanted){
        ArrayList<CompetitionResult> tmpList = new ArrayList<>();
        for (CompetitionResult results : competitionResults){
            if(results.getDiscipline() == disciplineWanted){
                tmpList.add(results);
            }
        }
        if(tmpList.isEmpty()) return null;

        // we sort it if it ain't empty
        return (ArrayList<CompetitionResult>) tmpList.stream().sorted(sorter).toList();
    }


    public boolean addCasual(DisciplineResult result){
        for (DisciplineResult res : casualResults){
            if (result == res) return false;
        }
        casualResults.add(result);
        return true;
    }
    public boolean addCompetitive(CompetitionResult result){
        for (CompetitionResult res : competitionResults){
            if (result == res) return false;
        }
        competitionResults.add(result);
        return true;
    }

}
