package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.ConversationThreadCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Conversation extends Entity {
    @a
    @c(alternate = {"HasAttachments"}, value = "hasAttachments")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f32555d;
    @a
    @c(alternate = {"LastDeliveredDateTime"}, value = "lastDeliveredDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f32556e;
    @a
    @c(alternate = {"Preview"}, value = "preview")

    /* renamed from: f  reason: collision with root package name */
    public String f32557f;
    @a
    @c(alternate = {"Topic"}, value = "topic")

    /* renamed from: g  reason: collision with root package name */
    public String f32558g;
    @a
    @c(alternate = {"UniqueSenders"}, value = "uniqueSenders")

    /* renamed from: h  reason: collision with root package name */
    public java.util.List<String> f32559h;
    @a
    @c(alternate = {"Threads"}, value = "threads")

    /* renamed from: i  reason: collision with root package name */
    public ConversationThreadCollectionPage f32560i;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("threads")) {
            this.f32560i = (ConversationThreadCollectionPage) g0Var.b(kVar.s("threads"), ConversationThreadCollectionPage.class);
        }
    }
}
