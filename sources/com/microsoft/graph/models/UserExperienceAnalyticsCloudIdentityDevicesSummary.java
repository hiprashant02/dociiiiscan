package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UserExperienceAnalyticsCloudIdentityDevicesSummary implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f38247a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f38248b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"DeviceWithoutCloudIdentityCount"}, value = "deviceWithoutCloudIdentityCount")

    /* renamed from: c  reason: collision with root package name */
    public Integer f38249c;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f38248b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
