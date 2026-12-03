public class CompetitionResult extends DisciplineResult {
    final Competition competition;

    public CompetitionResult(Discipline d, int t, Member m, Competition c) {
        super(d, t, m);
        competition = c;
    }

}
