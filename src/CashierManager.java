import java.time.LocalDate;
import java.util.ArrayList;
public class CashierManager {

    public static void showExpectedIncome(Club club) {
        double expectedIncome = club.calculateTotalIncome(LocalDate.now());
        IO.println("Forventet årlig contingent indkomst: "
                + expectedIncome + " kr.");
    }

    public static void showUnpaidMembers(Club club){
        IO.println("\n -- Medlemmer i restance --");
        ArrayList<Member>unpaid = club.getUnpaidMembers();
        if(unpaid.isEmpty()){
            IO.println("Alle medlemmer har betalt deres kontingent!");
            return;
        }
        for(Member m : unpaid){
            IO.println(" #" + m.getMemberNumber() + "|" + m.getName() + " | Skylder: " + m.getMembershipFee() + "kr.");
        }
        IO.println("Total i restance: " + unpaid.size() + "medlemmer.");
    }

    public static void registerPayment(Club club){
        IO.println("\n -- Register betaling --");
        int memberNumber = parseInt("Indsat medlemsnummer (0 for at annullere):");
        if(memberNumber == 0) return;
        boolean success = club.registerPayment(memberNumber);
        if(success){
            IO.println("Betaling registeret for medlem #" + memberNumber);
        }
        else {
            IO.println(" ! Intet medlem fundet med nummer" + memberNumber);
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
