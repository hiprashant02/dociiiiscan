package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.requests.AuthenticationCombinationConfigurationCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import java.util.EnumSet;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AuthenticationStrengthPolicy extends Entity {
    @a
    @c(alternate = {"AllowedCombinations"}, value = "allowedCombinations")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<EnumSet<AuthenticationMethodModes>> f31679d;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f31680e;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: f  reason: collision with root package name */
    public String f31681f;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: g  reason: collision with root package name */
    public String f31682g;
    @a
    @c(alternate = {"ModifiedDateTime"}, value = "modifiedDateTime")

    /* renamed from: h  reason: collision with root package name */
    public OffsetDateTime f31683h;
    @a
    @c(alternate = {"PolicyType"}, value = "policyType")

    /* renamed from: i  reason: collision with root package name */
    public AuthenticationStrengthPolicyType f31684i;
    @a
    @c(alternate = {"RequirementsSatisfied"}, value = "requirementsSatisfied")

    /* renamed from: j  reason: collision with root package name */
    public EnumSet<AuthenticationStrengthRequirements> f31685j;
    @a
    @c(alternate = {"CombinationConfigurations"}, value = "combinationConfigurations")

    /* renamed from: k  reason: collision with root package name */
    public AuthenticationCombinationConfigurationCollectionPage f31686k;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("combinationConfigurations")) {
            this.f31686k = (AuthenticationCombinationConfigurationCollectionPage) g0Var.b(kVar.s("combinationConfigurations"), AuthenticationCombinationConfigurationCollectionPage.class);
        }
    }
}
