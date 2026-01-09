package yi;

import com.yubico.yubikit.piv.KeyType;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGeneratorSpi;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
/* compiled from: PivKeyPairGeneratorSpi.java */
/* loaded from: classes5.dex */
public abstract class g extends KeyPairGeneratorSpi {

    /* renamed from: a */
    private final wi.a<wi.a<wi.d<com.yubico.yubikit.piv.a, Exception>>> f55275a;

    /* renamed from: b */
    private final KeyType.Algorithm f55276b;

    /* renamed from: c */
    yi.a f55277c;

    /* compiled from: PivKeyPairGeneratorSpi.java */
    /* loaded from: classes5.dex */
    public static class a extends g {
        public a(wi.a<wi.a<wi.d<com.yubico.yubikit.piv.a, Exception>>> aVar) {
            super(aVar, KeyType.Algorithm.EC);
        }

        @Override // yi.g, java.security.KeyPairGeneratorSpi
        public /* bridge */ /* synthetic */ KeyPair generateKeyPair() {
            return super.generateKeyPair();
        }

        @Override // yi.g, java.security.KeyPairGeneratorSpi
        public /* bridge */ /* synthetic */ void initialize(int i10, SecureRandom secureRandom) {
            super.initialize(i10, secureRandom);
        }

        @Override // yi.g, java.security.KeyPairGeneratorSpi
        public /* bridge */ /* synthetic */ void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) {
            super.initialize(algorithmParameterSpec, secureRandom);
        }
    }

    /* compiled from: PivKeyPairGeneratorSpi.java */
    /* loaded from: classes5.dex */
    public static class b extends g {
        public b(wi.a<wi.a<wi.d<com.yubico.yubikit.piv.a, Exception>>> aVar) {
            super(aVar, KeyType.Algorithm.RSA);
        }

        @Override // yi.g, java.security.KeyPairGeneratorSpi
        public /* bridge */ /* synthetic */ KeyPair generateKeyPair() {
            return super.generateKeyPair();
        }

        @Override // yi.g, java.security.KeyPairGeneratorSpi
        public /* bridge */ /* synthetic */ void initialize(int i10, SecureRandom secureRandom) {
            super.initialize(i10, secureRandom);
        }

        @Override // yi.g, java.security.KeyPairGeneratorSpi
        public /* bridge */ /* synthetic */ void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) {
            super.initialize(algorithmParameterSpec, secureRandom);
        }
    }

    g(wi.a<wi.a<wi.d<com.yubico.yubikit.piv.a, Exception>>> aVar, KeyType.Algorithm algorithm) {
        this.f55275a = aVar;
        this.f55276b = algorithm;
    }

    public /* synthetic */ KeyPair c(wi.d dVar) {
        yi.a aVar = this.f55277c;
        PublicKey r10 = ((com.yubico.yubikit.piv.a) dVar.b()).r(aVar.f55246a, aVar.f55247b, aVar.f55248c, aVar.f55249d);
        yi.a aVar2 = this.f55277c;
        return new KeyPair(r10, v.c(r10, aVar2.f55246a, aVar2.f55248c, aVar2.f55249d, aVar2.f55250e));
    }

    public /* synthetic */ void d(BlockingQueue blockingQueue, wi.d dVar) {
        blockingQueue.add(wi.d.c(new f(this, dVar)));
    }

    @Override // java.security.KeyPairGeneratorSpi
    public KeyPair generateKeyPair() {
        if (this.f55277c != null) {
            try {
                ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(1);
                this.f55275a.invoke(new e(this, arrayBlockingQueue));
                return (KeyPair) ((wi.d) arrayBlockingQueue.take()).b();
            } catch (Exception e10) {
                throw new IllegalStateException("An error occurred when generating the key pair", e10);
            }
        }
        throw new IllegalStateException("KeyPairGenerator not initialized!");
    }

    @Override // java.security.KeyPairGeneratorSpi
    public void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) {
        if (algorithmParameterSpec instanceof yi.a) {
            yi.a aVar = (yi.a) algorithmParameterSpec;
            this.f55277c = aVar;
            if (aVar.f55247b.params.f41216a != this.f55276b) {
                throw new InvalidAlgorithmParameterException("Invalid key algorithm for this KeyPairGenerator");
            }
            return;
        }
        throw new InvalidAlgorithmParameterException("Must be instance of PivAlgorithmParameterSpec");
    }

    @Override // java.security.KeyPairGeneratorSpi
    public void initialize(int i10, SecureRandom secureRandom) {
        throw new IllegalArgumentException("Initialize with PivAlgorithmParameterSpec!");
    }
}
