package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class MembersAddedEventMessageDetail extends EventMessageDetail {
    @a
    @c(alternate = {"Initiator"}, value = "initiator")

    /* renamed from: c  reason: collision with root package name */
    public IdentitySet f34943c;
    @a
    @c(alternate = {"Members"}, value = "members")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<TeamworkUserIdentity> f34944d;
    @a
    @c(alternate = {"VisibleHistoryStartDateTime"}, value = "visibleHistoryStartDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f34945e;

    @Override // com.microsoft.graph.models.EventMessageDetail, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
