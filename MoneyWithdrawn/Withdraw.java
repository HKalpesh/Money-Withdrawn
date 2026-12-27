public class Withdraw{
    private int withdrawAmount;

    public Withdraw(int withdrawAmount) {
        this.withdrawAmount = withdrawAmount;
    }
    
    public synchronized  void withDrawMoney(String name ,int requestedAmount){
        if (requestedAmount<=0) {
            System.out.println(name+"-> the amount you are trying to withdraw is invalid");
            return;
        }
        if(requestedAmount<=withdrawAmount ){
            withdrawAmount=withdrawAmount-requestedAmount;
            System.out.println(name+" has withdrawn amount is :"+requestedAmount+"\nthe balance remained is: "+withdrawAmount);
        }
        else{
            System.out.println("no sufficient balance for "+name+" to withdraw amount is :"+requestedAmount+"\nthe balance remained is: "+withdrawAmount);
        }
    }
    

}