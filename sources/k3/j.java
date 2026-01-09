package k3;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.p;
import com.bumptech.glide.load.engine.t;
/* compiled from: DrawableResource.java */
/* loaded from: classes.dex */
public abstract class j<T extends Drawable> implements t<T>, p {

    /* renamed from: a  reason: collision with root package name */
    protected final T f47364a;

    public j(T t10) {
        this.f47364a = (T) t3.k.d(t10);
    }

    @Override // com.bumptech.glide.load.engine.p
    public void a() {
        T t10 = this.f47364a;
        if (t10 instanceof BitmapDrawable) {
            ((BitmapDrawable) t10).getBitmap().prepareToDraw();
        } else if (t10 instanceof m3.c) {
            ((m3.c) t10).e().prepareToDraw();
        }
    }

    @Override // com.bumptech.glide.load.engine.t
    /* renamed from: c */
    public final T get() {
        Drawable.ConstantState constantState = this.f47364a.getConstantState();
        if (constantState == null) {
            return this.f47364a;
        }
        return (T) constantState.newDrawable();
    }
}
