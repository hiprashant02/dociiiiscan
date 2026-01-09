package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.LocalizedNotificationMessageCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import java.util.EnumSet;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class NotificationMessageTemplate extends Entity {
    @a
    @c(alternate = {"BrandingOptions"}, value = "brandingOptions")

    /* renamed from: d  reason: collision with root package name */
    public EnumSet<NotificationTemplateBrandingOptions> f35182d;
    @a
    @c(alternate = {"DefaultLocale"}, value = "defaultLocale")

    /* renamed from: e  reason: collision with root package name */
    public String f35183e;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: f  reason: collision with root package name */
    public String f35184f;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f35185g;
    @a
    @c(alternate = {"RoleScopeTagIds"}, value = "roleScopeTagIds")

    /* renamed from: h  reason: collision with root package name */
    public java.util.List<String> f35186h;
    @a
    @c(alternate = {"LocalizedNotificationMessages"}, value = "localizedNotificationMessages")

    /* renamed from: i  reason: collision with root package name */
    public LocalizedNotificationMessageCollectionPage f35187i;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("localizedNotificationMessages")) {
            this.f35187i = (LocalizedNotificationMessageCollectionPage) g0Var.b(kVar.s("localizedNotificationMessages"), LocalizedNotificationMessageCollectionPage.class);
        }
    }
}
