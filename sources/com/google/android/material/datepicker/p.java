package com.google.android.material.datepicker;

import androidx.fragment.app.Fragment;
import java.util.LinkedHashSet;
/* compiled from: PickerFragment.java */
/* loaded from: classes3.dex */
abstract class p<S> extends Fragment {

    /* renamed from: a  reason: collision with root package name */
    protected final LinkedHashSet<o<S>> f17273a = new LinkedHashSet<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean q(o<S> oVar) {
        return this.f17273a.add(oVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r() {
        this.f17273a.clear();
    }
}
