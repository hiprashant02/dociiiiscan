package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxUser;
import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ChatMessageReaction implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32249a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32250b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: c  reason: collision with root package name */
    public OffsetDateTime f32251c;
    @a
    @c(alternate = {"ReactionType"}, value = "reactionType")

    /* renamed from: d  reason: collision with root package name */
    public String f32252d;
    @a
    @c(alternate = {"User"}, value = BoxUser.TYPE)

    /* renamed from: e  reason: collision with root package name */
    public ChatMessageReactionIdentitySet f32253e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32250b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
