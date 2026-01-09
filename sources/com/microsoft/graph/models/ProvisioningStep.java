package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ProvisioningStep implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36224a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36225b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: c  reason: collision with root package name */
    public String f36226c;
    @a
    @c(alternate = {"Details"}, value = "details")

    /* renamed from: d  reason: collision with root package name */
    public DetailsInfo f36227d;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: e  reason: collision with root package name */
    public String f36228e;
    @a
    @c(alternate = {"ProvisioningStepType"}, value = "provisioningStepType")

    /* renamed from: f  reason: collision with root package name */
    public ProvisioningStepType f36229f;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: g  reason: collision with root package name */
    public ProvisioningResult f36230g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36225b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
