import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class ConsoleUI {

    public MenuChoice menu;
    final private Club club;

    public ConsoleUI(Club club) {
        this.club = club;
    }

    MemberEditor memberEditor = new MemberEditor();
    TeamManager teamManager = new TeamManager();

    public void run() {
        menu = MenuChoice.DEFAULT;

        while (true) {

            if (menu == MenuChoice.DEFAULT) {
                showMenu();
                int choice = parseInt("");

                switch (choice) {
                    case 1 -> showChairmanMenu();
                    case 2 -> showCashierMenu();
                    case 3 -> showTrainerMenu();
                    case 0 -> showEditMemberMenu();
                }

            }
            else if (menu == MenuChoice.CHAIRMAN) {
                int choice = parseInt("");

                switch (choice) {
                    case 1 -> createMember();
                    case 2 -> createCompetitiveMember();
                    case 3 -> changeMemberToCompetitiveMember();
                    case 4 -> changeCompetitiveMemberToMember();
                    case 5 -> showEditMemberMenu();
                    case 6 -> showMemberList();
                    case 0 -> menu = MenuChoice.DEFAULT;
                }

            }
            else if (menu == MenuChoice.CASHIER) {
                int choice = parseInt("");

                switch (choice) {
                    case 1 -> showExpectedIncome();
                    case 2 -> showUnpaidMembers();
                    case 3 -> registerPayment();
                    case 0 -> menu = MenuChoice.DEFAULT;
                }

            }
            else if (menu == MenuChoice.TRAINER) {
                int choice = parseInt("");

                switch (choice) {
                    case 1 -> showTop5();
                    case 2 -> putMemberOnTeam();
                    case 3 -> makeCompetition();
                    case 4 -> makeResult();
                    case 0 -> showMenu();
                }
            }
            else if (menu == MenuChoice.MEMBEREDITOR) {
                int choice = parseInt("");

                switch (choice) {
                    case 1 -> changeName();
                    case 2 -> changeAddress();
                    case 3 -> changeEmail();
                    case 4 -> changePhoneNumber();
                    case 0 -> menu = MenuChoice.DEFAULT;
                }
            }
        }
    }
    // Member Editing

        private void changePhoneNumber () {
            Member tmpMember = whatMember();
            int tmpNumber = parseInt("What is their changed number: ");
            memberEditor.changeNumber(tmpMember, tmpNumber);
            IO.println("Phonenumber changed: "+ tmpMember);
            menu = MenuChoice.MEMBEREDITOR;
        }

        private void changeEmail () {
            Member tmpMember = whatMember();
            String tmpEmail = IO.readln("What is their changed email: ");
            memberEditor.changeEmail(tmpMember, tmpEmail);
            IO.println("Email changed: " + tmpEmail);
            menu = MenuChoice.MEMBEREDITOR;
        }

        private void changeAddress () {
            Member tmpMember = whatMember();
            Address address = createAddress();
            memberEditor.changeAddress(tmpMember, address);
            IO.println("Address changed: "+address);
            menu = MenuChoice.MEMBEREDITOR;
        }

        private void changeName () {
            Member tmpMember = whatMember();
            String tmpName = IO.readln("What is their changed name: ");
            memberEditor.changeName(tmpMember, tmpName);
            IO.println("Name changed: "+tmpName);
            menu = MenuChoice.MEMBEREDITOR;
        }

        private Member whatMember () {
            int ID = parseInt("What is the ID of the member? ");
            return club.findMember(ID);
        }

        public void menuHeader () {
            IO.println("""
                    ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~
                          🐬  M E N U  🐬
                    ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~
                    """);
        }

        public void menuFooter () {
            IO.println("""
                    ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~
                    """);
        }

        public void showMenu () {
            menu = MenuChoice.DEFAULT;
            menuHeader();

            IO.println("""
                    1. Formand
                    2. Kasserer
                    3. Træner
                    0. Afslut
                    """);

            menuFooter();
        }

        public void showChairmanMenu () {
            menu = MenuChoice.CHAIRMAN;
            menuHeader();

            IO.println("""
                    1. Opret nyt medlem
                    2. Opret ny konkurrencesvømmer
                    3. Skift medlem til konkurrencesvømmer
                    4. Skift konkurrensvømmer til medlem
                    5. Ændre oplysninger på medlem
                    6. Vis medlemsliste
                    0. Tilbage
                    """);

            menuFooter();
        }

        private void showCashierMenu () {
            menu = MenuChoice.CASHIER;
            menuHeader();

            IO.println("""
                    1. Vis årlig kontingentindtægt
                    2. Vis medlemmer i restance
                    3. Registrer betaling
                    0. Tilbage
                    """);

            menuFooter();
        }

        private void showTrainerMenu () {
            menu = MenuChoice.TRAINER;
            menuHeader();

            IO.println("""
                1. Top 5 per disciplin
                2. Sæt medlemmer på hold
                3. Vis mine elever
                5. Registrer konkurrence
                6. Registrer resultat
                0. Tilbage
                """);

            menuFooter();
        }

        private void createMember () {
            try {
                DateTimeFormatter euFormat = DateTimeFormatter.ofPattern("[d-M-yyyy][d/M/yyyy][d.M.yyyy]");

                String name = IO.readln("Fulde navn: ");
                Address address = createAddress();
                String email = IO.readln("Email: ");
                int phoneNumber = parseInt("Telefonnummer: ");

                LocalDate birthday = LocalDate.parse(IO.readln("Fødselsdag DD-MM-YYYY: "), euFormat);

                Member member = new Member(name, address, email, phoneNumber, birthday, club.nextMemberNumber());

                club.addMember(member);

                IO.println("Medlem oprettet og gemt! ID: " + member.getMemberID());

            } catch (RuntimeException e) {
                IO.println("Medlem blev ikke oprettet: " + e.getMessage());
            }

            showChairmanMenu();
        }

        private void createCompetitiveMember () {
            try {
                DateTimeFormatter euFormat = DateTimeFormatter.ofPattern("[d-M-yyyy][d/M/yyyy][d.M.yyyy]");
                List<DisciplineType> disciplines = selectDisciplines();
                String name = IO.readln("Fulde navn: ");
                Address address = createAddress();
                String email = IO.readln("Email: ");
                int phoneNumber = parseInt("Telefonnummer: ");

                LocalDate birthday = LocalDate.parse(IO.readln("Fødselsdag DD-MM-YYYY: "), euFormat

                );
            } finally {

            }
        }

    // Trainer
    private void makeResult() {
        int memberID = parseInt("Hvad er ID'et af medlemmet der har lavet resultatet: ");
        Member member = club.findMember(memberID);
        Discipline discipline = makeDiscipline();
        int time = parseInt("Hvor hurtigt blev det gjort: ");
        Competition competition = makeCompetition();
        club.addResult(member,discipline,time, competition);
    }

    private Discipline makeDiscipline() {
        DisciplineType disciplineType = null;
        String choice = IO.readln("Hvilken Disciplintype: ");
        switch (choice.toLowerCase()) {
            case "butterfly" -> disciplineType = DisciplineType.BUTTERFLY;
            case "rygcrawl" -> disciplineType = DisciplineType.BACKCRAWL;
            case "brystsvømning" -> disciplineType = DisciplineType.BREASTSTROKE;
            case "crawl" -> disciplineType = DisciplineType.CRAWL;
        }
        int length = parseInt("Hvor mange meter i disciplinen: ");
        return new Discipline(disciplineType, length);
    }

    private Competition makeCompetition() {
        String name = IO.readln("Konkurrence navn: ");
        LocalDate date = createDate();
        Address location = createAddress();
        return club.addCompetition(name, date, location);
    }

    private void putMemberOnTeam() {
        CompetitiveMember cMember = (CompetitiveMember) whatMember();
        if(cMember.amImposter()){
            //createCompMember;
            // make that member cMember
        }
        teamManager.addMember(cMember);
    }

    private void showTop5() {
       Discipline discipline = makeDiscipline();

       for(CompetitionResult cRes : club.getTop(5, discipline)){
           IO.print(cRes.getTime() + " : " + cRes.getAchiever() + ". - " + cRes.getDiscipline());
       };
    }



    // NY FUNKTION: VIS MEDLEMSLISTE


        //DisciplineType is our ENUM
        public List<DisciplineType> selectDisciplines () {
            DisciplineType[] allDisciplines = DisciplineType.values();
            List<DisciplineType> chosenDisciplines = new ArrayList<>();

            while (true) {
                IO.println("Vælg discipliner: " + "\n(valgte: " + chosenDisciplines + ")");
                for (int i = 0; i < allDisciplines.length; i++) {
                    IO.println((i + 1) + ". " + allDisciplines[i]);
                }
                IO.println("0. færdig");
                int choice = parseInt("");
                if (choice == 0) {
                    if (chosenDisciplines.isEmpty()) {
                        IO.println("Du skal vælge mindst én disciplin.");
                    } else {
                        return chosenDisciplines;
                    }
                } else if (choice >= 1 && choice <= allDisciplines.length) {
                    DisciplineType selected = allDisciplines[choice - 1];
                    if (!chosenDisciplines.contains(selected)) {
                        chosenDisciplines.add(selected);
                        IO.println(selected + " tilføjet.");
                    } else {
                        IO.println("Den discipline er allerede valgt.");
                    }
                } else {
                    IO.println("ugyldigt valg, vælg mellem 0 og " + allDisciplines.length);
                }
            }

        }

        private void changeMemberToCompetitiveMember(){
            int memberID = parseInt("Indtast medlemsnummer: ");
            Member oldMember = club.findMember(memberID);
            if(oldMember == null){
                IO.println("ugyldigt medlemsnr: " +memberID);
                return;
            }
            if (oldMember instanceof CompetitiveMember){
                IO.println(oldMember.getName() + "er allerede konkurrencesvømmer");
                return;
            }
        List<DisciplineType> disciplineTypes = selectDisciplines();
            CompetitiveMember newMember = new CompetitiveMember(
                    disciplineTypes,
                    oldMember.getName(),
                    oldMember.getAddress(),
                    oldMember.getEmail(),
                    oldMember.getPhonenumber(),
                    oldMember.getBirthday(),
                    oldMember.getMemberID()
            );
        club.replaceMember(oldMember,newMember);
        IO.println(newMember.getName() + "er nu konkurrencesvømmer");
        }

        public void changeCompetitiveMemberToMember() {
            int memberID = parseInt("Indtast medlemsnummer: ");
            Member oldMember = club.findMember(memberID);
            if (!(oldMember instanceof CompetitiveMember)) {
                IO.println(oldMember.getName() + "er allerede almindeligt medlem");
                return;
            }
            Member newMember = new Member(
                    oldMember.getName(),
                    oldMember.getAddress(),
                    oldMember.getEmail(),
                    oldMember.getPhonenumber(),
                    oldMember.getBirthday(),
                    oldMember.getMemberID()
            );
            club.replaceMember(oldMember,newMember);
            IO.println(newMember + "er nu almindeligt medlem");
        }

        // NY FUNKTION: VIS MEDLEMSLISTE

        private void showMemberList () {
            IO.println("\n--- Medlemsliste ---");

            if (club.getMembers().isEmpty()) {
                IO.println("Ingen medlemmer registreret.");
                return;
            }

            for (Member member : club.getMembers()) {
                IO.println("Medlemsnummer: " + member.getMemberID());

                IO.println("Navn: " + member.getName());

                IO.println("Betalt kontingent: " + (member.hasPaid() ? "Ja" : "Nej"));

                IO.println("--------------------");
            }
            IO.println("Tryk 0 for at gå tilbage");
        }

        private void showEditMemberMenu () {
            menu = MenuChoice.MEMBEREDITOR;
            menuHeader();

            IO.println("1. Ændre navn");
            IO.println("2. Ændre adresse");
            IO.println("3. Ændre email");
            IO.println("4. Ændre telefonnummer");
            IO.println("0. Annuller");

            menuFooter();
        }

        private void showExpectedIncome () {
            double expectedIncome = club.calculateTotalIncome(LocalDate.now());

            IO.println("Forventet årlig kontingentindtægt: " + expectedIncome + " kr.");
            IO.println("Tryk 0 for at gå tilbage");
        }

        private void showUnpaidMembers () {
            IO.println("\n--- Medlemmer i restance ---");

            ArrayList<Member> unpaid = club.getUnpaidMembers();

            if (unpaid.isEmpty()) {
                IO.println("Alle medlemmer har betalt!");
                return;

            }

            for (Member m : unpaid) {
                IO.println("#" + m.getMemberID() + " | " + m.getName() + " | Skylder: " + m.getMembershipFee() + " kr.");
            }

            IO.println("Total i restance: " + unpaid.size() + " medlemmer.");
            IO.println("Tryk 0 for at gå tilbage");
        }

        private void registerPayment () {
            IO.println("\n--- Registrer betaling ---");

            int memberNumber = parseInt("Indtast medlemsnummer (0 for at annullere): ");

            if (memberNumber == 0) {
                return;
            }

            Member member = club.findMember(memberNumber);

            if (member != null && member.hasPaid()) {
                IO.println("Medlemmet har allerede betalt.");
                return;
            }

            boolean success = club.registerPayment(memberNumber);

            if (success) {
                IO.println("Betaling registreret for medlem #" + memberNumber);
            } else {
                IO.println("Intet medlem fundet med nummer " + memberNumber);
            }
            IO.println("Tryk 0 for at gå tilbage");
        }

    private LocalDate createDate() {
        int year = parseInt("Hvilket år: ");
        int month = parseInt("Hvilken måned: ");
        int day = parseInt("Hvilken dag: ");
        return LocalDate.of(year,month,day);
    }

    private Address createAddress() {
        String streetName = IO.readln("Vejnavn: ");
        String houseNumber = IO.readln("Nummer: ");
        int postalCode = parseInt("Postnummer: ");
        String city = IO.readln("By: ");
        String country = IO.readln("Land: ");

        return new Address(
                streetName,
                houseNumber,
                postalCode,
                city,
                country
        );
    }

    private int parseInt (String prompt){
        while (true) {
            try {
                return Integer.parseInt(IO.readln(prompt).trim());
            } catch (NumberFormatException e) {
                IO.println("Indtast venligst et heltal.");
            }
        }
    }
}