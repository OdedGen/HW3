package il.ac.tau.cs.software1.riddle.b;

/**
 * Question 8: complete the code of printA, printA2 and printA3,
 * without changing B and C.
 */
public class A {

	private B b;

	public A(B b) {
		this.b = b;
	}

	public static void printA(B b) {
		var originalOut = System.out;
		var buffer = new java.io.ByteArrayOutputStream();
		try{ 
			System.setOut(new java.io.PrintStream(buffer));
			b.methodA();}
			finally{
				System.setOut(originalOut);
			}
			String[] lines = buffer.toString().split("\\R");
if (lines.length > 0) {
    System.out.println(lines[0]);
}

	}

	public void printA2() {
		B.foo(b); 
	}

	public static void printA3(A a) {

	a.b.methodB(a.b);}
	
}

