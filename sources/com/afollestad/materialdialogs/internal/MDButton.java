package com.afollestad.materialdialogs.internal;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.TextView;
import com.afollestad.materialdialogs.GravityEnum;
import com.afollestad.materialdialogs.R$dimen;
import r2.a;
/* loaded from: classes.dex */
public class MDButton extends TextView {

    /* renamed from: a  reason: collision with root package name */
    private boolean f8408a;

    /* renamed from: b  reason: collision with root package name */
    private GravityEnum f8409b;

    /* renamed from: c  reason: collision with root package name */
    private int f8410c;

    /* renamed from: d  reason: collision with root package name */
    private Drawable f8411d;

    /* renamed from: e  reason: collision with root package name */
    private Drawable f8412e;

    public MDButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8408a = false;
        a(context);
    }

    private void a(Context context) {
        this.f8410c = context.getResources().getDimensionPixelSize(R$dimen.md_dialog_frame_margin);
        this.f8409b = GravityEnum.END;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(boolean z10, boolean z11) {
        int i10;
        int i11;
        Drawable drawable;
        if (this.f8408a != z10 || z11) {
            if (z10) {
                i10 = this.f8409b.getGravityInt() | 16;
            } else {
                i10 = 17;
            }
            setGravity(i10);
            if (z10) {
                i11 = this.f8409b.getTextAlignment();
            } else {
                i11 = 4;
            }
            setTextAlignment(i11);
            if (z10) {
                drawable = this.f8411d;
            } else {
                drawable = this.f8412e;
            }
            a.t(this, drawable);
            if (z10) {
                setPadding(this.f8410c, getPaddingTop(), this.f8410c, getPaddingBottom());
            }
            this.f8408a = z10;
        }
    }

    public void setAllCapsCompat(boolean z10) {
        setAllCaps(z10);
    }

    public void setDefaultSelector(Drawable drawable) {
        this.f8412e = drawable;
        if (!this.f8408a) {
            b(false, true);
        }
    }

    public void setStackedGravity(GravityEnum gravityEnum) {
        this.f8409b = gravityEnum;
    }

    public void setStackedSelector(Drawable drawable) {
        this.f8411d = drawable;
        if (this.f8408a) {
            b(true, true);
        }
    }
}
