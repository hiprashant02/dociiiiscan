package org.bouncycastle.crypto;

import com.microsoft.identity.common.java.AuthenticationConstants;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public abstract class PasswordConverter {
    private static final /* synthetic */ PasswordConverter[] $VALUES;
    public static final PasswordConverter ASCII;
    public static final PasswordConverter PKCS12;
    public static final PasswordConverter UTF8;

    /* renamed from: org.bouncycastle.crypto.PasswordConverter$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    enum AnonymousClass1 extends PasswordConverter {
        AnonymousClass1(String str, int i10) {
            super(str, i10, null);
        }

        @Override // org.bouncycastle.crypto.PasswordConverter
        public byte[] convert(char[] cArr) {
            return g.b(cArr);
        }

        @Override // org.bouncycastle.crypto.PasswordConverter
        public String getType() {
            return AuthenticationConstants.ENCODING_ASCII_STRING;
        }
    }

    /* renamed from: org.bouncycastle.crypto.PasswordConverter$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    enum AnonymousClass2 extends PasswordConverter {
        AnonymousClass2(String str, int i10) {
            super(str, i10, null);
        }

        @Override // org.bouncycastle.crypto.PasswordConverter
        public byte[] convert(char[] cArr) {
            return g.c(cArr);
        }

        @Override // org.bouncycastle.crypto.PasswordConverter
        public String getType() {
            return "UTF8";
        }
    }

    /* renamed from: org.bouncycastle.crypto.PasswordConverter$3  reason: invalid class name */
    /* loaded from: classes5.dex */
    enum AnonymousClass3 extends PasswordConverter {
        AnonymousClass3(String str, int i10) {
            super(str, i10, null);
        }

        @Override // org.bouncycastle.crypto.PasswordConverter
        public byte[] convert(char[] cArr) {
            return g.a(cArr);
        }

        @Override // org.bouncycastle.crypto.PasswordConverter
        public String getType() {
            return "PKCS12";
        }
    }

    static {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(AuthenticationConstants.ENCODING_ASCII_STRING, 0);
        ASCII = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2("UTF8", 1);
        UTF8 = anonymousClass2;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3("PKCS12", 2);
        PKCS12 = anonymousClass3;
        $VALUES = new PasswordConverter[]{anonymousClass1, anonymousClass2, anonymousClass3};
    }

    private PasswordConverter(String str, int i10) {
    }

    public static PasswordConverter valueOf(String str) {
        return (PasswordConverter) Enum.valueOf(PasswordConverter.class, str);
    }

    public static PasswordConverter[] values() {
        return (PasswordConverter[]) $VALUES.clone();
    }

    public abstract /* synthetic */ byte[] convert(char[] cArr);

    public abstract /* synthetic */ String getType();

    /* synthetic */ PasswordConverter(String str, int i10, AnonymousClass1 anonymousClass1) {
        this(str, i10);
    }
}
