public class DisciplineResult {
    final private Discipline discipline;
    final private int time;
    final private CompetitiveMember achiever;

    public DisciplineResult(Discipline discipline, int time, CompetitiveMember achiever){
        this.discipline = discipline;
        this.time = time;
        this.achiever = achiever;
    }

    public Discipline getDiscipline() {
        return discipline;
    }

    public CompetitiveMember getAchiever() {
        return achiever;
    }

    public int getTime() {
        return time;
    }

}
