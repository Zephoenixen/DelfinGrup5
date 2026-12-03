public class ConsoleUI {
    public MenuChoice menu;
    private Club club;
    public ConsoleUI(Club club){
        this.club = club;
    }

    public void run() {
        menu = MenuChoice.DEFAULT;
        while (true) {
            if (menu == MenuChoice.DEFAULT) {
                showMenu();
                int choice = parseInt("Vælg: ");
                switch (choice) {
                    case 1 -> showChairmanMenu();
                    case 2 -> showCashierMenu();
                    case 3 -> showTrainerMenu();
                    case 0 -> {
                        return;
                    }
                }
            } else if (menu == MenuChoice.CHAIRMAN) {
                int choice = parseInt("Vælg: ");
                switch (choice) {
                    case 1 -> MemberManager.createMember(club);
                    case 2 -> CompetitiveMember.createCompetitiveMember(club);
                    case 3 -> MemberManager.editMember(club);
                    case 4 -> TeamManager.assignToTeam(club);
                    case 0 -> menu = MenuChoice.DEFAULT;
                }
            } else if (menu == MenuChoice.CASHIER) {
                int choice = parseInt("Vælg: ");
                switch (choice) {
                    case 1 -> CashierManager.showExpectedIncome(club);
                    case 2 -> CashierManager.showUnpaidMembers(club);
                    case 3 -> CashierManager.registerPayment(club);
                    case 0 -> menu = MenuChoice.DEFAULT;
                }
            } else if (menu == MenuChoice.TRAINER) {
                int choice = parseInt("Vælg: ");
                switch (choice) {
                    case 1 -> IO.println("Trainer");
                    case 0 -> menu = MenuChoice.DEFAULT;
                }
            }
        }
    }

    public void menuHeader() {
        IO.println("""
                ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~
                      🐬  M E N U  🐬
                ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~
                """);
    }

    public void menuFooter() {
        IO.println("""               
                .·´¯`·.´¯`·.¸¸.·´¯`·.¸><(((º>
                ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~
                """);
    }

    public void showMenu() {
        menuHeader();
        IO.println("""  
                
                 1. Formand
                 2. Kassere
                 3. Træner
                 0. Afslut
                """);
        menuFooter();
    }

    public void showChairmanMenu() {
        menu = MenuChoice.CHAIRMAN;
        menuHeader();
        IO.println("""  
                
                 1. Opret medlem
                 2. Opret konkurrencesvømmer
                 3. Ændre medlem
                 4. Tildel til hold (Coach)
                 0. Tilbage
                """);
        menuFooter();
    }
    public void showCashierMenu() {
        menu = MenuChoice.CASHIER;
        menuHeader();
        IO.println("""  
                
                 1. Vis årlig kontigent indkomst
                 2. Vis medlemmer i restance(ubetale)
                 3. Registrer betaling
                 0. Tilbage
                """);
        menuFooter();
    }
    public void showTrainerMenu() {
        menu= MenuChoice.TRAINER;
        menuHeader();
        IO.println("""  
                
                 1. trainer
                 2. 
                 3. 
                 0. Tilbage
                """);
        menuFooter();
    }

    private static int parseInt(String prompt){
        while (true){
            try{
                return Integer.parseInt(IO.readln(prompt).trim());
            }
            catch (NumberFormatException e){
                IO.println(" ! Indtast venligst et heltal.");
            }
        }
    }
}
