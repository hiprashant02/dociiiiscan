package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxUser;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import com.microsoft.identity.common.java.providers.oauth2.IDToken;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class EndUserNotificationDetail extends Entity {
    @a
    @c(alternate = {"EmailContent"}, value = "emailContent")

    /* renamed from: d  reason: collision with root package name */
    public String f33649d;
    @a
    @c(alternate = {"IsDefaultLangauge"}, value = "isDefaultLangauge")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f33650e;
    @a
    @c(alternate = {"Language"}, value = BoxUser.FIELD_LANGUAGE)

    /* renamed from: f  reason: collision with root package name */
    public String f33651f;
    @a
    @c(alternate = {"Locale"}, value = IDToken.LOCALE)

    /* renamed from: g  reason: collision with root package name */
    public String f33652g;
    @a
    @c(alternate = {"SentFrom"}, value = "sentFrom")

    /* renamed from: h  reason: collision with root package name */
    public EmailIdentity f33653h;
    @a
    @c(alternate = {"Subject"}, value = "subject")

    /* renamed from: i  reason: collision with root package name */
    public String f33654i;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
