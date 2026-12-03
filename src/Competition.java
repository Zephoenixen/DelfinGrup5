import java.time.LocalDate;

public class Competition {
    final private String compName;
    final private LocalDate date;
    final private Address location;

    public Competition(String competitionName, LocalDate date, Address location) {
        this.compName = competitionName;
        this.date = date;
        this.location = location;
    }
}
