package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.requests.AuthenticationMethodConfigurationCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AuthenticationMethodsPolicy extends Entity {
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: d  reason: collision with root package name */
    public String f31659d;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: e  reason: collision with root package name */
    public String f31660e;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: f  reason: collision with root package name */
    public OffsetDateTime f31661f;
    @a
    @c(alternate = {"PolicyMigrationState"}, value = "policyMigrationState")

    /* renamed from: g  reason: collision with root package name */
    public AuthenticationMethodsPolicyMigrationState f31662g;
    @a
    @c(alternate = {"PolicyVersion"}, value = "policyVersion")

    /* renamed from: h  reason: collision with root package name */
    public String f31663h;
    @a
    @c(alternate = {"ReconfirmationInDays"}, value = "reconfirmationInDays")

    /* renamed from: i  reason: collision with root package name */
    public Integer f31664i;
    @a
    @c(alternate = {"RegistrationEnforcement"}, value = "registrationEnforcement")

    /* renamed from: j  reason: collision with root package name */
    public RegistrationEnforcement f31665j;
    @a
    @c(alternate = {"AuthenticationMethodConfigurations"}, value = "authenticationMethodConfigurations")

    /* renamed from: k  reason: collision with root package name */
    public AuthenticationMethodConfigurationCollectionPage f31666k;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("authenticationMethodConfigurations")) {
            this.f31666k = (AuthenticationMethodConfigurationCollectionPage) g0Var.b(kVar.s("authenticationMethodConfigurations"), AuthenticationMethodConfigurationCollectionPage.class);
        }
    }
}
