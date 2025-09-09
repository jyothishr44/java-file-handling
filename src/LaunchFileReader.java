import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class LaunchFileReader
{
    public static void main(String[] args) throws IOException
    {
        File file = new File("m:\\JavaFiles.txt");
        FileReader fileReader = new FileReader(file);
        int i;
        while((i=fileReader.read())!=-1)
        {
            System.out.print((char)i +" ");
        }
    }
}
