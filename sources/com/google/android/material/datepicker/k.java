package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
/* compiled from: MaterialTextInputPicker.java */
/* loaded from: classes3.dex */
public final class k<S> extends p<S> {

    /* renamed from: b  reason: collision with root package name */
    private int f17245b;

    /* renamed from: c  reason: collision with root package name */
    private d<S> f17246c;

    /* renamed from: d  reason: collision with root package name */
    private com.google.android.material.datepicker.a f17247d;

    /* compiled from: MaterialTextInputPicker.java */
    /* loaded from: classes3.dex */
    class a extends o<S> {
        a() {
        }

        @Override // com.google.android.material.datepicker.o
        public void a(S s10) {
            Iterator<o<S>> it2 = k.this.f17273a.iterator();
            while (it2.hasNext()) {
                it2.next().a(s10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> k<T> s(d<T> dVar, int i10, com.google.android.material.datepicker.a aVar) {
        k<T> kVar = new k<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i10);
        bundle.putParcelable("DATE_SELECTOR_KEY", dVar);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", aVar);
        kVar.setArguments(bundle);
        return kVar;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f17245b = bundle.getInt("THEME_RES_ID_KEY");
        this.f17246c = (d) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f17247d = (com.google.android.material.datepicker.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return this.f17246c.I0(layoutInflater.cloneInContext(new ContextThemeWrapper(getContext(), this.f17245b)), viewGroup, bundle, this.f17247d, new a());
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f17245b);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f17246c);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f17247d);
    }
}
