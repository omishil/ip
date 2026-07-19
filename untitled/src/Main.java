import java.util.Scanner;
 class Info{
    public static void main(String[] args) {
        String name = "omi";

        int age = 21 + 5;
        System.out.println("my age is  " + name);
        System.out.println(name.length());
        String sen = "omi is in the class";
        System.out.println(sen.indexOf("is"));
        System.out.println(sen.indexOf("whre"));
        int weth = 2;
        if (weth == 1)
            System.out.println("bring an umbrella");
        else if (weth == 2)
            System.out.println("wear sunglass");
        else System.out.println("just go outside normally ");


        switch (weth) {
            case 1:
                System.out.println("bring an um");
            case 2:
                System.out.println("wear sunglass");
            case 3:
                System.out.println("just go normally");
        }

        int i=1;
       Scanner myobj= new Scanner(System.in);
               System.out.println("enter name,age and salary");

       String nam=myobj.nextLine();
       int agee =myobj.nextInt();
       double salary = myobj.nextDouble();
       System.out.println(" name "+nam);
        System.out.println(" age "+agee);
        System.out.println(" salary "+salary);
    }


}