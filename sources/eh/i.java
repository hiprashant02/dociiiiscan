package eh;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.view.animation.LinearInterpolator;
import java.util.List;
/* compiled from: IconicsAnimationProcessor.java */
/* loaded from: classes2.dex */
public abstract class i {

    /* renamed from: l  reason: collision with root package name */
    private static final TimeInterpolator f42049l = new LinearInterpolator();

    /* renamed from: b  reason: collision with root package name */
    private eh.a f42051b;

    /* renamed from: a  reason: collision with root package name */
    private final ValueAnimator f42050a = ValueAnimator.ofFloat(0.0f, 100.0f);

    /* renamed from: c  reason: collision with root package name */
    private boolean f42052c = false;

    /* renamed from: d  reason: collision with root package name */
    protected TimeInterpolator f42053d = f42049l;

    /* renamed from: e  reason: collision with root package name */
    protected long f42054e = 300;

    /* renamed from: f  reason: collision with root package name */
    protected int f42055f = -1;

    /* renamed from: g  reason: collision with root package name */
    protected int f42056g = 1;

    /* renamed from: h  reason: collision with root package name */
    protected boolean f42057h = true;

    /* renamed from: i  reason: collision with root package name */
    private List<b> f42058i = null;

    /* renamed from: j  reason: collision with root package name */
    private List<Object> f42059j = null;

    /* renamed from: k  reason: collision with root package name */
    private final Animator.AnimatorListener f42060k = new a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IconicsAnimationProcessor.java */
    /* loaded from: classes2.dex */
    public class a implements Animator.AnimatorListener {
        a() {
        }

        private void g(androidx.core.util.a<b> aVar) {
            if (i.this.f42058i == null) {
                return;
            }
            for (b bVar : i.this.f42058i) {
                aVar.accept(bVar);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void h(b bVar) {
            bVar.f(i.this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void i(boolean z10, b bVar) {
            bVar.d(i.this, z10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void j(b bVar) {
            bVar.c(i.this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void k(b bVar) {
            bVar.a(i.this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void l(boolean z10, b bVar) {
            bVar.b(i.this, z10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void m(b bVar) {
            bVar.e(i.this);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            g(new e(this));
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z10) {
            g(new g(this, z10));
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            g(new h(this));
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z10) {
            g(new d(this, z10));
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            g(new f(this));
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            g(new c(this));
        }
    }

    public abstract String b();

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(eh.a aVar) {
        this.f42051b = null;
        d();
        if (aVar != null) {
            this.f42051b = aVar;
            c();
            if (this.f42057h || this.f42052c) {
                h();
                return;
            }
            return;
        }
        this.f42050a.cancel();
    }

    public i h() {
        this.f42050a.setInterpolator(this.f42053d);
        this.f42050a.setDuration(this.f42054e);
        this.f42050a.setRepeatCount(this.f42055f);
        this.f42050a.setRepeatMode(this.f42056g);
        if (this.f42051b != null) {
            this.f42052c = false;
            this.f42050a.start();
        } else {
            this.f42052c = true;
        }
        return this;
    }

    protected void c() {
    }

    protected void d() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void e(Canvas canvas) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void f(Canvas canvas, dh.b<TextPaint> bVar, dh.b<Paint> bVar2, dh.b<Paint> bVar3, dh.b<Paint> bVar4) {
    }
}
