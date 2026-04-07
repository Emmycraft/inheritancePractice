package org.example.FieldChecker;

public class Field {
    private int tonerLevel;
    private int pagePrinted;
    private boolean duplex;

    //adding and over loaded constructor
    public Field (int pagesPrinted){
        this(10,pagesPrinted,true);
    }
    //adding the constructor

    public Field(int tonerLevel, int pagesPrint, boolean duplex) {
        this.tonerLevel = tonerLevel;
        pagePrinted = pagesPrint;
        this.duplex = duplex;
    }
public int addToner(int tonerAmount){
        if(tonerLevel<=100 && tonerLevel>0){
            int actualTonerLevel = tonerAmount + tonerLevel;
            return actualTonerLevel;
        }
        return -1;

}

public int printPages(int pages){
        int totalPage=pagePrinted+pages;
if(duplex){
    System.out.println(" it's a duplex printer");

    return totalPage;
}
System.out.println("it's not a duplex printed");
return totalPage;
}
}
