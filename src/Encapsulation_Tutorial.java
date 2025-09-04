public class Encapsulation_Tutorial {
    private int age = 30;//Data Hiding

    public void setAge(int age1) {//setter method
        age = age1;
    }

    public int getAge() {//getter method
        return age;
    }

    public static void main(String[] args) {
        System.out.println("-------Encapsulation Tutorial------------");
        Encapsulation_Tutorial encapsulationTutorial = new Encapsulation_Tutorial();
        encapsulationTutorial.setAge(101);
        int a = encapsulationTutorial.getAge();
        System.out.println("Value of Age: " + a);
    }
}


//Encapsulation: the mechanism in which the data(variables ) and method are wrapper in single unit.
//There are 2 steps to achieve Encapsulation
//1) variables must be private
//2)make getter and setter methods to update the variables data