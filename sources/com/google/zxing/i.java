package com.google.zxing;

import java.util.EnumMap;
import java.util.Map;
/* compiled from: Result.java */
/* loaded from: classes2.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    private final String f20382a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f20383b;

    /* renamed from: c  reason: collision with root package name */
    private final int f20384c;

    /* renamed from: d  reason: collision with root package name */
    private j[] f20385d;

    /* renamed from: e  reason: collision with root package name */
    private final BarcodeFormat f20386e;

    /* renamed from: f  reason: collision with root package name */
    private Map<ResultMetadataType, Object> f20387f;

    /* renamed from: g  reason: collision with root package name */
    private final long f20388g;

    public i(String str, byte[] bArr, j[] jVarArr, BarcodeFormat barcodeFormat) {
        this(str, bArr, jVarArr, barcodeFormat, System.currentTimeMillis());
    }

    public void a(j[] jVarArr) {
        j[] jVarArr2 = this.f20385d;
        if (jVarArr2 == null) {
            this.f20385d = jVarArr;
        } else if (jVarArr != null && jVarArr.length > 0) {
            j[] jVarArr3 = new j[jVarArr2.length + jVarArr.length];
            System.arraycopy(jVarArr2, 0, jVarArr3, 0, jVarArr2.length);
            System.arraycopy(jVarArr, 0, jVarArr3, jVarArr2.length, jVarArr.length);
            this.f20385d = jVarArr3;
        }
    }

    public BarcodeFormat b() {
        return this.f20386e;
    }

    public byte[] c() {
        return this.f20383b;
    }

    public Map<ResultMetadataType, Object> d() {
        return this.f20387f;
    }

    public j[] e() {
        return this.f20385d;
    }

    public String f() {
        return this.f20382a;
    }

    public void g(Map<ResultMetadataType, Object> map) {
        if (map != null) {
            Map<ResultMetadataType, Object> map2 = this.f20387f;
            if (map2 == null) {
                this.f20387f = map;
            } else {
                map2.putAll(map);
            }
        }
    }

    public void h(ResultMetadataType resultMetadataType, Object obj) {
        if (this.f20387f == null) {
            this.f20387f = new EnumMap(ResultMetadataType.class);
        }
        this.f20387f.put(resultMetadataType, obj);
    }

    public String toString() {
        return this.f20382a;
    }

    public i(String str, byte[] bArr, j[] jVarArr, BarcodeFormat barcodeFormat, long j10) {
        this(str, bArr, bArr == null ? 0 : bArr.length * 8, jVarArr, barcodeFormat, j10);
    }

    public i(String str, byte[] bArr, int i10, j[] jVarArr, BarcodeFormat barcodeFormat, long j10) {
        this.f20382a = str;
        this.f20383b = bArr;
        this.f20384c = i10;
        this.f20385d = jVarArr;
        this.f20386e = barcodeFormat;
        this.f20387f = null;
        this.f20388g = j10;
    }
}
