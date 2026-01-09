package ta;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
/* compiled from: MotionTiming.java */
/* loaded from: classes3.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    private long f52966a;

    /* renamed from: b  reason: collision with root package name */
    private long f52967b;

    /* renamed from: c  reason: collision with root package name */
    private TimeInterpolator f52968c;

    /* renamed from: d  reason: collision with root package name */
    private int f52969d;

    /* renamed from: e  reason: collision with root package name */
    private int f52970e;

    public i(long j10, long j11) {
        this.f52968c = null;
        this.f52969d = 0;
        this.f52970e = 1;
        this.f52966a = j10;
        this.f52967b = j11;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static i b(ValueAnimator valueAnimator) {
        i iVar = new i(valueAnimator.getStartDelay(), valueAnimator.getDuration(), f(valueAnimator));
        iVar.f52969d = valueAnimator.getRepeatCount();
        iVar.f52970e = valueAnimator.getRepeatMode();
        return iVar;
    }

    private static TimeInterpolator f(ValueAnimator valueAnimator) {
        TimeInterpolator interpolator = valueAnimator.getInterpolator();
        if (!(interpolator instanceof AccelerateDecelerateInterpolator) && interpolator != null) {
            if (interpolator instanceof AccelerateInterpolator) {
                return a.f52953c;
            }
            if (interpolator instanceof DecelerateInterpolator) {
                return a.f52954d;
            }
            return interpolator;
        }
        return a.f52952b;
    }

    public void a(Animator animator) {
        animator.setStartDelay(c());
        animator.setDuration(d());
        animator.setInterpolator(e());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(g());
            valueAnimator.setRepeatMode(h());
        }
    }

    public long c() {
        return this.f52966a;
    }

    public long d() {
        return this.f52967b;
    }

    public TimeInterpolator e() {
        TimeInterpolator timeInterpolator = this.f52968c;
        if (timeInterpolator == null) {
            return a.f52952b;
        }
        return timeInterpolator;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (c() != iVar.c() || d() != iVar.d() || g() != iVar.g() || h() != iVar.h()) {
            return false;
        }
        return e().getClass().equals(iVar.e().getClass());
    }

    public int g() {
        return this.f52969d;
    }

    public int h() {
        return this.f52970e;
    }

    public int hashCode() {
        return (((((((((int) (c() ^ (c() >>> 32))) * 31) + ((int) (d() ^ (d() >>> 32)))) * 31) + e().getClass().hashCode()) * 31) + g()) * 31) + h();
    }

    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + c() + " duration: " + d() + " interpolator: " + e().getClass() + " repeatCount: " + g() + " repeatMode: " + h() + "}\n";
    }

    public i(long j10, long j11, TimeInterpolator timeInterpolator) {
        this.f52969d = 0;
        this.f52970e = 1;
        this.f52966a = j10;
        this.f52967b = j11;
        this.f52968c = timeInterpolator;
    }
}
