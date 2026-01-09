package androidx.constraintlayout.core.parser;
/* loaded from: classes.dex */
public class CLParsingException extends Exception {

    /* renamed from: a  reason: collision with root package name */
    private final String f3790a;

    /* renamed from: b  reason: collision with root package name */
    private final int f3791b;

    /* renamed from: c  reason: collision with root package name */
    private final String f3792c;

    public String a() {
        return this.f3790a + " (" + this.f3792c + " at line " + this.f3791b + ")";
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "CLParsingException (" + hashCode() + ") : " + a();
    }
}
