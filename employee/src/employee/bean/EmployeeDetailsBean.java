package employee.bean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import employee.Gender;
import employee.EmploymentType;

public class EmployeeDetailsBean implements Serializable {

  private static final long serialVersionUID = 1L;

  private static final Map<String, List<String>> COUNTRY_CITIES = new HashMap<>();

  static {
    COUNTRY_CITIES.put("France", Arrays.asList("Paris", "Lyon", "Marseille", "Toulouse", "Nice", "Nantes", "Bordeaux"));
    COUNTRY_CITIES.put("Germany", Arrays.asList("Berlin", "Munich", "Hamburg", "Frankfurt", "Cologne", "Stuttgart", "Düsseldorf"));
    COUNTRY_CITIES.put("Japan", Arrays.asList("Tokyo", "Osaka", "Kyoto", "Nagoya", "Fukuoka", "Sapporo", "Hiroshima"));
    COUNTRY_CITIES.put("United Kingdom", Arrays.asList("London", "Manchester", "Birmingham", "Leeds", "Liverpool", "Bristol", "Edinburgh"));
    COUNTRY_CITIES.put("United States", Arrays.asList("New York", "Los Angeles", "Chicago", "Houston", "Phoenix", "Philadelphia", "San Francisco"));
    COUNTRY_CITIES.put("Vietnam", Arrays.asList("Ho Chi Minh City", "Hanoi", "Da Nang", "Hue", "Can Tho", "Hai Phong", "Nha Trang"));
  }

  /** Called from HtmlDialogStart input.code: out.bean.init(); */
  public void init() {
    // No pre-population needed for new employee entry
  }

  public Gender[] getGenderValues() {
    return Gender.values();
  }

  public EmploymentType[] getEmploymentTypeValues() {
    return EmploymentType.values();
  }

  public List<String> getDepartments() {
    return Arrays.asList(
        "Customer Support", "Design", "Engineering", "Finance",
        "Human Resources", "Legal", "Marketing", "Operations",
        "Product", "Sales"
    );
  }

  public List<String> getPositions() {
    return Arrays.asList(
        "Business Analyst", "Data Analyst", "DevOps Engineer", "Director",
        "Finance Manager", "HR Manager", "Marketing Manager", "Product Manager",
        "Project Manager", "QA Engineer", "Sales Manager", "Senior Software Engineer",
        "Software Engineer", "Tech Lead", "UX Designer"
    );
  }

  public List<String> getCountries() {
    List<String> countries = new ArrayList<>(COUNTRY_CITIES.keySet());
    Collections.sort(countries);
    return countries;
  }

  public List<String> getCities(String country) {
    if (country == null || country.trim().isEmpty()) {
      return Collections.emptyList();
    }
    List<String> cities = COUNTRY_CITIES.get(country);
    return cities != null ? cities : Collections.emptyList();
  }
}
