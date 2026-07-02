import java.util.ArrayList;

public class JavaRelated
{
    public static void main(String[] args)
    {
        //java concepts - variables, data types, arrays, for loop, ArrayList,
        // String declaration and some string methods
        //class, methods, objects

        //variable storing and declaration
        int num = 1;
        double val = 3.5;
        String v = "TechBench";
        char c = 't';
        boolean b = true;

        //Arrays and loops
        int arr[]= new int[5];
        arr[0] = 2;
        arr[1]=5;
        arr[2]=7;
        arr[3]=9;
        arr[4]=10;

       int arr1[]={1,2,4,5,88,9};
       for(int i=0;i<arr1.length;i++)
       {
           System.out.println(arr1[i]);
       }

       for(int a:arr1)
       {
           System.out.println(a);
       }

       //if-else inside for loop
       int arr3[] = {1,3,4,6,8,990,679,45};
       for(int i=0;i< arr3.length;i++)
       {
           if(arr3[i]%2==0)
           {
               System.out.println(arr3[i]);
           }
           else
           {
               System.out.println(arr3[i]+" is not a multiple of 2");
           }
       }

       //ArrayList basic
       ArrayList<String> a = new ArrayList<String>();
       a.add("Hello");
       a.add("Hi");
       a.add("Good Morning");
       System.out.println(a.get(2));

       for(int i=0;i<a.size();i++)
       {
           System.out.println(a.get(i));
       }

       System.out.println("*********************");

        for(String str:a)
        {
        System.out.println(str);
        System.out.println(a.contains("Selenium"));
        }
//String declaration
        String s = "Hello Hii Welcome Here";
        String s1 = "Hello Hi Welcome Here";

        String s2 = new String("Hello Hii Welcome Here");
        String s3 = new String ("Hello Hii Welcome Here");
//String methods
        //split string with white spaces
        s2.split(" ");
        String splittedString[] = s.split(" ");
        System.out.println(splittedString[0]);
        System.out.println(splittedString[1]);
        System.out.println(splittedString[2]);
        System.out.println(splittedString[3]);
System.out.println("****************************");

        //split from hii
        String splittedStr[] = s.split("Hii");
        System.out.println(splittedStr[0]);
        System.out.println(splittedStr[1]);
        //System.out.println(splittedStr[2]);
        //System.out.println(splittedStr[3]);

        //trim()
        System.out.println(splittedStr[1].trim());

        //charAt()
        for(int i = 0; i<s3.length();i++)
        {
            System.out.println(s3.charAt(i));

        }

        JavaRelated j = new JavaRelated();
        String name = j.getData();
        System.out.println(name);

        getData2();
    }
    public String getData()
    {
        System.out.println("Welcome to Java");
        return "Selenium";
    }

    public static void getData2()
    {
        System.out.println("Welcome to Java-Selenium");
    }
}
