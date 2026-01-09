package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import java.util.EnumSet;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ChatMessageHistoryItem implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32220a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32221b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Actions"}, value = "actions")

    /* renamed from: c  reason: collision with root package name */
    public EnumSet<ChatMessageActions> f32222c;
    @a
    @c(alternate = {"ModifiedDateTime"}, value = "modifiedDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f32223d;
    @a
    @c(alternate = {"Reaction"}, value = "reaction")

    /* renamed from: e  reason: collision with root package name */
    public ChatMessageReaction f32224e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32221b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
