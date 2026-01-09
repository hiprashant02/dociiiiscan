package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.WindowsDeviceMalwareStateCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import java.util.EnumSet;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WindowsProtectionState extends Entity {
    @a
    @c(alternate = {"AntiMalwareVersion"}, value = "antiMalwareVersion")

    /* renamed from: d  reason: collision with root package name */
    public String f39043d;
    @a
    @c(alternate = {"DeviceState"}, value = "deviceState")

    /* renamed from: e  reason: collision with root package name */
    public EnumSet<WindowsDeviceHealthState> f39044e;
    @a
    @c(alternate = {"EngineVersion"}, value = "engineVersion")

    /* renamed from: f  reason: collision with root package name */
    public String f39045f;
    @a
    @c(alternate = {"FullScanOverdue"}, value = "fullScanOverdue")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f39046g;
    @a
    @c(alternate = {"FullScanRequired"}, value = "fullScanRequired")

    /* renamed from: h  reason: collision with root package name */
    public Boolean f39047h;
    @a
    @c(alternate = {"IsVirtualMachine"}, value = "isVirtualMachine")

    /* renamed from: i  reason: collision with root package name */
    public Boolean f39048i;
    @a
    @c(alternate = {"LastFullScanDateTime"}, value = "lastFullScanDateTime")

    /* renamed from: j  reason: collision with root package name */
    public OffsetDateTime f39049j;
    @a
    @c(alternate = {"LastFullScanSignatureVersion"}, value = "lastFullScanSignatureVersion")

    /* renamed from: k  reason: collision with root package name */
    public String f39050k;
    @a
    @c(alternate = {"LastQuickScanDateTime"}, value = "lastQuickScanDateTime")

    /* renamed from: l  reason: collision with root package name */
    public OffsetDateTime f39051l;
    @a
    @c(alternate = {"LastQuickScanSignatureVersion"}, value = "lastQuickScanSignatureVersion")

    /* renamed from: m  reason: collision with root package name */
    public String f39052m;
    @a
    @c(alternate = {"LastReportedDateTime"}, value = "lastReportedDateTime")

    /* renamed from: n  reason: collision with root package name */
    public OffsetDateTime f39053n;
    @a
    @c(alternate = {"MalwareProtectionEnabled"}, value = "malwareProtectionEnabled")

    /* renamed from: o  reason: collision with root package name */
    public Boolean f39054o;
    @a
    @c(alternate = {"NetworkInspectionSystemEnabled"}, value = "networkInspectionSystemEnabled")

    /* renamed from: p  reason: collision with root package name */
    public Boolean f39055p;
    @a
    @c(alternate = {"ProductStatus"}, value = "productStatus")

    /* renamed from: q  reason: collision with root package name */
    public EnumSet<WindowsDefenderProductStatus> f39056q;
    @a
    @c(alternate = {"QuickScanOverdue"}, value = "quickScanOverdue")

    /* renamed from: r  reason: collision with root package name */
    public Boolean f39057r;
    @a
    @c(alternate = {"RealTimeProtectionEnabled"}, value = "realTimeProtectionEnabled")

    /* renamed from: s  reason: collision with root package name */
    public Boolean f39058s;
    @a
    @c(alternate = {"RebootRequired"}, value = "rebootRequired")

    /* renamed from: t  reason: collision with root package name */
    public Boolean f39059t;
    @a
    @c(alternate = {"SignatureUpdateOverdue"}, value = "signatureUpdateOverdue")

    /* renamed from: u  reason: collision with root package name */
    public Boolean f39060u;
    @a
    @c(alternate = {"SignatureVersion"}, value = "signatureVersion")

    /* renamed from: v  reason: collision with root package name */
    public String f39061v;
    @a
    @c(alternate = {"TamperProtectionEnabled"}, value = "tamperProtectionEnabled")

    /* renamed from: w  reason: collision with root package name */
    public Boolean f39062w;
    @a
    @c(alternate = {"DetectedMalwareState"}, value = "detectedMalwareState")

    /* renamed from: x  reason: collision with root package name */
    public WindowsDeviceMalwareStateCollectionPage f39063x;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("detectedMalwareState")) {
            this.f39063x = (WindowsDeviceMalwareStateCollectionPage) g0Var.b(kVar.s("detectedMalwareState"), WindowsDeviceMalwareStateCollectionPage.class);
        }
    }
}
