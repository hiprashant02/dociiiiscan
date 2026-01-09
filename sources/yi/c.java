package yi;

import java.io.ByteArrayOutputStream;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.MessageDigest;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SignatureException;
import java.security.SignatureSpi;
import yi.v;
/* compiled from: PivEcSignatureSpi.java */
/* loaded from: classes5.dex */
public abstract class c extends SignatureSpi {

    /* renamed from: a  reason: collision with root package name */
    private final wi.a<wi.a<wi.d<com.yubico.yubikit.piv.a, Exception>>> f55264a;

    /* renamed from: b  reason: collision with root package name */
    private v.b f55265b;

    /* compiled from: PivEcSignatureSpi.java */
    /* loaded from: classes5.dex */
    public static class a extends c {

        /* renamed from: c  reason: collision with root package name */
        private final MessageDigest f55266c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(wi.a<wi.a<wi.d<com.yubico.yubikit.piv.a, Exception>>> aVar, String str) {
            super(aVar);
            this.f55266c = MessageDigest.getInstance(str);
        }

        @Override // yi.c
        protected byte[] a() {
            return this.f55266c.digest();
        }

        @Override // yi.c
        protected void b(byte b10) {
            this.f55266c.update(b10);
        }

        @Override // yi.c
        protected void c(byte[] bArr, int i10, int i11) {
            this.f55266c.update(bArr, i10, i11);
        }

        @Override // yi.c, java.security.SignatureSpi
        protected void engineInitSign(PrivateKey privateKey) {
            super.engineInitSign(privateKey);
            this.f55266c.reset();
        }
    }

    /* compiled from: PivEcSignatureSpi.java */
    /* loaded from: classes5.dex */
    public static class b extends c {

        /* renamed from: c  reason: collision with root package name */
        private final ByteArrayOutputStream f55267c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public b(wi.a<wi.a<wi.d<com.yubico.yubikit.piv.a, Exception>>> aVar) {
            super(aVar);
            this.f55267c = new ByteArrayOutputStream();
        }

        @Override // yi.c
        protected byte[] a() {
            return this.f55267c.toByteArray();
        }

        @Override // yi.c
        protected void b(byte b10) {
            this.f55267c.write(b10);
        }

        @Override // yi.c
        protected void c(byte[] bArr, int i10, int i11) {
            this.f55267c.write(bArr, i10, i11);
        }

        @Override // yi.c, java.security.SignatureSpi
        protected void engineInitSign(PrivateKey privateKey) {
            super.engineInitSign(privateKey);
            this.f55267c.reset();
        }
    }

    protected c(wi.a<wi.a<wi.d<com.yubico.yubikit.piv.a, Exception>>> aVar) {
        this.f55264a = aVar;
    }

    protected abstract byte[] a();

    protected abstract void b(byte b10);

    protected abstract void c(byte[] bArr, int i10, int i11);

    @Override // java.security.SignatureSpi
    protected Object engineGetParameter(String str) {
        throw new InvalidParameterException("ECDSA doesn't take parameters");
    }

    @Override // java.security.SignatureSpi
    protected void engineInitSign(PrivateKey privateKey) {
        if (privateKey instanceof v.b) {
            this.f55265b = (v.b) privateKey;
            return;
        }
        throw new InvalidKeyException("Unsupported key type");
    }

    @Override // java.security.SignatureSpi
    protected void engineInitVerify(PublicKey publicKey) {
        throw new InvalidKeyException("Can only be used for signing.");
    }

    @Override // java.security.SignatureSpi
    protected void engineSetParameter(String str, Object obj) {
        throw new InvalidParameterException("ECDSA doesn't take parameters");
    }

    @Override // java.security.SignatureSpi
    protected byte[] engineSign() {
        v.b bVar = this.f55265b;
        if (bVar != null) {
            try {
                return bVar.f(this.f55264a, a());
            } catch (Exception e10) {
                throw new SignatureException(e10);
            }
        }
        throw new SignatureException("Not initialized");
    }

    @Override // java.security.SignatureSpi
    protected void engineUpdate(byte b10) {
        if (this.f55265b != null) {
            b(b10);
            return;
        }
        throw new SignatureException("Not initialized");
    }

    @Override // java.security.SignatureSpi
    protected boolean engineVerify(byte[] bArr) {
        throw new SignatureException("Not initialized");
    }

    @Override // java.security.SignatureSpi
    protected void engineUpdate(byte[] bArr, int i10, int i11) {
        if (this.f55265b != null) {
            c(bArr, i10, i11);
            return;
        }
        throw new SignatureException("Not initialized");
    }
}
