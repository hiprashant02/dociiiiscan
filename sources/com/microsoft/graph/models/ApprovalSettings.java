package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ApprovalSettings implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31398a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31399b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ApprovalMode"}, value = "approvalMode")

    /* renamed from: c  reason: collision with root package name */
    public String f31400c;
    @a
    @c(alternate = {"ApprovalStages"}, value = "approvalStages")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<UnifiedApprovalStage> f31401d;
    @a
    @c(alternate = {"IsApprovalRequired"}, value = "isApprovalRequired")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f31402e;
    @a
    @c(alternate = {"IsApprovalRequiredForExtension"}, value = "isApprovalRequiredForExtension")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f31403f;
    @a
    @c(alternate = {"IsRequestorJustificationRequired"}, value = "isRequestorJustificationRequired")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f31404g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31399b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
