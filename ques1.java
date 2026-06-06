// // print digit of a number in java (love barr lec12)


// static void  printdigit(int num)
// {
//     //agar mera num=0, toh main rukjauga
//     //agar mera num!=0,tho mai processing krta rahu ga
//     while(num!=0)
//     {
//         int digit =num%10;
//         System.out.println(digit);
//         // lastdigit remove karna ka liya
//         num=num/10;
//     }

// }

// static void main() 
// {
//     int num=53127;
//     printdigit(num);
    
// }



/// method two by class
///// print digit of a number in java (love barr lec12)


class shres
{
    public void shres(int num)
    {
         //agar mera num=0, toh main rukjauga
    //agar mera num!=0,tho mai processing krta rahu ga
    while(num!=0)
    {
        int digit =num%10;
        System.out.println(digit);
        // lastdigit remove karna ka liya
        num=num/10;
    }

    }
}


public class ques1
{
    public static void main(String[] args) 
    {
        shres obj = new shres();
        int num=123456;
        obj.shres(num);
        
    }
}