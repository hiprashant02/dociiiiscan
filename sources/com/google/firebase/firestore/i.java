package com.google.firebase.firestore;

import android.content.Context;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.HashMap;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FirestoreMultiDbComponent.java */
/* loaded from: classes2.dex */
public class i implements com.google.firebase.f, FirebaseFirestore.a {

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, FirebaseFirestore> f18833a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private final com.google.firebase.e f18834b;

    /* renamed from: c  reason: collision with root package name */
    private final Context f18835c;

    /* renamed from: d  reason: collision with root package name */
    private final ad.a<gc.b> f18836d;

    /* renamed from: e  reason: collision with root package name */
    private final ad.a<ec.b> f18837e;

    /* renamed from: f  reason: collision with root package name */
    private final wc.k f18838f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(Context context, com.google.firebase.e eVar, ad.a<gc.b> aVar, ad.a<ec.b> aVar2, wc.k kVar) {
        this.f18835c = context;
        this.f18834b = eVar;
        this.f18836d = aVar;
        this.f18837e = aVar2;
        this.f18838f = kVar;
        eVar.h(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized FirebaseFirestore a(String str) {
        FirebaseFirestore firebaseFirestore;
        firebaseFirestore = this.f18833a.get(str);
        if (firebaseFirestore == null) {
            firebaseFirestore = FirebaseFirestore.g(this.f18835c, this.f18834b, this.f18836d, this.f18837e, str, this, this.f18838f);
            this.f18833a.put(str, firebaseFirestore);
        }
        return firebaseFirestore;
    }
}
