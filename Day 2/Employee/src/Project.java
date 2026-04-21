import java.util.ArrayList;
import java.util.Date;

public class Project extends Employee{
    String projectName;
    String clientName;
    ArrayList<Employee> projectMembers;
    ArrayList<String> techStack;
    Date startDate;

    public Project(String projectName, String clientName, ArrayList<Employee> projectMembers, ArrayList<Employee> techStack) {
        this.projectName = "";
        this.clientName = "";
        this.projectMembers = projectMembers;
        this.techStack = new ArrayList<String>();
        this.startDate=new Date();


    }

    public Project(int empId, String name, double basicSalary, String projectName, String clientName, ArrayList<Employee> projectMembers, ArrayList<String> techStack) {
        super(empId, name, basicSalary);
        this.projectName = projectName;
        this.clientName = clientName;
        this.projectMembers = projectMembers;
        this.techStack = techStack;
        this.startDate=startDate;
    }

    @Override
    public String toString() {
        return "Project{" +
                "projectName='" + projectName + '\'' +
                ", clientName='" + clientName + '\'' +
                ", projectMembers=" + projectMembers +
                ", techStack=" + techStack +
                ", startDate=" + startDate +
                '}';
    }
}
