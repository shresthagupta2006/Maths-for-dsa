// palindrome a number
// input 1221.  palindrome meaning if we read it from left too right or right to. left it will give me the the same number
//output 1221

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

static boolean ispalindrome(int num)
{
    int originalnum=num;
    int reversenumber=reversenumber(num);
    if(originalnum==reversenumber)
    {
        System.out.println("it is ia palindrome number");
        return  true;
    }

    else{
        System.out.println("it is not a palindrome number");
        return false;
    }

}

static void main() 
{
    boolean ans = ispalindrome(1221);
    System.out.println(ans);
}

 