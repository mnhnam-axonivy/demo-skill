package employee;

public enum EmployeeStatus {
  ACTIVE("Active"),
  INACTIVE("Inactive"),
  TERMINATED("Terminated");

  private final String displayName;

  EmployeeStatus(String displayName) {
    this.displayName = displayName;
  }

  public String getDisplayName() {
    return displayName;
  }
}
