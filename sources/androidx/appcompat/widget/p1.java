package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.core.content.res.h;
/* compiled from: TintTypedArray.java */
/* loaded from: classes.dex */
public class p1 {

    /* renamed from: a  reason: collision with root package name */
    private final Context f1709a;

    /* renamed from: b  reason: collision with root package name */
    private final TypedArray f1710b;

    /* renamed from: c  reason: collision with root package name */
    private TypedValue f1711c;

    private p1(Context context, TypedArray typedArray) {
        this.f1709a = context;
        this.f1710b = typedArray;
    }

    public static p1 t(Context context, int i10, int[] iArr) {
        return new p1(context, context.obtainStyledAttributes(i10, iArr));
    }

    public static p1 u(Context context, AttributeSet attributeSet, int[] iArr) {
        return new p1(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static p1 v(Context context, AttributeSet attributeSet, int[] iArr, int i10, int i11) {
        return new p1(context, context.obtainStyledAttributes(attributeSet, iArr, i10, i11));
    }

    public boolean a(int i10, boolean z10) {
        return this.f1710b.getBoolean(i10, z10);
    }

    public int b(int i10, int i11) {
        return this.f1710b.getColor(i10, i11);
    }

    public ColorStateList c(int i10) {
        int resourceId;
        ColorStateList a10;
        if (this.f1710b.hasValue(i10) && (resourceId = this.f1710b.getResourceId(i10, 0)) != 0 && (a10 = g.a.a(this.f1709a, resourceId)) != null) {
            return a10;
        }
        return this.f1710b.getColorStateList(i10);
    }

    public float d(int i10, float f10) {
        return this.f1710b.getDimension(i10, f10);
    }

    public int e(int i10, int i11) {
        return this.f1710b.getDimensionPixelOffset(i10, i11);
    }

    public int f(int i10, int i11) {
        return this.f1710b.getDimensionPixelSize(i10, i11);
    }

    public Drawable g(int i10) {
        int resourceId;
        if (this.f1710b.hasValue(i10) && (resourceId = this.f1710b.getResourceId(i10, 0)) != 0) {
            return g.a.b(this.f1709a, resourceId);
        }
        return this.f1710b.getDrawable(i10);
    }

    public Drawable h(int i10) {
        int resourceId;
        if (this.f1710b.hasValue(i10) && (resourceId = this.f1710b.getResourceId(i10, 0)) != 0) {
            return j.b().d(this.f1709a, resourceId, true);
        }
        return null;
    }

    public float i(int i10, float f10) {
        return this.f1710b.getFloat(i10, f10);
    }

    public Typeface j(int i10, int i11, h.e eVar) {
        int resourceId = this.f1710b.getResourceId(i10, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f1711c == null) {
            this.f1711c = new TypedValue();
        }
        return androidx.core.content.res.h.i(this.f1709a, resourceId, this.f1711c, i11, eVar);
    }

    public int k(int i10, int i11) {
        return this.f1710b.getInt(i10, i11);
    }

    public int l(int i10, int i11) {
        return this.f1710b.getInteger(i10, i11);
    }

    public int m(int i10, int i11) {
        return this.f1710b.getLayoutDimension(i10, i11);
    }

    public int n(int i10, int i11) {
        return this.f1710b.getResourceId(i10, i11);
    }

    public String o(int i10) {
        return this.f1710b.getString(i10);
    }

    public CharSequence p(int i10) {
        return this.f1710b.getText(i10);
    }

    public CharSequence[] q(int i10) {
        return this.f1710b.getTextArray(i10);
    }

    public TypedArray r() {
        return this.f1710b;
    }

    public boolean s(int i10) {
        return this.f1710b.hasValue(i10);
    }

    public void w() {
        this.f1710b.recycle();
    }
}
