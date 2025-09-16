package StringPrograms;

public class reverseWordFromString {
    public static void main(String[] args) {
        String str = "java is good";
        char[] ch = str.toCharArray();
        String word = "";

        for (int i = ch.length - 1; i >= 0; i--) {
            if (ch[i] != ' ') {
                word = ch[i] + word;
            } else {
                if (!word.isEmpty()) {
                    System.out.print(word +" ");
                    word = "";
                }
            }
        }
        if (!word.isEmpty()) {
            System.out.print(word +" ");
        }
    }

}