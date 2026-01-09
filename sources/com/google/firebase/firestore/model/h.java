package com.google.firebase.firestore.model;

import com.google.firestore.v1.Value;
import java.util.Comparator;
/* compiled from: Document.java */
/* loaded from: classes2.dex */
public interface h {

    /* renamed from: a */
    public static final Comparator<h> f19113a = new g();

    static /* synthetic */ int d(h hVar, h hVar2) {
        return hVar.getKey().compareTo(hVar2.getKey());
    }

    MutableDocument a();

    boolean b();

    boolean c();

    boolean e();

    boolean g();

    q getData();

    k getKey();

    boolean h();

    t i();

    boolean j();

    t k();

    Value l(p pVar);
}
