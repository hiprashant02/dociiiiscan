package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import javax.xml.datatype.Duration;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AccessPackageApprovalStage implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f30747a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f30748b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"DurationBeforeAutomaticDenial"}, value = "durationBeforeAutomaticDenial")

    /* renamed from: c  reason: collision with root package name */
    public Duration f30749c;
    @a
    @c(alternate = {"DurationBeforeEscalation"}, value = "durationBeforeEscalation")

    /* renamed from: d  reason: collision with root package name */
    public Duration f30750d;
    @a
    @c(alternate = {"EscalationApprovers"}, value = "escalationApprovers")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<SubjectSet> f30751e;
    @a
    @c(alternate = {"FallbackEscalationApprovers"}, value = "fallbackEscalationApprovers")

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<SubjectSet> f30752f;
    @a
    @c(alternate = {"FallbackPrimaryApprovers"}, value = "fallbackPrimaryApprovers")

    /* renamed from: g  reason: collision with root package name */
    public java.util.List<SubjectSet> f30753g;
    @a
    @c(alternate = {"IsApproverJustificationRequired"}, value = "isApproverJustificationRequired")

    /* renamed from: h  reason: collision with root package name */
    public Boolean f30754h;
    @a
    @c(alternate = {"IsEscalationEnabled"}, value = "isEscalationEnabled")

    /* renamed from: i  reason: collision with root package name */
    public Boolean f30755i;
    @a
    @c(alternate = {"PrimaryApprovers"}, value = "primaryApprovers")

    /* renamed from: j  reason: collision with root package name */
    public java.util.List<SubjectSet> f30756j;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f30748b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
