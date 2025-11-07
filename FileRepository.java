package in.shankar;
import java.util.HashMap;
import java.util.Map;
public class FileRepository 
{
    private Map<String, FileRecord> db = new HashMap<>();

    public void save(FileRecord fileRecord) 
	{
      db.put(fileRecord.toString(), fileRecord);
    }
   public Map<String, FileRecord> getAll() 
	{
       return db;
    }
}
