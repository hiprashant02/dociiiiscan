package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.util.UUID;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ServicePlanInfo implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36872a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36873b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AppliesTo"}, value = "appliesTo")

    /* renamed from: c  reason: collision with root package name */
    public String f36874c;
    @a
    @c(alternate = {"ProvisioningStatus"}, value = "provisioningStatus")

    /* renamed from: d  reason: collision with root package name */
    public String f36875d;
    @a
    @c(alternate = {"ServicePlanId"}, value = "servicePlanId")

    /* renamed from: e  reason: collision with root package name */
    public UUID f36876e;
    @a
    @c(alternate = {"ServicePlanName"}, value = "servicePlanName")

    /* renamed from: f  reason: collision with root package name */
    public String f36877f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36873b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
