package corejava.part3.strings.string;

public class IntroductionToString {

    static void main(String[] args) {

        String s = "Hello Java";

        System.out.println(s.length()); // 10
        System.out.println(s.substring(4)); // o Java
        System.out.println(s.substring(2, 4)); // ll
        System.out.println(s.subSequence(2, 4));
        System.out.println(s.toLowerCase()); // hello java
        System.out.println(s.toUpperCase()); // HELLO JAVA

        String word = "  how are you   ";
        System.out.println(word.trim()); // how are you
        System.out.println(word.strip()); // how are you

        System.out.println(s.equals("Hello Java")); // true
        System.out.println(s.equalsIgnoreCase("hello java")); // true
        System.out.println(s.contains("llo")); // true

        System.out.println(s.startsWith("Hel")); // true
        System.out.println(s.endsWith("ava"));   // true

        System.out.println(s.indexOf("va")); // 8

        System.out.println(s.compareTo("Hello Iava")); // 1 -> I  < J
        System.out.println(s.compareToIgnoreCase("hello java")); // 0 -> case don't matters

        System.out.println(s.concat(" Now")); // Hello Java Now
        System.out.println(s.replace('a', 'i')); // Hello Jivi
        System.out.println(s.replace("Hello", "by")); // by Java
        System.out.println(s.replaceAll("Hello", "Hi")); // Hi Java
        System.out.println(s.replaceFirst("l", "g")); // Heglo Java



    }
}
