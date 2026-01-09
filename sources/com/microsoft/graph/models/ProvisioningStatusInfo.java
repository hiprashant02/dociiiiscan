package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ProvisioningStatusInfo implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36220a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36221b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ErrorInformation"}, value = "errorInformation")

    /* renamed from: c  reason: collision with root package name */
    public ProvisioningErrorInfo f36222c;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: d  reason: collision with root package name */
    public ProvisioningResult f36223d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36221b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
