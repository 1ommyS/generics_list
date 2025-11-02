import java.io.FileWriter;
import java.io.IOException;

public class MainFiles {
    public static void main(String[] args) throws IOException {
//        Path path = Path.of("/Users/ivanberezuckij/work/it-park/twelve/generics_list/src/students_list.txt");
//        Path path2 = Path.of("/Users/ivanberezuckij/work/it-park/twelve/generics_list/src/students_list_2.txt");
//        System.out.println(path);
//
//        List<String> lines = Files.readAllLines(path);
//
//        System.out.println(lines);
//
//        Files.copy(path, path2);
//        Files.delete(path);
//        Files.createFile(Path.of("/Users/ivanberezuckij/work/it-park/twelve/generics_list/src/students_list_3.txt"));

        try (FileWriter fileWriter = new FileWriter("/Users/ivanberezuckij/work/it-park/twelve/generics_list/src/students_list_2.txt");) {

            fileWriter.write("Hello world");
            fileWriter.append('\n');
            fileWriter.append("pu pu");
            fileWriter.write("Hello world");
        } catch (IOException exception) {
            System.out.println(exception.getMessage());
        }

    }
}
