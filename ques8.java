// finding lcm of a number

static int getlcm(int a,int b)
{
    int gcd=getlcm(a,b);
    //gcd(18,12)=6
    int pro=a*b;
    //pro(18,12)=216
    int lcm=pro/gcd;
    //216/6
    return lcm;
}

static void main() 
{
    System.out.println((char) getlcm(18,12));
}