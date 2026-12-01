import java.time.LocalDate;
import java.util.ArrayList;

public class MembershipCalculator {

    public double CalculateMembershipTotal(ArrayList<Member> members) {

        FeeCalculator calculator = new FeeCalculator();

        return members.stream()
                .filter(Member::hasPaid)
                .mapToDouble(member ->
                        calculator.calculateFee(member, LocalDate.now()))
                .sum();
    }
}