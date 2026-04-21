import java.util.ArrayList;
import java.util.Date;

public class Project {
    private String projectName;
    private String projectManager;
    private ArrayList<String> teamMembers;
    private Date startDate;

    public Project(String projectManager, String projectName, ArrayList<String> teamMembers, Date startDate) {
        this.projectManager = projectManager;
        this.projectName = projectName;
        this.teamMembers = teamMembers;
        this.startDate = startDate;
    }

    @Override
    public String toString() {
        return "Project{" +
                "projectName='" + projectName + '\'' +
                ", projectManager='" + projectManager + '\'' +
                ", teamMembers=" + teamMembers +
                ", startDate=" + startDate +
                '}';
    }
}
