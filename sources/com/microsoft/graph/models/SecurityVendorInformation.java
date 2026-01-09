package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SecurityVendorInformation implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36816a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36817b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Provider"}, value = IronSourceConstants.EVENTS_PROVIDER)

    /* renamed from: c  reason: collision with root package name */
    public String f36818c;
    @a
    @c(alternate = {"ProviderVersion"}, value = "providerVersion")

    /* renamed from: d  reason: collision with root package name */
    public String f36819d;
    @a
    @c(alternate = {"SubProvider"}, value = "subProvider")

    /* renamed from: e  reason: collision with root package name */
    public String f36820e;
    @a
    @c(alternate = {"Vendor"}, value = "vendor")

    /* renamed from: f  reason: collision with root package name */
    public String f36821f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36817b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
