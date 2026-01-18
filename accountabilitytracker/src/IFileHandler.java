import java.nio.file.FileSystemException;
import java.nio.file.Path;

public interface IFileHandler {
    public void initializeFileSystem() throws FileSystemException;
}
