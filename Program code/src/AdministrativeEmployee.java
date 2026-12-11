public class AdministrativeEmployee extends Employee {
    public AdministrativeEmployee(int ssNo, String name, String email) {
        super(ssNo, name, email);
    }

    public String getInfo() {
        return "Административный сотрудник: " + getName() + ", SSN " + getSsNo() + ", " + getEmail();
    }
}
