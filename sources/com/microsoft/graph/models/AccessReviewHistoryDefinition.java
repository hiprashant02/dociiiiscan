package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.mediationsdk.d;
import com.microsoft.graph.requests.AccessReviewHistoryInstanceCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AccessReviewHistoryDefinition extends Entity {
    @a
    @c(alternate = {"CreatedBy"}, value = "createdBy")

    /* renamed from: d  reason: collision with root package name */
    public UserIdentity f30925d;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f30926e;
    @a
    @c(alternate = {"Decisions"}, value = "decisions")

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<AccessReviewHistoryDecisionFilter> f30927f;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: g  reason: collision with root package name */
    public String f30928g;
    @a
    @c(alternate = {"ReviewHistoryPeriodEndDateTime"}, value = "reviewHistoryPeriodEndDateTime")

    /* renamed from: h  reason: collision with root package name */
    public OffsetDateTime f30929h;
    @a
    @c(alternate = {"ReviewHistoryPeriodStartDateTime"}, value = "reviewHistoryPeriodStartDateTime")

    /* renamed from: i  reason: collision with root package name */
    public OffsetDateTime f30930i;
    @a
    @c(alternate = {"ScheduleSettings"}, value = "scheduleSettings")

    /* renamed from: j  reason: collision with root package name */
    public AccessReviewHistoryScheduleSettings f30931j;
    @a
    @c(alternate = {"Scopes"}, value = "scopes")

    /* renamed from: k  reason: collision with root package name */
    public java.util.List<AccessReviewScope> f30932k;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: l  reason: collision with root package name */
    public AccessReviewHistoryStatus f30933l;
    @a
    @c(alternate = {"Instances"}, value = d.f25433k)

    /* renamed from: m  reason: collision with root package name */
    public AccessReviewHistoryInstanceCollectionPage f30934m;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v(d.f25433k)) {
            this.f30934m = (AccessReviewHistoryInstanceCollectionPage) g0Var.b(kVar.s(d.f25433k), AccessReviewHistoryInstanceCollectionPage.class);
        }
    }
}
