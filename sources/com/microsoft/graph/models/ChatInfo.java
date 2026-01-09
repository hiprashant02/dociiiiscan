package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ChatInfo implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32182a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32183b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"MessageId"}, value = "messageId")

    /* renamed from: c  reason: collision with root package name */
    public String f32184c;
    @a
    @c(alternate = {"ReplyChainMessageId"}, value = "replyChainMessageId")

    /* renamed from: d  reason: collision with root package name */
    public String f32185d;
    @a
    @c(alternate = {"ThreadId"}, value = "threadId")

    /* renamed from: e  reason: collision with root package name */
    public String f32186e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32183b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
