package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import java.util.UUID;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AssignedPlan implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31432a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31433b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AssignedDateTime"}, value = "assignedDateTime")

    /* renamed from: c  reason: collision with root package name */
    public OffsetDateTime f31434c;
    @a
    @c(alternate = {"CapabilityStatus"}, value = "capabilityStatus")

    /* renamed from: d  reason: collision with root package name */
    public String f31435d;
    @a
    @c(alternate = {"Service"}, value = "service")

    /* renamed from: e  reason: collision with root package name */
    public String f31436e;
    @a
    @c(alternate = {"ServicePlanId"}, value = "servicePlanId")

    /* renamed from: f  reason: collision with root package name */
    public UUID f31437f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31433b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
