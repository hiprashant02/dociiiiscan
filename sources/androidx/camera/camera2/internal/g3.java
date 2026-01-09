package androidx.camera.camera2.internal;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.util.Size;
import android.view.Display;
import com.ironsource.b9;
import com.vungle.ads.internal.protos.Sdk$SDKError;
/* compiled from: DisplayInfoManager.java */
/* loaded from: classes.dex */
public class g3 {

    /* renamed from: e  reason: collision with root package name */
    private static final Size f2273e = new Size(1920, 1080);

    /* renamed from: f  reason: collision with root package name */
    private static final Size f2274f = new Size(Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE, 240);

    /* renamed from: g  reason: collision with root package name */
    private static final Size f2275g = new Size(640, 480);

    /* renamed from: h  reason: collision with root package name */
    private static final Object f2276h = new Object();

    /* renamed from: i  reason: collision with root package name */
    private static volatile g3 f2277i;

    /* renamed from: a  reason: collision with root package name */
    private final DisplayManager f2278a;

    /* renamed from: b  reason: collision with root package name */
    private volatile Size f2279b = null;

    /* renamed from: c  reason: collision with root package name */
    private final t.l f2280c = new t.l();

    /* renamed from: d  reason: collision with root package name */
    private final t.d f2281d = new t.d();

    private g3(Context context) {
        this.f2278a = (DisplayManager) context.getSystemService(b9.h.f23614d);
    }

    private Size a() {
        Size b10 = b();
        int width = b10.getWidth() * b10.getHeight();
        Size size = f2273e;
        if (width > size.getWidth() * size.getHeight()) {
            b10 = size;
        }
        return this.f2280c.a(b10);
    }

    private Size b() {
        Point point = new Point();
        d(false).getRealSize(point);
        Size size = new Size(point.x, point.y);
        if (e0.c.c(size, f2274f) && (size = this.f2281d.a()) == null) {
            size = f2275g;
        }
        if (size.getHeight() > size.getWidth()) {
            return new Size(size.getHeight(), size.getWidth());
        }
        return size;
    }

    public static g3 c(Context context) {
        if (f2277i == null) {
            synchronized (f2276h) {
                if (f2277i == null) {
                    f2277i = new g3(context);
                }
            }
        }
        return f2277i;
    }

    private Display e(Display[] displayArr, boolean z10) {
        Display display = null;
        int i10 = -1;
        for (Display display2 : displayArr) {
            if (!z10 || display2.getState() != 1) {
                Point point = new Point();
                display2.getRealSize(point);
                int i11 = point.x;
                int i12 = point.y;
                if (i11 * i12 > i10) {
                    display = display2;
                    i10 = i11 * i12;
                }
            }
        }
        return display;
    }

    public Display d(boolean z10) {
        Display[] displays = this.f2278a.getDisplays();
        if (displays.length == 1) {
            return displays[0];
        }
        Display e10 = e(displays, z10);
        if (e10 == null && z10) {
            e10 = e(displays, false);
        }
        if (e10 != null) {
            return e10;
        }
        throw new IllegalArgumentException("No display can be found from the input display manager!");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Size f() {
        if (this.f2279b != null) {
            return this.f2279b;
        }
        this.f2279b = a();
        return this.f2279b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g() {
        this.f2279b = a();
    }
}
