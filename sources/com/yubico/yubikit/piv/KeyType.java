package com.yubico.yubikit.piv;

import java.math.BigInteger;
import java.security.Key;
import java.security.interfaces.ECKey;
import java.security.interfaces.RSAKey;
import java.security.spec.EllipticCurve;
/* loaded from: classes5.dex */
public enum KeyType {
    RSA1024((byte) 6, new d(1024)),
    RSA2048((byte) 7, new d(2048)),
    ECCP256((byte) 17, new b(256, "115792089210356248762697446949407573530086143415290314195533631308867097853948", "41058363725152142129326129780047268409114441015993725554835256314039467401291")),
    ECCP384((byte) 20, new b(384, "39402006196394479212279040100143613805079739270465446667948293404245721771496870329047266088258938001861606973112316", "27580193559959705877849011840389048093056905856361568521428707301988689241309860865136260764883745107765439761230575"));
    
    public final c params;
    public final byte value;

    /* loaded from: classes5.dex */
    public enum Algorithm {
        RSA,
        EC
    }

    /* loaded from: classes5.dex */
    public static final class b extends c {

        /* renamed from: c  reason: collision with root package name */
        private final BigInteger f41214c;

        /* renamed from: d  reason: collision with root package name */
        private final BigInteger f41215d;

        @Override // com.yubico.yubikit.piv.KeyType.c
        protected boolean a(Key key) {
            if (!(key instanceof ECKey)) {
                return false;
            }
            EllipticCurve curve = ((ECKey) key).getParams().getCurve();
            if (curve.getField().getFieldSize() != this.f41217b || !curve.getA().equals(this.f41214c) || !curve.getB().equals(this.f41215d)) {
                return false;
            }
            return true;
        }

        private b(int i10, String str, String str2) {
            super(Algorithm.EC, i10);
            this.f41214c = new BigInteger(str);
            this.f41215d = new BigInteger(str2);
        }
    }

    /* loaded from: classes5.dex */
    public static abstract class c {

        /* renamed from: a  reason: collision with root package name */
        public final Algorithm f41216a;

        /* renamed from: b  reason: collision with root package name */
        public final int f41217b;

        protected abstract boolean a(Key key);

        private c(Algorithm algorithm, int i10) {
            this.f41216a = algorithm;
            this.f41217b = i10;
        }
    }

    /* loaded from: classes5.dex */
    public static final class d extends c {
        @Override // com.yubico.yubikit.piv.KeyType.c
        protected boolean a(Key key) {
            if (!(key instanceof RSAKey) || ((RSAKey) key).getModulus().bitLength() != this.f41217b) {
                return false;
            }
            return true;
        }

        private d(int i10) {
            super(Algorithm.RSA, i10);
        }
    }

    KeyType(byte b10, c cVar) {
        this.value = b10;
        this.params = cVar;
    }

    public static KeyType fromKey(Key key) {
        KeyType[] values;
        for (KeyType keyType : values()) {
            if (keyType.params.a(key)) {
                return keyType;
            }
        }
        throw new IllegalArgumentException("Unsupported key type");
    }

    public static KeyType fromValue(int i10) {
        KeyType[] values;
        for (KeyType keyType : values()) {
            if (keyType.value == i10) {
                return keyType;
            }
        }
        throw new IllegalArgumentException("Not a valid KeyType:" + i10);
    }
}
