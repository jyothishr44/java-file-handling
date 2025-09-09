import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class LaunchFileWriter
{
    public static void main(String[] args)throws IOException
    {
        File file = new File("m:\\JavaFiles.txt");
        FileWriter fileWriter = new FileWriter(file);
        fileWriter.write("consistency is the key..!!");
        fileWriter.close();
        System.out.println("succesfully wrote to file.!");
    }
}
