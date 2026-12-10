package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

private int degree;
private double[] polynomial;
	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		this.degree = 0;
		this.polynomial = new double[1];
		polynomial[0] = 0;

	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		int deg = 0;
    for (int i = coefficients.length - 1; i >= 0; i--) {
        if (coefficients[i] != 0) {
            deg = i;
            break;
        }
    }
		this.degree = deg ;
		this.polynomial = new double[deg+1];
		for(int i = 0; i<=deg; i++){
			this.polynomial[i] = coefficients[i];
		}
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		return this.degree;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if (n> this.degree){
			return 0;
		}
		return this.polynomial[n];
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {

		if (n> degree){
			if(c ==0 ){
				return;
			}
			double[] newPoly =  new double[n+1];
			for(int i= 0; i<= degree; i++){
				newPoly[i] = polynomial[i];
			}
			newPoly[n] = c;
			polynomial = newPoly;
			degree = n;
		}
		else if (n == degree){
			if(c!=0){
				polynomial[n]=c;
				return;
			}
			else{
				if(n==0){
					degree = 0;
					polynomial[0] = 0;
					return;

				}
			
			for (int i=n-1; i>=0; i--){
				if ( polynomial[i] == 0){
					continue;
				}
				else{
					degree = i;}
			double[] coeffs =  new double[degree +1];	
				for(int k= 0; k<= degree; k++){
					coeffs[k] = polynomial[k];
				}
				polynomial = coeffs;
				return;
			}
			degree = 0;
			polynomial = new double[]{0};
			return;
		}}
			if(n<degree){
				polynomial[n] = c;
		}}
		
	

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int newDeg = Math.max(this.degree, polynomial.degree);
		int minDeg = Math.min(this.degree, polynomial.degree);
		boolean bigger = this.degree >= polynomial.degree;
		double[] newPol = new double[newDeg+1];
		for(int i = 0; i<=minDeg;i++){
			newPol[i] = this.polynomial[i] + polynomial.polynomial[i];
		}
		if(bigger){
			for(int i = minDeg+1; i<= newDeg; i++)
			{newPol[i] = this.polynomial[i];}
		}
		else{
			for(int i = minDeg+1; i<=newDeg; i++){
				newPol[i] = polynomial.polynomial[i];
			}
		}
		return new Polynomial(newPol);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		if (a == 0){
			return new Polynomial();
		}
		double[] newPol = new double[degree+1];
		for(int i=0; i<=degree; i++){
			newPol[i] = a * polynomial[i];
		}
		return new Polynomial(newPol);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double sum = 0;
		for(int i=0; i<=degree; i++){
			sum = sum + polynomial[i]*Math.pow(x,i);
		}
		return sum;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		if(degree ==0 ){
			return new Polynomial();
		}
		double derivative[] = new double[degree];
		for(int i = 0; i<degree; i++){
			derivative[i] = (i+1)*polynomial[i+1];
		}
		return new Polynomial(derivative);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial derivative = this.getFirstDerivation();
		if (derivative.computePolynomial(x) == 0){
			if(derivative.getFirstDerivation().computePolynomial(x) !=0){
				return true;
			}
		}
		return false;
	}
}
