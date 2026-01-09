package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UnifiedApprovalStage implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37906a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37907b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ApprovalStageTimeOutInDays"}, value = "approvalStageTimeOutInDays")

    /* renamed from: c  reason: collision with root package name */
    public Integer f37908c;
    @a
    @c(alternate = {"EscalationApprovers"}, value = "escalationApprovers")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<SubjectSet> f37909d;
    @a
    @c(alternate = {"EscalationTimeInMinutes"}, value = "escalationTimeInMinutes")

    /* renamed from: e  reason: collision with root package name */
    public Integer f37910e;
    @a
    @c(alternate = {"IsApproverJustificationRequired"}, value = "isApproverJustificationRequired")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f37911f;
    @a
    @c(alternate = {"IsEscalationEnabled"}, value = "isEscalationEnabled")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f37912g;
    @a
    @c(alternate = {"PrimaryApprovers"}, value = "primaryApprovers")

    /* renamed from: h  reason: collision with root package name */
    public java.util.List<SubjectSet> f37913h;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37907b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
