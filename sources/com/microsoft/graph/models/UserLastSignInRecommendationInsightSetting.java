package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import javax.xml.datatype.Duration;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UserLastSignInRecommendationInsightSetting extends AccessReviewRecommendationInsightSetting {
    @a
    @c(alternate = {"RecommendationLookBackDuration"}, value = "recommendationLookBackDuration")

    /* renamed from: c  reason: collision with root package name */
    public Duration f38416c;
    @a
    @c(alternate = {"SignInScope"}, value = "signInScope")

    /* renamed from: d  reason: collision with root package name */
    public UserSignInRecommendationScope f38417d;

    @Override // com.microsoft.graph.models.AccessReviewRecommendationInsightSetting, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
