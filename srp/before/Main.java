public class Main {
    public static void main(String[] args) {
        StudentResult result = new StudentResult("Rahim", new int[]{70, 65, 75});
        result.printMarksheet();
        result.saveToFile();
    }
}
