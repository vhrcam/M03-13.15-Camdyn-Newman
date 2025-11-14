import java.math.BigInteger;

public class Rational extends Number implements Comparable<Rational> {

    private BigInteger numerator = BigInteger.ZERO;
    private BigInteger denominator = BigInteger.ONE;

    /** Construct default Rational(0,1) */
    public Rational() {
        this(BigInteger.ZERO, BigInteger.ONE);
    }

    /** Construct a rational with specified numerator and denominator */
    public Rational(BigInteger numerator, BigInteger denominator) {
        if (denominator.equals(BigInteger.ZERO))
            throw new ArithmeticException("Denominator cannot be zero.");

        // Reduce the fraction
        BigInteger gcd = numerator.gcd(denominator);

        // Simplify and normalize sign
        this.numerator = numerator.divide(gcd);
        this.denominator = denominator.divide(gcd);

        if (this.denominator.compareTo(BigInteger.ZERO) < 0) {
            this.numerator = this.numerator.negate();
            this.denominator = this.denominator.negate();
        }
    }

    public BigInteger getNumerator() {
        return numerator;
    }

    public BigInteger getDenominator() {
        return denominator;
    }

    /** Add */
    public Rational add(Rational second) {
        BigInteger n = numerator.multiply(second.denominator)
                .add(denominator.multiply(second.numerator));
        BigInteger d = denominator.multiply(second.denominator);
        return new Rational(n, d);
    }

    /** Subtract */
    public Rational subtract(Rational second) {
        BigInteger n = numerator.multiply(second.denominator)
                .subtract(denominator.multiply(second.numerator));
        BigInteger d = denominator.multiply(second.denominator);
        return new Rational(n, d);
    }

    /** Multiply */
    public Rational multiply(Rational second) {
        BigInteger n = numerator.multiply(second.numerator);
        BigInteger d = denominator.multiply(second.denominator);
        return new Rational(n, d);
    }

    /** Divide */
    public Rational divide(Rational second) {
        if (second.numerator.equals(BigInteger.ZERO))
            throw new ArithmeticException("Divide by zero");

        BigInteger n = numerator.multiply(second.denominator);
        BigInteger d = denominator.multiply(second.numerator);
        return new Rational(n, d);
    }

    /** String form */
    @Override
    public String toString() {
        if (denominator.equals(BigInteger.ONE))
            return numerator + "";
        return numerator + "/" + denominator;
    }

    @Override
    public int compareTo(Rational o) {
        BigInteger lhs = numerator.multiply(o.denominator);
        BigInteger rhs = denominator.multiply(o.numerator);
        return lhs.compareTo(rhs);
    }

    /** Implement abstract methods from Number */
    @Override
    public int intValue() {
        return (int) doubleValue();  // Fixed: explicit cast from double to int
    }

    @Override
    public long longValue() {
        return (long) doubleValue();
    }

    @Override
    public float floatValue() {
        return (float) doubleValue();
    }

    @Override
    public double doubleValue() {
        return numerator.doubleValue() / denominator.doubleValue();
    }
}
