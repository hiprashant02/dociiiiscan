package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WindowsFirewallNetworkProfile implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f38887a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f38888b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AuthorizedApplicationRulesFromGroupPolicyMerged"}, value = "authorizedApplicationRulesFromGroupPolicyMerged")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f38889c;
    @a
    @c(alternate = {"ConnectionSecurityRulesFromGroupPolicyMerged"}, value = "connectionSecurityRulesFromGroupPolicyMerged")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f38890d;
    @a
    @c(alternate = {"FirewallEnabled"}, value = "firewallEnabled")

    /* renamed from: e  reason: collision with root package name */
    public StateManagementSetting f38891e;
    @a
    @c(alternate = {"GlobalPortRulesFromGroupPolicyMerged"}, value = "globalPortRulesFromGroupPolicyMerged")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f38892f;
    @a
    @c(alternate = {"InboundConnectionsBlocked"}, value = "inboundConnectionsBlocked")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f38893g;
    @a
    @c(alternate = {"InboundNotificationsBlocked"}, value = "inboundNotificationsBlocked")

    /* renamed from: h  reason: collision with root package name */
    public Boolean f38894h;
    @a
    @c(alternate = {"IncomingTrafficBlocked"}, value = "incomingTrafficBlocked")

    /* renamed from: i  reason: collision with root package name */
    public Boolean f38895i;
    @a
    @c(alternate = {"OutboundConnectionsBlocked"}, value = "outboundConnectionsBlocked")

    /* renamed from: j  reason: collision with root package name */
    public Boolean f38896j;
    @a
    @c(alternate = {"PolicyRulesFromGroupPolicyMerged"}, value = "policyRulesFromGroupPolicyMerged")

    /* renamed from: k  reason: collision with root package name */
    public Boolean f38897k;
    @a
    @c(alternate = {"SecuredPacketExemptionAllowed"}, value = "securedPacketExemptionAllowed")

    /* renamed from: l  reason: collision with root package name */
    public Boolean f38898l;
    @a
    @c(alternate = {"StealthModeBlocked"}, value = "stealthModeBlocked")

    /* renamed from: m  reason: collision with root package name */
    public Boolean f38899m;
    @a
    @c(alternate = {"UnicastResponsesToMulticastBroadcastsBlocked"}, value = "unicastResponsesToMulticastBroadcastsBlocked")

    /* renamed from: n  reason: collision with root package name */
    public Boolean f38900n;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f38888b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
