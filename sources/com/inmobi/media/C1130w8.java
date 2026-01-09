package com.inmobi.media;

import java.util.ArrayList;
import org.json.JSONArray;
/* renamed from: com.inmobi.media.w8  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1130w8 extends C0903h {

    /* renamed from: a  reason: collision with root package name */
    public final String f23085a;

    /* renamed from: b  reason: collision with root package name */
    public final String f23086b;

    /* renamed from: c  reason: collision with root package name */
    public final String f23087c;

    /* renamed from: d  reason: collision with root package name */
    public final ArrayList f23088d;

    /* renamed from: e  reason: collision with root package name */
    public final ArrayList f23089e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1130w8(C0903h ad2, JSONArray jSONArray, String videoUrl, String videoDuration, String str, ArrayList trackers, ArrayList companionAds) {
        super(ad2, jSONArray);
        kotlin.jvm.internal.r.g(ad2, "ad");
        kotlin.jvm.internal.r.g(videoUrl, "videoUrl");
        kotlin.jvm.internal.r.g(videoDuration, "videoDuration");
        kotlin.jvm.internal.r.g(trackers, "trackers");
        kotlin.jvm.internal.r.g(companionAds, "companionAds");
        this.f23085a = videoUrl;
        this.f23086b = videoDuration;
        this.f23087c = str;
        this.f23088d = trackers;
        this.f23089e = companionAds;
    }
}
