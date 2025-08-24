package ooops_cancept;

class Test1 {
	  int i;
	}

class Demo {
    int num;
    Demo() {
        this(100);
        System.out.println("Default Constructor");
    }
    Demo(int n) {
        num = n;
        System.out.println("Parameterized Constructor");
    }
}

class Animal {
    void makeSound() {
        System.out.println("Animal makes a sound");
    }
}
class Dog extends Animal {
    void makeSound() {
        System.out.println("Dog barks");
    }
}

class Test {
    int x;
    Test() {
        x = 10;
    }
}

public class AbstractClass1  {

	public void method() {
		System.out.println("jdkjdfhj");
	}
	public static void main(String[] args) {
		//Parent9 p= new AbstractClass1();
		
		Animal a =  new Dog();
		a.makeSound();
		
		//p.show();
	//	p.method();
		
		int a5 = 7;
		double b = 2;
		System.out.println(a5 / b);
		
		Test obj = new Test();
        System.out.println(obj.x);
        
        Demo obj1 = new Demo();
        
        Test1 t = new Test1(); 
        System.out.println(t.i);

	}

	

}
