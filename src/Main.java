package module_02.home_work;

import java.util.Arrays;

// 1. Logger
class Logger {

    public void log(String level, String message) {
        System.out.println(level + ": " + message);
    }
}

// 2. AppConfig
class AppConfig {
    public static final String CONNECTION_STRING =
            "Server=myServer;Database=myDb;User Id=myUser;Password=myPass;";
}

// 3. Services (DRY)
class BaseService {

    protected String getConnectionString() {
        return AppConfig.CONNECTION_STRING;
    }
}

class DatabaseService extends BaseService {

    public void connect() {
        String cs = getConnectionString();
    }
}

class LoggingService extends BaseService {

    public void log(String message) {
        String cs = getConnectionString();
    }
}

// 4. Number processing
class NumberProcessor {

    public void processNumbers(int[] numbers) {
        if (numbers == null) return;
        printPositiveNumbers(numbers);
    }

    private void printPositiveNumbers(int[] numbers) {
        for (int number : numbers) {
            if (number > 0) {
                System.out.println(number);
            }
        }
    }
}

// 5. MathService
class MathService {

    public int divide(int a, int b) {
        if (b == 0) return 0;
        return a / b;
    }
}

// 6. User
class User {

    private String name;
    private String email;
    private String address;

    public User(String name, String email, String address) {
        this.name = name;
        this.email = email;
        this.address = address;
    }
}

// 7. FileReader
class SimpleFileReader {

    public String readFile(String filePath) {
        return "file content";
    }
}

// 8. ReportGenerator
class ReportGenerator {

    public void generateReport() {
    }
}

// Main class
public class Main {

    public static void main(String[] args) {

        Logger logger = new Logger();
        logger.log("INFO", "Application started");

        DatabaseService dbService = new DatabaseService();
        dbService.connect();

        LoggingService loggingService = new LoggingService();
        loggingService.log("Some log message");

        NumberProcessor processor = new NumberProcessor();
        processor.processNumbers(new int[]{1, -2, 3, 0, 5});

        MathService mathService = new MathService();
        System.out.println(mathService.divide(10, 2));

        User user = new User("Ali", "ali@mail.com", "Almaty");

        SimpleFileReader fileReader = new SimpleFileReader();
        System.out.println(fileReader.readFile("test.txt"));

        ReportGenerator reportGenerator = new ReportGenerator();
        reportGenerator.generateReport();
    }
}
