package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CrossTenantAccessPolicyConfigurationDefault extends Entity {
    @a
    @c(alternate = {"AutomaticUserConsentSettings"}, value = "automaticUserConsentSettings")

    /* renamed from: d  reason: collision with root package name */
    public InboundOutboundPolicyConfiguration f32613d;
    @a
    @c(alternate = {"B2bCollaborationInbound"}, value = "b2bCollaborationInbound")

    /* renamed from: e  reason: collision with root package name */
    public CrossTenantAccessPolicyB2BSetting f32614e;
    @a
    @c(alternate = {"B2bCollaborationOutbound"}, value = "b2bCollaborationOutbound")

    /* renamed from: f  reason: collision with root package name */
    public CrossTenantAccessPolicyB2BSetting f32615f;
    @a
    @c(alternate = {"B2bDirectConnectInbound"}, value = "b2bDirectConnectInbound")

    /* renamed from: g  reason: collision with root package name */
    public CrossTenantAccessPolicyB2BSetting f32616g;
    @a
    @c(alternate = {"B2bDirectConnectOutbound"}, value = "b2bDirectConnectOutbound")

    /* renamed from: h  reason: collision with root package name */
    public CrossTenantAccessPolicyB2BSetting f32617h;
    @a
    @c(alternate = {"InboundTrust"}, value = "inboundTrust")

    /* renamed from: i  reason: collision with root package name */
    public CrossTenantAccessPolicyInboundTrust f32618i;
    @a
    @c(alternate = {"IsServiceDefault"}, value = "isServiceDefault")

    /* renamed from: j  reason: collision with root package name */
    public Boolean f32619j;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
