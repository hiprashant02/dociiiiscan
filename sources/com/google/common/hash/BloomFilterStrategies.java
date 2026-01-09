package com.google.common.hash;

import com.google.common.primitives.Longs;
import java.io.Serializable;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
abstract class BloomFilterStrategies implements Serializable {
    public static final BloomFilterStrategies MURMUR128_MITZ_32 = new AnonymousClass1("MURMUR128_MITZ_32", 0);
    public static final BloomFilterStrategies MURMUR128_MITZ_64 = new AnonymousClass2("MURMUR128_MITZ_64", 1);
    private static final /* synthetic */ BloomFilterStrategies[] $VALUES = $values();

    /* renamed from: com.google.common.hash.BloomFilterStrategies$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    enum AnonymousClass1 extends BloomFilterStrategies {
        AnonymousClass1(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.google.common.hash.BloomFilterStrategies
        public <T> boolean mightContain(T t10, c<? super T> cVar, int i10, a aVar) {
            throw null;
        }

        @Override // com.google.common.hash.BloomFilterStrategies
        public <T> boolean put(T t10, c<? super T> cVar, int i10, a aVar) {
            throw null;
        }
    }

    /* renamed from: com.google.common.hash.BloomFilterStrategies$2  reason: invalid class name */
    /* loaded from: classes3.dex */
    enum AnonymousClass2 extends BloomFilterStrategies {
        AnonymousClass2(String str, int i10) {
            super(str, i10, null);
        }

        private long lowerEight(byte[] bArr) {
            return Longs.b(bArr[7], bArr[6], bArr[5], bArr[4], bArr[3], bArr[2], bArr[1], bArr[0]);
        }

        private long upperEight(byte[] bArr) {
            return Longs.b(bArr[15], bArr[14], bArr[13], bArr[12], bArr[11], bArr[10], bArr[9], bArr[8]);
        }

        @Override // com.google.common.hash.BloomFilterStrategies
        public <T> boolean mightContain(T t10, c<? super T> cVar, int i10, a aVar) {
            throw null;
        }

        @Override // com.google.common.hash.BloomFilterStrategies
        public <T> boolean put(T t10, c<? super T> cVar, int i10, a aVar) {
            throw null;
        }
    }

    /* loaded from: classes3.dex */
    static final class a {
    }

    private static /* synthetic */ BloomFilterStrategies[] $values() {
        return new BloomFilterStrategies[]{MURMUR128_MITZ_32, MURMUR128_MITZ_64};
    }

    private BloomFilterStrategies(String str, int i10) {
    }

    public static BloomFilterStrategies valueOf(String str) {
        return (BloomFilterStrategies) Enum.valueOf(BloomFilterStrategies.class, str);
    }

    public static BloomFilterStrategies[] values() {
        return (BloomFilterStrategies[]) $VALUES.clone();
    }

    public abstract /* synthetic */ boolean mightContain(Object obj, c cVar, int i10, a aVar);

    public abstract /* synthetic */ boolean put(Object obj, c cVar, int i10, a aVar);

    /* synthetic */ BloomFilterStrategies(String str, int i10, AnonymousClass1 anonymousClass1) {
        this(str, i10);
    }
}
