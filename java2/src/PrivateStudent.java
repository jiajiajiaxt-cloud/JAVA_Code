

public class PrivateStudent {
    public String name;
    public String gender;

    private double height;
    private double weight;//只在当前类进行访问

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public static void main(String[] args) {


    }
    //
//    public void setName(String name){
//        this.name = name;
//    }
//    public void setHeight(double height){
//        this.height = height;
//    }
//
//    public void setWeight(double weight){
//        this.weight = weight;
//    }

}
