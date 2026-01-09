package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ProvisioningErrorInfo implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36197a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36198b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AdditionalDetails"}, value = "additionalDetails")

    /* renamed from: c  reason: collision with root package name */
    public String f36199c;
    @a
    @c(alternate = {"ErrorCategory"}, value = "errorCategory")

    /* renamed from: d  reason: collision with root package name */
    public ProvisioningStatusErrorCategory f36200d;
    @a
    @c(alternate = {"ErrorCode"}, value = "errorCode")

    /* renamed from: e  reason: collision with root package name */
    public String f36201e;
    @a
    @c(alternate = {"Reason"}, value = "reason")

    /* renamed from: f  reason: collision with root package name */
    public String f36202f;
    @a
    @c(alternate = {"RecommendedAction"}, value = "recommendedAction")

    /* renamed from: g  reason: collision with root package name */
    public String f36203g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36198b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
