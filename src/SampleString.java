public class SampleString {
    public static void main(String[] args) {
        String str = "Hello World";
        String str1 = new String("hello World");
        char[] chars = {'H', 'e', 'l', 'l', 'o'};
        String str2 = new String(chars);

        String substring = str.substring(4,11);
        System.out.println("substring = " + substring);
        //charAt
        System.out.println(str == str1);
        boolean equal = str.equalsIgnoreCase(str1);
        System.out.println("equal = " + equal);

        String s1 = "Hello";
        String s2 = "World";
        s2 = "Hello";
        System.out.println(s1 == s2);

        String name = "Vaibhav Diwan";
        String replaced = name.replace('a', 'Z');
        System.out.println("replaced = " + replaced);
        System.out.println("name.indexOf('z') = " + name.indexOf('z', 1));
        //WAP to find all the indexs of a given character using  method in the given String
        //findAllIndex("Vaibhav", 'a');

        System.out.println("-".repeat(100));
        //findAllIndexOf("Vaibhav", 'a');

        String sentence = "This,world, is, not, good,to,good,people";
        String[] words = sentence.split(",");
        for (String word : words) {
            System.out.println(word + " " + word.length());
        }
        
        String s22 = "         Vaibhav Diwan         ";
        System.out.println("s22.length() = " + s22.length());
        String trimed = s22.strip();
        System.out.println("trimed = " + trimed);


    }
    public static void findAllIndex(String input, char givenCharacter){
        for (int i = 0; i < input.length(); i++) {
            if(input.charAt(i) == givenCharacter){
                System.out.println(i);
            }
        }
    }
    public static void findAllIndexOf(String input, char givenCharacter){
        int fromIndex = -1;
        do{
            fromIndex = input.indexOf(givenCharacter,  fromIndex + 1);

            System.out.println("index = " + fromIndex);
        }while (fromIndex != -1);
    }
}
