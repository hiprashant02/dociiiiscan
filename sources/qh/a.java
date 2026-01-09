package qh;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
/* compiled from: PressedEffectStateListDrawable.java */
/* loaded from: classes2.dex */
public class a extends StateListDrawable {

    /* renamed from: a  reason: collision with root package name */
    private int f51100a;

    /* renamed from: b  reason: collision with root package name */
    private int f51101b;

    public a(Drawable drawable, int i10, int i11) {
        Drawable mutate = drawable.mutate();
        addState(new int[]{16842913}, mutate);
        addState(new int[0], mutate);
        this.f51100a = i10;
        this.f51101b = i11;
    }

    @Override // android.graphics.drawable.StateListDrawable, android.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.StateListDrawable, android.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean z10 = false;
        for (int i10 : iArr) {
            if (i10 == 16842913) {
                z10 = true;
            }
        }
        if (z10) {
            super.setColorFilter(this.f51101b, PorterDuff.Mode.SRC_IN);
        } else {
            super.setColorFilter(this.f51100a, PorterDuff.Mode.SRC_IN);
        }
        return super.onStateChange(iArr);
    }

    public a(Drawable drawable, Drawable drawable2, int i10, int i11) {
        Drawable mutate = drawable.mutate();
        addState(new int[]{16842913}, drawable2.mutate());
        addState(new int[0], mutate);
        this.f51100a = i10;
        this.f51101b = i11;
    }
}
