package yo;

import java.security.AccessController;
import java.security.PrivilegedAction;
/* compiled from: Strings.java */
/* loaded from: classes5.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static String f55440a;

    /* compiled from: Strings.java */
    /* renamed from: yo.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    static class C0758a implements PrivilegedAction<String> {
        C0758a() {
        }

        @Override // java.security.PrivilegedAction
        /* renamed from: a */
        public String run() {
            return System.getProperty("line.separator");
        }
    }

    static {
        try {
            try {
                f55440a = (String) AccessController.doPrivileged(new C0758a());
            } catch (Exception unused) {
                f55440a = String.format("%n", new Object[0]);
            }
        } catch (Exception unused2) {
            f55440a = "\n";
        }
    }

    public static byte[] a(String str) {
        int length = str.length();
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 != length; i10++) {
            bArr[i10] = (byte) str.charAt(i10);
        }
        return bArr;
    }
}
