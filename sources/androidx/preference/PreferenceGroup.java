package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import androidx.preference.Preference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
public abstract class PreferenceGroup extends Preference {
    final androidx.collection.h<String, Long> P;
    private final Handler Q;
    private final List<Preference> R;
    private boolean S;
    private int T;
    private boolean U;
    private int V;
    private final Runnable W;

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this) {
                PreferenceGroup.this.P.clear();
            }
        }
    }

    /* loaded from: classes.dex */
    public interface b {
    }

    /* loaded from: classes.dex */
    public interface c {
        int b(Preference preference);

        int h(String str);
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.P = new androidx.collection.h<>();
        this.Q = new Handler(Looper.getMainLooper());
        this.S = true;
        this.T = 0;
        this.U = false;
        this.V = Integer.MAX_VALUE;
        this.W = new a();
        this.R = new ArrayList();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.PreferenceGroup, i10, i11);
        int i12 = R$styleable.PreferenceGroup_orderingFromXml;
        this.S = androidx.core.content.res.l.b(obtainStyledAttributes, i12, i12, true);
        int i13 = R$styleable.PreferenceGroup_initialExpandedChildrenCount;
        if (obtainStyledAttributes.hasValue(i13)) {
            T0(androidx.core.content.res.l.d(obtainStyledAttributes, i13, i13, Integer.MAX_VALUE));
        }
        obtainStyledAttributes.recycle();
    }

    public void K0(Preference preference) {
        L0(preference);
    }

    public boolean L0(Preference preference) {
        long d10;
        if (this.R.contains(preference)) {
            return true;
        }
        if (preference.q() != null) {
            PreferenceGroup preferenceGroup = this;
            while (preferenceGroup.u() != null) {
                preferenceGroup = preferenceGroup.u();
            }
            String q10 = preference.q();
            if (preferenceGroup.M0(q10) != null) {
                Log.e("PreferenceGroup", "Found duplicated key: \"" + q10 + "\". This can cause unintended behaviour, please use unique keys for every preference.");
            }
        }
        if (preference.t() == Integer.MAX_VALUE) {
            if (this.S) {
                int i10 = this.T;
                this.T = i10 + 1;
                preference.w0(i10);
            }
            if (preference instanceof PreferenceGroup) {
                ((PreferenceGroup) preference).U0(this.S);
            }
        }
        int binarySearch = Collections.binarySearch(this.R, preference);
        if (binarySearch < 0) {
            binarySearch = (binarySearch * (-1)) - 1;
        }
        if (!S0(preference)) {
            return false;
        }
        synchronized (this) {
            this.R.add(binarySearch, preference);
        }
        k A = A();
        String q11 = preference.q();
        if (q11 != null && this.P.containsKey(q11)) {
            d10 = this.P.get(q11).longValue();
            this.P.remove(q11);
        } else {
            d10 = A.d();
        }
        preference.R(A, d10);
        preference.c(this);
        if (this.U) {
            preference.P();
        }
        O();
        return true;
    }

    public <T extends Preference> T M0(CharSequence charSequence) {
        T t10;
        if (charSequence != null) {
            if (TextUtils.equals(q(), charSequence)) {
                return this;
            }
            int Q0 = Q0();
            for (int i10 = 0; i10 < Q0; i10++) {
                T t11 = (T) P0(i10);
                if (TextUtils.equals(t11.q(), charSequence)) {
                    return t11;
                }
                if ((t11 instanceof PreferenceGroup) && (t10 = (T) ((PreferenceGroup) t11).M0(charSequence)) != null) {
                    return t10;
                }
            }
            return null;
        }
        throw new IllegalArgumentException("Key cannot be null");
    }

    @Override // androidx.preference.Preference
    public void N(boolean z10) {
        super.N(z10);
        int Q0 = Q0();
        for (int i10 = 0; i10 < Q0; i10++) {
            P0(i10).Y(this, z10);
        }
    }

    public int N0() {
        return this.V;
    }

    public b O0() {
        return null;
    }

    @Override // androidx.preference.Preference
    public void P() {
        super.P();
        this.U = true;
        int Q0 = Q0();
        for (int i10 = 0; i10 < Q0; i10++) {
            P0(i10).P();
        }
    }

    public Preference P0(int i10) {
        return this.R.get(i10);
    }

    public int Q0() {
        return this.R.size();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean R0() {
        return true;
    }

    protected boolean S0(Preference preference) {
        preference.Y(this, F0());
        return true;
    }

    public void T0(int i10) {
        if (i10 != Integer.MAX_VALUE && !G()) {
            Log.e("PreferenceGroup", getClass().getSimpleName() + " should have a key defined if it contains an expandable preference");
        }
        this.V = i10;
    }

    public void U0(boolean z10) {
        this.S = z10;
    }

    @Override // androidx.preference.Preference
    public void V() {
        super.V();
        this.U = false;
        int Q0 = Q0();
        for (int i10 = 0; i10 < Q0; i10++) {
            P0(i10).V();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void V0() {
        synchronized (this) {
            Collections.sort(this.R);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.preference.Preference
    public void Z(Parcelable parcelable) {
        if (parcelable != null && parcelable.getClass().equals(d.class)) {
            d dVar = (d) parcelable;
            this.V = dVar.f5887a;
            super.Z(dVar.getSuperState());
            return;
        }
        super.Z(parcelable);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.preference.Preference
    public Parcelable a0() {
        return new d(super.a0(), this.V);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.preference.Preference
    public void g(Bundle bundle) {
        super.g(bundle);
        int Q0 = Q0();
        for (int i10 = 0; i10 < Q0; i10++) {
            P0(i10).g(bundle);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.preference.Preference
    public void h(Bundle bundle) {
        super.h(bundle);
        int Q0 = Q0();
        for (int i10 = 0; i10 < Q0; i10++) {
            P0(i10).h(bundle);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class d extends Preference.b {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        int f5887a;

        /* loaded from: classes.dex */
        class a implements Parcelable.Creator<d> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public d createFromParcel(Parcel parcel) {
                return new d(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public d[] newArray(int i10) {
                return new d[i10];
            }
        }

        d(Parcel parcel) {
            super(parcel);
            this.f5887a = parcel.readInt();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f5887a);
        }

        d(Parcelable parcelable, int i10) {
            super(parcelable);
            this.f5887a = i10;
        }
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
