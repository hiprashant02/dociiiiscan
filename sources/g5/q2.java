package g5;

import com.microsoft.identity.common.java.crypto.key.AES256KeyLoader;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
/* compiled from: CipherHelper.java */
/* loaded from: classes2.dex */
public class q2 {

    /* renamed from: f  reason: collision with root package name */
    private static String f43328f = "ssshhhhhhhhhhh!!!!";

    /* renamed from: a  reason: collision with root package name */
    private byte[] f43329a;

    /* renamed from: b  reason: collision with root package name */
    public byte[] f43330b = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};

    /* renamed from: c  reason: collision with root package name */
    public Cipher f43331c;

    /* renamed from: d  reason: collision with root package name */
    public a f43332d;

    /* renamed from: e  reason: collision with root package name */
    public int f43333e;

    /* compiled from: CipherHelper.java */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final SecretKey f43334a;

        /* renamed from: b  reason: collision with root package name */
        public final SecretKey f43335b;

        public a(SecretKey secretKey, SecretKey secretKey2) {
            this.f43334a = secretKey;
            this.f43335b = secretKey2;
        }
    }

    public q2(char[] cArr, int i10) {
        this.f43331c = null;
        this.f43333e = i10;
        byte[] bytes = f43328f.getBytes();
        this.f43329a = bytes;
        this.f43332d = b(128, cArr, bytes);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(this.f43330b);
        try {
            this.f43331c = Cipher.getInstance("AES/CTR/NoPadding", "AndroidOpenSSL");
        } catch (Throwable unused) {
            this.f43331c = Cipher.getInstance("AES/CTR/NoPadding");
        }
        this.f43331c.init(i10, this.f43332d.f43334a, ivParameterSpec);
    }

    public static InputStream a(byte[] bArr) {
        return new ByteArrayInputStream(new q2(a5.a.K1(a5.a.J1()).toCharArray(), 2).f43331c.doFinal(bArr));
    }

    private static a b(int i10, char[] cArr, byte[] bArr) {
        try {
            byte[] encoded = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(new PBEKeySpec(cArr, bArr, 1024, i10 + 64)).getEncoded();
            return new a(new SecretKeySpec(Arrays.copyOfRange(encoded, 8, encoded.length), AES256KeyLoader.AES_ALGORITHM), new SecretKeySpec(Arrays.copyOfRange(encoded, 0, 8), AES256KeyLoader.AES_ALGORITHM));
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }
}
