public class Member implements Runnable {
    private final Withdraw withdraw;
    private final String name;
    private final int amount;

    public Member( Withdraw withdraw, String name,int amount) {
        this.amount = amount;
        this.name = name;
        this.withdraw = withdraw;
    }
    @Override
    public void run(){
        withdraw.withDrawMoney(name,amount);
    }
    
}