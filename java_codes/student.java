package java_codes;

public class student {
    String name;
    int age;
    int weight;

    // constructor
    // student(String n, int a, int w){
    // this.name = n;
    // this.age = a;
    // this.weight = w;
    // }

    // function
    void introduceSelf() {
        System.out.println("My name is " + this.name);
    }

}

    public static void main(String[] args) {
        student s1 = new student();
        s1.name = "Bikash";
        s1.age = 20;
        s1.weight = 68;
        s1.introduceSelf();
    }
}
