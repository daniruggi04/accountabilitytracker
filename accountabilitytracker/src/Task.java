//General Task class
public class Task {

    //Name of Task
    private String name;
    //Description of Task
    private String description;
    //Task id
    private int id;

    //Float array for 7 day of week: T is task needs to be completed on Day, F if doesnt need to be completed
    private float[] active_days = new float[7];

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public float[] getActiveDays() {
        return active_days;
    }

    public float isDayActive(int day){
        return active_days[day];
    }

    public void setActiveDays(float[] active_days) {
        this.active_days = active_days;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
