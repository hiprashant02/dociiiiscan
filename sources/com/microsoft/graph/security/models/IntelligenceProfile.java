package com.microsoft.graph.security.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.models.Entity;
import com.microsoft.graph.security.requests.IntelligenceProfileIndicatorCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import java.util.List;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class IntelligenceProfile extends Entity {
    @a
    @c(alternate = {"Aliases"}, value = "aliases")

    /* renamed from: d  reason: collision with root package name */
    public List<String> f39737d;
    @a
    @c(alternate = {"CountriesOrRegionsOfOrigin"}, value = "countriesOrRegionsOfOrigin")

    /* renamed from: e  reason: collision with root package name */
    public List<IntelligenceProfileCountryOrRegionOfOrigin> f39738e;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: f  reason: collision with root package name */
    public FormattedContent f39739f;
    @a
    @c(alternate = {"FirstActiveDateTime"}, value = "firstActiveDateTime")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f39740g;
    @a
    @c(alternate = {"Kind"}, value = "kind")

    /* renamed from: h  reason: collision with root package name */
    public IntelligenceProfileKind f39741h;
    @a
    @c(alternate = {"Summary"}, value = "summary")

    /* renamed from: i  reason: collision with root package name */
    public FormattedContent f39742i;
    @a
    @c(alternate = {"Targets"}, value = "targets")

    /* renamed from: j  reason: collision with root package name */
    public List<String> f39743j;
    @a
    @c(alternate = {"Title"}, value = b9.h.D0)

    /* renamed from: k  reason: collision with root package name */
    public String f39744k;
    @a
    @c(alternate = {"Tradecraft"}, value = "tradecraft")

    /* renamed from: l  reason: collision with root package name */
    public FormattedContent f39745l;

    /* renamed from: m  reason: collision with root package name */
    public IntelligenceProfileIndicatorCollectionPage f39746m;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("indicators")) {
            this.f39746m = (IntelligenceProfileIndicatorCollectionPage) g0Var.b(kVar.s("indicators"), IntelligenceProfileIndicatorCollectionPage.class);
        }
    }
}
