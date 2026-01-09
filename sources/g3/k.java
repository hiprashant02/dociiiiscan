package g3;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import zendesk.core.Constants;
/* compiled from: LazyHeaders.java */
/* loaded from: classes.dex */
public final class k implements i {

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, List<j>> f42784c;

    /* renamed from: d  reason: collision with root package name */
    private volatile Map<String, String> f42785d;

    /* compiled from: LazyHeaders.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: d  reason: collision with root package name */
        private static final String f42786d;

        /* renamed from: e  reason: collision with root package name */
        private static final Map<String, List<j>> f42787e;

        /* renamed from: a  reason: collision with root package name */
        private boolean f42788a = true;

        /* renamed from: b  reason: collision with root package name */
        private Map<String, List<j>> f42789b = f42787e;

        /* renamed from: c  reason: collision with root package name */
        private boolean f42790c = true;

        static {
            String b10 = b();
            f42786d = b10;
            HashMap hashMap = new HashMap(2);
            if (!TextUtils.isEmpty(b10)) {
                hashMap.put(Constants.USER_AGENT_HEADER_KEY, Collections.singletonList(new b(b10)));
            }
            f42787e = Collections.unmodifiableMap(hashMap);
        }

        static String b() {
            String property = System.getProperty("http.agent");
            if (TextUtils.isEmpty(property)) {
                return property;
            }
            int length = property.length();
            StringBuilder sb2 = new StringBuilder(property.length());
            for (int i10 = 0; i10 < length; i10++) {
                char charAt = property.charAt(i10);
                if ((charAt > 31 || charAt == '\t') && charAt < 127) {
                    sb2.append(charAt);
                } else {
                    sb2.append('?');
                }
            }
            return sb2.toString();
        }

        public k a() {
            this.f42788a = true;
            return new k(this.f42789b);
        }
    }

    /* compiled from: LazyHeaders.java */
    /* loaded from: classes.dex */
    static final class b implements j {

        /* renamed from: a  reason: collision with root package name */
        private final String f42791a;

        b(String str) {
            this.f42791a = str;
        }

        @Override // g3.j
        public String a() {
            return this.f42791a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f42791a.equals(((b) obj).f42791a);
            }
            return false;
        }

        public int hashCode() {
            return this.f42791a.hashCode();
        }

        public String toString() {
            return "StringHeaderFactory{value='" + this.f42791a + "'}";
        }
    }

    k(Map<String, List<j>> map) {
        this.f42784c = Collections.unmodifiableMap(map);
    }

    private String a(List<j> list) {
        StringBuilder sb2 = new StringBuilder();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            String a10 = list.get(i10).a();
            if (!TextUtils.isEmpty(a10)) {
                sb2.append(a10);
                if (i10 != list.size() - 1) {
                    sb2.append(',');
                }
            }
        }
        return sb2.toString();
    }

    private Map<String, String> b() {
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, List<j>> entry : this.f42784c.entrySet()) {
            String a10 = a(entry.getValue());
            if (!TextUtils.isEmpty(a10)) {
                hashMap.put(entry.getKey(), a10);
            }
        }
        return hashMap;
    }

    public boolean equals(Object obj) {
        if (obj instanceof k) {
            return this.f42784c.equals(((k) obj).f42784c);
        }
        return false;
    }

    @Override // g3.i
    public Map<String, String> getHeaders() {
        if (this.f42785d == null) {
            synchronized (this) {
                if (this.f42785d == null) {
                    this.f42785d = Collections.unmodifiableMap(b());
                }
            }
        }
        return this.f42785d;
    }

    public int hashCode() {
        return this.f42784c.hashCode();
    }

    public String toString() {
        return "LazyHeaders{headers=" + this.f42784c + '}';
    }
}
