package com.microsoft.graph.callrecords.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import javax.xml.datatype.Duration;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class MediaStream implements f0 {
    @a
    @c(alternate = {"RmsFreezeDuration"}, value = "rmsFreezeDuration")
    public Duration A;
    @a
    @c(alternate = {"StartDateTime"}, value = "startDateTime")
    public OffsetDateTime B;
    @a
    @c(alternate = {"StreamDirection"}, value = "streamDirection")
    public MediaStreamDirection C;
    @a
    @c(alternate = {"StreamId"}, value = "streamId")
    public String D;
    @a
    @c(alternate = {"VideoCodec"}, value = "videoCodec")
    public VideoCodec E;
    @a
    @c(alternate = {"WasMediaBypassed"}, value = "wasMediaBypassed")
    public Boolean F;
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f30357a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f30358b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AudioCodec"}, value = "audioCodec")

    /* renamed from: c  reason: collision with root package name */
    public AudioCodec f30359c;
    @a
    @c(alternate = {"AverageAudioDegradation"}, value = "averageAudioDegradation")

    /* renamed from: d  reason: collision with root package name */
    public Float f30360d;
    @a
    @c(alternate = {"AverageAudioNetworkJitter"}, value = "averageAudioNetworkJitter")

    /* renamed from: e  reason: collision with root package name */
    public Duration f30361e;
    @a
    @c(alternate = {"AverageBandwidthEstimate"}, value = "averageBandwidthEstimate")

    /* renamed from: f  reason: collision with root package name */
    public Long f30362f;
    @a
    @c(alternate = {"AverageFreezeDuration"}, value = "averageFreezeDuration")

    /* renamed from: g  reason: collision with root package name */
    public Duration f30363g;
    @a
    @c(alternate = {"AverageJitter"}, value = "averageJitter")

    /* renamed from: h  reason: collision with root package name */
    public Duration f30364h;
    @a
    @c(alternate = {"AveragePacketLossRate"}, value = "averagePacketLossRate")

    /* renamed from: i  reason: collision with root package name */
    public Float f30365i;
    @a
    @c(alternate = {"AverageRatioOfConcealedSamples"}, value = "averageRatioOfConcealedSamples")

    /* renamed from: j  reason: collision with root package name */
    public Float f30366j;
    @a
    @c(alternate = {"AverageReceivedFrameRate"}, value = "averageReceivedFrameRate")

    /* renamed from: k  reason: collision with root package name */
    public Float f30367k;
    @a
    @c(alternate = {"AverageRoundTripTime"}, value = "averageRoundTripTime")

    /* renamed from: l  reason: collision with root package name */
    public Duration f30368l;
    @a
    @c(alternate = {"AverageVideoFrameLossPercentage"}, value = "averageVideoFrameLossPercentage")

    /* renamed from: m  reason: collision with root package name */
    public Float f30369m;
    @a
    @c(alternate = {"AverageVideoFrameRate"}, value = "averageVideoFrameRate")

    /* renamed from: n  reason: collision with root package name */
    public Float f30370n;
    @a
    @c(alternate = {"AverageVideoPacketLossRate"}, value = "averageVideoPacketLossRate")

    /* renamed from: o  reason: collision with root package name */
    public Float f30371o;
    @a
    @c(alternate = {"EndDateTime"}, value = "endDateTime")

    /* renamed from: p  reason: collision with root package name */
    public OffsetDateTime f30372p;
    @a
    @c(alternate = {"IsAudioForwardErrorCorrectionUsed"}, value = "isAudioForwardErrorCorrectionUsed")

    /* renamed from: q  reason: collision with root package name */
    public Boolean f30373q;
    @a
    @c(alternate = {"LowFrameRateRatio"}, value = "lowFrameRateRatio")

    /* renamed from: r  reason: collision with root package name */
    public Float f30374r;
    @a
    @c(alternate = {"LowVideoProcessingCapabilityRatio"}, value = "lowVideoProcessingCapabilityRatio")

    /* renamed from: s  reason: collision with root package name */
    public Float f30375s;
    @a
    @c(alternate = {"MaxAudioNetworkJitter"}, value = "maxAudioNetworkJitter")

    /* renamed from: t  reason: collision with root package name */
    public Duration f30376t;
    @a
    @c(alternate = {"MaxJitter"}, value = "maxJitter")

    /* renamed from: u  reason: collision with root package name */
    public Duration f30377u;
    @a
    @c(alternate = {"MaxPacketLossRate"}, value = "maxPacketLossRate")

    /* renamed from: v  reason: collision with root package name */
    public Float f30378v;
    @a
    @c(alternate = {"MaxRatioOfConcealedSamples"}, value = "maxRatioOfConcealedSamples")

    /* renamed from: w  reason: collision with root package name */
    public Float f30379w;
    @a
    @c(alternate = {"MaxRoundTripTime"}, value = "maxRoundTripTime")

    /* renamed from: x  reason: collision with root package name */
    public Duration f30380x;
    @a
    @c(alternate = {"PacketUtilization"}, value = "packetUtilization")

    /* renamed from: y  reason: collision with root package name */
    public Long f30381y;
    @a
    @c(alternate = {"PostForwardErrorCorrectionPacketLossRate"}, value = "postForwardErrorCorrectionPacketLossRate")

    /* renamed from: z  reason: collision with root package name */
    public Float f30382z;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f30358b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
