package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import java.util.UUID;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class LicenseAssignmentState implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f34454a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f34455b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AssignedByGroup"}, value = "assignedByGroup")

    /* renamed from: c  reason: collision with root package name */
    public String f34456c;
    @a
    @c(alternate = {"DisabledPlans"}, value = "disabledPlans")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<UUID> f34457d;
    @a
    @c(alternate = {"Error"}, value = "error")

    /* renamed from: e  reason: collision with root package name */
    public String f34458e;
    @a
    @c(alternate = {"LastUpdatedDateTime"}, value = "lastUpdatedDateTime")

    /* renamed from: f  reason: collision with root package name */
    public OffsetDateTime f34459f;
    @a
    @c(alternate = {"SkuId"}, value = "skuId")

    /* renamed from: g  reason: collision with root package name */
    public UUID f34460g;
    @a
    @c(alternate = {"State"}, value = "state")

    /* renamed from: h  reason: collision with root package name */
    public String f34461h;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f34455b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
