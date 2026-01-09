package n2;

import android.content.Context;
import android.os.Handler;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.dragselectrecyclerview.Mode;
import com.afollestad.dragselectrecyclerview.R$dimen;
import jk.l;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import xj.e0;
/* compiled from: DragSelectTouchListener.kt */
/* loaded from: classes.dex */
public final class b implements RecyclerView.s {

    /* renamed from: w  reason: collision with root package name */
    public static final a f49022w = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private final Handler f49023a;

    /* renamed from: b  reason: collision with root package name */
    private final RunnableC0638b f49024b;

    /* renamed from: c  reason: collision with root package name */
    private int f49025c;

    /* renamed from: d  reason: collision with root package name */
    private int f49026d;

    /* renamed from: e  reason: collision with root package name */
    private int f49027e;

    /* renamed from: f  reason: collision with root package name */
    private l<? super Boolean, e0> f49028f;

    /* renamed from: g  reason: collision with root package name */
    private Mode f49029g;

    /* renamed from: h  reason: collision with root package name */
    private RecyclerView f49030h;

    /* renamed from: i  reason: collision with root package name */
    private int f49031i;

    /* renamed from: j  reason: collision with root package name */
    private int f49032j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f49033k;

    /* renamed from: l  reason: collision with root package name */
    private int f49034l;

    /* renamed from: m  reason: collision with root package name */
    private int f49035m;

    /* renamed from: n  reason: collision with root package name */
    private int f49036n;

    /* renamed from: o  reason: collision with root package name */
    private int f49037o;

    /* renamed from: p  reason: collision with root package name */
    private int f49038p;

    /* renamed from: q  reason: collision with root package name */
    private int f49039q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f49040r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f49041s;

    /* renamed from: t  reason: collision with root package name */
    private int f49042t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f49043u;

    /* renamed from: v  reason: collision with root package name */
    private final n2.a f49044v;

    /* compiled from: DragSelectTouchListener.kt */
    /* renamed from: n2.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class RunnableC0638b implements Runnable {
        RunnableC0638b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.f49040r) {
                RecyclerView recyclerView = b.this.f49030h;
                if (recyclerView != null) {
                    recyclerView.scrollBy(0, -b.this.f49042t);
                }
                b.this.f49023a.postDelayed(this, 25);
            } else if (b.this.f49041s) {
                RecyclerView recyclerView2 = b.this.f49030h;
                if (recyclerView2 != null) {
                    recyclerView2.scrollBy(0, b.this.f49042t);
                }
                b.this.f49023a.postDelayed(this, 25);
            }
        }
    }

    private b(Context context, n2.a aVar) {
        this.f49044v = aVar;
        this.f49023a = new Handler();
        this.f49024b = new RunnableC0638b();
        this.f49025c = c.a(context, R$dimen.dsrv_defaultHotspotHeight);
        this.f49029g = Mode.RANGE;
        this.f49031i = -1;
    }

    private final void i(boolean z10) {
        String str;
        if (this.f49043u == z10) {
            return;
        }
        a aVar = f49022w;
        if (z10) {
            str = "Auto scrolling is active";
        } else {
            str = "Auto scrolling is inactive";
        }
        aVar.c(str);
        this.f49043u = z10;
        l<? super Boolean, e0> lVar = this.f49028f;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(z10));
        }
    }

    private final void j() {
        this.f49033k = false;
        this.f49040r = false;
        this.f49041s = false;
        this.f49023a.removeCallbacks(this.f49024b);
        i(false);
    }

    private final void k(int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        n2.a aVar = this.f49044v;
        if (i10 == i11) {
            if (i12 > i13) {
                return;
            }
            while (true) {
                if (i12 != i10) {
                    aVar.y(i12, false);
                }
                if (i12 != i13) {
                    i12++;
                } else {
                    return;
                }
            }
        } else if (i11 < i10) {
            if (i11 <= i10) {
                int i16 = i11;
                while (true) {
                    aVar.y(i16, true);
                    if (i16 == i10) {
                        break;
                    }
                    i16++;
                }
            }
            if (i12 > -1 && i12 < i11) {
                while (i12 < i11) {
                    if (i12 != i10) {
                        aVar.y(i12, false);
                    }
                    i12++;
                }
            }
            if (i13 <= -1 || (i15 = i10 + 1) > i13) {
                return;
            }
            while (true) {
                aVar.y(i15, false);
                if (i15 != i13) {
                    i15++;
                } else {
                    return;
                }
            }
        } else {
            if (i10 <= i11) {
                int i17 = i10;
                while (true) {
                    aVar.y(i17, true);
                    if (i17 == i11) {
                        break;
                    }
                    i17++;
                }
            }
            if (i13 > -1 && i13 > i11 && (i14 = i11 + 1) <= i13) {
                while (true) {
                    if (i14 != i10) {
                        aVar.y(i14, false);
                    }
                    if (i14 == i13) {
                        break;
                    }
                    i14++;
                }
            }
            if (i12 > -1) {
                while (i12 < i10) {
                    aVar.y(i12, false);
                    i12++;
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public void a(RecyclerView view, MotionEvent event) {
        r.h(view, "view");
        r.h(event, "event");
        int action = event.getAction();
        int b10 = c.b(view, event);
        float y10 = event.getY();
        if (action != 1) {
            if (action != 2) {
                return;
            }
            if (this.f49025c > -1) {
                if (y10 >= this.f49036n && y10 <= this.f49037o) {
                    this.f49041s = false;
                    if (!this.f49040r) {
                        this.f49040r = true;
                        f49022w.c("Now in TOP hotspot");
                        this.f49023a.removeCallbacks(this.f49024b);
                        this.f49023a.postDelayed(this.f49024b, 25);
                        i(true);
                    }
                    int i10 = this.f49037o;
                    int i11 = this.f49036n;
                    this.f49042t = ((int) ((i10 - i11) - (y10 - i11))) / 2;
                    a aVar = f49022w;
                    aVar.c("Auto scroll velocity = " + this.f49042t);
                } else if (y10 >= this.f49038p && y10 <= this.f49039q) {
                    this.f49040r = false;
                    if (!this.f49041s) {
                        this.f49041s = true;
                        f49022w.c("Now in BOTTOM hotspot");
                        this.f49023a.removeCallbacks(this.f49024b);
                        this.f49023a.postDelayed(this.f49024b, 25);
                        i(true);
                    }
                    int i12 = this.f49039q;
                    this.f49042t = ((int) ((y10 + i12) - (this.f49038p + i12))) / 2;
                    a aVar2 = f49022w;
                    aVar2.c("Auto scroll velocity = " + this.f49042t);
                } else if (this.f49040r || this.f49041s) {
                    f49022w.c("Left the hotspot");
                    this.f49023a.removeCallbacks(this.f49024b);
                    i(false);
                    this.f49040r = false;
                    this.f49041s = false;
                }
            }
            Mode mode = this.f49029g;
            if (mode == Mode.PATH && b10 != -1) {
                if (this.f49031i == b10) {
                    return;
                }
                this.f49031i = b10;
                n2.a aVar3 = this.f49044v;
                aVar3.y(b10, !aVar3.q(b10));
                return;
            } else if (mode == Mode.RANGE && b10 != -1 && this.f49031i != b10) {
                this.f49031i = b10;
                if (this.f49034l == -1) {
                    this.f49034l = b10;
                }
                if (this.f49035m == -1) {
                    this.f49035m = b10;
                }
                if (b10 > this.f49035m) {
                    this.f49035m = b10;
                }
                if (b10 < this.f49034l) {
                    this.f49034l = b10;
                }
                k(this.f49032j, b10, this.f49034l, this.f49035m);
                int i13 = this.f49032j;
                int i14 = this.f49031i;
                if (i13 == i14) {
                    this.f49034l = i14;
                    this.f49035m = i14;
                    return;
                }
                return;
            } else {
                return;
            }
        }
        j();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public boolean c(RecyclerView view, MotionEvent event) {
        boolean z10;
        boolean z11;
        r.h(view, "view");
        r.h(event, "event");
        RecyclerView.Adapter adapter = view.getAdapter();
        if (adapter != null) {
            z10 = c.c(adapter);
        } else {
            z10 = true;
        }
        if (this.f49033k && !z10) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            this.f49030h = view;
            a aVar = f49022w;
            aVar.c("RecyclerView height = " + view.getMeasuredHeight());
            int i10 = this.f49025c;
            if (i10 > -1) {
                int i11 = this.f49026d;
                this.f49036n = i11;
                this.f49037o = i11 + i10;
                this.f49038p = (view.getMeasuredHeight() - this.f49025c) - this.f49027e;
                this.f49039q = view.getMeasuredHeight() - this.f49027e;
                aVar.c("Hotspot top bound = " + this.f49036n + " to " + this.f49037o);
                aVar.c("Hotspot bottom bound = " + this.f49038p + " to " + this.f49039q);
            }
        }
        if (z11 && event.getAction() == 1) {
            j();
        }
        return z11;
    }

    public final boolean l(boolean z10, int i10) {
        if (z10 && this.f49033k) {
            f49022w.c("Drag selection is already active.");
            return false;
        }
        this.f49031i = -1;
        this.f49034l = -1;
        this.f49035m = -1;
        this.f49023a.removeCallbacks(this.f49024b);
        i(false);
        this.f49040r = false;
        this.f49041s = false;
        if (!z10) {
            this.f49032j = -1;
            return false;
        } else if (!this.f49044v.d(i10)) {
            this.f49033k = false;
            this.f49032j = -1;
            a aVar = f49022w;
            aVar.c("Index " + i10 + " is not selectable.");
            return false;
        } else {
            this.f49044v.y(i10, true);
            this.f49033k = z10;
            this.f49032j = i10;
            this.f49031i = i10;
            a aVar2 = f49022w;
            aVar2.c("Drag selection initialized, starting at index " + i10 + '.');
            return true;
        }
    }

    public final void m(Mode mode) {
        r.h(mode, "mode");
        this.f49029g = mode;
        l(false, -1);
    }

    public /* synthetic */ b(Context context, n2.a aVar, j jVar) {
        this(context, aVar);
    }

    /* compiled from: DragSelectTouchListener.kt */
    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(j jVar) {
            this();
        }

        public final b b(Context context, n2.a receiver, l<? super b, e0> lVar) {
            r.h(context, "context");
            r.h(receiver, "receiver");
            b bVar = new b(context, receiver, null);
            if (lVar != null) {
                lVar.invoke(bVar);
            }
            return bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void c(String str) {
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public void e(boolean z10) {
    }
}
