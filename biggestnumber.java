public class biggestnumber {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        biggestnumber(20, 2);

    }

    public static int biggestnumber(int a, int b) {

        if (a > b) {
            System.out.println(a);
            return b;
        } else {
            System.out.println(b);
            return a;
        }


    }
}
