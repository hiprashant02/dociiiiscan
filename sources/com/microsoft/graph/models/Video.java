package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Video implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f38532a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f38533b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AudioBitsPerSample"}, value = "audioBitsPerSample")

    /* renamed from: c  reason: collision with root package name */
    public Integer f38534c;
    @a
    @c(alternate = {"AudioChannels"}, value = "audioChannels")

    /* renamed from: d  reason: collision with root package name */
    public Integer f38535d;
    @a
    @c(alternate = {"AudioFormat"}, value = "audioFormat")

    /* renamed from: e  reason: collision with root package name */
    public String f38536e;
    @a
    @c(alternate = {"AudioSamplesPerSecond"}, value = "audioSamplesPerSecond")

    /* renamed from: f  reason: collision with root package name */
    public Integer f38537f;
    @a
    @c(alternate = {"Bitrate"}, value = "bitrate")

    /* renamed from: g  reason: collision with root package name */
    public Integer f38538g;
    @a
    @c(alternate = {"Duration"}, value = IronSourceConstants.EVENTS_DURATION)

    /* renamed from: h  reason: collision with root package name */
    public Long f38539h;
    @a
    @c(alternate = {"FourCC"}, value = "fourCC")

    /* renamed from: i  reason: collision with root package name */
    public String f38540i;
    @a
    @c(alternate = {"FrameRate"}, value = "frameRate")

    /* renamed from: j  reason: collision with root package name */
    public Double f38541j;
    @a
    @c(alternate = {"Height"}, value = "height")

    /* renamed from: k  reason: collision with root package name */
    public Integer f38542k;
    @a
    @c(alternate = {"Width"}, value = "width")

    /* renamed from: l  reason: collision with root package name */
    public Integer f38543l;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f38533b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
