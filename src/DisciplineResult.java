public class DisciplineResult {
    final private Discipline discipline;
    final private int time;
    final private Member achiever;

    public DisciplineResult(Discipline discipline, int time, Member achiever){
        this.discipline = discipline;
        this.time = time;
        this.achiever = achiever;
    }

    public Discipline getDiscipline() {
        return discipline;
    }

    public Member getAchiever() {
        return achiever;
    }

    public int getTime() {
        return time;
    }

}
