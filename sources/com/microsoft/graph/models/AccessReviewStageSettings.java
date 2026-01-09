package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AccessReviewStageSettings implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31041a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31042b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"DecisionsThatWillMoveToNextStage"}, value = "decisionsThatWillMoveToNextStage")

    /* renamed from: c  reason: collision with root package name */
    public java.util.List<String> f31043c;
    @a
    @c(alternate = {"DependsOn"}, value = "dependsOn")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<String> f31044d;
    @a
    @c(alternate = {"DurationInDays"}, value = "durationInDays")

    /* renamed from: e  reason: collision with root package name */
    public Integer f31045e;
    @a
    @c(alternate = {"FallbackReviewers"}, value = "fallbackReviewers")

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<AccessReviewReviewerScope> f31046f;
    @a
    @c(alternate = {"RecommendationInsightSettings"}, value = "recommendationInsightSettings")

    /* renamed from: g  reason: collision with root package name */
    public java.util.List<AccessReviewRecommendationInsightSetting> f31047g;
    @a
    @c(alternate = {"RecommendationsEnabled"}, value = "recommendationsEnabled")

    /* renamed from: h  reason: collision with root package name */
    public Boolean f31048h;
    @a
    @c(alternate = {"Reviewers"}, value = "reviewers")

    /* renamed from: i  reason: collision with root package name */
    public java.util.List<AccessReviewReviewerScope> f31049i;
    @a
    @c(alternate = {"StageId"}, value = "stageId")

    /* renamed from: j  reason: collision with root package name */
    public String f31050j;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31042b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
