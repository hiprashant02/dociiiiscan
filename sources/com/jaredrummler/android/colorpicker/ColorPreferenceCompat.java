package com.jaredrummler.android.colorpicker;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.fragment.app.j;
import androidx.preference.Preference;
import androidx.preference.m;
/* loaded from: classes4.dex */
public class ColorPreferenceCompat extends Preference implements gf.a {
    private int P;
    private boolean Q;
    private int R;
    private int S;
    private boolean T;
    private boolean U;
    private boolean V;
    private boolean W;
    private int X;
    private int[] Y;
    private int Z;

    public ColorPreferenceCompat(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.P = -16777216;
        M0(attributeSet);
    }

    private void M0(AttributeSet attributeSet) {
        int i10;
        int i11;
        x0(true);
        TypedArray obtainStyledAttributes = k().obtainStyledAttributes(attributeSet, R$styleable.ColorPreference);
        this.Q = obtainStyledAttributes.getBoolean(R$styleable.ColorPreference_cpv_showDialog, true);
        this.R = obtainStyledAttributes.getInt(R$styleable.ColorPreference_cpv_dialogType, 1);
        this.S = obtainStyledAttributes.getInt(R$styleable.ColorPreference_cpv_colorShape, 1);
        this.T = obtainStyledAttributes.getBoolean(R$styleable.ColorPreference_cpv_allowPresets, true);
        this.U = obtainStyledAttributes.getBoolean(R$styleable.ColorPreference_cpv_allowCustom, true);
        this.V = obtainStyledAttributes.getBoolean(R$styleable.ColorPreference_cpv_showAlphaSlider, false);
        this.W = obtainStyledAttributes.getBoolean(R$styleable.ColorPreference_cpv_showColorShades, true);
        this.X = obtainStyledAttributes.getInt(R$styleable.ColorPreference_cpv_previewSize, 0);
        int resourceId = obtainStyledAttributes.getResourceId(R$styleable.ColorPreference_cpv_colorPresets, 0);
        this.Z = obtainStyledAttributes.getResourceId(R$styleable.ColorPreference_cpv_dialogTitle, R$string.cpv_default_title);
        if (resourceId != 0) {
            this.Y = k().getResources().getIntArray(resourceId);
        } else {
            this.Y = c.f28778u;
        }
        if (this.S == 1) {
            if (this.X == 1) {
                i11 = R$layout.cpv_preference_circle_large;
            } else {
                i11 = R$layout.cpv_preference_circle;
            }
            E0(i11);
        } else {
            if (this.X == 1) {
                i10 = R$layout.cpv_preference_square_large;
            } else {
                i10 = R$layout.cpv_preference_square;
            }
            E0(i10);
        }
        obtainStyledAttributes.recycle();
    }

    public j K0() {
        Context k10 = k();
        if (k10 instanceof j) {
            return (j) k10;
        }
        if (k10 instanceof ContextWrapper) {
            Context baseContext = ((ContextWrapper) k10).getBaseContext();
            if (baseContext instanceof j) {
                return (j) baseContext;
            }
        }
        throw new IllegalStateException("Error getting activity from context");
    }

    public String L0() {
        return "color_" + q();
    }

    public void N0(int i10) {
        this.P = i10;
        g0(i10);
        M();
        d(Integer.valueOf(i10));
    }

    @Override // androidx.preference.Preference
    public void P() {
        c cVar;
        super.P();
        if (this.Q && (cVar = (c) K0().getSupportFragmentManager().k0(L0())) != null) {
            cVar.F(this);
        }
    }

    @Override // androidx.preference.Preference
    public void S(m mVar) {
        super.S(mVar);
        ColorPanelView colorPanelView = (ColorPanelView) mVar.itemView.findViewById(R$id.cpv_preference_preview_color_panel);
        if (colorPanelView != null) {
            colorPanelView.setColor(this.P);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.preference.Preference
    public void T() {
        super.T();
        if (this.Q) {
            c a10 = c.z().g(this.R).f(this.Z).e(this.S).h(this.Y).c(this.T).b(this.U).i(this.V).j(this.W).d(this.P).a();
            a10.F(this);
            K0().getSupportFragmentManager().q().e(a10, L0()).j();
        }
    }

    @Override // androidx.preference.Preference
    protected Object W(TypedArray typedArray, int i10) {
        return Integer.valueOf(typedArray.getInteger(i10, -16777216));
    }

    @Override // gf.a
    public void a(int i10, int i11) {
        N0(i11);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.preference.Preference
    public void b0(Object obj) {
        super.b0(obj);
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            this.P = intValue;
            g0(intValue);
            return;
        }
        this.P = w(-16777216);
    }

    @Override // gf.a
    public void b(int i10) {
    }
}
