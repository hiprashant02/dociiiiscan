package com.microsoft.graph.callrecords.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DeviceInfo implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f30294a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f30295b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"CaptureDeviceDriver"}, value = "captureDeviceDriver")

    /* renamed from: c  reason: collision with root package name */
    public String f30296c;
    @a
    @c(alternate = {"CaptureDeviceName"}, value = "captureDeviceName")

    /* renamed from: d  reason: collision with root package name */
    public String f30297d;
    @a
    @c(alternate = {"CaptureNotFunctioningEventRatio"}, value = "captureNotFunctioningEventRatio")

    /* renamed from: e  reason: collision with root package name */
    public Float f30298e;
    @a
    @c(alternate = {"CpuInsufficentEventRatio"}, value = "cpuInsufficentEventRatio")

    /* renamed from: f  reason: collision with root package name */
    public Float f30299f;
    @a
    @c(alternate = {"DeviceClippingEventRatio"}, value = "deviceClippingEventRatio")

    /* renamed from: g  reason: collision with root package name */
    public Float f30300g;
    @a
    @c(alternate = {"DeviceGlitchEventRatio"}, value = "deviceGlitchEventRatio")

    /* renamed from: h  reason: collision with root package name */
    public Float f30301h;
    @a
    @c(alternate = {"HowlingEventCount"}, value = "howlingEventCount")

    /* renamed from: i  reason: collision with root package name */
    public Integer f30302i;
    @a
    @c(alternate = {"InitialSignalLevelRootMeanSquare"}, value = "initialSignalLevelRootMeanSquare")

    /* renamed from: j  reason: collision with root package name */
    public Float f30303j;
    @a
    @c(alternate = {"LowSpeechLevelEventRatio"}, value = "lowSpeechLevelEventRatio")

    /* renamed from: k  reason: collision with root package name */
    public Float f30304k;
    @a
    @c(alternate = {"LowSpeechToNoiseEventRatio"}, value = "lowSpeechToNoiseEventRatio")

    /* renamed from: l  reason: collision with root package name */
    public Float f30305l;
    @a
    @c(alternate = {"MicGlitchRate"}, value = "micGlitchRate")

    /* renamed from: m  reason: collision with root package name */
    public Float f30306m;
    @a
    @c(alternate = {"ReceivedNoiseLevel"}, value = "receivedNoiseLevel")

    /* renamed from: n  reason: collision with root package name */
    public Integer f30307n;
    @a
    @c(alternate = {"ReceivedSignalLevel"}, value = "receivedSignalLevel")

    /* renamed from: o  reason: collision with root package name */
    public Integer f30308o;
    @a
    @c(alternate = {"RenderDeviceDriver"}, value = "renderDeviceDriver")

    /* renamed from: p  reason: collision with root package name */
    public String f30309p;
    @a
    @c(alternate = {"RenderDeviceName"}, value = "renderDeviceName")

    /* renamed from: q  reason: collision with root package name */
    public String f30310q;
    @a
    @c(alternate = {"RenderMuteEventRatio"}, value = "renderMuteEventRatio")

    /* renamed from: r  reason: collision with root package name */
    public Float f30311r;
    @a
    @c(alternate = {"RenderNotFunctioningEventRatio"}, value = "renderNotFunctioningEventRatio")

    /* renamed from: s  reason: collision with root package name */
    public Float f30312s;
    @a
    @c(alternate = {"RenderZeroVolumeEventRatio"}, value = "renderZeroVolumeEventRatio")

    /* renamed from: t  reason: collision with root package name */
    public Float f30313t;
    @a
    @c(alternate = {"SentNoiseLevel"}, value = "sentNoiseLevel")

    /* renamed from: u  reason: collision with root package name */
    public Integer f30314u;
    @a
    @c(alternate = {"SentSignalLevel"}, value = "sentSignalLevel")

    /* renamed from: v  reason: collision with root package name */
    public Integer f30315v;
    @a
    @c(alternate = {"SpeakerGlitchRate"}, value = "speakerGlitchRate")

    /* renamed from: w  reason: collision with root package name */
    public Float f30316w;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f30295b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
