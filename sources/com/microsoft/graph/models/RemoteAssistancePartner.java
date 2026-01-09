package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class RemoteAssistancePartner extends Entity {
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: d  reason: collision with root package name */
    public String f36363d;
    @a
    @c(alternate = {"LastConnectionDateTime"}, value = "lastConnectionDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f36364e;
    @a
    @c(alternate = {"OnboardingStatus"}, value = "onboardingStatus")

    /* renamed from: f  reason: collision with root package name */
    public RemoteAssistanceOnboardingStatus f36365f;
    @a
    @c(alternate = {"OnboardingUrl"}, value = "onboardingUrl")

    /* renamed from: g  reason: collision with root package name */
    public String f36366g;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
