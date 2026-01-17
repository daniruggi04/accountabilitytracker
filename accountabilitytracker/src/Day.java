import java.util.HashMap;
import java.util.Map;
import java.util.Date;

public class Day {
    //Day's date
    private Date date;

    //Hashmap containing Tasks and boolean value, F is task is incomplete T is task is complete
    private final HashMap<Task, Boolean> day_tasks = new HashMap<>();


    public HashMap<Task, Boolean> getDay_tasks() {
        return day_tasks;
    }

    public void setDay_tasks(Task task, Boolean completed){
        day_tasks.put(task, completed);
    }






}
