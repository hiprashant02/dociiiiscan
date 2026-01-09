package com.google.firebase.firestore.model;

import java.util.Comparator;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class l implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Comparator f19118a;

    public /* synthetic */ l(Comparator comparator) {
        this.f19118a = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return m.a(this.f19118a, (h) obj, (h) obj2);
    }
}
