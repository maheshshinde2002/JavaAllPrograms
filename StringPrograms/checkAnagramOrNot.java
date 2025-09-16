package StringPrograms;

public class checkAnagramOrNot {
    public static void main(String[] args) {
        String str = "listen";
        String str1 = "stenli";
        char temp;
        if (str.length() != str1.length()) {
            System.out.println("not anagram");
            return;
        }
        char[] a = str.toCharArray();
        char[] b = str1.toCharArray();
            for (int i = 0; i < a.length; i++) {
                for (int j = i + 1; j < a.length; j++) {
                    if (a[i] > a[j]) {
                        temp = a[i];
                        a[i] = a[j];
                        a[j] = temp;
                    }
                    if (b[i] > b[j]) {
                        temp = b[i];
                        b[i] = b[j];
                        b[j] = temp;
                    }
                }
            }
            boolean isAnagram=false;
            for (int i=0;i<a.length;i++) {
                if (a[i] == b[i]) {
                    isAnagram = true;
                    break;
                }
            }
            if(isAnagram){
                System.out.println("yes");
            }

        }
    }
