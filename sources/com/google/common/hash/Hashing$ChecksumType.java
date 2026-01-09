package com.google.common.hash;

import java.util.zip.Adler32;
import java.util.zip.CRC32;
import java.util.zip.Checksum;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
abstract class Hashing$ChecksumType implements f<Checksum> {
    public final d hashFunction;
    public static final Hashing$ChecksumType CRC_32 = new AnonymousClass1("CRC_32", 0, "Hashing.crc32()");
    public static final Hashing$ChecksumType ADLER_32 = new AnonymousClass2("ADLER_32", 1, "Hashing.adler32()");
    private static final /* synthetic */ Hashing$ChecksumType[] $VALUES = $values();

    /* renamed from: com.google.common.hash.Hashing$ChecksumType$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    enum AnonymousClass1 extends Hashing$ChecksumType {
        AnonymousClass1(String str, int i10, String str2) {
            super(str, i10, str2);
        }

        @Override // com.google.common.hash.Hashing$ChecksumType, com.google.common.base.u
        public Checksum get() {
            return new CRC32();
        }
    }

    /* renamed from: com.google.common.hash.Hashing$ChecksumType$2  reason: invalid class name */
    /* loaded from: classes3.dex */
    enum AnonymousClass2 extends Hashing$ChecksumType {
        AnonymousClass2(String str, int i10, String str2) {
            super(str, i10, str2);
        }

        @Override // com.google.common.hash.Hashing$ChecksumType, com.google.common.base.u
        public Checksum get() {
            return new Adler32();
        }
    }

    private static /* synthetic */ Hashing$ChecksumType[] $values() {
        return new Hashing$ChecksumType[]{CRC_32, ADLER_32};
    }

    public static Hashing$ChecksumType valueOf(String str) {
        return (Hashing$ChecksumType) Enum.valueOf(Hashing$ChecksumType.class, str);
    }

    public static Hashing$ChecksumType[] values() {
        return (Hashing$ChecksumType[]) $VALUES.clone();
    }

    @Override // com.google.common.base.u
    public abstract /* synthetic */ Object get();

    private Hashing$ChecksumType(String str, int i10, String str2) {
        this.hashFunction = new b(this, 32, str2);
    }
}
