package codingal.SecondSetOfClasses.classSeven;

class project {
    int first = 10;
    int second = 5;
    int answer;

    void add(){
        answer = first + second;
        System.out.println("Addition: " + answer);
    }

    void subtract(){
        answer = first - second;
        System.out.println("Subtraction: " + answer);

    }

    void multiply(){
        answer = first * second;
        System.out.println("Multiplication: " + answer);

    }

    void divide(){
        answer = first / second;
        System.out.println("Division: " + answer);
    }
}
class Main{
    public static void main(String[] args) {
        
    project obj = new project();
    obj.add();
    obj.subtract();
    obj.multiply();
    obj.divide();
    }
}
