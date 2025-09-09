import java.io.File;
import java.io.IOException;

public class LaunchfFile
{
    public static void main(String[] args)
    {
        try {
            File file = new File("m:\\JavaFiles.txt");
            if (file.createNewFile())
            {
                System.out.println(file.getName()+" is created successfully.!");
            }
            else
                System.out.println("Failed to create a file!");
        } catch (IOException e) {
            e.getMessage();
        }
    }
}
