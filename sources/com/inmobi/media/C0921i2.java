package com.inmobi.media;

import java.util.Map;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;
/* renamed from: com.inmobi.media.i2  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0921i2 {

    /* renamed from: a  reason: collision with root package name */
    public final int f22555a;

    /* renamed from: b  reason: collision with root package name */
    public final String f22556b;

    /* renamed from: c  reason: collision with root package name */
    public final Map f22557c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f22558d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f22559e;

    /* renamed from: f  reason: collision with root package name */
    public int f22560f;

    /* renamed from: g  reason: collision with root package name */
    public long f22561g;

    /* renamed from: h  reason: collision with root package name */
    public final long f22562h;

    /* renamed from: i  reason: collision with root package name */
    public final AtomicBoolean f22563i;

    public C0921i2(int i10, String url, Map map, boolean z10, boolean z11, int i11, long j10, long j11) {
        kotlin.jvm.internal.r.g(url, "url");
        this.f22555a = i10;
        this.f22556b = url;
        this.f22557c = map;
        this.f22558d = z10;
        this.f22559e = z11;
        this.f22560f = i11;
        this.f22561g = j10;
        this.f22562h = j11;
        this.f22563i = new AtomicBoolean(false);
    }

    public /* synthetic */ C0921i2(String str, Map map, boolean z10, boolean z11, int i10, int i11) {
        this(new Random().nextInt() & Integer.MAX_VALUE, str, (i11 & 4) != 0 ? null : map, z10, z11, i10, System.currentTimeMillis(), System.currentTimeMillis());
    }
}
