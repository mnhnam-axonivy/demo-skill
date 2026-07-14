package employee;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.UUID;

public class Employee implements Serializable {

  private static final long serialVersionUID = 1L;

  private String id;
  private String firstName;
  private String lastName;
  private LocalDate dateOfBirth;
  private Gender gender;
  private String nationalId;
  private String email;
  private String phoneNumber;
  private String address;
  private String city;
  private String country;
  private String department;
  private String position;
  private EmploymentType employmentType;
  private LocalDate startDate;
  private EmployeeStatus status;
  private LocalDate createdDate;
  private LocalDate lastModifiedDate;

  public Employee() {
    this.id = UUID.randomUUID().toString();
    this.status = EmployeeStatus.ACTIVE;
  }

  public String getId() { return id; }
  public void setId(String id) { this.id = id; }

  public String getFirstName() { return firstName; }
  public void setFirstName(String firstName) { this.firstName = firstName; }

  public String getLastName() { return lastName; }
  public void setLastName(String lastName) { this.lastName = lastName; }

  public LocalDate getDateOfBirth() { return dateOfBirth; }
  public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }

  public Gender getGender() { return gender; }
  public void setGender(Gender gender) { this.gender = gender; }

  public String getNationalId() { return nationalId; }
  public void setNationalId(String nationalId) { this.nationalId = nationalId; }

  public String getEmail() { return email; }
  public void setEmail(String email) { this.email = email; }

  public String getPhoneNumber() { return phoneNumber; }
  public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

  public String getAddress() { return address; }
  public void setAddress(String address) { this.address = address; }

  public String getCity() { return city; }
  public void setCity(String city) { this.city = city; }

  public String getCountry() { return country; }
  public void setCountry(String country) { this.country = country; }

  public String getDepartment() { return department; }
  public void setDepartment(String department) { this.department = department; }

  public String getPosition() { return position; }
  public void setPosition(String position) { this.position = position; }

  public EmploymentType getEmploymentType() { return employmentType; }
  public void setEmploymentType(EmploymentType employmentType) { this.employmentType = employmentType; }

  public LocalDate getStartDate() { return startDate; }
  public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

  public EmployeeStatus getStatus() { return status; }
  public void setStatus(EmployeeStatus status) { this.status = status; }

  public LocalDate getCreatedDate() { return createdDate; }
  public void setCreatedDate(LocalDate createdDate) { this.createdDate = createdDate; }

  public LocalDate getLastModifiedDate() { return lastModifiedDate; }
  public void setLastModifiedDate(LocalDate lastModifiedDate) { this.lastModifiedDate = lastModifiedDate; }

  @Override
  public String toString() {
    return "Employee [id=" + id + ", firstName=" + firstName + ", lastName=" + lastName + "]";
  }
}
