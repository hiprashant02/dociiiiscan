package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxEvent;
import com.box.androidsdk.content.models.BoxItem;
import com.box.androidsdk.content.models.BoxUser;
import com.google.gson.k;
import com.ironsource.ge;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Payload extends Entity {
    @a
    @c(alternate = {"Brand"}, value = "brand")

    /* renamed from: d  reason: collision with root package name */
    public PayloadBrand f35572d;
    @a
    @c(alternate = {"Complexity"}, value = "complexity")

    /* renamed from: e  reason: collision with root package name */
    public PayloadComplexity f35573e;
    @a
    @c(alternate = {"CreatedBy"}, value = "createdBy")

    /* renamed from: f  reason: collision with root package name */
    public EmailIdentity f35574f;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f35575g;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: h  reason: collision with root package name */
    public String f35576h;
    @a
    @c(alternate = {"Detail"}, value = "detail")

    /* renamed from: i  reason: collision with root package name */
    public PayloadDetail f35577i;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: j  reason: collision with root package name */
    public String f35578j;
    @a
    @c(alternate = {"Industry"}, value = "industry")

    /* renamed from: k  reason: collision with root package name */
    public PayloadIndustry f35579k;
    @a
    @c(alternate = {"IsAutomated"}, value = "isAutomated")

    /* renamed from: l  reason: collision with root package name */
    public Boolean f35580l;
    @a
    @c(alternate = {"IsControversial"}, value = "isControversial")

    /* renamed from: m  reason: collision with root package name */
    public Boolean f35581m;
    @a
    @c(alternate = {"IsCurrentEvent"}, value = "isCurrentEvent")

    /* renamed from: n  reason: collision with root package name */
    public Boolean f35582n;
    @a
    @c(alternate = {"Language"}, value = BoxUser.FIELD_LANGUAGE)

    /* renamed from: o  reason: collision with root package name */
    public String f35583o;
    @a
    @c(alternate = {"LastModifiedBy"}, value = "lastModifiedBy")

    /* renamed from: p  reason: collision with root package name */
    public EmailIdentity f35584p;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: q  reason: collision with root package name */
    public OffsetDateTime f35585q;
    @a
    @c(alternate = {"PayloadTags"}, value = "payloadTags")

    /* renamed from: r  reason: collision with root package name */
    public java.util.List<String> f35586r;
    @a
    @c(alternate = {"Platform"}, value = ge.G)

    /* renamed from: s  reason: collision with root package name */
    public PayloadDeliveryPlatform f35587s;
    @a
    @c(alternate = {"PredictedCompromiseRate"}, value = "predictedCompromiseRate")

    /* renamed from: t  reason: collision with root package name */
    public Double f35588t;
    @a
    @c(alternate = {"SimulationAttackType"}, value = "simulationAttackType")

    /* renamed from: u  reason: collision with root package name */
    public SimulationAttackType f35589u;
    @a
    @c(alternate = {"Source"}, value = BoxEvent.FIELD_SOURCE)

    /* renamed from: v  reason: collision with root package name */
    public SimulationContentSource f35590v;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: w  reason: collision with root package name */
    public SimulationContentStatus f35591w;
    @a
    @c(alternate = {"Technique"}, value = "technique")

    /* renamed from: x  reason: collision with root package name */
    public SimulationAttackTechnique f35592x;
    @a
    @c(alternate = {"Theme"}, value = "theme")

    /* renamed from: y  reason: collision with root package name */
    public PayloadTheme f35593y;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
