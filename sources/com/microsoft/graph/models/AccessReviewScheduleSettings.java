package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import javax.xml.datatype.Duration;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AccessReviewScheduleSettings implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31016a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31017b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ApplyActions"}, value = "applyActions")

    /* renamed from: c  reason: collision with root package name */
    public java.util.List<AccessReviewApplyAction> f31018c;
    @a
    @c(alternate = {"AutoApplyDecisionsEnabled"}, value = "autoApplyDecisionsEnabled")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f31019d;
    @a
    @c(alternate = {"DecisionHistoriesForReviewersEnabled"}, value = "decisionHistoriesForReviewersEnabled")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f31020e;
    @a
    @c(alternate = {"DefaultDecision"}, value = "defaultDecision")

    /* renamed from: f  reason: collision with root package name */
    public String f31021f;
    @a
    @c(alternate = {"DefaultDecisionEnabled"}, value = "defaultDecisionEnabled")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f31022g;
    @a
    @c(alternate = {"InstanceDurationInDays"}, value = "instanceDurationInDays")

    /* renamed from: h  reason: collision with root package name */
    public Integer f31023h;
    @a
    @c(alternate = {"JustificationRequiredOnApproval"}, value = "justificationRequiredOnApproval")

    /* renamed from: i  reason: collision with root package name */
    public Boolean f31024i;
    @a
    @c(alternate = {"MailNotificationsEnabled"}, value = "mailNotificationsEnabled")

    /* renamed from: j  reason: collision with root package name */
    public Boolean f31025j;
    @a
    @c(alternate = {"RecommendationInsightSettings"}, value = "recommendationInsightSettings")

    /* renamed from: k  reason: collision with root package name */
    public java.util.List<AccessReviewRecommendationInsightSetting> f31026k;
    @a
    @c(alternate = {"RecommendationLookBackDuration"}, value = "recommendationLookBackDuration")

    /* renamed from: l  reason: collision with root package name */
    public Duration f31027l;
    @a
    @c(alternate = {"RecommendationsEnabled"}, value = "recommendationsEnabled")

    /* renamed from: m  reason: collision with root package name */
    public Boolean f31028m;
    @a
    @c(alternate = {"Recurrence"}, value = "recurrence")

    /* renamed from: n  reason: collision with root package name */
    public PatternedRecurrence f31029n;
    @a
    @c(alternate = {"ReminderNotificationsEnabled"}, value = "reminderNotificationsEnabled")

    /* renamed from: o  reason: collision with root package name */
    public Boolean f31030o;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31017b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
