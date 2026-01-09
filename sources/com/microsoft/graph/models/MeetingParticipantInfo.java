package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import com.microsoft.identity.common.java.platform.AbstractDevicePopManager;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class MeetingParticipantInfo implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f34918a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f34919b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {AbstractDevicePopManager.CertificateProperties.ORGANIZATION_UNIT}, value = "identity")

    /* renamed from: c  reason: collision with root package name */
    public IdentitySet f34920c;
    @a
    @c(alternate = {"Role"}, value = "role")

    /* renamed from: d  reason: collision with root package name */
    public OnlineMeetingRole f34921d;
    @a
    @c(alternate = {"Upn"}, value = "upn")

    /* renamed from: e  reason: collision with root package name */
    public String f34922e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f34919b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
