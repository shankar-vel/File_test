package in.shankar;

public class FileRecord 
{
    private final String fileName;
    private final int lineCnt;
    private final int wordCnt;

   public FileRecord(String fileName, int lineCnt, int wordCnt) 
	{
        this.fileName = fileName;
        this.lineCnt = lineCnt;
        this.wordCnt = wordCnt;
    }

    public String getFileName() 
	{
        return fileName;
   }

    public int getLineCount() 
	{  return lineCnt;
   }

    public int getWordCount() 
	 {
      
    	return wordCnt;
    }

    @Override
  public String toString() 
		{
        return 
		            "FileRecord{" +
                  "fileName='" + fileName + '\'' +
                 ", lineCnt=" + lineCnt +
                ", wordCnt=" + wordCnt +
                '}';
    }
}
