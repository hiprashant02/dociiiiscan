package androidx.preference;

import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.g1;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PreferenceGroupAdapter.java */
/* loaded from: classes.dex */
public class i extends RecyclerView.Adapter<m> implements Preference.c, PreferenceGroup.c {

    /* renamed from: d  reason: collision with root package name */
    private final PreferenceGroup f5941d;

    /* renamed from: e  reason: collision with root package name */
    private List<Preference> f5942e;

    /* renamed from: f  reason: collision with root package name */
    private List<Preference> f5943f;

    /* renamed from: g  reason: collision with root package name */
    private final List<c> f5944g;

    /* renamed from: i  reason: collision with root package name */
    private final Runnable f5946i = new a();

    /* renamed from: h  reason: collision with root package name */
    private final Handler f5945h = new Handler(Looper.getMainLooper());

    /* compiled from: PreferenceGroupAdapter.java */
    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.q();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PreferenceGroupAdapter.java */
    /* loaded from: classes.dex */
    public class b implements Preference.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PreferenceGroup f5948a;

        b(PreferenceGroup preferenceGroup) {
            this.f5948a = preferenceGroup;
        }

        @Override // androidx.preference.Preference.e
        public boolean a(Preference preference) {
            this.f5948a.T0(Integer.MAX_VALUE);
            i.this.f(preference);
            this.f5948a.O0();
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PreferenceGroupAdapter.java */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        int f5950a;

        /* renamed from: b  reason: collision with root package name */
        int f5951b;

        /* renamed from: c  reason: collision with root package name */
        String f5952c;

        c(Preference preference) {
            this.f5952c = preference.getClass().getName();
            this.f5950a = preference.r();
            this.f5951b = preference.F();
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (this.f5950a != cVar.f5950a || this.f5951b != cVar.f5951b || !TextUtils.equals(this.f5952c, cVar.f5952c)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return ((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f5950a) * 31) + this.f5951b) * 31) + this.f5952c.hashCode();
        }
    }

    public i(PreferenceGroup preferenceGroup) {
        this.f5941d = preferenceGroup;
        preferenceGroup.t0(this);
        this.f5942e = new ArrayList();
        this.f5943f = new ArrayList();
        this.f5944g = new ArrayList();
        if (preferenceGroup instanceof PreferenceScreen) {
            setHasStableIds(((PreferenceScreen) preferenceGroup).W0());
        } else {
            setHasStableIds(true);
        }
        q();
    }

    private androidx.preference.b j(PreferenceGroup preferenceGroup, List<Preference> list) {
        androidx.preference.b bVar = new androidx.preference.b(preferenceGroup.k(), list, preferenceGroup.o());
        bVar.v0(new b(preferenceGroup));
        return bVar;
    }

    private List<Preference> k(PreferenceGroup preferenceGroup) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int Q0 = preferenceGroup.Q0();
        int i10 = 0;
        for (int i11 = 0; i11 < Q0; i11++) {
            Preference P0 = preferenceGroup.P0(i11);
            if (P0.L()) {
                if (n(preferenceGroup) && i10 >= preferenceGroup.N0()) {
                    arrayList2.add(P0);
                } else {
                    arrayList.add(P0);
                }
                if (!(P0 instanceof PreferenceGroup)) {
                    i10++;
                } else {
                    PreferenceGroup preferenceGroup2 = (PreferenceGroup) P0;
                    if (!preferenceGroup2.R0()) {
                        continue;
                    } else if (n(preferenceGroup) && n(preferenceGroup2)) {
                        throw new IllegalStateException("Nesting an expandable group inside of another expandable group is not supported!");
                    } else {
                        for (Preference preference : k(preferenceGroup2)) {
                            if (n(preferenceGroup) && i10 >= preferenceGroup.N0()) {
                                arrayList2.add(preference);
                            } else {
                                arrayList.add(preference);
                            }
                            i10++;
                        }
                    }
                }
            }
        }
        if (n(preferenceGroup) && i10 > preferenceGroup.N0()) {
            arrayList.add(j(preferenceGroup, arrayList2));
        }
        return arrayList;
    }

    private void l(List<Preference> list, PreferenceGroup preferenceGroup) {
        preferenceGroup.V0();
        int Q0 = preferenceGroup.Q0();
        for (int i10 = 0; i10 < Q0; i10++) {
            Preference P0 = preferenceGroup.P0(i10);
            list.add(P0);
            c cVar = new c(P0);
            if (!this.f5944g.contains(cVar)) {
                this.f5944g.add(cVar);
            }
            if (P0 instanceof PreferenceGroup) {
                PreferenceGroup preferenceGroup2 = (PreferenceGroup) P0;
                if (preferenceGroup2.R0()) {
                    l(list, preferenceGroup2);
                }
            }
            P0.t0(this);
        }
    }

    private boolean n(PreferenceGroup preferenceGroup) {
        if (preferenceGroup.N0() != Integer.MAX_VALUE) {
            return true;
        }
        return false;
    }

    @Override // androidx.preference.Preference.c
    public void a(Preference preference) {
        f(preference);
    }

    @Override // androidx.preference.PreferenceGroup.c
    public int b(Preference preference) {
        int size = this.f5943f.size();
        for (int i10 = 0; i10 < size; i10++) {
            Preference preference2 = this.f5943f.get(i10);
            if (preference2 != null && preference2.equals(preference)) {
                return i10;
            }
        }
        return -1;
    }

    @Override // androidx.preference.Preference.c
    public void c(Preference preference) {
        int indexOf = this.f5943f.indexOf(preference);
        if (indexOf != -1) {
            notifyItemChanged(indexOf, preference);
        }
    }

    @Override // androidx.preference.Preference.c
    public void f(Preference preference) {
        this.f5945h.removeCallbacks(this.f5946i);
        this.f5945h.post(this.f5946i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f5943f.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i10) {
        if (!hasStableIds()) {
            return -1L;
        }
        return m(i10).o();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i10) {
        c cVar = new c(m(i10));
        int indexOf = this.f5944g.indexOf(cVar);
        if (indexOf != -1) {
            return indexOf;
        }
        int size = this.f5944g.size();
        this.f5944g.add(cVar);
        return size;
    }

    @Override // androidx.preference.PreferenceGroup.c
    public int h(String str) {
        int size = this.f5943f.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (TextUtils.equals(str, this.f5943f.get(i10).q())) {
                return i10;
            }
        }
        return -1;
    }

    public Preference m(int i10) {
        if (i10 >= 0 && i10 < getItemCount()) {
            return this.f5943f.get(i10);
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: o */
    public void onBindViewHolder(m mVar, int i10) {
        Preference m10 = m(i10);
        mVar.f();
        m10.S(mVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: p */
    public m onCreateViewHolder(ViewGroup viewGroup, int i10) {
        c cVar = this.f5944g.get(i10);
        LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
        TypedArray obtainStyledAttributes = viewGroup.getContext().obtainStyledAttributes((AttributeSet) null, R$styleable.BackgroundStyle);
        Drawable drawable = obtainStyledAttributes.getDrawable(R$styleable.BackgroundStyle_android_selectableItemBackground);
        if (drawable == null) {
            drawable = g.a.b(viewGroup.getContext(), 17301602);
        }
        obtainStyledAttributes.recycle();
        View inflate = from.inflate(cVar.f5950a, viewGroup, false);
        if (inflate.getBackground() == null) {
            g1.t0(inflate, drawable);
        }
        ViewGroup viewGroup2 = (ViewGroup) inflate.findViewById(16908312);
        if (viewGroup2 != null) {
            int i11 = cVar.f5951b;
            if (i11 != 0) {
                from.inflate(i11, viewGroup2);
            } else {
                viewGroup2.setVisibility(8);
            }
        }
        return new m(inflate);
    }

    void q() {
        for (Preference preference : this.f5942e) {
            preference.t0(null);
        }
        ArrayList arrayList = new ArrayList(this.f5942e.size());
        this.f5942e = arrayList;
        l(arrayList, this.f5941d);
        this.f5943f = k(this.f5941d);
        k A = this.f5941d.A();
        if (A != null) {
            A.g();
        }
        notifyDataSetChanged();
        for (Preference preference2 : this.f5942e) {
            preference2.e();
        }
    }
}
