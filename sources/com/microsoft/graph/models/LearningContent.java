package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.ironsource.b9;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import javax.xml.datatype.Duration;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class LearningContent extends Entity {
    @a
    @c(alternate = {"AdditionalTags"}, value = "additionalTags")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<String> f34419d;
    @a
    @c(alternate = {"ContentWebUrl"}, value = "contentWebUrl")

    /* renamed from: e  reason: collision with root package name */
    public String f34420e;
    @a
    @c(alternate = {"Contributors"}, value = "contributors")

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<String> f34421f;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f34422g;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: h  reason: collision with root package name */
    public String f34423h;
    @a
    @c(alternate = {"Duration"}, value = IronSourceConstants.EVENTS_DURATION)

    /* renamed from: i  reason: collision with root package name */
    public Duration f34424i;
    @a
    @c(alternate = {"ExternalId"}, value = "externalId")

    /* renamed from: j  reason: collision with root package name */
    public String f34425j;
    @a
    @c(alternate = {"Format"}, value = "format")

    /* renamed from: k  reason: collision with root package name */
    public String f34426k;
    @a
    @c(alternate = {"IsActive"}, value = "isActive")

    /* renamed from: l  reason: collision with root package name */
    public Boolean f34427l;
    @a
    @c(alternate = {"IsPremium"}, value = "isPremium")

    /* renamed from: m  reason: collision with root package name */
    public Boolean f34428m;
    @a
    @c(alternate = {"IsSearchable"}, value = "isSearchable")

    /* renamed from: n  reason: collision with root package name */
    public Boolean f34429n;
    @a
    @c(alternate = {"LanguageTag"}, value = "languageTag")

    /* renamed from: o  reason: collision with root package name */
    public String f34430o;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: p  reason: collision with root package name */
    public OffsetDateTime f34431p;
    @a
    @c(alternate = {"NumberOfPages"}, value = "numberOfPages")

    /* renamed from: q  reason: collision with root package name */
    public Integer f34432q;
    @a
    @c(alternate = {"SkillTags"}, value = "skillTags")

    /* renamed from: r  reason: collision with root package name */
    public java.util.List<String> f34433r;
    @a
    @c(alternate = {"SourceName"}, value = "sourceName")

    /* renamed from: s  reason: collision with root package name */
    public String f34434s;
    @a
    @c(alternate = {"ThumbnailWebUrl"}, value = "thumbnailWebUrl")

    /* renamed from: t  reason: collision with root package name */
    public String f34435t;
    @a
    @c(alternate = {"Title"}, value = b9.h.D0)

    /* renamed from: u  reason: collision with root package name */
    public String f34436u;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
