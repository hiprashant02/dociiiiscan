package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.ThreatAssessmentRequestCollectionPage;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class InformationProtection implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f34058a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f34059b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Bitlocker"}, value = "bitlocker")

    /* renamed from: c  reason: collision with root package name */
    public Bitlocker f34060c;
    @a
    @c(alternate = {"ThreatAssessmentRequests"}, value = "threatAssessmentRequests")

    /* renamed from: d  reason: collision with root package name */
    public ThreatAssessmentRequestCollectionPage f34061d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f34059b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("threatAssessmentRequests")) {
            this.f34061d = (ThreatAssessmentRequestCollectionPage) g0Var.b(kVar.s("threatAssessmentRequests"), ThreatAssessmentRequestCollectionPage.class);
        }
    }
}
