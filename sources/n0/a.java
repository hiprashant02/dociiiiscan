package n0;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
/* compiled from: ZoomGestureDetector.kt */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: k  reason: collision with root package name */
    public static final C0635a f48993k = new C0635a(null);

    /* renamed from: a  reason: collision with root package name */
    private final Context f48994a;

    /* renamed from: b  reason: collision with root package name */
    private final int f48995b;

    /* renamed from: c  reason: collision with root package name */
    private final int f48996c;

    /* renamed from: d  reason: collision with root package name */
    private final b f48997d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f48998e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f48999f;

    /* renamed from: g  reason: collision with root package name */
    private float f49000g;

    /* renamed from: h  reason: collision with root package name */
    private float f49001h;

    /* renamed from: i  reason: collision with root package name */
    private int f49002i;

    /* renamed from: j  reason: collision with root package name */
    private GestureDetector f49003j;

    /* compiled from: ZoomGestureDetector.kt */
    /* renamed from: n0.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0635a {
        private C0635a() {
        }

        public /* synthetic */ C0635a(j jVar) {
            this();
        }
    }

    /* compiled from: ZoomGestureDetector.kt */
    /* loaded from: classes.dex */
    public interface b {
    }

    /* compiled from: ZoomGestureDetector.kt */
    /* loaded from: classes.dex */
    public static final class c extends GestureDetector.SimpleOnGestureListener {
        c() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent e10) {
            r.g(e10, "e");
            a.this.f49000g = e10.getX();
            a.this.f49001h = e10.getY();
            a.this.f49002i = 1;
            return true;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(Context context, b listener) {
        this(context, 0, 0, listener, 6, null);
        r.g(context, "context");
        r.g(listener, "listener");
    }

    public a(Context context, int i10, int i11, b listener) {
        r.g(context, "context");
        r.g(listener, "listener");
        this.f48994a = context;
        this.f48995b = i10;
        this.f48996c = i11;
        this.f48997d = listener;
        this.f48998e = true;
        this.f48999f = true;
        this.f49003j = new GestureDetector(context, new c());
    }

    public /* synthetic */ a(Context context, int i10, int i11, b bVar, int i12, j jVar) {
        this(context, (i12 & 2) != 0 ? ViewConfiguration.get(context).getScaledTouchSlop() * 2 : i10, (i12 & 4) != 0 ? 0 : i11, bVar);
    }
}
