package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ChatViewpoint implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32257a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32258b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"IsHidden"}, value = "isHidden")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f32259c;
    @a
    @c(alternate = {"LastMessageReadDateTime"}, value = "lastMessageReadDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f32260d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32258b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
