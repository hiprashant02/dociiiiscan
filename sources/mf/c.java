package mf;
/* compiled from: IVGenerator.java */
/* loaded from: classes4.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private static b f48871a = new b();

    static {
        f48871a.e((System.currentTimeMillis() + "+" + Runtime.getRuntime().freeMemory()).getBytes());
    }

    public static byte[] a() {
        return b(16);
    }

    public static byte[] b(int i10) {
        byte[] bArr = new byte[i10];
        synchronized (f48871a) {
            f48871a.a(bArr);
        }
        return bArr;
    }
}
