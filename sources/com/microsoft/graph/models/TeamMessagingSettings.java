package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TeamMessagingSettings implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37574a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37575b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AllowChannelMentions"}, value = "allowChannelMentions")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f37576c;
    @a
    @c(alternate = {"AllowOwnerDeleteMessages"}, value = "allowOwnerDeleteMessages")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f37577d;
    @a
    @c(alternate = {"AllowTeamMentions"}, value = "allowTeamMentions")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f37578e;
    @a
    @c(alternate = {"AllowUserDeleteMessages"}, value = "allowUserDeleteMessages")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f37579f;
    @a
    @c(alternate = {"AllowUserEditMessages"}, value = "allowUserEditMessages")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f37580g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37575b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
