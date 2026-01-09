package co;

import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import com.microsoft.identity.common.java.crypto.key.KeyUtil;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes5.dex */
public final class e implements w {

    /* renamed from: c  reason: collision with root package name */
    private static final Map<String, e> f8206c;

    /* renamed from: a  reason: collision with root package name */
    private final int f8207a;

    /* renamed from: b  reason: collision with root package name */
    private final String f8208b;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put(b(KeyUtil.HMAC_KEY_HASH_ALGORITHM, 32, 16, 67, 10), new e(1, "XMSS_SHA2_10_256"));
        hashMap.put(b(KeyUtil.HMAC_KEY_HASH_ALGORITHM, 32, 16, 67, 16), new e(2, "XMSS_SHA2_16_256"));
        hashMap.put(b(KeyUtil.HMAC_KEY_HASH_ALGORITHM, 32, 16, 67, 20), new e(3, "XMSS_SHA2_20_256"));
        hashMap.put(b("SHA-512", 64, 16, Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 10), new e(4, "XMSS_SHA2_10_512"));
        hashMap.put(b("SHA-512", 64, 16, Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 16), new e(5, "XMSS_SHA2_16_512"));
        hashMap.put(b("SHA-512", 64, 16, Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 20), new e(6, "XMSS_SHA2_20_512"));
        hashMap.put(b("SHAKE128", 32, 16, 67, 10), new e(7, "XMSS_SHAKE_10_256"));
        hashMap.put(b("SHAKE128", 32, 16, 67, 16), new e(8, "XMSS_SHAKE_16_256"));
        hashMap.put(b("SHAKE128", 32, 16, 67, 20), new e(9, "XMSS_SHAKE_20_256"));
        hashMap.put(b("SHAKE256", 64, 16, Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 10), new e(10, "XMSS_SHAKE_10_512"));
        hashMap.put(b("SHAKE256", 64, 16, Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 16), new e(11, "XMSS_SHAKE_16_512"));
        hashMap.put(b("SHAKE256", 64, 16, Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 20), new e(12, "XMSS_SHAKE_20_512"));
        f8206c = Collections.unmodifiableMap(hashMap);
    }

    private e(int i10, String str) {
        this.f8207a = i10;
        this.f8208b = str;
    }

    private static String b(String str, int i10, int i11, int i12, int i13) {
        if (str != null) {
            return str + CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR + i10 + CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR + i11 + CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR + i12 + CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR + i13;
        }
        throw new NullPointerException("algorithmName == null");
    }

    public static e c(String str, int i10, int i11, int i12, int i13) {
        if (str != null) {
            return f8206c.get(b(str, i10, i11, i12, i13));
        }
        throw new NullPointerException("algorithmName == null");
    }

    @Override // co.w
    public int a() {
        return this.f8207a;
    }

    public String toString() {
        return this.f8208b;
    }
}
