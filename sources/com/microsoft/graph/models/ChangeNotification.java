package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import java.util.UUID;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ChangeNotification implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32099a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32100b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ChangeType"}, value = "changeType")

    /* renamed from: c  reason: collision with root package name */
    public ChangeType f32101c;
    @a
    @c(alternate = {"ClientState"}, value = "clientState")

    /* renamed from: d  reason: collision with root package name */
    public String f32102d;
    @a
    @c(alternate = {"EncryptedContent"}, value = "encryptedContent")

    /* renamed from: e  reason: collision with root package name */
    public ChangeNotificationEncryptedContent f32103e;
    @a
    @c(alternate = {"Id"}, value = "id")

    /* renamed from: f  reason: collision with root package name */
    public String f32104f;
    @a
    @c(alternate = {"LifecycleEvent"}, value = "lifecycleEvent")

    /* renamed from: g  reason: collision with root package name */
    public LifecycleEventType f32105g;
    @a
    @c(alternate = {"Resource"}, value = "resource")

    /* renamed from: h  reason: collision with root package name */
    public String f32106h;
    @a
    @c(alternate = {"ResourceData"}, value = "resourceData")

    /* renamed from: i  reason: collision with root package name */
    public ResourceData f32107i;
    @a
    @c(alternate = {"SubscriptionExpirationDateTime"}, value = "subscriptionExpirationDateTime")

    /* renamed from: j  reason: collision with root package name */
    public OffsetDateTime f32108j;
    @a
    @c(alternate = {"SubscriptionId"}, value = "subscriptionId")

    /* renamed from: k  reason: collision with root package name */
    public UUID f32109k;
    @a
    @c(alternate = {"TenantId"}, value = "tenantId")

    /* renamed from: l  reason: collision with root package name */
    public UUID f32110l;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32100b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
