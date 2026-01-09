package javax.mail.search;
/* loaded from: classes5.dex */
public abstract class StringTerm extends SearchTerm {
    private static final long serialVersionUID = 1274042129007696269L;
    protected boolean ignoreCase;
    protected String pattern;

    /* JADX INFO: Access modifiers changed from: protected */
    public StringTerm(String str) {
        this.pattern = str;
        this.ignoreCase = true;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof StringTerm)) {
            return false;
        }
        StringTerm stringTerm = (StringTerm) obj;
        if (this.ignoreCase) {
            if (!stringTerm.pattern.equalsIgnoreCase(this.pattern) || stringTerm.ignoreCase != this.ignoreCase) {
                return false;
            }
            return true;
        } else if (!stringTerm.pattern.equals(this.pattern) || stringTerm.ignoreCase != this.ignoreCase) {
            return false;
        } else {
            return true;
        }
    }

    public boolean getIgnoreCase() {
        return this.ignoreCase;
    }

    public String getPattern() {
        return this.pattern;
    }

    public int hashCode() {
        if (this.ignoreCase) {
            return this.pattern.hashCode();
        }
        return ~this.pattern.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean match(String str) {
        int length = str.length() - this.pattern.length();
        for (int i10 = 0; i10 <= length; i10++) {
            boolean z10 = this.ignoreCase;
            String str2 = this.pattern;
            if (str.regionMatches(z10, i10, str2, 0, str2.length())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public StringTerm(String str, boolean z10) {
        this.pattern = str;
        this.ignoreCase = z10;
    }
}
