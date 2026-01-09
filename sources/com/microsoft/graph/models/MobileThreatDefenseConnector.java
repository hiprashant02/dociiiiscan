package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class MobileThreatDefenseConnector extends Entity {
    @a
    @c(alternate = {"AllowPartnerToCollectIOSApplicationMetadata"}, value = "allowPartnerToCollectIOSApplicationMetadata")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f35119d;
    @a
    @c(alternate = {"AllowPartnerToCollectIOSPersonalApplicationMetadata"}, value = "allowPartnerToCollectIOSPersonalApplicationMetadata")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f35120e;
    @a
    @c(alternate = {"AndroidDeviceBlockedOnMissingPartnerData"}, value = "androidDeviceBlockedOnMissingPartnerData")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f35121f;
    @a
    @c(alternate = {"AndroidEnabled"}, value = "androidEnabled")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f35122g;
    @a
    @c(alternate = {"AndroidMobileApplicationManagementEnabled"}, value = "androidMobileApplicationManagementEnabled")

    /* renamed from: h  reason: collision with root package name */
    public Boolean f35123h;
    @a
    @c(alternate = {"IosDeviceBlockedOnMissingPartnerData"}, value = "iosDeviceBlockedOnMissingPartnerData")

    /* renamed from: i  reason: collision with root package name */
    public Boolean f35124i;
    @a
    @c(alternate = {"IosEnabled"}, value = "iosEnabled")

    /* renamed from: j  reason: collision with root package name */
    public Boolean f35125j;
    @a
    @c(alternate = {"IosMobileApplicationManagementEnabled"}, value = "iosMobileApplicationManagementEnabled")

    /* renamed from: k  reason: collision with root package name */
    public Boolean f35126k;
    @a
    @c(alternate = {"LastHeartbeatDateTime"}, value = "lastHeartbeatDateTime")

    /* renamed from: l  reason: collision with root package name */
    public OffsetDateTime f35127l;
    @a
    @c(alternate = {"MicrosoftDefenderForEndpointAttachEnabled"}, value = "microsoftDefenderForEndpointAttachEnabled")

    /* renamed from: m  reason: collision with root package name */
    public Boolean f35128m;
    @a
    @c(alternate = {"PartnerState"}, value = "partnerState")

    /* renamed from: n  reason: collision with root package name */
    public MobileThreatPartnerTenantState f35129n;
    @a
    @c(alternate = {"PartnerUnresponsivenessThresholdInDays"}, value = "partnerUnresponsivenessThresholdInDays")

    /* renamed from: o  reason: collision with root package name */
    public Integer f35130o;
    @a
    @c(alternate = {"PartnerUnsupportedOsVersionBlocked"}, value = "partnerUnsupportedOsVersionBlocked")

    /* renamed from: p  reason: collision with root package name */
    public Boolean f35131p;
    @a
    @c(alternate = {"WindowsDeviceBlockedOnMissingPartnerData"}, value = "windowsDeviceBlockedOnMissingPartnerData")

    /* renamed from: q  reason: collision with root package name */
    public Boolean f35132q;
    @a
    @c(alternate = {"WindowsEnabled"}, value = "windowsEnabled")

    /* renamed from: r  reason: collision with root package name */
    public Boolean f35133r;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
