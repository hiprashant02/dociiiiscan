package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import javax.xml.datatype.Duration;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TeleconferenceDeviceMediaQuality implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37681a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37682b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AverageInboundJitter"}, value = "averageInboundJitter")

    /* renamed from: c  reason: collision with root package name */
    public Duration f37683c;
    @a
    @c(alternate = {"AverageInboundPacketLossRateInPercentage"}, value = "averageInboundPacketLossRateInPercentage")

    /* renamed from: d  reason: collision with root package name */
    public Double f37684d;
    @a
    @c(alternate = {"AverageInboundRoundTripDelay"}, value = "averageInboundRoundTripDelay")

    /* renamed from: e  reason: collision with root package name */
    public Duration f37685e;
    @a
    @c(alternate = {"AverageOutboundJitter"}, value = "averageOutboundJitter")

    /* renamed from: f  reason: collision with root package name */
    public Duration f37686f;
    @a
    @c(alternate = {"AverageOutboundPacketLossRateInPercentage"}, value = "averageOutboundPacketLossRateInPercentage")

    /* renamed from: g  reason: collision with root package name */
    public Double f37687g;
    @a
    @c(alternate = {"AverageOutboundRoundTripDelay"}, value = "averageOutboundRoundTripDelay")

    /* renamed from: h  reason: collision with root package name */
    public Duration f37688h;
    @a
    @c(alternate = {"ChannelIndex"}, value = "channelIndex")

    /* renamed from: i  reason: collision with root package name */
    public Integer f37689i;
    @a
    @c(alternate = {"InboundPackets"}, value = "inboundPackets")

    /* renamed from: j  reason: collision with root package name */
    public Long f37690j;
    @a
    @c(alternate = {"LocalIPAddress"}, value = "localIPAddress")

    /* renamed from: k  reason: collision with root package name */
    public String f37691k;
    @a
    @c(alternate = {"LocalPort"}, value = "localPort")

    /* renamed from: l  reason: collision with root package name */
    public Integer f37692l;
    @a
    @c(alternate = {"MaximumInboundJitter"}, value = "maximumInboundJitter")

    /* renamed from: m  reason: collision with root package name */
    public Duration f37693m;
    @a
    @c(alternate = {"MaximumInboundPacketLossRateInPercentage"}, value = "maximumInboundPacketLossRateInPercentage")

    /* renamed from: n  reason: collision with root package name */
    public Double f37694n;
    @a
    @c(alternate = {"MaximumInboundRoundTripDelay"}, value = "maximumInboundRoundTripDelay")

    /* renamed from: o  reason: collision with root package name */
    public Duration f37695o;
    @a
    @c(alternate = {"MaximumOutboundJitter"}, value = "maximumOutboundJitter")

    /* renamed from: p  reason: collision with root package name */
    public Duration f37696p;
    @a
    @c(alternate = {"MaximumOutboundPacketLossRateInPercentage"}, value = "maximumOutboundPacketLossRateInPercentage")

    /* renamed from: q  reason: collision with root package name */
    public Double f37697q;
    @a
    @c(alternate = {"MaximumOutboundRoundTripDelay"}, value = "maximumOutboundRoundTripDelay")

    /* renamed from: r  reason: collision with root package name */
    public Duration f37698r;
    @a
    @c(alternate = {"MediaDuration"}, value = "mediaDuration")

    /* renamed from: s  reason: collision with root package name */
    public Duration f37699s;
    @a
    @c(alternate = {"NetworkLinkSpeedInBytes"}, value = "networkLinkSpeedInBytes")

    /* renamed from: t  reason: collision with root package name */
    public Long f37700t;
    @a
    @c(alternate = {"OutboundPackets"}, value = "outboundPackets")

    /* renamed from: u  reason: collision with root package name */
    public Long f37701u;
    @a
    @c(alternate = {"RemoteIPAddress"}, value = "remoteIPAddress")

    /* renamed from: v  reason: collision with root package name */
    public String f37702v;
    @a
    @c(alternate = {"RemotePort"}, value = "remotePort")

    /* renamed from: w  reason: collision with root package name */
    public Integer f37703w;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37682b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
