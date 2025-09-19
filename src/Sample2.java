public class Sample2 {
    public static void main(String[] args) {
        String callingString = "Amar";
        String argumentString = "aman";
        int value = callingString.compareTo(argumentString);
        System.out.println("value = " + value);

        for (int i = 0; i < callingString.length(); i++) {
            int temp = callingString.charAt(i);
            System.out.print(temp + "\t");
        }
        System.out.println();
        for (int i = 0; i < argumentString.length(); i++) {
            int temp = argumentString.charAt(i);
            System.out.print(temp + "\t");
        }

        String dr = "Dr. Vaibhav Diwan";
        System.out.println("dr.startsWith(\"Dr\") = " + dr.startsWith("Dr"));
        String repeated  = "Hello ".repeat(50);
        System.out.println("repeated = " + repeated);
        System.out.println("dr.concat(\" A good doctor\") = " + dr.concat(" A good doctor"));

    }
}
