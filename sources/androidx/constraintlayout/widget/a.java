package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Arrays;
import java.util.HashMap;
/* compiled from: ConstraintHelper.java */
/* loaded from: classes.dex */
public abstract class a extends View {

    /* renamed from: a  reason: collision with root package name */
    protected int[] f4212a;

    /* renamed from: b  reason: collision with root package name */
    protected int f4213b;

    /* renamed from: c  reason: collision with root package name */
    protected Context f4214c;

    /* renamed from: d  reason: collision with root package name */
    protected t0.a f4215d;

    /* renamed from: e  reason: collision with root package name */
    protected boolean f4216e;

    /* renamed from: f  reason: collision with root package name */
    protected String f4217f;

    /* renamed from: g  reason: collision with root package name */
    protected String f4218g;

    /* renamed from: h  reason: collision with root package name */
    private View[] f4219h;

    /* renamed from: i  reason: collision with root package name */
    protected HashMap<Integer, String> f4220i;

    public a(Context context) {
        super(context);
        this.f4212a = new int[32];
        this.f4216e = false;
        this.f4219h = null;
        this.f4220i = new HashMap<>();
        this.f4214c = context;
        m(null);
    }

    private void d(String str) {
        if (str == null || str.length() == 0 || this.f4214c == null) {
            return;
        }
        String trim = str.trim();
        if (getParent() instanceof ConstraintLayout) {
            ConstraintLayout constraintLayout = (ConstraintLayout) getParent();
        }
        int k10 = k(trim);
        if (k10 != 0) {
            this.f4220i.put(Integer.valueOf(k10), trim);
            e(k10);
            return;
        }
        Log.w("ConstraintHelper", "Could not find id of \"" + trim + "\"");
    }

    private void e(int i10) {
        if (i10 == getId()) {
            return;
        }
        int i11 = this.f4213b + 1;
        int[] iArr = this.f4212a;
        if (i11 > iArr.length) {
            this.f4212a = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f4212a;
        int i12 = this.f4213b;
        iArr2[i12] = i10;
        this.f4213b = i12 + 1;
    }

    private void f(String str) {
        ConstraintLayout constraintLayout;
        if (str == null || str.length() == 0 || this.f4214c == null) {
            return;
        }
        String trim = str.trim();
        if (getParent() instanceof ConstraintLayout) {
            constraintLayout = (ConstraintLayout) getParent();
        } else {
            constraintLayout = null;
        }
        if (constraintLayout == null) {
            Log.w("ConstraintHelper", "Parent not a ConstraintLayout");
            return;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if ((layoutParams instanceof ConstraintLayout.b) && trim.equals(((ConstraintLayout.b) layoutParams).f4157c0)) {
                if (childAt.getId() == -1) {
                    Log.w("ConstraintHelper", "to use ConstraintTag view " + childAt.getClass().getSimpleName() + " must have an ID");
                } else {
                    e(childAt.getId());
                }
            }
        }
    }

    private int j(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String str2;
        if (str == null || constraintLayout == null || (resources = this.f4214c.getResources()) == null) {
            return 0;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            if (childAt.getId() != -1) {
                try {
                    str2 = resources.getResourceEntryName(childAt.getId());
                } catch (Resources.NotFoundException unused) {
                    str2 = null;
                }
                if (str.equals(str2)) {
                    return childAt.getId();
                }
            }
        }
        return 0;
    }

    private int k(String str) {
        ConstraintLayout constraintLayout;
        if (getParent() instanceof ConstraintLayout) {
            constraintLayout = (ConstraintLayout) getParent();
        } else {
            constraintLayout = null;
        }
        int i10 = 0;
        if (isInEditMode() && constraintLayout != null) {
            Object g10 = constraintLayout.g(0, str);
            if (g10 instanceof Integer) {
                i10 = ((Integer) g10).intValue();
            }
        }
        if (i10 == 0 && constraintLayout != null) {
            i10 = j(constraintLayout, str);
        }
        if (i10 == 0) {
            try {
                i10 = R$id.class.getField(str).getInt(null);
            } catch (Exception unused) {
            }
        }
        if (i10 == 0) {
            return this.f4214c.getResources().getIdentifier(str, "id", this.f4214c.getPackageName());
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void g() {
        ViewParent parent = getParent();
        if (parent != null && (parent instanceof ConstraintLayout)) {
            h((ConstraintLayout) parent);
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f4212a, this.f4213b);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void h(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i10 = 0; i10 < this.f4213b; i10++) {
            View l10 = constraintLayout.l(this.f4212a[i10]);
            if (l10 != null) {
                l10.setVisibility(visibility);
                if (elevation > 0.0f) {
                    l10.setTranslationZ(l10.getTranslationZ() + elevation);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public View[] l(ConstraintLayout constraintLayout) {
        View[] viewArr = this.f4219h;
        if (viewArr == null || viewArr.length != this.f4213b) {
            this.f4219h = new View[this.f4213b];
        }
        for (int i10 = 0; i10 < this.f4213b; i10++) {
            this.f4219h[i10] = constraintLayout.l(this.f4212a[i10]);
        }
        return this.f4219h;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void m(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == R$styleable.ConstraintLayout_Layout_constraint_referenced_ids) {
                    String string = obtainStyledAttributes.getString(index);
                    this.f4217f = string;
                    setIds(string);
                } else if (index == R$styleable.ConstraintLayout_Layout_constraint_referenced_tags) {
                    String string2 = obtainStyledAttributes.getString(index);
                    this.f4218g = string2;
                    setReferenceTags(string2);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f4217f;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.f4218g;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        if (this.f4216e) {
            super.onMeasure(i10, i11);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void r(ConstraintLayout constraintLayout) {
        String str;
        int j10;
        if (isInEditMode()) {
            setIds(this.f4217f);
        }
        t0.a aVar = this.f4215d;
        if (aVar == null) {
            return;
        }
        aVar.b();
        for (int i10 = 0; i10 < this.f4213b; i10++) {
            int i11 = this.f4212a[i10];
            View l10 = constraintLayout.l(i11);
            if (l10 == null && (j10 = j(constraintLayout, (str = this.f4220i.get(Integer.valueOf(i11))))) != 0) {
                this.f4212a[i10] = j10;
                this.f4220i.put(Integer.valueOf(j10), str);
                l10 = constraintLayout.l(j10);
            }
            if (l10 != null) {
                this.f4215d.a(constraintLayout.p(l10));
            }
        }
        this.f4215d.c(constraintLayout.f4130c);
    }

    public void s() {
        if (this.f4215d == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.b) {
            ((ConstraintLayout.b) layoutParams).f4195v0 = (ConstraintWidget) this.f4215d;
        }
    }

    protected void setIds(String str) {
        this.f4217f = str;
        if (str == null) {
            return;
        }
        int i10 = 0;
        this.f4213b = 0;
        while (true) {
            int indexOf = str.indexOf(44, i10);
            if (indexOf == -1) {
                d(str.substring(i10));
                return;
            } else {
                d(str.substring(i10, indexOf));
                i10 = indexOf + 1;
            }
        }
    }

    protected void setReferenceTags(String str) {
        this.f4218g = str;
        if (str == null) {
            return;
        }
        int i10 = 0;
        this.f4213b = 0;
        while (true) {
            int indexOf = str.indexOf(44, i10);
            if (indexOf == -1) {
                f(str.substring(i10));
                return;
            } else {
                f(str.substring(i10, indexOf));
                i10 = indexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f4217f = null;
        this.f4213b = 0;
        for (int i10 : iArr) {
            e(i10);
        }
    }

    @Override // android.view.View
    public void setTag(int i10, Object obj) {
        super.setTag(i10, obj);
        if (obj == null && this.f4217f == null) {
            e(i10);
        }
    }

    public a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4212a = new int[32];
        this.f4216e = false;
        this.f4219h = null;
        this.f4220i = new HashMap<>();
        this.f4214c = context;
        m(attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void i(ConstraintLayout constraintLayout) {
    }

    public void o(ConstraintLayout constraintLayout) {
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    public void p(ConstraintLayout constraintLayout) {
    }

    public void q(ConstraintLayout constraintLayout) {
    }

    public void n(ConstraintWidget constraintWidget, boolean z10) {
    }
}
