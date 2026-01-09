package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ServiceProvisioningError implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36932a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36933b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: c  reason: collision with root package name */
    public OffsetDateTime f36934c;
    @a
    @c(alternate = {"IsResolved"}, value = "isResolved")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f36935d;
    @a
    @c(alternate = {"ServiceInstance"}, value = "serviceInstance")

    /* renamed from: e  reason: collision with root package name */
    public String f36936e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36933b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
