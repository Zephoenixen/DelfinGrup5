import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class CompetitiveMember extends Member {
    private ArrayList<Discipline> disciplines;
    private ArrayList<DisciplineResult> disciplineResult;
    private ArrayList<CompetitionResults> competitionResults;

    public CompetitiveMember(int memberNumber, String name, Address address, String email, int phoneNumber, LocalDate birthday, ArrayList<Discipline> disciplines){
        super(memberNumber, name, address, email,phoneNumber, birthday);
        this.disciplines = disciplines;
        this.disciplineResult = new ArrayList<>();
        this.competitionResults = new ArrayList<>();
    }
    public static void createCompetitiveMember(Club club){
        DateTimeFormatter euFormat = DateTimeFormatter.ofPattern("[d-M-yyyy][d/M/yyyy][d.M.yyyy]");
        IO.println(" Opret Konkurrencesvømmer ");
        String memberName = IO.readln("Fuld navn");
        IO.println(" Address ");
        String street = IO.readln("Vejnavn: ");
        String house = IO.readln(" Nummer: ");
        int postal = parseInt("Postnummer: ");
        String city = IO.readln(" By: ");
        String country = IO.readln(" Country ");
        Address address = new Address(street, house, postal, city, country);
        String email = IO.readln(" Email: ");
        int phoneNumber = parseInt(" Telefon nummer (8 cifre)");
        LocalDate birthday = null;
        while (birthday == null){
            try {
                String dateStr = IO.readln("Fødselsdag DD-MM-YYYY: ");
                birthday = LocalDate.parse(dateStr, euFormat);
            }
            catch (Exception e){
                IO.println(" Ugyldig dato. Prøv igen.");
            }
        }
        IO.println("\n Vælg svømmediscipliner (skriv et tal ad gangen):");
        ArrayList<Discipline> chosenDisciplines = new ArrayList<>();
        boolean addingDisciplines = true;
        while (addingDisciplines){
            IO.println(" 1. BUTTERFLY");
            IO.println(" 2. CRAWL");
            IO.println(" 3. BACKCRAWL");
            IO.println(" 4. BREASTSTROKE");
            IO.println(" 0. Færdig med at vælge" );

            int choice = parseInt(" Vælg disciplin: ");
            switch (choice){
                case 1 -> {
                    chosenDisciplines.add(new Discipline(DisciplineType.BUTTERFLY, 50));
                    IO.println(" BUTTERFLY tilføjet.");
                }
                case 2 -> {
                    chosenDisciplines.add(new Discipline(DisciplineType.CRAWL, 50));
                    IO.println(" CRAWL tilføjet.");
                }
                case 3 -> {
                    chosenDisciplines.add(new Discipline(DisciplineType.BACKCRAWL, 50));
                    IO.println(" BACKCRAWL tilføjet.");
                }
                case 4 -> {
                    chosenDisciplines.add(new Discipline(DisciplineType.BREASTSTROKE, 50));
                    IO.println(" BREASTSTROKE tilføjet.");
                }
                case 0 -> addingDisciplines = false;
                default -> IO.println(" ! Ugyldig valg.");
            }
        }
        try {
            int memberNumber = club.nextMemberNumber();
            CompetitiveMember newMember = new CompetitiveMember(memberNumber,memberName, address, email, phoneNumber, birthday, chosenDisciplines);
            club.addMember(newMember);
            club.getTeamManager().assignSwimmer(newMember);
            IO.println("\n Konkurrencesvømmer oprettet: " + newMember);
            IO.println("Automatisk tildelt" + newMember.getTeamType(LocalDate.now()) + "holdet.");
        }
        catch (IllegalArgumentException e){
            IO.println("\n Fejl i oplysningerne:" + e.getMessage());
        }
    }
    private static int parseInt(String prompt){
        while (true){
            try {
                return Integer.parseInt(IO.readln(prompt).trim());
            }
            catch (NumberFormatException e){
                IO.println(" ! Indtast venligst et heltal.");
            }
        }
    }
}
