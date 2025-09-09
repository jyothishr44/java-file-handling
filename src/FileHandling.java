import java.io.File;

public class FileHandling
{
    public static void main(String[] args) {
        File file = new File("m:\\JavaFiles.txt");
        if(file.exists()) {
            if (file.delete())
                System.out.println(file.getName() + " is deleted successfully.!");
        }
        else
            System.out.println("file not exists");
    }
}
