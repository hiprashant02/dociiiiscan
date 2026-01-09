package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxEvent;
import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.requests.TrainingLanguageDetailCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Training extends Entity {
    @a
    @c(alternate = {"AvailabilityStatus"}, value = "availabilityStatus")

    /* renamed from: d  reason: collision with root package name */
    public TrainingAvailabilityStatus f37868d;
    @a
    @c(alternate = {"CreatedBy"}, value = "createdBy")

    /* renamed from: e  reason: collision with root package name */
    public EmailIdentity f37869e;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: f  reason: collision with root package name */
    public OffsetDateTime f37870f;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: g  reason: collision with root package name */
    public String f37871g;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: h  reason: collision with root package name */
    public String f37872h;
    @a
    @c(alternate = {"DurationInMinutes"}, value = "durationInMinutes")

    /* renamed from: i  reason: collision with root package name */
    public Integer f37873i;
    @a
    @c(alternate = {"HasEvaluation"}, value = "hasEvaluation")

    /* renamed from: j  reason: collision with root package name */
    public Boolean f37874j;
    @a
    @c(alternate = {"LastModifiedBy"}, value = "lastModifiedBy")

    /* renamed from: k  reason: collision with root package name */
    public EmailIdentity f37875k;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: l  reason: collision with root package name */
    public OffsetDateTime f37876l;
    @a
    @c(alternate = {"Source"}, value = BoxEvent.FIELD_SOURCE)

    /* renamed from: m  reason: collision with root package name */
    public SimulationContentSource f37877m;
    @a
    @c(alternate = {"SupportedLocales"}, value = "supportedLocales")

    /* renamed from: n  reason: collision with root package name */
    public java.util.List<String> f37878n;
    @a
    @c(alternate = {"Tags"}, value = BoxItem.FIELD_TAGS)

    /* renamed from: o  reason: collision with root package name */
    public java.util.List<String> f37879o;
    @a
    @c(alternate = {"Type"}, value = "type")

    /* renamed from: p  reason: collision with root package name */
    public TrainingType f37880p;
    @a
    @c(alternate = {"LanguageDetails"}, value = "languageDetails")

    /* renamed from: q  reason: collision with root package name */
    public TrainingLanguageDetailCollectionPage f37881q;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("languageDetails")) {
            this.f37881q = (TrainingLanguageDetailCollectionPage) g0Var.b(kVar.s("languageDetails"), TrainingLanguageDetailCollectionPage.class);
        }
    }
}
