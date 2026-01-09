package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.SecureScoreCollectionPage;
import com.microsoft.graph.requests.SecureScoreControlProfileCollectionPage;
import com.microsoft.graph.requests.SubjectRightsRequestCollectionPage;
import com.microsoft.graph.security.models.CasesRoot;
import com.microsoft.graph.security.models.ThreatIntelligence;
import com.microsoft.graph.security.models.TriggerTypesRoot;
import com.microsoft.graph.security.models.TriggersRoot;
import com.microsoft.graph.security.requests.AlertCollectionPage;
import com.microsoft.graph.security.requests.IncidentCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Security extends Entity {
    @a
    @c(alternate = {"SubjectRightsRequests"}, value = "subjectRightsRequests")

    /* renamed from: d  reason: collision with root package name */
    public SubjectRightsRequestCollectionPage f36801d;
    @a
    @c(alternate = {"Cases"}, value = "cases")

    /* renamed from: e  reason: collision with root package name */
    public CasesRoot f36802e;
    @a
    @c(alternate = {"Alerts_v2"}, value = "alerts_v2")

    /* renamed from: f  reason: collision with root package name */
    public AlertCollectionPage f36803f;
    @a
    @c(alternate = {"Incidents"}, value = "incidents")

    /* renamed from: g  reason: collision with root package name */
    public IncidentCollectionPage f36804g;
    @a
    @c(alternate = {"AttackSimulation"}, value = "attackSimulation")

    /* renamed from: h  reason: collision with root package name */
    public AttackSimulationRoot f36805h;
    @a
    @c(alternate = {"Triggers"}, value = "triggers")

    /* renamed from: i  reason: collision with root package name */
    public TriggersRoot f36806i;
    @a
    @c(alternate = {"TriggerTypes"}, value = "triggerTypes")

    /* renamed from: j  reason: collision with root package name */
    public TriggerTypesRoot f36807j;
    @a
    @c(alternate = {"Alerts"}, value = "alerts")

    /* renamed from: k  reason: collision with root package name */
    public com.microsoft.graph.requests.AlertCollectionPage f36808k;
    @a
    @c(alternate = {"SecureScoreControlProfiles"}, value = "secureScoreControlProfiles")

    /* renamed from: l  reason: collision with root package name */
    public SecureScoreControlProfileCollectionPage f36809l;
    @a
    @c(alternate = {"SecureScores"}, value = "secureScores")

    /* renamed from: m  reason: collision with root package name */
    public SecureScoreCollectionPage f36810m;
    @a
    @c(alternate = {"ThreatIntelligence"}, value = "threatIntelligence")

    /* renamed from: n  reason: collision with root package name */
    public ThreatIntelligence f36811n;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("subjectRightsRequests")) {
            this.f36801d = (SubjectRightsRequestCollectionPage) g0Var.b(kVar.s("subjectRightsRequests"), SubjectRightsRequestCollectionPage.class);
        }
        if (kVar.v("alerts_v2")) {
            this.f36803f = (AlertCollectionPage) g0Var.b(kVar.s("alerts_v2"), AlertCollectionPage.class);
        }
        if (kVar.v("incidents")) {
            this.f36804g = (IncidentCollectionPage) g0Var.b(kVar.s("incidents"), IncidentCollectionPage.class);
        }
        if (kVar.v("alerts")) {
            this.f36808k = (com.microsoft.graph.requests.AlertCollectionPage) g0Var.b(kVar.s("alerts"), com.microsoft.graph.requests.AlertCollectionPage.class);
        }
        if (kVar.v("secureScoreControlProfiles")) {
            this.f36809l = (SecureScoreControlProfileCollectionPage) g0Var.b(kVar.s("secureScoreControlProfiles"), SecureScoreControlProfileCollectionPage.class);
        }
        if (kVar.v("secureScores")) {
            this.f36810m = (SecureScoreCollectionPage) g0Var.b(kVar.s("secureScores"), SecureScoreCollectionPage.class);
        }
    }
}
