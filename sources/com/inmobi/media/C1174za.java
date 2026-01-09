package com.inmobi.media;
/* renamed from: com.inmobi.media.za  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1174za {

    /* renamed from: a  reason: collision with root package name */
    public final byte f23179a;

    /* renamed from: b  reason: collision with root package name */
    public final String f23180b;

    public C1174za(byte b10, String assetUrl) {
        kotlin.jvm.internal.r.g(assetUrl, "assetUrl");
        this.f23179a = b10;
        this.f23180b = assetUrl;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1174za)) {
            return false;
        }
        C1174za c1174za = (C1174za) obj;
        if (this.f23179a == c1174za.f23179a && kotlin.jvm.internal.r.b(this.f23180b, c1174za.f23180b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f23180b.hashCode() + (Byte.hashCode(this.f23179a) * 31);
    }

    public final String toString() {
        return "RawAsset(mRawAssetType=" + ((int) this.f23179a) + ", assetUrl=" + this.f23180b + ')';
    }
}
