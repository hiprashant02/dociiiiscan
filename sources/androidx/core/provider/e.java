package androidx.core.provider;

import android.util.Base64;
import androidx.core.util.i;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import java.util.List;
/* compiled from: FontRequest.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    private final String f4704a;

    /* renamed from: b  reason: collision with root package name */
    private final String f4705b;

    /* renamed from: c  reason: collision with root package name */
    private final String f4706c;

    /* renamed from: d  reason: collision with root package name */
    private final List<List<byte[]>> f4707d;

    /* renamed from: e  reason: collision with root package name */
    private final int f4708e = 0;

    /* renamed from: f  reason: collision with root package name */
    private final String f4709f;

    public e(String str, String str2, String str3, List<List<byte[]>> list) {
        this.f4704a = (String) i.g(str);
        this.f4705b = (String) i.g(str2);
        this.f4706c = (String) i.g(str3);
        this.f4707d = (List) i.g(list);
        this.f4709f = a(str, str2, str3);
    }

    private String a(String str, String str2, String str3) {
        return str + CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR + str2 + CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR + str3;
    }

    public List<List<byte[]>> b() {
        return this.f4707d;
    }

    public int c() {
        return this.f4708e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String d() {
        return this.f4709f;
    }

    public String e() {
        return this.f4704a;
    }

    public String f() {
        return this.f4705b;
    }

    public String g() {
        return this.f4706c;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("FontRequest {mProviderAuthority: " + this.f4704a + ", mProviderPackage: " + this.f4705b + ", mQuery: " + this.f4706c + ", mCertificates:");
        for (int i10 = 0; i10 < this.f4707d.size(); i10++) {
            sb2.append(" [");
            List<byte[]> list = this.f4707d.get(i10);
            for (int i11 = 0; i11 < list.size(); i11++) {
                sb2.append(" \"");
                sb2.append(Base64.encodeToString(list.get(i11), 0));
                sb2.append("\"");
            }
            sb2.append(" ]");
        }
        sb2.append("}");
        sb2.append("mCertificatesArray: " + this.f4708e);
        return sb2.toString();
    }
}
