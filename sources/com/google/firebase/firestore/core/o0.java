package com.google.firebase.firestore.core;

import java.util.List;
/* compiled from: ViewChange.java */
/* loaded from: classes2.dex */
public class o0 {

    /* renamed from: a  reason: collision with root package name */
    private final ViewSnapshot f18786a;

    /* renamed from: b  reason: collision with root package name */
    private final List<LimboDocumentChange> f18787b;

    public o0(ViewSnapshot viewSnapshot, List<LimboDocumentChange> list) {
        this.f18786a = viewSnapshot;
        this.f18787b = list;
    }

    public List<LimboDocumentChange> a() {
        return this.f18787b;
    }

    public ViewSnapshot b() {
        return this.f18786a;
    }
}
