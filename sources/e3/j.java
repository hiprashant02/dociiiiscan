package e3;

import com.microsoft.identity.common.java.crypto.key.KeyUtil;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import t3.k;
import t3.l;
import u3.a;
/* compiled from: SafeKeyGenerator.java */
/* loaded from: classes.dex */
public class j {

    /* renamed from: a  reason: collision with root package name */
    private final t3.h<b3.b, String> f41840a = new t3.h<>(1000);

    /* renamed from: b  reason: collision with root package name */
    private final androidx.core.util.f<b> f41841b = u3.a.d(10, new a());

    /* compiled from: SafeKeyGenerator.java */
    /* loaded from: classes.dex */
    class a implements a.d<b> {
        a() {
        }

        @Override // u3.a.d
        /* renamed from: a */
        public b create() {
            try {
                return new b(MessageDigest.getInstance(KeyUtil.HMAC_KEY_HASH_ALGORITHM));
            } catch (NoSuchAlgorithmException e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SafeKeyGenerator.java */
    /* loaded from: classes.dex */
    public static final class b implements a.f {

        /* renamed from: a  reason: collision with root package name */
        final MessageDigest f41843a;

        /* renamed from: b  reason: collision with root package name */
        private final u3.c f41844b = u3.c.a();

        b(MessageDigest messageDigest) {
            this.f41843a = messageDigest;
        }

        @Override // u3.a.f
        public u3.c a() {
            return this.f41844b;
        }
    }

    private String a(b3.b bVar) {
        b bVar2 = (b) k.d(this.f41841b.b());
        try {
            bVar.b(bVar2.f41843a);
            return l.x(bVar2.f41843a.digest());
        } finally {
            this.f41841b.a(bVar2);
        }
    }

    public String b(b3.b bVar) {
        String g10;
        synchronized (this.f41840a) {
            g10 = this.f41840a.g(bVar);
        }
        if (g10 == null) {
            g10 = a(bVar);
        }
        synchronized (this.f41840a) {
            this.f41840a.k(bVar, g10);
        }
        return g10;
    }
}
