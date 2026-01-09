package com.microsoft.graph.callrecords.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.util.List;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class NetworkInfo implements f0 {
    @a
    @c(alternate = {"WifiVendorDriver"}, value = "wifiVendorDriver")
    public String A;
    @a
    @c(alternate = {"WifiVendorDriverVersion"}, value = "wifiVendorDriverVersion")
    public String B;
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f30383a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f30384b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"BandwidthLowEventRatio"}, value = "bandwidthLowEventRatio")

    /* renamed from: c  reason: collision with root package name */
    public Float f30385c;
    @a
    @c(alternate = {"BasicServiceSetIdentifier"}, value = "basicServiceSetIdentifier")

    /* renamed from: d  reason: collision with root package name */
    public String f30386d;
    @a
    @c(alternate = {"ConnectionType"}, value = b9.i.f23697t)

    /* renamed from: e  reason: collision with root package name */
    public NetworkConnectionType f30387e;
    @a
    @c(alternate = {"DelayEventRatio"}, value = "delayEventRatio")

    /* renamed from: f  reason: collision with root package name */
    public Float f30388f;
    @a
    @c(alternate = {"DnsSuffix"}, value = "dnsSuffix")

    /* renamed from: g  reason: collision with root package name */
    public String f30389g;
    @a
    @c(alternate = {"IpAddress"}, value = "ipAddress")

    /* renamed from: h  reason: collision with root package name */
    public String f30390h;
    @a
    @c(alternate = {"LinkSpeed"}, value = "linkSpeed")

    /* renamed from: i  reason: collision with root package name */
    public Long f30391i;
    @a
    @c(alternate = {"MacAddress"}, value = "macAddress")

    /* renamed from: j  reason: collision with root package name */
    public String f30392j;
    @a
    @c(alternate = {"NetworkTransportProtocol"}, value = "networkTransportProtocol")

    /* renamed from: k  reason: collision with root package name */
    public NetworkTransportProtocol f30393k;
    @a
    @c(alternate = {"Port"}, value = "port")

    /* renamed from: l  reason: collision with root package name */
    public Integer f30394l;
    @a
    @c(alternate = {"ReceivedQualityEventRatio"}, value = "receivedQualityEventRatio")

    /* renamed from: m  reason: collision with root package name */
    public Float f30395m;
    @a
    @c(alternate = {"ReflexiveIPAddress"}, value = "reflexiveIPAddress")

    /* renamed from: n  reason: collision with root package name */
    public String f30396n;
    @a
    @c(alternate = {"RelayIPAddress"}, value = "relayIPAddress")

    /* renamed from: o  reason: collision with root package name */
    public String f30397o;
    @a
    @c(alternate = {"RelayPort"}, value = "relayPort")

    /* renamed from: p  reason: collision with root package name */
    public Integer f30398p;
    @a
    @c(alternate = {"SentQualityEventRatio"}, value = "sentQualityEventRatio")

    /* renamed from: q  reason: collision with root package name */
    public Float f30399q;
    @a
    @c(alternate = {"Subnet"}, value = "subnet")

    /* renamed from: r  reason: collision with root package name */
    public String f30400r;
    @a
    @c(alternate = {"TraceRouteHops"}, value = "traceRouteHops")

    /* renamed from: s  reason: collision with root package name */
    public List<TraceRouteHop> f30401s;
    @a
    @c(alternate = {"WifiBand"}, value = "wifiBand")

    /* renamed from: t  reason: collision with root package name */
    public WifiBand f30402t;
    @a
    @c(alternate = {"WifiBatteryCharge"}, value = "wifiBatteryCharge")

    /* renamed from: u  reason: collision with root package name */
    public Integer f30403u;
    @a
    @c(alternate = {"WifiChannel"}, value = "wifiChannel")

    /* renamed from: v  reason: collision with root package name */
    public Integer f30404v;
    @a
    @c(alternate = {"WifiMicrosoftDriver"}, value = "wifiMicrosoftDriver")

    /* renamed from: w  reason: collision with root package name */
    public String f30405w;
    @a
    @c(alternate = {"WifiMicrosoftDriverVersion"}, value = "wifiMicrosoftDriverVersion")

    /* renamed from: x  reason: collision with root package name */
    public String f30406x;
    @a
    @c(alternate = {"WifiRadioType"}, value = "wifiRadioType")

    /* renamed from: y  reason: collision with root package name */
    public WifiRadioType f30407y;
    @a
    @c(alternate = {"WifiSignalStrength"}, value = "wifiSignalStrength")

    /* renamed from: z  reason: collision with root package name */
    public Integer f30408z;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f30384b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
