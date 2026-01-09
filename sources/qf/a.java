package qf;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* compiled from: CMap.java */
/* loaded from: classes4.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private List<c> f51088a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private Map<Integer, String> f51089b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private Map<Integer, String> f51090c = new HashMap();

    public void a(c cVar) {
        this.f51088a.add(cVar);
    }

    public void b(byte[] bArr, String str) {
        if (bArr.length == 1) {
            this.f51089b.put(Integer.valueOf(bArr[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED), str);
        } else if (bArr.length == 2) {
            this.f51090c.put(Integer.valueOf((bArr[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)), str);
        } else {
            throw new IOException(p003if.a.b("mapping.code.should.be.1.or.two.bytes.and.not.1", bArr.length));
        }
    }

    public boolean c() {
        return !this.f51089b.isEmpty();
    }

    public boolean d() {
        return !this.f51090c.isEmpty();
    }

    public String e(char c10) {
        String str;
        if (d()) {
            str = this.f51090c.get(Integer.valueOf(c10));
        } else {
            str = null;
        }
        if (str == null && c10 <= 255 && c()) {
            return this.f51089b.get(Integer.valueOf(c10 & 255));
        }
        return str;
    }

    public String f(byte[] bArr, int i10, int i11) {
        if (i11 == 1) {
            return this.f51089b.get(Integer.valueOf(bArr[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
        } else if (i11 == 2) {
            return this.f51090c.get(Integer.valueOf(((bArr[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) + (bArr[i10 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)));
        } else {
            return null;
        }
    }
}
