package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import com.microsoft.identity.common.java.providers.oauth2.OpenIdProviderConfiguration;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class FederatedIdentityCredential extends Entity {
    @a
    @c(alternate = {"Audiences"}, value = "audiences")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<String> f33768d;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: e  reason: collision with root package name */
    public String f33769e;
    @a
    @c(alternate = {"Issuer"}, value = OpenIdProviderConfiguration.SerializedNames.ISSUER)

    /* renamed from: f  reason: collision with root package name */
    public String f33770f;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: g  reason: collision with root package name */
    public String f33771g;
    @a
    @c(alternate = {"Subject"}, value = "subject")

    /* renamed from: h  reason: collision with root package name */
    public String f33772h;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
