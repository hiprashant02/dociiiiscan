package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Audio implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31563a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31564b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Album"}, value = "album")

    /* renamed from: c  reason: collision with root package name */
    public String f31565c;
    @a
    @c(alternate = {"AlbumArtist"}, value = "albumArtist")

    /* renamed from: d  reason: collision with root package name */
    public String f31566d;
    @a
    @c(alternate = {"Artist"}, value = "artist")

    /* renamed from: e  reason: collision with root package name */
    public String f31567e;
    @a
    @c(alternate = {"Bitrate"}, value = "bitrate")

    /* renamed from: f  reason: collision with root package name */
    public Long f31568f;
    @a
    @c(alternate = {"Composers"}, value = "composers")

    /* renamed from: g  reason: collision with root package name */
    public String f31569g;
    @a
    @c(alternate = {"Copyright"}, value = "copyright")

    /* renamed from: h  reason: collision with root package name */
    public String f31570h;
    @a
    @c(alternate = {"Disc"}, value = "disc")

    /* renamed from: i  reason: collision with root package name */
    public Integer f31571i;
    @a
    @c(alternate = {"DiscCount"}, value = "discCount")

    /* renamed from: j  reason: collision with root package name */
    public Integer f31572j;
    @a
    @c(alternate = {"Duration"}, value = IronSourceConstants.EVENTS_DURATION)

    /* renamed from: k  reason: collision with root package name */
    public Long f31573k;
    @a
    @c(alternate = {"Genre"}, value = "genre")

    /* renamed from: l  reason: collision with root package name */
    public String f31574l;
    @a
    @c(alternate = {"HasDrm"}, value = "hasDrm")

    /* renamed from: m  reason: collision with root package name */
    public Boolean f31575m;
    @a
    @c(alternate = {"IsVariableBitrate"}, value = "isVariableBitrate")

    /* renamed from: n  reason: collision with root package name */
    public Boolean f31576n;
    @a
    @c(alternate = {"Title"}, value = b9.h.D0)

    /* renamed from: o  reason: collision with root package name */
    public String f31577o;
    @a
    @c(alternate = {"Track"}, value = "track")

    /* renamed from: p  reason: collision with root package name */
    public Integer f31578p;
    @a
    @c(alternate = {"TrackCount"}, value = "trackCount")

    /* renamed from: q  reason: collision with root package name */
    public Integer f31579q;
    @a
    @c(alternate = {"Year"}, value = "year")

    /* renamed from: r  reason: collision with root package name */
    public Integer f31580r;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31564b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
