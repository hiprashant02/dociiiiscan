package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CrossTenantAccessPolicyConfigurationPartner implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32620a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32621b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AutomaticUserConsentSettings"}, value = "automaticUserConsentSettings")

    /* renamed from: c  reason: collision with root package name */
    public InboundOutboundPolicyConfiguration f32622c;
    @a
    @c(alternate = {"B2bCollaborationInbound"}, value = "b2bCollaborationInbound")

    /* renamed from: d  reason: collision with root package name */
    public CrossTenantAccessPolicyB2BSetting f32623d;
    @a
    @c(alternate = {"B2bCollaborationOutbound"}, value = "b2bCollaborationOutbound")

    /* renamed from: e  reason: collision with root package name */
    public CrossTenantAccessPolicyB2BSetting f32624e;
    @a
    @c(alternate = {"B2bDirectConnectInbound"}, value = "b2bDirectConnectInbound")

    /* renamed from: f  reason: collision with root package name */
    public CrossTenantAccessPolicyB2BSetting f32625f;
    @a
    @c(alternate = {"B2bDirectConnectOutbound"}, value = "b2bDirectConnectOutbound")

    /* renamed from: g  reason: collision with root package name */
    public CrossTenantAccessPolicyB2BSetting f32626g;
    @a
    @c(alternate = {"InboundTrust"}, value = "inboundTrust")

    /* renamed from: h  reason: collision with root package name */
    public CrossTenantAccessPolicyInboundTrust f32627h;
    @a
    @c(alternate = {"IsServiceProvider"}, value = "isServiceProvider")

    /* renamed from: i  reason: collision with root package name */
    public Boolean f32628i;
    @a
    @c(alternate = {"TenantId"}, value = "tenantId")

    /* renamed from: j  reason: collision with root package name */
    public String f32629j;
    @a
    @c(alternate = {"IdentitySynchronization"}, value = "identitySynchronization")

    /* renamed from: k  reason: collision with root package name */
    public CrossTenantIdentitySyncPolicyPartner f32630k;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32621b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
