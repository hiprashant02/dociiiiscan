package javax.mail.search;

import javax.mail.Message;
/* loaded from: classes5.dex */
public final class AndTerm extends SearchTerm {
    private static final long serialVersionUID = -3583274505380989582L;
    protected SearchTerm[] terms;

    public AndTerm(SearchTerm searchTerm, SearchTerm searchTerm2) {
        this.terms = r0;
        SearchTerm[] searchTermArr = {searchTerm, searchTerm2};
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AndTerm)) {
            return false;
        }
        AndTerm andTerm = (AndTerm) obj;
        if (andTerm.terms.length != this.terms.length) {
            return false;
        }
        int i10 = 0;
        while (true) {
            SearchTerm[] searchTermArr = this.terms;
            if (i10 >= searchTermArr.length) {
                return true;
            }
            if (!searchTermArr[i10].equals(andTerm.terms[i10])) {
                return false;
            }
            i10++;
        }
    }

    public SearchTerm[] getTerms() {
        return (SearchTerm[]) this.terms.clone();
    }

    public int hashCode() {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            SearchTerm[] searchTermArr = this.terms;
            if (i10 >= searchTermArr.length) {
                return i11;
            }
            i11 += searchTermArr[i10].hashCode();
            i10++;
        }
    }

    @Override // javax.mail.search.SearchTerm
    public boolean match(Message message) {
        int i10 = 0;
        while (true) {
            SearchTerm[] searchTermArr = this.terms;
            if (i10 >= searchTermArr.length) {
                return true;
            }
            if (!searchTermArr[i10].match(message)) {
                return false;
            }
            i10++;
        }
    }

    public AndTerm(SearchTerm[] searchTermArr) {
        this.terms = new SearchTerm[searchTermArr.length];
        for (int i10 = 0; i10 < searchTermArr.length; i10++) {
            this.terms[i10] = searchTermArr[i10];
        }
    }
}
