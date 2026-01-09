package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ChannelSummary implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32159a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32160b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"GuestsCount"}, value = "guestsCount")

    /* renamed from: c  reason: collision with root package name */
    public Integer f32161c;
    @a
    @c(alternate = {"HasMembersFromOtherTenants"}, value = "hasMembersFromOtherTenants")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f32162d;
    @a
    @c(alternate = {"MembersCount"}, value = "membersCount")

    /* renamed from: e  reason: collision with root package name */
    public Integer f32163e;
    @a
    @c(alternate = {"OwnersCount"}, value = "ownersCount")

    /* renamed from: f  reason: collision with root package name */
    public Integer f32164f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32160b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
