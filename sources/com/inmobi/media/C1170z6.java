package com.inmobi.media;
/* renamed from: com.inmobi.media.z6  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1170z6 {

    /* renamed from: a  reason: collision with root package name */
    public final String f23156a;

    /* renamed from: b  reason: collision with root package name */
    public final long f23157b;

    /* renamed from: c  reason: collision with root package name */
    public final int f23158c;

    /* renamed from: d  reason: collision with root package name */
    public final long f23159d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f23160e;

    /* renamed from: f  reason: collision with root package name */
    public final int f23161f;

    public C1170z6(String fileName, long j10, int i10, long j11, boolean z10, int i11) {
        kotlin.jvm.internal.r.g(fileName, "fileName");
        this.f23156a = fileName;
        this.f23157b = j10;
        this.f23158c = i10;
        this.f23159d = j11;
        this.f23160e = z10;
        this.f23161f = i11;
    }

    public /* synthetic */ C1170z6(String str, long j10, int i10, long j11, boolean z10, int i11, int i12) {
        this(str, j10, (i12 & 4) != 0 ? 0 : i10, (i12 & 8) != 0 ? 0L : j11, (i12 & 16) != 0 ? false : z10, (i12 & 32) != 0 ? 0 : i11);
    }
}
