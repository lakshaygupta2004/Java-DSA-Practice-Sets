public class Main {                                           //String Function
    public static void main(String[] args) {
        String name = "Lakshay";
        System.out.println(name);

        int value = name.length();
        System.out.println(value);

        System.out.println(name.toLowerCase());
        System.out.println(name.toUpperCase());

        String name1 = "    learning java from code with harry    ";
        System.out.println(name1.trim());

        System.out.println(name.substring(5));
        System.out.println(name.substring(1,5));

        System.out.println(name.replace("shay", "sh"));

        System.out.println(name.startsWith("Lak"));
        System.out.println(name.endsWith("HAY"));

        System.out.println(name.charAt(4));
        System.out.println(name.indexOf('a'));

        System.out.println(name.indexOf('a',2));
        System.out.println(name.lastIndexOf('h'));

        System.out.println(name.lastIndexOf('y',6));
        System.out.println(name.equals("lakshay"));

        System.out.println(name.equalsIgnoreCase("laksHay"));
        
    }
}