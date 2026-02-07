class Calculator {

    public static void main(String[] args) {
		
		//1st quiz (3 ∗4+5∗7)2
		int n1=3,n2=4,n3=5,n4=7,n5=2,n6=8;
		
		System.out.println("Answer is -:"+square(add(multiply(3,4),multiply(5,7))));
		
		//2nd quiz (4 +7)2 +(8+3)2
		
		System.out.println("Answer is -:"+add(square(add(4,7)),square(add(8,3))));
		
	}
	
	public static int add(int num1 , int num2){
		int sum;
		return sum = num1 + num2;
		
	}
	
	public static int multiply(int num1 , int num2){
		int multiplyres;
		return multiplyres = num1 * num2;
	} 
	
	public static int square(int num){
		int squareres;
		
		return squareres = num * num;
	}	
}