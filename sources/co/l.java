package co;

import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import com.microsoft.identity.common.java.crypto.key.KeyUtil;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes5.dex */
final class l implements w {

    /* renamed from: c  reason: collision with root package name */
    private static final Map<String, l> f8234c;

    /* renamed from: a  reason: collision with root package name */
    private final int f8235a;

    /* renamed from: b  reason: collision with root package name */
    private final String f8236b;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put(b(KeyUtil.HMAC_KEY_HASH_ALGORITHM, 32, 16, 67), new l(16777217, "WOTSP_SHA2-256_W16"));
        hashMap.put(b("SHA-512", 64, 16, Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE), new l(33554434, "WOTSP_SHA2-512_W16"));
        hashMap.put(b("SHAKE128", 32, 16, 67), new l(50331651, "WOTSP_SHAKE128_W16"));
        hashMap.put(b("SHAKE256", 64, 16, Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE), new l(67108868, "WOTSP_SHAKE256_W16"));
        f8234c = Collections.unmodifiableMap(hashMap);
    }

    private l(int i10, String str) {
        this.f8235a = i10;
        this.f8236b = str;
    }

    private static String b(String str, int i10, int i11, int i12) {
        if (str != null) {
            return str + CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR + i10 + CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR + i11 + CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR + i12;
        }
        throw new NullPointerException("algorithmName == null");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static l c(String str, int i10, int i11, int i12) {
        if (str != null) {
            return f8234c.get(b(str, i10, i11, i12));
        }
        throw new NullPointerException("algorithmName == null");
    }

    @Override // co.w
    public int a() {
        return this.f8235a;
    }

    public String toString() {
        return this.f8236b;
    }
}
