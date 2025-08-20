public class Main {
    public static void main(String[] args) {
                                                  //practice set

                String name = "Lakshay Gupta";
                System.out.println(name.toLowerCase());

                System.out.println(name.replace(' ', '_'));

                String letter = "Dear <|name|>, Thanks a lot!";
                System.out.println(letter.replace("<|name|>", "Harry"));

                String detect = "This string  contain double   space  and triple   space";
                System.out.println(detect.indexOf("  "));
                System.out.println(detect.indexOf("   "));

                String letter2 = "Dear Harry,\n\tThis java course is nice.\n \tThanks!";
                System.out.println(letter2);
    }
}