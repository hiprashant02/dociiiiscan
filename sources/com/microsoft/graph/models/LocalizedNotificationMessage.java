package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import com.microsoft.identity.common.java.providers.oauth2.IDToken;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class LocalizedNotificationMessage extends Entity {
    @a
    @c(alternate = {"IsDefault"}, value = "isDefault")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f34509d;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f34510e;
    @a
    @c(alternate = {"Locale"}, value = IDToken.LOCALE)

    /* renamed from: f  reason: collision with root package name */
    public String f34511f;
    @a
    @c(alternate = {"MessageTemplate"}, value = "messageTemplate")

    /* renamed from: g  reason: collision with root package name */
    public String f34512g;
    @a
    @c(alternate = {"Subject"}, value = "subject")

    /* renamed from: h  reason: collision with root package name */
    public String f34513h;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
