package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class IncomingContext implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f34045a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f34046b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ObservedParticipantId"}, value = "observedParticipantId")

    /* renamed from: c  reason: collision with root package name */
    public String f34047c;
    @a
    @c(alternate = {"OnBehalfOf"}, value = "onBehalfOf")

    /* renamed from: d  reason: collision with root package name */
    public IdentitySet f34048d;
    @a
    @c(alternate = {"SourceParticipantId"}, value = "sourceParticipantId")

    /* renamed from: e  reason: collision with root package name */
    public String f34049e;
    @a
    @c(alternate = {"Transferor"}, value = "transferor")

    /* renamed from: f  reason: collision with root package name */
    public IdentitySet f34050f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f34046b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
