package com.driver;

public class Pizza {

    private boolean isCheeseAdded;
    private boolean isToppingsAdded;
    private boolean isTakeawayAdded;
    private boolean isBillGenerated;
    private int toppingPrice=0;
    private int basePrice=0;
    private int isCheeseTopping=0;
    private int PaperBag=0;

    private int price;
    private Boolean isVeg;
    private String bill;

    public Pizza(Boolean isVeg){
        this.isVeg = isVeg;
        // your code goes here
        this.price=isVeg?300:400;
        this.basePrice+=this.price;
    }

    public int getPrice(){
        return this.price;
    }

    public void addExtraCheese(){
        // your code goes here
        if(!this.isCheeseAdded){
            this.isCheeseTopping=80;
            this.price+=this.isCheeseTopping;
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
            this.PaperBag=20;
            this.price+=this.PaperBag;
            this.isTakeawayAdded=true;
        }
    }

    public String getBill(){
        // your code goes here
        StringBuilder ss=new StringBuilder();
        if(!this.isBillGenerated){
            ss.append("Base Price Of The Pizza: ").append(this.basePrice).append("\n");
            ss.append("Extra Cheese Added: ").append(this.isCheeseTopping).append("\n");
            ss.append("Extra Toppings Added: ").append(this.toppingPrice).append("\n");
            ss.append("Paperbag Added: ").append(this.PaperBag).append("\n");
            ss.append("Total Price: ").append(this.getPrice());
        }
        this.bill=ss.toString();
        return this.bill;
    }
}
