import netscape.javascript.JSObject;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.FileSystemException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.logging.FileHandler;
import java.util.Date;

import org.json.JSONArray;
import org.json.JSONObject;

public class DayFileHandler implements IFileHandler {
    Path mainDir_Path;

    public DayFileHandler(Path dirPath) {
        this.mainDir_Path = dirPath;
    }

    public void initializeFileSystem() throws FileSystemException {
        String newDir_Name = "Days";

        Path newDirPath = mainDir_Path.resolve(newDir_Name);

        try{
            Files.createDirectory(newDirPath);
        }
        catch(IOException e){
            throw new FileSystemException(e.getMessage());
        }
    }

    public boolean checkDay(Date date){
        String dirName = String.valueOf(date.getYear()) + String.valueOf(date.getMonth()) + String.valueOf(date.getDay());

        Path dayPath = mainDir_Path.resolve(dirName);

        if (Files.exists(dayPath)) {
            return true;
        }
        return false;
    }

    public void initializeNewDay(Date date, Task[] tasks){
        String dirName = String.valueOf(date.getYear()) + String.valueOf(date.getMonth()) + String.valueOf(date.getDay());

        Path dayPath = mainDir_Path.resolve(dirName);

        try{
            //Create folder
            Files.createDirectory(dayPath);
            //Create base file
            writeJsonToFile(jsonWriter(tasks));
        }
        catch(FileAlreadyExistsException e){
            System.out.println("Directory already exists: " + mainDir_Path.toString());
        }
        catch (IOException e){
            e.printStackTrace();
        }
    }

    private JSONArray jsonWriter(Task[] tasks){
        //Create a Json Object
        JSONArray dayJSON = new JSONArray();

        for (Task task : tasks) {
            JSONObject taskJSON = new JSONObject();

            taskJSON.put("id", task.getId());
            taskJSON.put("name", task.getName());
            taskJSON.put("description", task.getDescription());
            taskJSON.put("completed", false);

            dayJSON.put(taskJSON);
        }

        return dayJSON;
    }

    private void writeJsonToFile(JSONArray jsonArray){
        try (FileWriter writer = new FileWriter("day")) {
            writer.write(jsonArray.toString(2));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
