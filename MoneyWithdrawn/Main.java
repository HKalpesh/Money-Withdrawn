public class Main{
    public static void main(String [] args){
        Withdraw wd=new Withdraw(10000);
        Member a=new Member(wd,"kalpesh",3000);
        Member d=new Member(wd,"adi",0);
        Member b=new Member(wd,"pranav",5000);
        Member c=new Member(wd,"soham",3000);

        Thread g=new Thread(a);
        Thread h=new Thread(d);
        Thread e=new Thread(b);
        Thread f=new Thread(c);

        g.start();
        e.start();
        f.start();
        h.start();
    }
}