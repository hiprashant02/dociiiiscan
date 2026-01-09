package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TeamSummary implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37584a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37585b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"GuestsCount"}, value = "guestsCount")

    /* renamed from: c  reason: collision with root package name */
    public Integer f37586c;
    @a
    @c(alternate = {"MembersCount"}, value = "membersCount")

    /* renamed from: d  reason: collision with root package name */
    public Integer f37587d;
    @a
    @c(alternate = {"OwnersCount"}, value = "ownersCount")

    /* renamed from: e  reason: collision with root package name */
    public Integer f37588e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37585b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
