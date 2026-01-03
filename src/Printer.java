public class Printer <dataType>{
    dataType thingToPrint;
    public Printer(dataType thingToPrint){
        this.thingToPrint = thingToPrint;
    }
    public dataType getThingToPrint(){
        return thingToPrint;
    }
    public static void main(String[] args){
        Printer<Double> print = new Printer<Double>(32.2);
        Printer<String> printStr = new Printer<>("hello world");
        Double itemToPrint = print.getThingToPrint();
        System.out.println(itemToPrint.toString() + printStr.getThingToPrint());
    }
}
