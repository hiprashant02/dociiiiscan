package xc;
/* compiled from: ApiUtil.java */
/* loaded from: classes2.dex */
public class a {
    public static AssertionError a(String str, Throwable th2) {
        AssertionError assertionError = new AssertionError(str);
        assertionError.initCause(th2);
        return assertionError;
    }
}
