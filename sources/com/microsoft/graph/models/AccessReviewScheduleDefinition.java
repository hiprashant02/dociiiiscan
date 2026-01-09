package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.mediationsdk.d;
import com.microsoft.graph.requests.AccessReviewInstanceCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AccessReviewScheduleDefinition extends Entity {
    @a
    @c(alternate = {"AdditionalNotificationRecipients"}, value = "additionalNotificationRecipients")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<AccessReviewNotificationRecipientItem> f31001d;
    @a
    @c(alternate = {"CreatedBy"}, value = "createdBy")

    /* renamed from: e  reason: collision with root package name */
    public UserIdentity f31002e;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: f  reason: collision with root package name */
    public OffsetDateTime f31003f;
    @a
    @c(alternate = {"DescriptionForAdmins"}, value = "descriptionForAdmins")

    /* renamed from: g  reason: collision with root package name */
    public String f31004g;
    @a
    @c(alternate = {"DescriptionForReviewers"}, value = "descriptionForReviewers")

    /* renamed from: h  reason: collision with root package name */
    public String f31005h;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: i  reason: collision with root package name */
    public String f31006i;
    @a
    @c(alternate = {"FallbackReviewers"}, value = "fallbackReviewers")

    /* renamed from: j  reason: collision with root package name */
    public java.util.List<AccessReviewReviewerScope> f31007j;
    @a
    @c(alternate = {"InstanceEnumerationScope"}, value = "instanceEnumerationScope")

    /* renamed from: k  reason: collision with root package name */
    public AccessReviewScope f31008k;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: l  reason: collision with root package name */
    public OffsetDateTime f31009l;
    @a
    @c(alternate = {"Reviewers"}, value = "reviewers")

    /* renamed from: m  reason: collision with root package name */
    public java.util.List<AccessReviewReviewerScope> f31010m;
    @a
    @c(alternate = {"Scope"}, value = "scope")

    /* renamed from: n  reason: collision with root package name */
    public AccessReviewScope f31011n;
    @a
    @c(alternate = {"Settings"}, value = "settings")

    /* renamed from: o  reason: collision with root package name */
    public AccessReviewScheduleSettings f31012o;
    @a
    @c(alternate = {"StageSettings"}, value = "stageSettings")

    /* renamed from: p  reason: collision with root package name */
    public java.util.List<AccessReviewStageSettings> f31013p;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: q  reason: collision with root package name */
    public String f31014q;
    @a
    @c(alternate = {"Instances"}, value = d.f25433k)

    /* renamed from: r  reason: collision with root package name */
    public AccessReviewInstanceCollectionPage f31015r;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v(d.f25433k)) {
            this.f31015r = (AccessReviewInstanceCollectionPage) g0Var.b(kVar.s(d.f25433k), AccessReviewInstanceCollectionPage.class);
        }
    }
}
