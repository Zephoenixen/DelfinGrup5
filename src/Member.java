import java.time.LocalDate;
import java.time.Period;

public class Member {
    final private int memberID;
    final private String name;
    final private LocalDate birthday;
    final private Address address;
    final private int phoneNumber;
    final private String email;

    //Mutable data
    private boolean active;
    private boolean hasPaid;

    public Member(String name, Address address, String email, int phoneNumber, LocalDate birthday, int memberID) {
        this.memberID = memberID;
        this.name = name;
        this.address = address;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.birthday = birthday;
        this.active = true;
        this.hasPaid = false;
    }

    public int getAge() {
        return getAge(LocalDate.now());
//        return Period.between(birthday, LocalDate.now()).getYears();
    }
    public int getAge(LocalDate date){
        return Period.between(birthday, date).getYears();
    }

    public Address getAddress(){
        return address;
    }

    public String getEmail() {
        return email;
    }

    public int getPhonenumber() {
        return phoneNumber;
    }

    public MembershipType calculateMembership() {
        int age = getAge();
        if (!active) {
            return MembershipType.PASSIVE;
        }
        if (age < 18) {
            return MembershipType.JUNIOR;
        }
        if (age < 60) {
            return MembershipType.SENIOR;
        } else {
            return MembershipType.ELDERLY;
        }
    }

    public int getMemberID() {
        return memberID;
    }


    public String getName() {
        return name;
    }

    public double getMembershipFee() {
        return calculateMembership().getFee();
    }

    public LocalDate getBirthday() {
        return birthday;
    }

    public boolean isActive() {
        return active;
    }

    public boolean hasPaid() {
        return hasPaid;
    }

    public void setHasPaid(boolean hasPaid) {
        this.hasPaid = hasPaid;
    }

    // Setters
    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String toString() {
        return "#" + memberID + " | " + name +
                "\n Address: " + address +
                "\n Email: " + email + "| TLF:" + phoneNumber +
                "\n Type: " + calculateMembership() + " (Aktiv: " + active + ")";
    }



}