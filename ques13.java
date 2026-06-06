//Count how many digits in a number are even.

static int even(int num)
{
    int count=0;
     while(num!=0)
    {
        int digit =num%10;
        if(digit%2==0)
        {
            count++;
        }
        
        // lastdigit remove karna ka liya
        num=num/10;
    }
    return count;
}


static void main() {
    System.out.println(even(22246826));
    
}