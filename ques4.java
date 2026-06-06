// Reverse a Number
//input-1234
//output=4321

static int reversenumber(int num)
{
    int rev=0;
    while(num!=0)
    {
        int digit = num%10;
        //reverse num formula
        rev=rev*10+digit;
        //last digit remove karna paega
        num=num/10;
    }
    return rev;
}

static void main() 
{
    int num=1234;
    int rev=reversenumber(num);
    System.out.println(rev);
    
}