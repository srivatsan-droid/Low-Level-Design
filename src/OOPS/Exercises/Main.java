package OOPS.Exercises;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

abstract class Logger {
    protected String level;

    public Logger(String level) {
        this.level = level;
    }
    abstract void log(String message);

    String formatMsg(String message) {
        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        return "[" + timestamp + "][" + level + "]" + message;
    }
}
class consoleLogger extends Logger {
    public consoleLogger(String level) {
        super(level);
    }
    @Override
    public void log(String message) {
        System.out.println(formatMsg(message));
    }
}
class FileLogger extends Logger {
    private String filePath;

    public FileLogger(String level,String filepath) {
        super(level);
    }
    @Override
    public void log(String message) {
        System.out.println("Writing to : " + filePath + " : " + formatMsg(message));
    }
}
public class Main {
    public static void main(String[] args) {

        Logger console = new consoleLogger("INFO");

        Logger file = new FileLogger("ERROR", "application.log");

        console.log("Application started");

        file.log("Database connection failed");

        console.log("User logged in");

        file.log("Unexpected exception occurred");
    }
}
