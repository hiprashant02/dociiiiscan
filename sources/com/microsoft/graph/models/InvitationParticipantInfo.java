package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import com.microsoft.identity.common.java.platform.AbstractDevicePopManager;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class InvitationParticipantInfo implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f34127a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f34128b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Hidden"}, value = "hidden")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f34129c;
    @a
    @c(alternate = {AbstractDevicePopManager.CertificateProperties.ORGANIZATION_UNIT}, value = "identity")

    /* renamed from: d  reason: collision with root package name */
    public IdentitySet f34130d;
    @a
    @c(alternate = {"ParticipantId"}, value = "participantId")

    /* renamed from: e  reason: collision with root package name */
    public String f34131e;
    @a
    @c(alternate = {"RemoveFromDefaultAudioRoutingGroup"}, value = "removeFromDefaultAudioRoutingGroup")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f34132f;
    @a
    @c(alternate = {"ReplacesCallId"}, value = "replacesCallId")

    /* renamed from: g  reason: collision with root package name */
    public String f34133g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f34128b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
