class Bankaccount {
    



    int balance=0;
    void addban(float amount){
        balance+=amount;

    }
    void getbalance(){
        System.out.println(balance);
    }
    void withdraw(int amount){
        System.out.println(amount);
        balance-=amount;

    }
    class newbankaccount{
         Bankaccount ba=new Bankaccount(); 
    }
}

