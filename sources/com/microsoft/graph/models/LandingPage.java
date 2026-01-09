package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxEvent;
import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.requests.LandingPageDetailCollectionPage;
import com.microsoft.graph.serializer.g0;
import com.microsoft.identity.common.java.providers.oauth2.IDToken;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class LandingPage extends Entity {
    @a
    @c(alternate = {"CreatedBy"}, value = "createdBy")

    /* renamed from: d  reason: collision with root package name */
    public EmailIdentity f34400d;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f34401e;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: f  reason: collision with root package name */
    public String f34402f;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: g  reason: collision with root package name */
    public String f34403g;
    @a
    @c(alternate = {"LastModifiedBy"}, value = "lastModifiedBy")

    /* renamed from: h  reason: collision with root package name */
    public EmailIdentity f34404h;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: i  reason: collision with root package name */
    public OffsetDateTime f34405i;
    @a
    @c(alternate = {"Locale"}, value = IDToken.LOCALE)

    /* renamed from: j  reason: collision with root package name */
    public String f34406j;
    @a
    @c(alternate = {"Source"}, value = BoxEvent.FIELD_SOURCE)

    /* renamed from: k  reason: collision with root package name */
    public SimulationContentSource f34407k;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: l  reason: collision with root package name */
    public SimulationContentStatus f34408l;
    @a
    @c(alternate = {"SupportedLocales"}, value = "supportedLocales")

    /* renamed from: m  reason: collision with root package name */
    public java.util.List<String> f34409m;
    @a
    @c(alternate = {"Details"}, value = "details")

    /* renamed from: n  reason: collision with root package name */
    public LandingPageDetailCollectionPage f34410n;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("details")) {
            this.f34410n = (LandingPageDetailCollectionPage) g0Var.b(kVar.s("details"), LandingPageDetailCollectionPage.class);
        }
    }
}
