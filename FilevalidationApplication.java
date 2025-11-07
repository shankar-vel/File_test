package in.shankar;
import java.io.File;


public class FilevalidationApplication 
{
  public static void main(String[] args) 
	{
        FileService service= new FileService();

        File file=new File("C:\\Users\\shank\\Downloads\\test_java_code\\sample.txt"); 
        //File file=new File("C:\\Users\\shank\\Downloads\\test_java_code\\sample");
        //File file=new File("C:\\Users\\shank\\Downloads\\test_java_code\\sample.csv");	
        try 
		{
          FileRecord result=service.uploadAndProcess(file);
          System.out.println(result);
       } catch (Exception e) 
		{
           System.out.println("Error" + e.getMessage());
      }

        service.printDB();
  }
}
