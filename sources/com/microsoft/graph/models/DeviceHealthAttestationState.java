package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DeviceHealthAttestationState implements f0 {
    @a
    @c(alternate = {"RestartCount"}, value = "restartCount")
    public Long A;
    @a
    @c(alternate = {"SafeMode"}, value = "safeMode")
    public String B;
    @a
    @c(alternate = {"SecureBoot"}, value = "secureBoot")
    public String C;
    @a
    @c(alternate = {"SecureBootConfigurationPolicyFingerPrint"}, value = "secureBootConfigurationPolicyFingerPrint")
    public String D;
    @a
    @c(alternate = {"TestSigning"}, value = "testSigning")
    public String E;
    @a
    @c(alternate = {"TpmVersion"}, value = "tpmVersion")
    public String F;
    @a
    @c(alternate = {"VirtualSecureMode"}, value = "virtualSecureMode")
    public String G;
    @a
    @c(alternate = {"WindowsPE"}, value = "windowsPE")
    public String H;
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f33087a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f33088b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AttestationIdentityKey"}, value = "attestationIdentityKey")

    /* renamed from: c  reason: collision with root package name */
    public String f33089c;
    @a
    @c(alternate = {"BitLockerStatus"}, value = "bitLockerStatus")

    /* renamed from: d  reason: collision with root package name */
    public String f33090d;
    @a
    @c(alternate = {"BootAppSecurityVersion"}, value = "bootAppSecurityVersion")

    /* renamed from: e  reason: collision with root package name */
    public String f33091e;
    @a
    @c(alternate = {"BootDebugging"}, value = "bootDebugging")

    /* renamed from: f  reason: collision with root package name */
    public String f33092f;
    @a
    @c(alternate = {"BootManagerSecurityVersion"}, value = "bootManagerSecurityVersion")

    /* renamed from: g  reason: collision with root package name */
    public String f33093g;
    @a
    @c(alternate = {"BootManagerVersion"}, value = "bootManagerVersion")

    /* renamed from: h  reason: collision with root package name */
    public String f33094h;
    @a
    @c(alternate = {"BootRevisionListInfo"}, value = "bootRevisionListInfo")

    /* renamed from: i  reason: collision with root package name */
    public String f33095i;
    @a
    @c(alternate = {"CodeIntegrity"}, value = "codeIntegrity")

    /* renamed from: j  reason: collision with root package name */
    public String f33096j;
    @a
    @c(alternate = {"CodeIntegrityCheckVersion"}, value = "codeIntegrityCheckVersion")

    /* renamed from: k  reason: collision with root package name */
    public String f33097k;
    @a
    @c(alternate = {"CodeIntegrityPolicy"}, value = "codeIntegrityPolicy")

    /* renamed from: l  reason: collision with root package name */
    public String f33098l;
    @a
    @c(alternate = {"ContentNamespaceUrl"}, value = "contentNamespaceUrl")

    /* renamed from: m  reason: collision with root package name */
    public String f33099m;
    @a
    @c(alternate = {"ContentVersion"}, value = "contentVersion")

    /* renamed from: n  reason: collision with root package name */
    public String f33100n;
    @a
    @c(alternate = {"DataExcutionPolicy"}, value = "dataExcutionPolicy")

    /* renamed from: o  reason: collision with root package name */
    public String f33101o;
    @a
    @c(alternate = {"DeviceHealthAttestationStatus"}, value = "deviceHealthAttestationStatus")

    /* renamed from: p  reason: collision with root package name */
    public String f33102p;
    @a
    @c(alternate = {"EarlyLaunchAntiMalwareDriverProtection"}, value = "earlyLaunchAntiMalwareDriverProtection")

    /* renamed from: q  reason: collision with root package name */
    public String f33103q;
    @a
    @c(alternate = {"HealthAttestationSupportedStatus"}, value = "healthAttestationSupportedStatus")

    /* renamed from: r  reason: collision with root package name */
    public String f33104r;
    @a
    @c(alternate = {"HealthStatusMismatchInfo"}, value = "healthStatusMismatchInfo")

    /* renamed from: s  reason: collision with root package name */
    public String f33105s;
    @a
    @c(alternate = {"IssuedDateTime"}, value = "issuedDateTime")

    /* renamed from: t  reason: collision with root package name */
    public OffsetDateTime f33106t;
    @a
    @c(alternate = {"LastUpdateDateTime"}, value = "lastUpdateDateTime")

    /* renamed from: u  reason: collision with root package name */
    public String f33107u;
    @a
    @c(alternate = {"OperatingSystemKernelDebugging"}, value = "operatingSystemKernelDebugging")

    /* renamed from: v  reason: collision with root package name */
    public String f33108v;
    @a
    @c(alternate = {"OperatingSystemRevListInfo"}, value = "operatingSystemRevListInfo")

    /* renamed from: w  reason: collision with root package name */
    public String f33109w;
    @a
    @c(alternate = {"Pcr0"}, value = "pcr0")

    /* renamed from: x  reason: collision with root package name */
    public String f33110x;
    @a
    @c(alternate = {"PcrHashAlgorithm"}, value = "pcrHashAlgorithm")

    /* renamed from: y  reason: collision with root package name */
    public String f33111y;
    @a
    @c(alternate = {"ResetCount"}, value = "resetCount")

    /* renamed from: z  reason: collision with root package name */
    public Long f33112z;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f33088b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
