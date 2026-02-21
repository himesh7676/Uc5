public class UC5Banner {

    public static void main(String[] args) {

        // Array declaration + initialization using String.join()
        String[] banner = {
                String.join("", "*", "**********************************", "*"),
                String.join("", "*", "                                ", "*"),
                String.join("", "*", "        WELCOME TO JAVA         ", "*"),
                String.join("", "*", "                                ", "*"),
                String.join("", "*", "        UC5 IMPLEMENTATION      ", "*"),
                String.join("", "*", "                                ", "*"),
                String.join("", "*", "**********************************", "*")
        };

        // Enhanced for-loop to print banner
        for (String line : banner) {
            System.out.println(line);
        }
    }
}