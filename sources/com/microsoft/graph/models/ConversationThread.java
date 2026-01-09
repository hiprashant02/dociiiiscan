package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.PostCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ConversationThread extends Entity {
    @a
    @c(alternate = {"CcRecipients"}, value = "ccRecipients")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<Recipient> f32567d;
    @a
    @c(alternate = {"HasAttachments"}, value = "hasAttachments")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f32568e;
    @a
    @c(alternate = {"IsLocked"}, value = "isLocked")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f32569f;
    @a
    @c(alternate = {"LastDeliveredDateTime"}, value = "lastDeliveredDateTime")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f32570g;
    @a
    @c(alternate = {"Preview"}, value = "preview")

    /* renamed from: h  reason: collision with root package name */
    public String f32571h;
    @a
    @c(alternate = {"Topic"}, value = "topic")

    /* renamed from: i  reason: collision with root package name */
    public String f32572i;
    @a
    @c(alternate = {"ToRecipients"}, value = "toRecipients")

    /* renamed from: j  reason: collision with root package name */
    public java.util.List<Recipient> f32573j;
    @a
    @c(alternate = {"UniqueSenders"}, value = "uniqueSenders")

    /* renamed from: k  reason: collision with root package name */
    public java.util.List<String> f32574k;
    @a
    @c(alternate = {"Posts"}, value = "posts")

    /* renamed from: l  reason: collision with root package name */
    public PostCollectionPage f32575l;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("posts")) {
            this.f32575l = (PostCollectionPage) g0Var.b(kVar.s("posts"), PostCollectionPage.class);
        }
    }
}
