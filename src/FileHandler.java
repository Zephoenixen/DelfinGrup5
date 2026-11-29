import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {
    private static final Path FILE = Path.of("members.csv");
    private static final String HEADER = "memberID;name;street;houseNumber;postalCode;city;country;email;phoneNumber;birthday;active;hasPaid";

    public static void saveMembers(List<Member> members) {
        List<String> rows = new ArrayList<>();
        rows.add(HEADER);
        for (Member member : members) {
            Address address = member.getAddress();
            rows.add(String.join(";",
                    Integer.toString(member.getMemberID()),
                    field(member.getName()),
                    field(address.getStreetName()),
                    field(address.getHouseNumber()),
                    Integer.toString(address.getPostalCode()),
                    field(address.getCity()),
                    field(address.getCountry()),
                    field(member.getEmail()),
                    Integer.toString(member.getPhonenumber()),
                    member.getBirthday().toString(),
                    Boolean.toString(member.isActive()),
                    Boolean.toString(member.hasPaid())
            ));
        }

        Path temp = FILE.resolveSibling(FILE.getFileName() + ".tmp");
        try {
            Files.write(temp, rows, StandardCharsets.UTF_8);
            Files.move(temp, FILE, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new IllegalStateException("Kunne ikke gemme members.csv", e);
        }
    }

    public static ArrayList<Member> loadMembers() {
        ArrayList<Member> members = new ArrayList<>();
        if (!Files.exists(FILE)) {
            return members;
        }
        try {
            List<String> rows = Files.readAllLines(FILE, StandardCharsets.UTF_8);
            if (rows.isEmpty() || !HEADER.equals(rows.get(0))) {
                throw new IllegalStateException("Ukendt format i members.csv");
            }
            for (int i = 1; i < rows.size(); i++) {
                if (rows.get(i).isBlank()) continue;
                try {
                    List<String> fields = splitRow(rows.get(i));
                    if (fields.size() != 12) throw new IllegalArgumentException("Forkert antal felter");
                    int id = Integer.parseInt(fields.get(0));
                    Address address = new Address(
                            fields.get(2), fields.get(3), Integer.parseInt(fields.get(4)),
                            fields.get(5), fields.get(6));
                    Member member = new Member(
                            fields.get(1), address, fields.get(7),
                            Integer.parseInt(fields.get(8)), LocalDate.parse(fields.get(9)), id);
                    member.setActive(parseBoolean(fields.get(10)));
                    member.setHasPaid(parseBoolean(fields.get(11)));
                    members.add(member);
                } catch (RuntimeException e) {
                    throw new IllegalStateException("Fejl i members.csv på linje " + (i + 1), e);
                }
            }
        } catch (IOException e) {
            throw new IllegalStateException("Kunne ikke læse members.csv", e);
        }
        return members;
    }

    private static boolean parseBoolean(String text) {
        if (!text.equals("true") && !text.equals("false")) {
            throw new IllegalArgumentException("Ugyldig true/false-værdi: " + text);
        }
        return Boolean.parseBoolean(text);
    }

    // Anførselstegn gør, at semikolon i fx en adresse kan gemmes korrekt.
    private static String field(String value) {
        String clean = value == null ? "" : value.replace('\n', ' ').replace('\r', ' ');
        return "\"" + clean.replace("\"", "\"\"") + "\"";
    }

    private static List<String> splitRow(String row) {
        List<String> parts = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean quoted = false;
        for (int i = 0; i < row.length(); i++) {
            char c = row.charAt(i);
            if (c == '"') {
                if (quoted && i + 1 < row.length() && row.charAt(i + 1) == '"') {
                    current.append('"');
                    i++;
                } else {
                    quoted = !quoted;
                }
            } else if (c == ';' && !quoted) {
                parts.add(current.toString());
                current.setLength(0);
            } else {
                current.append(c);
            }
        }
        if (quoted) throw new IllegalArgumentException("Uafsluttet anførselstegn");
        parts.add(current.toString());
        return parts;
    }
}
