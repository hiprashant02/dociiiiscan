package hg;

import android.content.Context;
import android.content.res.Resources;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.core.view.g1;
import androidx.core.view.u0;
import androidx.core.widget.m;
import androidx.recyclerview.widget.RecyclerView;
/* compiled from: DragSelectTouchListener.java */
/* loaded from: classes4.dex */
public class a implements RecyclerView.s {

    /* renamed from: a  reason: collision with root package name */
    private boolean f44511a;

    /* renamed from: b  reason: collision with root package name */
    private int f44512b;

    /* renamed from: c  reason: collision with root package name */
    private int f44513c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f44514d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f44515e;

    /* renamed from: f  reason: collision with root package name */
    private int f44516f;

    /* renamed from: g  reason: collision with root package name */
    private float f44517g;

    /* renamed from: h  reason: collision with root package name */
    private float f44518h;

    /* renamed from: i  reason: collision with root package name */
    private float f44519i;

    /* renamed from: j  reason: collision with root package name */
    private int f44520j;

    /* renamed from: k  reason: collision with root package name */
    private int f44521k;

    /* renamed from: l  reason: collision with root package name */
    private c f44522l;

    /* renamed from: m  reason: collision with root package name */
    private RecyclerView f44523m;

    /* renamed from: n  reason: collision with root package name */
    private m f44524n;

    /* renamed from: p  reason: collision with root package name */
    private int f44526p;

    /* renamed from: q  reason: collision with root package name */
    private int f44527q;

    /* renamed from: r  reason: collision with root package name */
    private int f44528r;

    /* renamed from: s  reason: collision with root package name */
    private int f44529s;

    /* renamed from: o  reason: collision with root package name */
    private Runnable f44525o = new RunnableC0566a();

    /* renamed from: t  reason: collision with root package name */
    private int f44530t = 16;

    /* renamed from: u  reason: collision with root package name */
    private int f44531u = (int) (Resources.getSystem().getDisplayMetrics().density * 56.0f);

    /* renamed from: v  reason: collision with root package name */
    private int f44532v = 0;

    /* renamed from: w  reason: collision with root package name */
    private int f44533w = 0;

    /* renamed from: x  reason: collision with root package name */
    private boolean f44534x = true;

    /* renamed from: y  reason: collision with root package name */
    private boolean f44535y = true;

    /* renamed from: z  reason: collision with root package name */
    private boolean f44536z = false;

    /* compiled from: DragSelectTouchListener.java */
    /* renamed from: hg.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    class RunnableC0566a implements Runnable {
        RunnableC0566a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.f44524n != null && a.this.f44524n.b()) {
                a aVar = a.this;
                aVar.m(aVar.f44516f);
                g1.h0(a.this.f44523m, a.this.f44525o);
            }
        }
    }

    /* compiled from: DragSelectTouchListener.java */
    /* loaded from: classes4.dex */
    public interface b extends c {
        void a(int i10);

        void c(int i10);
    }

    /* compiled from: DragSelectTouchListener.java */
    /* loaded from: classes4.dex */
    public interface c {
        void b(int i10, int i11, boolean z10);
    }

    public a() {
        l();
    }

    private void i(Context context) {
        if (this.f44524n == null) {
            this.f44524n = m.c(context, new LinearInterpolator());
        }
    }

    private void j() {
        int i10;
        int i11;
        if (this.f44522l != null && (i10 = this.f44512b) != -1 && (i11 = this.f44513c) != -1) {
            int min = Math.min(i10, i11);
            int max = Math.max(this.f44512b, this.f44513c);
            int i12 = this.f44520j;
            if (i12 != -1 && this.f44521k != -1) {
                if (min > i12) {
                    this.f44522l.b(i12, min - 1, false);
                } else if (min < i12) {
                    this.f44522l.b(min, i12 - 1, true);
                }
                int i13 = this.f44521k;
                if (max > i13) {
                    this.f44522l.b(i13 + 1, max, true);
                } else if (max < i13) {
                    this.f44522l.b(max + 1, i13, false);
                }
            } else if (max - min == 1) {
                this.f44522l.b(min, min, true);
            } else {
                this.f44522l.b(min, max, true);
            }
            this.f44520j = min;
            this.f44521k = max;
        }
    }

    private void k(MotionEvent motionEvent) {
        int y10 = (int) motionEvent.getY();
        if (this.f44536z) {
            Log.d("DSTL", "y = " + y10 + " | rv.height = " + this.f44523m.getHeight() + " | mTopBoundFrom => mTopBoundTo = " + this.f44526p + " => " + this.f44527q + " | mBottomBoundFrom => mBottomBoundTo = " + this.f44528r + " => " + this.f44529s + " | mTouchRegionTopOffset = " + this.f44532v + " | mTouchRegionBottomOffset = " + this.f44533w);
        }
        int i10 = this.f44526p;
        if (y10 >= i10 && y10 <= this.f44527q) {
            this.f44518h = motionEvent.getX();
            this.f44519i = motionEvent.getY();
            int i11 = this.f44527q;
            int i12 = this.f44526p;
            float f10 = ((i11 - i12) - (y10 - i12)) / (i11 - i12);
            this.f44517g = f10;
            this.f44516f = (int) (this.f44530t * f10 * (-1.0f));
            if (this.f44536z) {
                Log.d("DSTL", "SCROLL - mScrollSpeedFactor=" + this.f44517g + " | mScrollDistance=" + this.f44516f);
            }
            if (!this.f44514d) {
                this.f44514d = true;
                o();
            }
        } else if (this.f44534x && y10 < i10) {
            this.f44518h = motionEvent.getX();
            this.f44519i = motionEvent.getY();
            this.f44516f = this.f44530t * (-1);
            if (!this.f44514d) {
                this.f44514d = true;
                o();
            }
        } else if (y10 >= this.f44528r && y10 <= this.f44529s) {
            this.f44518h = motionEvent.getX();
            this.f44519i = motionEvent.getY();
            float f11 = y10;
            int i13 = this.f44528r;
            float f12 = (f11 - i13) / (this.f44529s - i13);
            this.f44517g = f12;
            this.f44516f = (int) (this.f44530t * f12);
            if (this.f44536z) {
                Log.d("DSTL", "SCROLL - mScrollSpeedFactor=" + this.f44517g + " | mScrollDistance=" + this.f44516f);
            }
            if (!this.f44515e) {
                this.f44515e = true;
                o();
            }
        } else if (this.f44535y && y10 > this.f44529s) {
            this.f44518h = motionEvent.getX();
            this.f44519i = motionEvent.getY();
            this.f44516f = this.f44530t;
            if (!this.f44514d) {
                this.f44514d = true;
                o();
            }
        } else {
            this.f44515e = false;
            this.f44514d = false;
            this.f44518h = Float.MIN_VALUE;
            this.f44519i = Float.MIN_VALUE;
            q();
        }
    }

    private void l() {
        n(false);
        c cVar = this.f44522l;
        if (cVar != null && (cVar instanceof b)) {
            ((b) cVar).c(this.f44513c);
        }
        this.f44512b = -1;
        this.f44513c = -1;
        this.f44520j = -1;
        this.f44521k = -1;
        this.f44514d = false;
        this.f44515e = false;
        this.f44518h = Float.MIN_VALUE;
        this.f44519i = Float.MIN_VALUE;
        q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(int i10) {
        int max;
        if (i10 > 0) {
            max = Math.min(i10, this.f44530t);
        } else {
            max = Math.max(i10, -this.f44530t);
        }
        this.f44523m.scrollBy(0, max);
        float f10 = this.f44518h;
        if (f10 != Float.MIN_VALUE) {
            float f11 = this.f44519i;
            if (f11 != Float.MIN_VALUE) {
                r(this.f44523m, f10, f11);
            }
        }
    }

    private void r(RecyclerView recyclerView, float f10, float f11) {
        int i02;
        View V = recyclerView.V(f10, f11);
        if (V != null && (i02 = recyclerView.i0(V)) != -1 && this.f44513c != i02) {
            this.f44513c = i02;
            j();
        }
    }

    private void s(RecyclerView recyclerView, MotionEvent motionEvent) {
        r(recyclerView, motionEvent.getX(), motionEvent.getY());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (!this.f44511a) {
            return;
        }
        int a10 = u0.a(motionEvent);
        if (a10 != 1) {
            if (a10 != 2) {
                if (a10 != 3 && a10 != 6) {
                    return;
                }
            } else {
                if (!this.f44514d && !this.f44515e) {
                    s(recyclerView, motionEvent);
                }
                k(motionEvent);
                return;
            }
        }
        l();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public boolean c(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (!this.f44511a || recyclerView.getAdapter().getItemCount() == 0) {
            return false;
        }
        int a10 = u0.a(motionEvent);
        if (a10 == 0 || a10 == 5) {
            l();
        }
        this.f44523m = recyclerView;
        int height = recyclerView.getHeight();
        int i10 = this.f44532v;
        this.f44526p = i10 + 0;
        int i11 = this.f44531u;
        this.f44527q = i10 + 0 + i11;
        int i12 = this.f44533w;
        this.f44528r = (height + i12) - i11;
        this.f44529s = height + i12;
        return true;
    }

    public void n(boolean z10) {
        this.f44511a = z10;
    }

    public void o() {
        RecyclerView recyclerView = this.f44523m;
        if (recyclerView == null) {
            return;
        }
        i(recyclerView.getContext());
        if (this.f44524n.e()) {
            this.f44523m.removeCallbacks(this.f44525o);
            m mVar = this.f44524n;
            mVar.f(0, mVar.d(), 0, 5000, 100000);
            g1.h0(this.f44523m, this.f44525o);
        }
    }

    public void p(int i10) {
        n(true);
        this.f44512b = i10;
        this.f44513c = i10;
        this.f44520j = i10;
        this.f44521k = i10;
        c cVar = this.f44522l;
        if (cVar != null && (cVar instanceof b)) {
            ((b) cVar).a(i10);
        }
    }

    public void q() {
        m mVar = this.f44524n;
        if (mVar != null && !mVar.e()) {
            this.f44523m.removeCallbacks(this.f44525o);
            this.f44524n.a();
        }
    }

    public a t(c cVar) {
        this.f44522l = cVar;
        return this;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public void e(boolean z10) {
    }
}
