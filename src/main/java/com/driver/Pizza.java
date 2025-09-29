package com.driver;

public class Pizza {

    private boolean isCheeseAdded;
    private boolean isToppingsAdded;
    private boolean isTakeawayAdded;
    private boolean isBillGenerated;
    private int price;
    private int basePrice=0;
    private int toppingPrice;
    private Boolean isVeg;
    private String bill;

    public Pizza(Boolean isVeg){
        this.isVeg = isVeg;
        this.basePrice = isVeg ? 300 : 400; // Set base price correctly
        this.price = this.basePrice;
    }

    public int getPrice(){
        return this.price;
    }

    public void addExtraCheese(){
        // your code goes here
        if(!this.isCheeseAdded){
            this.price+=80;
            isCheeseAdded=true;
        }

    }

    public void addExtraToppings(){
        // your code goes here
        this.toppingPrice=(this.isVeg)?70:120;
        if(!this.isToppingsAdded){
            this.price+=this.toppingPrice;
            isToppingsAdded=true;
        }


    }

    public void addTakeaway(){
        // your code goes here
        if(!this.isTakeawayAdded){
            this.price+=20;
            this.isTakeawayAdded=true;
        }
    }

    public String getBill(){
        // your code goes here
        StringBuilder ss=new StringBuilder();
        if(!this.isBillGenerated){
            ss.append("Base Price Of The Pizza: ").append(this.basePrice).append("\n");
            if(this.isCheeseAdded) {
                ss.append("Extra Cheese Added: ").append(80).append("\n");
            }
            if(this.isToppingsAdded) {
                ss.append("Extra Toppings Added: ").append(this.toppingPrice).append("\n");
            }
            if(this.isTakeawayAdded) {
                ss.append("Paperbag Added: ").append(20).append("\n");
            }
            ss.append("Total Price: ").append(this.getPrice());
            this.isBillGenerated=true;
            this.bill=ss.toString();
        }
        return this.bill;
    }
}
