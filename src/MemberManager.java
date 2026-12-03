import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class MemberManager {
    public static void createMember(Club club){
        DateTimeFormatter euFormat = DateTimeFormatter.ofPattern("[d-M-yyyy][d/M/yyyy][d.M.yyyy]");
        boolean success = false;
        while (!success) {
            String name = IO.readln("Fulde navn: (Fornavn og Efternavn): ");

            // Address
            String street = IO.readln("Vejnavn: ");
            String house = IO.readln("Nummer: ");
            int postal = parseInt("Postnummer: ");
            String city = IO.readln("By: ");
            String country = IO.readln("Land: ");
            Address address = new Address(street, house, postal, city, country);

            String email = IO.readln("Email: ");
            int phoneNumber = parseInt("Telefon Nummer: (8 cifre):");

            LocalDate birthday = null;
            while (birthday == null) {
                try {
                    String dateStr = IO.readln("Fødselsdag DD-MM-YYYY: ");
                    birthday = LocalDate.parse(dateStr, euFormat);
                } catch (Exception e) {
                    IO.println(" ! Ugyldig dato. Prøv igen. ");
                }
            }
            try {
                int memberNumber = club.nextMemberNumber();
                Member newMember = new Member(memberNumber, name, address, email, phoneNumber, birthday);
                club.addMember(newMember);
                IO.println("\n Medlem oprettet: " + newMember);
                success = true;
            } catch (IllegalArgumentException e){
                IO.println("\n Fejl i oplysningerne:" + e.getMessage());
                IO.println("Lad os prøve igen---\n");
            }
        }
    }
    public static void editMember(Club club){
        IO.println("\n --- Ændre Medlem ---");
        int memberNumber = parseInt("Indtast medlemsnummer (0 for at annullere):");
        if (memberNumber == 0)
            return;

        Member member = club.findMember(memberNumber);
        if (member == null){
            IO.println(" ! Intent medlem fundet med nummer " + memberNumber);
            return;
        }
        IO.println("Redigerer: " + member.getName());
        IO.println("1. Ændre Navn");
        IO.println("2. Ændre Address");
        IO.println("3. Ændre Email");
        IO.println("4. Ændre Telefonnummer");
        IO.println("0. Annuller");

        int choice = parseInt("Valg hvad der skal ændres: ");

        switch (choice){
            case 1 -> {
                String newName = IO.readln("Nyt navn: ");
                member.setName(newName);
                IO.println("Navn opdateret.");
            }
            case 2 -> {
                String street = IO.readln("Vejnavn: ");
                String house = IO.readln("Nummer: ");
                int postal = parseInt("Postnummer: ");
                String city = IO.readln("By: ");
                String country = IO.readln("Land: ");
                member.setAddress(new Address(street, house, postal, city, country));
                IO.println("Adresse opdateret.");
            }
            case 3 -> {
                String newEmail = IO.readln("Ny email: ");
                member.setEmail(newEmail);
                IO.println("Email opdateret. ");
            }
            case 4 -> {
                int newPhone = Integer.parseInt(IO.readln("Nyt telefonnummer: "));
                member.setPhoneNumber(newPhone);
                IO.println(" Telefonnummer opdateret. ");
            }
            case 0 -> IO.println("Annulleret. ");
            default -> IO.println(" ! Ugyldigt valg. ");
        }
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
