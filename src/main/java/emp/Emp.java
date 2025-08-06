package emp;

import org.example.Main;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class Emp {
    private String empName;
    private List<String> phones;

    private Set<String> addresse;
    private Map<String, String> cources;

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public List<String> getPhones() {
        return phones;
    }

    public void setPhones(List<String> phones) {
        this.phones = phones;
    }

    public Set<String> getAddresse() {
        return addresse;
    }

    public void setAddresse(Set<String> addresse) {
        this.addresse = addresse;
    }

    public Map<String, String> getCources() {
        return cources;
    }

    public void setCources(Map<String, String> cources) {
        this.cources = cources;
    }

    public Emp(String empName, List<String> phones, Set<String> addresse, Map<String, String> cources) {
        this.empName = empName;
        this.phones = phones;
        this.addresse = addresse;
        this.cources = cources;
    }

    public Emp() {
        super();
    }
}
