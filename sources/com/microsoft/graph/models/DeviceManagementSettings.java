package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DeviceManagementSettings implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f33208a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f33209b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"DeviceComplianceCheckinThresholdDays"}, value = "deviceComplianceCheckinThresholdDays")

    /* renamed from: c  reason: collision with root package name */
    public Integer f33210c;
    @a
    @c(alternate = {"IsScheduledActionEnabled"}, value = "isScheduledActionEnabled")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f33211d;
    @a
    @c(alternate = {"SecureByDefault"}, value = "secureByDefault")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f33212e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f33209b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
