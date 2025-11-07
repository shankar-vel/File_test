package in.shankar;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.logging.Logger;

public class FileService 
{

    private FileRepository repository = new FileRepository();
    private static final Logger logger = 
	           Logger.getLogger(FileService.class.getName());

    public FileRecord uploadAndProcess(File file) 
	{
        try 
		{
        	validateFile(file);
            logger.info("validation is ok " + file.getName());

            FileRecord record = processFile(file);

            repository.save(record);
            logger.info(" procss is done and save also ok: " + record);
             return record;

        } catch (Exception e) {
            logger.severe("proces error file: " + e.getMessage());
            throw new FileProcessCustomException("file processing is notok: " + e.getMessage());
        }
    }

    private void validateFile(File file) {
        if (file == null || !file.exists())
            throw new FileProcessCustomException("File is not exist.");

        if (!(file.getName().endsWith(".txt") || file.getName().endsWith(".csv")))
            throw new FileProcessCustomException(" .txt or .csv is only allowed.");
    }

    private FileRecord processFile(File file) throws Exception {
        int lines = 0, words = 0;

        try (BufferedReader br = new 
		BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                lines++;
                words += line.trim().isEmpty() ? 0 : line.split("\\s+").length;
            }
        }

        return new FileRecord(file.getName(), lines, words);
    }

    public void printDB() {
     System.out.println(" display Database " + repository.getAll());
    }
}
