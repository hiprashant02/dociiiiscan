package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class VmMetadata implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f40014a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f40015b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"CloudProvider"}, value = "cloudProvider")

    /* renamed from: c  reason: collision with root package name */
    public VmCloudProvider f40016c;
    @a
    @c(alternate = {"ResourceId"}, value = "resourceId")

    /* renamed from: d  reason: collision with root package name */
    public String f40017d;
    @a
    @c(alternate = {"SubscriptionId"}, value = "subscriptionId")

    /* renamed from: e  reason: collision with root package name */
    public String f40018e;
    @a
    @c(alternate = {"VmId"}, value = "vmId")

    /* renamed from: f  reason: collision with root package name */
    public String f40019f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f40015b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
