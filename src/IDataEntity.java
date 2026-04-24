import java.io.PrintWriter;
import java.util.Scanner;

public interface IDataEntity {
    void writeToFile(PrintWriter writer);
    void readFromFile(Scanner scanner);
}