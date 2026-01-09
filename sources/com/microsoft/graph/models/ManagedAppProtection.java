package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.util.EnumSet;
import javax.xml.datatype.Duration;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ManagedAppProtection extends ManagedAppPolicy {
    @a
    @c(alternate = {"PeriodBeforePinReset"}, value = "periodBeforePinReset")
    public Duration A;
    @a
    @c(alternate = {"PeriodOfflineBeforeAccessCheck"}, value = "periodOfflineBeforeAccessCheck")
    public Duration B;
    @a
    @c(alternate = {"PeriodOfflineBeforeWipeIsEnforced"}, value = "periodOfflineBeforeWipeIsEnforced")
    public Duration C;
    @a
    @c(alternate = {"PeriodOnlineBeforeAccessCheck"}, value = "periodOnlineBeforeAccessCheck")
    public Duration D;
    @a
    @c(alternate = {"PinCharacterSet"}, value = "pinCharacterSet")
    public ManagedAppPinCharacterSet E;
    @a
    @c(alternate = {"PinRequired"}, value = "pinRequired")
    public Boolean F;
    @a
    @c(alternate = {"PrintBlocked"}, value = "printBlocked")
    public Boolean G;
    @a
    @c(alternate = {"SaveAsBlocked"}, value = "saveAsBlocked")
    public Boolean H;
    @a
    @c(alternate = {"SimplePinBlocked"}, value = "simplePinBlocked")
    public Boolean I;
    @a
    @c(alternate = {"AllowedDataStorageLocations"}, value = "allowedDataStorageLocations")

    /* renamed from: i  reason: collision with root package name */
    public java.util.List<ManagedAppDataStorageLocation> f34723i;
    @a
    @c(alternate = {"AllowedInboundDataTransferSources"}, value = "allowedInboundDataTransferSources")

    /* renamed from: j  reason: collision with root package name */
    public ManagedAppDataTransferLevel f34724j;
    @a
    @c(alternate = {"AllowedOutboundClipboardSharingLevel"}, value = "allowedOutboundClipboardSharingLevel")

    /* renamed from: k  reason: collision with root package name */
    public ManagedAppClipboardSharingLevel f34725k;
    @a
    @c(alternate = {"AllowedOutboundDataTransferDestinations"}, value = "allowedOutboundDataTransferDestinations")

    /* renamed from: l  reason: collision with root package name */
    public ManagedAppDataTransferLevel f34726l;
    @a
    @c(alternate = {"ContactSyncBlocked"}, value = "contactSyncBlocked")

    /* renamed from: m  reason: collision with root package name */
    public Boolean f34727m;
    @a
    @c(alternate = {"DataBackupBlocked"}, value = "dataBackupBlocked")

    /* renamed from: n  reason: collision with root package name */
    public Boolean f34728n;
    @a
    @c(alternate = {"DeviceComplianceRequired"}, value = "deviceComplianceRequired")

    /* renamed from: o  reason: collision with root package name */
    public Boolean f34729o;
    @a
    @c(alternate = {"DisableAppPinIfDevicePinIsSet"}, value = "disableAppPinIfDevicePinIsSet")

    /* renamed from: p  reason: collision with root package name */
    public Boolean f34730p;
    @a
    @c(alternate = {"FingerprintBlocked"}, value = "fingerprintBlocked")

    /* renamed from: q  reason: collision with root package name */
    public Boolean f34731q;
    @a
    @c(alternate = {"ManagedBrowser"}, value = "managedBrowser")

    /* renamed from: r  reason: collision with root package name */
    public EnumSet<ManagedBrowserType> f34732r;
    @a
    @c(alternate = {"ManagedBrowserToOpenLinksRequired"}, value = "managedBrowserToOpenLinksRequired")

    /* renamed from: s  reason: collision with root package name */
    public Boolean f34733s;
    @a
    @c(alternate = {"MaximumPinRetries"}, value = "maximumPinRetries")

    /* renamed from: t  reason: collision with root package name */
    public Integer f34734t;
    @a
    @c(alternate = {"MinimumPinLength"}, value = "minimumPinLength")

    /* renamed from: u  reason: collision with root package name */
    public Integer f34735u;
    @a
    @c(alternate = {"MinimumRequiredAppVersion"}, value = "minimumRequiredAppVersion")

    /* renamed from: v  reason: collision with root package name */
    public String f34736v;
    @a
    @c(alternate = {"MinimumRequiredOsVersion"}, value = "minimumRequiredOsVersion")

    /* renamed from: w  reason: collision with root package name */
    public String f34737w;
    @a
    @c(alternate = {"MinimumWarningAppVersion"}, value = "minimumWarningAppVersion")

    /* renamed from: x  reason: collision with root package name */
    public String f34738x;
    @a
    @c(alternate = {"MinimumWarningOsVersion"}, value = "minimumWarningOsVersion")

    /* renamed from: y  reason: collision with root package name */
    public String f34739y;
    @a
    @c(alternate = {"OrganizationalCredentialsRequired"}, value = "organizationalCredentialsRequired")

    /* renamed from: z  reason: collision with root package name */
    public Boolean f34740z;

    @Override // com.microsoft.graph.models.ManagedAppPolicy, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
