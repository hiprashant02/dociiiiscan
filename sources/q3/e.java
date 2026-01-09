package q3;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import r3.f;
/* compiled from: ImageViewTarget.java */
/* loaded from: classes.dex */
public abstract class e<Z> extends i<ImageView, Z> implements f.a {

    /* renamed from: h  reason: collision with root package name */
    private Animatable f50903h;

    public e(ImageView imageView) {
        super(imageView);
    }

    private void o(Z z10) {
        if (z10 instanceof Animatable) {
            Animatable animatable = (Animatable) z10;
            this.f50903h = animatable;
            animatable.start();
            return;
        }
        this.f50903h = null;
    }

    private void q(Z z10) {
        p(z10);
        o(z10);
    }

    @Override // q3.h
    public void a(Z z10, r3.f<? super Z> fVar) {
        if (fVar != null && fVar.a(z10, this)) {
            o(z10);
        } else {
            q(z10);
        }
    }

    @Override // r3.f.a
    public void b(Drawable drawable) {
        ((ImageView) this.f50906a).setImageDrawable(drawable);
    }

    @Override // r3.f.a
    public Drawable c() {
        return ((ImageView) this.f50906a).getDrawable();
    }

    @Override // q3.i, q3.a, q3.h
    public void d(Drawable drawable) {
        super.d(drawable);
        q(null);
        b(drawable);
    }

    @Override // q3.i, q3.a, q3.h
    public void f(Drawable drawable) {
        super.f(drawable);
        Animatable animatable = this.f50903h;
        if (animatable != null) {
            animatable.stop();
        }
        q(null);
        b(drawable);
    }

    @Override // q3.a, q3.h
    public void i(Drawable drawable) {
        super.i(drawable);
        q(null);
        b(drawable);
    }

    @Override // q3.a, com.bumptech.glide.manager.k
    public void onStart() {
        Animatable animatable = this.f50903h;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // q3.a, com.bumptech.glide.manager.k
    public void onStop() {
        Animatable animatable = this.f50903h;
        if (animatable != null) {
            animatable.stop();
        }
    }

    protected abstract void p(Z z10);
}
