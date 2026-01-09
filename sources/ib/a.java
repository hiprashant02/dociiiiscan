package ib;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import kb.g;
import kb.k;
import kb.n;
/* compiled from: RippleDrawableCompat.java */
/* loaded from: classes3.dex */
public class a extends Drawable implements n {

    /* renamed from: a  reason: collision with root package name */
    private b f45140a;

    @Override // android.graphics.drawable.Drawable
    /* renamed from: a */
    public a mutate() {
        this.f45140a = new b(this.f45140a);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        b bVar = this.f45140a;
        if (bVar.f45142b) {
            bVar.f45141a.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f45140a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f45140a.f45141a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f45140a.f45141a.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean onStateChange = super.onStateChange(iArr);
        if (this.f45140a.f45141a.setState(iArr)) {
            onStateChange = true;
        }
        boolean e10 = ib.b.e(iArr);
        b bVar = this.f45140a;
        if (bVar.f45142b != e10) {
            bVar.f45142b = e10;
            return true;
        }
        return onStateChange;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f45140a.f45141a.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f45140a.f45141a.setColorFilter(colorFilter);
    }

    @Override // kb.n
    public void setShapeAppearanceModel(k kVar) {
        this.f45140a.f45141a.setShapeAppearanceModel(kVar);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        this.f45140a.f45141a.setTint(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f45140a.f45141a.setTintList(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f45140a.f45141a.setTintMode(mode);
    }

    public a(k kVar) {
        this(new b(new g(kVar)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RippleDrawableCompat.java */
    /* loaded from: classes3.dex */
    public static final class b extends Drawable.ConstantState {

        /* renamed from: a  reason: collision with root package name */
        g f45141a;

        /* renamed from: b  reason: collision with root package name */
        boolean f45142b;

        public b(g gVar) {
            this.f45141a = gVar;
            this.f45142b = false;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        /* renamed from: a */
        public a newDrawable() {
            return new a(new b(this));
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        public b(b bVar) {
            this.f45141a = (g) bVar.f45141a.getConstantState().newDrawable();
            this.f45142b = bVar.f45142b;
        }
    }

    private a(b bVar) {
        this.f45140a = bVar;
    }
}
