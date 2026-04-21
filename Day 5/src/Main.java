import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;

public class Main {
    public static void main(String[] args) {

        ArrayList<Project> listOfProjects = new ArrayList<Project>();
        ArrayList<String > members = new ArrayList<String>();
        members.add("Tushar");
        members.add("Gunjan");
        members.add("Bingo");
        members.add("Gajanan");
        members.add("Anita");

        listOfProjects.add(new Project("Tushar Gedam","AI Project",members,new Date()));


        Iterator itr = listOfProjects.iterator();

        while(itr.hasNext()){
            System.out.println(itr.next());
        }
    }
}