package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CommentAction implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32321a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32322b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"IsReply"}, value = "isReply")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f32323c;
    @a
    @c(alternate = {"ParentAuthor"}, value = "parentAuthor")

    /* renamed from: d  reason: collision with root package name */
    public IdentitySet f32324d;
    @a
    @c(alternate = {"Participants"}, value = "participants")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<IdentitySet> f32325e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32322b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
