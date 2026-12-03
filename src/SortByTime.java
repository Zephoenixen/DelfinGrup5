import java.util.Comparator;

public class SortByTime implements Comparator<DisciplineResult> {
    public int compare(DisciplineResult a, DisciplineResult b){
        return (a.getTime() - b.getTime());
    }
}
