package com.microsoft.graph.security.models;

import com.box.androidsdk.content.models.BoxEvent;
import com.google.gson.k;
import com.ironsource.ge;
import com.microsoft.graph.serializer.g0;
import java.util.List;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class IoTDeviceEvidence extends AlertEvidence {
    @a
    @c(alternate = {"Owners"}, value = "owners")
    public List<String> A;
    @a
    @c(alternate = {"Protocols"}, value = "protocols")
    public List<String> B;
    @a
    @c(alternate = {"PurdueLayer"}, value = "purdueLayer")
    public String C;
    @a
    @c(alternate = {"Sensor"}, value = "sensor")
    public String D;
    @a
    @c(alternate = {"SerialNumber"}, value = "serialNumber")
    public String E;
    @a
    @c(alternate = {"Site"}, value = "site")
    public String F;
    @a
    @c(alternate = {"Source"}, value = BoxEvent.FIELD_SOURCE)
    public String G;
    @a
    @c(alternate = {"SourceRef"}, value = "sourceRef")
    public UrlEvidence H;
    @a
    @c(alternate = {"Zone"}, value = "zone")
    public String I;
    @a
    @c(alternate = {"DeviceId"}, value = "deviceId")

    /* renamed from: j  reason: collision with root package name */
    public String f39753j;
    @a
    @c(alternate = {"DeviceName"}, value = "deviceName")

    /* renamed from: k  reason: collision with root package name */
    public String f39754k;
    @a
    @c(alternate = {"DevicePageLink"}, value = "devicePageLink")

    /* renamed from: l  reason: collision with root package name */
    public String f39755l;
    @a
    @c(alternate = {"DeviceSubType"}, value = "deviceSubType")

    /* renamed from: m  reason: collision with root package name */
    public String f39756m;
    @a
    @c(alternate = {"DeviceType"}, value = "deviceType")

    /* renamed from: n  reason: collision with root package name */
    public String f39757n;
    @a
    @c(alternate = {"Importance"}, value = "importance")

    /* renamed from: o  reason: collision with root package name */
    public IoTDeviceImportanceType f39758o;
    @a
    @c(alternate = {"IoTHub"}, value = "ioTHub")

    /* renamed from: p  reason: collision with root package name */
    public AzureResourceEvidence f39759p;
    @a
    @c(alternate = {"IoTSecurityAgentId"}, value = "ioTSecurityAgentId")

    /* renamed from: q  reason: collision with root package name */
    public String f39760q;
    @a
    @c(alternate = {"IpAddress"}, value = "ipAddress")

    /* renamed from: r  reason: collision with root package name */
    public IpEvidence f39761r;
    @a
    @c(alternate = {"IsAuthorized"}, value = "isAuthorized")

    /* renamed from: s  reason: collision with root package name */
    public Boolean f39762s;
    @a
    @c(alternate = {"IsProgramming"}, value = "isProgramming")

    /* renamed from: t  reason: collision with root package name */
    public Boolean f39763t;
    @a
    @c(alternate = {"IsScanner"}, value = "isScanner")

    /* renamed from: u  reason: collision with root package name */
    public Boolean f39764u;
    @a
    @c(alternate = {"MacAddress"}, value = "macAddress")

    /* renamed from: v  reason: collision with root package name */
    public String f39765v;
    @a
    @c(alternate = {"Manufacturer"}, value = "manufacturer")

    /* renamed from: w  reason: collision with root package name */
    public String f39766w;
    @a
    @c(alternate = {"Model"}, value = ge.B)

    /* renamed from: x  reason: collision with root package name */
    public String f39767x;
    @a
    @c(alternate = {"Nics"}, value = "nics")

    /* renamed from: y  reason: collision with root package name */
    public NicEvidence f39768y;
    @a
    @c(alternate = {"OperatingSystem"}, value = "operatingSystem")

    /* renamed from: z  reason: collision with root package name */
    public String f39769z;

    @Override // com.microsoft.graph.security.models.AlertEvidence, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
