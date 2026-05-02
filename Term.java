public class Term {
    int coeff;
    int exp;

    public Term(int coeff, int exp) {
        this.coeff = coeff;
        this.exp = exp;
    }

    @Override
    public String toString() {
        if (exp == 0) return "" + coeff;
        if (exp == 1) return coeff + "x";
        return coeff + "x^" + exp;
    }
}

