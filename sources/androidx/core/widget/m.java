package androidx.core.widget;

import android.content.Context;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
/* compiled from: ScrollerCompat.java */
@Deprecated
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a  reason: collision with root package name */
    OverScroller f5063a;

    m(Context context, Interpolator interpolator) {
        OverScroller overScroller;
        if (interpolator != null) {
            overScroller = new OverScroller(context, interpolator);
        } else {
            overScroller = new OverScroller(context);
        }
        this.f5063a = overScroller;
    }

    @Deprecated
    public static m c(Context context, Interpolator interpolator) {
        return new m(context, interpolator);
    }

    @Deprecated
    public void a() {
        this.f5063a.abortAnimation();
    }

    @Deprecated
    public boolean b() {
        return this.f5063a.computeScrollOffset();
    }

    @Deprecated
    public int d() {
        return this.f5063a.getCurrY();
    }

    @Deprecated
    public boolean e() {
        return this.f5063a.isFinished();
    }

    @Deprecated
    public void f(int i10, int i11, int i12, int i13, int i14) {
        this.f5063a.startScroll(i10, i11, i12, i13, i14);
    }
}
