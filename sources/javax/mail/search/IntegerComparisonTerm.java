package javax.mail.search;
/* loaded from: classes5.dex */
public abstract class IntegerComparisonTerm extends ComparisonTerm {
    private static final long serialVersionUID = -6963571240154302484L;
    protected int number;

    /* JADX INFO: Access modifiers changed from: protected */
    public IntegerComparisonTerm(int i10, int i11) {
        this.comparison = i10;
        this.number = i11;
    }

    @Override // javax.mail.search.ComparisonTerm
    public boolean equals(Object obj) {
        if (!(obj instanceof IntegerComparisonTerm) || ((IntegerComparisonTerm) obj).number != this.number || !super.equals(obj)) {
            return false;
        }
        return true;
    }

    public int getComparison() {
        return this.comparison;
    }

    public int getNumber() {
        return this.number;
    }

    @Override // javax.mail.search.ComparisonTerm
    public int hashCode() {
        return this.number + super.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean match(int i10) {
        switch (this.comparison) {
            case 1:
                if (i10 <= this.number) {
                    return true;
                }
                return false;
            case 2:
                if (i10 < this.number) {
                    return true;
                }
                return false;
            case 3:
                if (i10 == this.number) {
                    return true;
                }
                return false;
            case 4:
                if (i10 != this.number) {
                    return true;
                }
                return false;
            case 5:
                if (i10 > this.number) {
                    return true;
                }
                return false;
            case 6:
                if (i10 >= this.number) {
                    return true;
                }
                return false;
            default:
                return false;
        }
    }
}
