public class multiplemethods {

        public static void main(String[] args) {
            //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
            // to see how IntelliJ IDEA suggests fixing it.
            System.out.println(formatoutput());
        }
        public static double area() {

            double  pie = 3.14;
            double  radius = 5;
            double circlearea= pie * (radius * radius);
            return circlearea;

        }
    public static double formatoutput() {
         double   result = area();
        System.out.println("The Area of circle is " + result);
         return result; //formatted result


    }

}
