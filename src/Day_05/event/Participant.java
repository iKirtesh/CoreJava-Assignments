package Day_05.event;

public abstract class Participant {
    private static int nextSeatNo = 1;
    private final int seatNo;
    private String name;
    private String email;
    private String phone;

    public Participant(String name, String email, String phone) {
        this.seatNo = nextSeatNo++;
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public int getSeatNo() {
        return seatNo;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    @Override
    public String toString() {
        return String.format("Seat No: %d, Name: %s, Email: %s, Phone: %s", 
                           seatNo, name, email, phone);
    }
}
