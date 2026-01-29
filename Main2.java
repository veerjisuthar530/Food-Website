//Employee class demonstrating encapsulation and data hiding
class Employee {
// Private attributes (data hiding)
private String name;
private int age;
private double salary;
// Constructor to initialize Employee objects
public Employee(String name, int age, double salary) {
this.name = name;
this.age = age;
this.salary = salary;
}
// Getter method for name attribute (encapsulation)
public String getName() {
return name;
}
// Setter method for name attribute (encapsulation)
public void setName(String name) {
this.name = name;
}
// Getter method for age attribute (encapsulation)
public int getAge() {
return age;
}
// Setter method for age attribute (encapsulation)
public void setAge(int age) {
if (age > 0) {
this.age = age;
} else {
System.out.println("Age should be a positive number.");
}
}
// Getter method for salary attribute (encapsulation)
public double getSalary() {
return salary;
}
// Setter method for salary attribute (encapsulation)
public void setSalary(double salary) {
if (salary >= 0) {
this.salary = salary;
} else {
System.out.println("Salary cannot be negative.");
}
}
}
// Main class to demonstrate encapsulation
public class Main2{
public static void main(String[] args) {
// Creating an Employee object using encapsulation
Employee emp = new Employee("John Doe", 30, 50000.0);
// Accessing attributes through getter methods
System.out.println("Employee Name: " + emp.getName());
System.out.println("Employee Age: " + emp.getAge());
System.out.println("Employee Salary: $" + emp.getSalary());
// Modifying attributes through setter methods
emp.setName("Jane Smith");
emp.setAge(35);
emp.setSalary(60000.0);
// Displaying updated attributes
System.out.println("\nUpdated Employee Information:");
System.out.println("Employee Name: " + emp.getName());
System.out.println("Employee Age: " + emp.getAge());
System.out.println("Employee Salary: $" + emp.getSalary());
}
}