package com.inmobi.media;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
/* renamed from: com.inmobi.media.jd  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0947jd implements InterfaceC0962kd {

    /* renamed from: a  reason: collision with root package name */
    public final AdConfig.VastVideoConfig f22618a;

    /* renamed from: b  reason: collision with root package name */
    public final int f22619b;

    /* renamed from: c  reason: collision with root package name */
    public final int f22620c;

    /* renamed from: d  reason: collision with root package name */
    public final int f22621d;

    /* renamed from: e  reason: collision with root package name */
    public final ArrayList f22622e;

    /* renamed from: f  reason: collision with root package name */
    public String f22623f;

    /* renamed from: g  reason: collision with root package name */
    public String f22624g;

    /* renamed from: h  reason: collision with root package name */
    public final ArrayList f22625h;

    /* renamed from: i  reason: collision with root package name */
    public final ArrayList f22626i;

    /* renamed from: j  reason: collision with root package name */
    public C0812ad f22627j;

    /* renamed from: k  reason: collision with root package name */
    public String f22628k;

    /* renamed from: l  reason: collision with root package name */
    public int f22629l;

    public C0947jd(List trackers, AdConfig.VastVideoConfig vastVideoConfig) {
        kotlin.jvm.internal.r.g(trackers, "trackers");
        kotlin.jvm.internal.r.g(vastVideoConfig, "vastVideoConfig");
        this.f22618a = vastVideoConfig;
        this.f22619b = 1048576;
        this.f22620c = UserMetadata.MAX_INTERNAL_KEY_SIZE;
        this.f22621d = 60;
        ArrayList arrayList = new ArrayList();
        this.f22625h = arrayList;
        arrayList.addAll(trackers);
        this.f22622e = new ArrayList();
        this.f22626i = new ArrayList();
        this.f22629l = 0;
    }

    public static boolean a(double d10, double d11, double d12) {
        return d12 > d10 && d12 <= d11;
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x01e0, code lost:
        if (r3 != null) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01e2, code lost:
        r20.f22623f = r3.f22285a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0189, code lost:
        if (r3 != null) goto L113;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String b() {
        /*
            Method dump skipped, instructions count: 568
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C0947jd.b():java.lang.String");
    }

    public final int a() {
        List<String> d10;
        String[] strArr;
        String str = this.f22624g;
        if (str != null && (d10 = new kotlin.text.h(":").d(str, 0)) != null && (strArr = (String[]) d10.toArray(new String[0])) != null && strArr.length > 2) {
            try {
                return (Integer.parseInt(strArr[1]) * this.f22621d) + ((int) Float.parseFloat(strArr[2]));
            } catch (NumberFormatException unused) {
            }
        }
        return 0;
    }

    public final void a(AdConfig.BitRateConfig bitRateConfig, CountDownLatch countDownLatch) {
        Iterator it2 = this.f22622e.iterator();
        while (it2.hasNext()) {
            new C0857dd((C0827bd) it2.next(), bitRateConfig.getHeaderTimeout(), countDownLatch).a();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0947jd(String str, String str2, String str3, ArrayList trackers, ArrayList companionAds, AdConfig.VastVideoConfig vastVideoConfig) {
        this(trackers, vastVideoConfig);
        kotlin.jvm.internal.r.g(trackers, "trackers");
        kotlin.jvm.internal.r.g(companionAds, "companionAds");
        kotlin.jvm.internal.r.g(vastVideoConfig, "vastVideoConfig");
        if (!companionAds.isEmpty()) {
            this.f22626i = new ArrayList(companionAds);
        }
        if (str != null) {
            this.f22622e.add(new C0827bd(str, 1000));
        }
        this.f22623f = str;
        this.f22624g = str2;
        this.f22628k = str3;
    }
}
