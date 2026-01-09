package k3;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.t;
/* compiled from: NonOwnedDrawableResource.java */
/* loaded from: classes.dex */
final class k extends j<Drawable> {
    private k(Drawable drawable) {
        super(drawable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static t<Drawable> d(Drawable drawable) {
        if (drawable != null) {
            return new k(drawable);
        }
        return null;
    }

    @Override // com.bumptech.glide.load.engine.t
    public Class<Drawable> b() {
        return this.f47364a.getClass();
    }

    @Override // com.bumptech.glide.load.engine.t
    public int getSize() {
        return Math.max(1, this.f47364a.getIntrinsicWidth() * this.f47364a.getIntrinsicHeight() * 4);
    }

    @Override // com.bumptech.glide.load.engine.t
    public void recycle() {
    }
}
