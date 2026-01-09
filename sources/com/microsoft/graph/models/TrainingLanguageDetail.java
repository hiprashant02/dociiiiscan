package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import com.microsoft.identity.common.java.providers.oauth2.IDToken;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TrainingLanguageDetail extends Entity {
    @a
    @c(alternate = {"Content"}, value = "content")

    /* renamed from: d  reason: collision with root package name */
    public String f37886d;
    @a
    @c(alternate = {"CreatedBy"}, value = "createdBy")

    /* renamed from: e  reason: collision with root package name */
    public EmailIdentity f37887e;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: f  reason: collision with root package name */
    public OffsetDateTime f37888f;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: g  reason: collision with root package name */
    public String f37889g;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: h  reason: collision with root package name */
    public String f37890h;
    @a
    @c(alternate = {"IsDefaultLangauge"}, value = "isDefaultLangauge")

    /* renamed from: i  reason: collision with root package name */
    public Boolean f37891i;
    @a
    @c(alternate = {"LastModifiedBy"}, value = "lastModifiedBy")

    /* renamed from: j  reason: collision with root package name */
    public EmailIdentity f37892j;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: k  reason: collision with root package name */
    public OffsetDateTime f37893k;
    @a
    @c(alternate = {"Locale"}, value = IDToken.LOCALE)

    /* renamed from: l  reason: collision with root package name */
    public String f37894l;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
