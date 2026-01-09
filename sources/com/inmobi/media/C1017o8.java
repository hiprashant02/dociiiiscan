package com.inmobi.media;

import android.media.MediaMetadataRetriever;
/* renamed from: com.inmobi.media.o8  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1017o8 {

    /* renamed from: a  reason: collision with root package name */
    public final long f22801a;

    /* renamed from: b  reason: collision with root package name */
    public final long f22802b;

    /* renamed from: c  reason: collision with root package name */
    public final String f22803c;

    /* renamed from: d  reason: collision with root package name */
    public final P7 f22804d;

    public C1017o8(long j10, long j11, String referencedAssetId, P7 nativeDataModel) {
        kotlin.jvm.internal.r.g(referencedAssetId, "referencedAssetId");
        kotlin.jvm.internal.r.g(nativeDataModel, "nativeDataModel");
        this.f22801a = j10;
        this.f22802b = j11;
        this.f22803c = referencedAssetId;
        this.f22804d = nativeDataModel;
        kotlin.jvm.internal.r.f(C1032p8.class.getSimpleName(), "getSimpleName(...)");
    }

    public final long a() {
        String str;
        long j10;
        long j11 = this.f22801a;
        D7 m10 = this.f22804d.m(this.f22803c);
        try {
            if (m10 instanceof C8) {
                InterfaceC0962kd d10 = ((C8) m10).d();
                if (d10 != null) {
                    str = ((C0947jd) d10).b();
                } else {
                    str = null;
                }
                if (str != null) {
                    MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                    mediaMetadataRetriever.setDataSource(str);
                    String extractMetadata = mediaMetadataRetriever.extractMetadata(9);
                    if (extractMetadata != null) {
                        j10 = Long.parseLong(extractMetadata);
                    } else {
                        j10 = 0;
                    }
                    j11 += (long) ((this.f22802b / 100.0d) * (j10 / 1000));
                    mediaMetadataRetriever.release();
                }
            }
        } catch (Exception unused) {
        }
        return Math.max(j11, 0L);
    }
}
