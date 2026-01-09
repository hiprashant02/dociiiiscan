package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TeamsAppDefinition extends Entity {
    @a
    @c(alternate = {"Authorization"}, value = "authorization")

    /* renamed from: d  reason: collision with root package name */
    public TeamsAppAuthorization f37598d;
    @a
    @c(alternate = {"CreatedBy"}, value = "createdBy")

    /* renamed from: e  reason: collision with root package name */
    public IdentitySet f37599e;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: f  reason: collision with root package name */
    public String f37600f;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: g  reason: collision with root package name */
    public String f37601g;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: h  reason: collision with root package name */
    public OffsetDateTime f37602h;
    @a
    @c(alternate = {"PublishingState"}, value = "publishingState")

    /* renamed from: i  reason: collision with root package name */
    public TeamsAppPublishingState f37603i;
    @a
    @c(alternate = {"ShortDescription"}, value = "shortDescription")

    /* renamed from: j  reason: collision with root package name */
    public String f37604j;
    @a
    @c(alternate = {"TeamsAppId"}, value = "teamsAppId")

    /* renamed from: k  reason: collision with root package name */
    public String f37605k;
    @a
    @c(alternate = {"Version"}, value = "version")

    /* renamed from: l  reason: collision with root package name */
    public String f37606l;
    @a
    @c(alternate = {"Bot"}, value = "bot")

    /* renamed from: m  reason: collision with root package name */
    public TeamworkBot f37607m;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
