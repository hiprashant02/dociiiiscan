package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SynchronizationLinkedObjects implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37408a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37409b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Manager"}, value = "manager")

    /* renamed from: c  reason: collision with root package name */
    public SynchronizationJobSubject f37410c;
    @a
    @c(alternate = {"Members"}, value = "members")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<SynchronizationJobSubject> f37411d;
    @a
    @c(alternate = {"Owners"}, value = "owners")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<SynchronizationJobSubject> f37412e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37409b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
