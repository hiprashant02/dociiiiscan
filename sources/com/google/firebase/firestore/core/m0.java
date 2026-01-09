package com.google.firebase.firestore.core;

import java.util.Comparator;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class m0 implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n0 f18763a;

    public /* synthetic */ m0(n0 n0Var) {
        this.f18763a = n0Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return n0.a(this.f18763a, (DocumentViewChange) obj, (DocumentViewChange) obj2);
    }
}
