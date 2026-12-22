package VariablesDSA;

public class Calculator {
	//method name is same but no of parameter are different
	public void addition(int a,int b,int c) {
		System.out.println("sum of three ints:"+(a+b+c));
	}
	public void addition(int a , int b) {
		System.out.println("sum of two ints:"+(a+b));
	}
	//method name is same but different parameters
	public void addition(float a,int b) {
		System.out.println("sum of float,int:"+(a+b));
	}
	public void addition(float a,float b) {
		System.out.println("sum of float:"+(a+b));
	}
	public static void main(String[]args) {
		Calculator c1=new Calculator();
		c1.addition(20.0f, 30);
	}
}
