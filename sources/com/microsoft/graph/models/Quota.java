package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Quota implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36265a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36266b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Deleted"}, value = "deleted")

    /* renamed from: c  reason: collision with root package name */
    public Long f36267c;
    @a
    @c(alternate = {"Remaining"}, value = "remaining")

    /* renamed from: d  reason: collision with root package name */
    public Long f36268d;
    @a
    @c(alternate = {"State"}, value = "state")

    /* renamed from: e  reason: collision with root package name */
    public String f36269e;
    @a
    @c(alternate = {"StoragePlanInformation"}, value = "storagePlanInformation")

    /* renamed from: f  reason: collision with root package name */
    public StoragePlanInformation f36270f;
    @a
    @c(alternate = {"Total"}, value = b9.h.f23630l)

    /* renamed from: g  reason: collision with root package name */
    public Long f36271g;
    @a
    @c(alternate = {"Used"}, value = "used")

    /* renamed from: h  reason: collision with root package name */
    public Long f36272h;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36266b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
