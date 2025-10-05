package phone;

public class Phone {
    private int id;
    private String lastName;
    private String firstName;
    private String middleName;
    private long accountNumber;
    private int localCallTime;
    private int longDistanceTime;

    // Конструктор для створення об'єкта
    public Phone(int id, String lastName, String firstName, String middleName,
                 long accountNumber, int localCallTime, int longDistanceTime) {
        this.id = id;
        this.lastName = lastName;
        this.firstName = firstName;
        this.middleName = middleName;
        this.accountNumber = accountNumber;
        this.localCallTime = localCallTime;
        this.longDistanceTime = longDistanceTime;
    }

    // Гетери
    public int getLocalCallTime() { return localCallTime; }
    public int getLongDistanceTime() { return longDistanceTime; }
    public long getAccountNumber() { return accountNumber; }

    // Метод для гарного виведення інформації про абонента
    @Override
    public String toString() {
        return "Phone{" +
                "id=" + id +
                ", Прізвище='" + lastName + '\'' +
                ", Ім'я='" + firstName + '\'' +
                ", По батькові='" + middleName + '\'' +
                ", Номер рахунку=" + accountNumber +
                ", Час міських розмов=" + localCallTime +
                ", Час міжміських розмов=" + longDistanceTime +
                '}';
    }
}