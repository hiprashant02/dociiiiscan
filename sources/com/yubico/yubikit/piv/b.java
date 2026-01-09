package com.yubico.yubikit.piv;

import java.security.PublicKey;
import java.util.Arrays;
/* compiled from: SlotMetadata.java */
/* loaded from: classes5.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private final KeyType f41234a;

    /* renamed from: b  reason: collision with root package name */
    private final PinPolicy f41235b;

    /* renamed from: c  reason: collision with root package name */
    private final TouchPolicy f41236c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f41237d;

    /* renamed from: e  reason: collision with root package name */
    private final byte[] f41238e;

    public b(KeyType keyType, PinPolicy pinPolicy, TouchPolicy touchPolicy, boolean z10, byte[] bArr) {
        this.f41234a = keyType;
        this.f41235b = pinPolicy;
        this.f41236c = touchPolicy;
        this.f41237d = z10;
        this.f41238e = Arrays.copyOf(bArr, bArr.length);
    }

    public PinPolicy a() {
        return this.f41235b;
    }

    public PublicKey b() {
        return a.a0(this.f41234a, this.f41238e);
    }

    public TouchPolicy c() {
        return this.f41236c;
    }
}
