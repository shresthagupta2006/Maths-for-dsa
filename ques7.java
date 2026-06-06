// gcd of a number
// using elcuid method

static int getgcd(int a,int b)
{
    // formuls = gcd(a,b)=gcd(b,a%b);

    while(b!=0)
    {
        int oldvalueb=b;
        b=a%b;
        a=oldvalueb;
    }
    //jab mera b 0 hoga, tab a ki place pr gcd milega
    int ans=a;
    return a;
}

static void main() 
{
    System.out.println((char) getgcd(12, 18));
    
}