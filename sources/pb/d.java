package pb;
/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes3.dex */
public abstract class d {

    /* compiled from: com.google.android.play:app-update@@2.1.0 */
    /* loaded from: classes3.dex */
    public static abstract class a {
        public abstract d a();

        public abstract a b(boolean z10);
    }

    public static d c(int i10) {
        return d(i10).a();
    }

    public static a d(int i10) {
        y yVar = new y();
        yVar.c(i10);
        yVar.b(false);
        return yVar;
    }

    public abstract boolean a();

    public abstract int b();
}
