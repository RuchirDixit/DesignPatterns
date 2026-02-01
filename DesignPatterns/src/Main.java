import java.io.*;
import java.nio.CharBuffer;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

class LoggerExample{

    File file;

    public LoggerExample(String filePath) throws IOException {
        this.file = new File(filePath);
        if(!file.exists()){
            file.createNewFile();
        }
    }

    public void log(String message){
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(file,true))){
                    bw.write(message);
                    bw.newLine();
        } catch (Exception ex){
            System.out.printf(ex.getMessage());

        }
    }

}
public class Main {
    public static void main(String[] args) throws IOException {
        LoggerExample loggerExample = new LoggerExample("test2.txt");
        loggerExample.log("Test Log line 1");
        loggerExample.log("Test Log line 2");
        loggerExample.log("Test Log line 3");
    }
}