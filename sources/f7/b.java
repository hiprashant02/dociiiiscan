package f7;

import android.graphics.Rect;
/* compiled from: RectRecycler.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static final Rect[] f42539a = new Rect[80];

    private static synchronized Rect a() {
        synchronized (b.class) {
            synchronized (f42539a) {
                for (int i10 = 0; i10 < 80; i10++) {
                    Rect[] rectArr = f42539a;
                    Rect rect = rectArr[i10];
                    if (rect != null) {
                        rectArr[i10] = null;
                        return rect;
                    }
                }
                return new Rect();
            }
        }
    }

    public static Rect b() {
        Rect a10 = a();
        a10.set(0, 0, 0, 0);
        return a10;
    }

    public static Rect c(int i10, int i11, int i12, int i13) {
        Rect a10 = a();
        a10.set(i10, i11, i12, i13);
        return a10;
    }

    public static synchronized void d(Rect rect) {
        synchronized (b.class) {
            synchronized (f42539a) {
                for (int i10 = 0; i10 < 80; i10++) {
                    Rect[] rectArr = f42539a;
                    if (rectArr[i10] == null) {
                        rectArr[i10] = rect;
                        return;
                    }
                }
            }
        }
    }
}
