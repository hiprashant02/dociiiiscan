package o8;

import com.dropbox.core.util.IOUtil;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.TimeUnit;
/* compiled from: HttpRequestor.java */
/* loaded from: classes2.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public static final long f49434a = TimeUnit.SECONDS.toMillis(20);

    /* renamed from: b  reason: collision with root package name */
    public static final long f49435b = TimeUnit.MINUTES.toMillis(2);

    /* compiled from: HttpRequestor.java */
    /* renamed from: o8.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0650a {

        /* renamed from: a  reason: collision with root package name */
        private final String f49436a;

        /* renamed from: b  reason: collision with root package name */
        private final String f49437b;

        public C0650a(String str, String str2) {
            this.f49436a = str;
            this.f49437b = str2;
        }

        public String a() {
            return this.f49436a;
        }

        public String b() {
            return this.f49437b;
        }
    }

    /* compiled from: HttpRequestor.java */
    /* loaded from: classes2.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final int f49438a;

        /* renamed from: b  reason: collision with root package name */
        private final InputStream f49439b;

        /* renamed from: c  reason: collision with root package name */
        private final Map<String, List<String>> f49440c;

        public b(int i10, InputStream inputStream, Map<String, ? extends List<String>> map) {
            this.f49438a = i10;
            this.f49439b = inputStream;
            this.f49440c = a(map);
        }

        private static final Map<String, List<String>> a(Map<String, ? extends List<String>> map) {
            TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
            for (Map.Entry<String, ? extends List<String>> entry : map.entrySet()) {
                if (entry.getKey() != null && entry.getKey().trim().length() != 0) {
                    treeMap.put(entry.getKey(), Collections.unmodifiableList(entry.getValue()));
                }
            }
            return Collections.unmodifiableMap(treeMap);
        }

        public InputStream b() {
            return this.f49439b;
        }

        public Map<String, List<String>> c() {
            return this.f49440c;
        }

        public int d() {
            return this.f49438a;
        }
    }

    /* compiled from: HttpRequestor.java */
    /* loaded from: classes2.dex */
    public static abstract class c {
        public abstract void a();

        public abstract b b();

        public abstract OutputStream c();

        public abstract void d(IOUtil.c cVar);

        public void e(InputStream inputStream) {
            OutputStream c10 = c();
            try {
                IOUtil.c(inputStream, c10);
            } finally {
                c10.close();
            }
        }

        public void f(byte[] bArr) {
            OutputStream c10 = c();
            try {
                c10.write(bArr);
            } finally {
                c10.close();
            }
        }
    }

    public abstract c a(String str, Iterable<C0650a> iterable);

    public abstract c b(String str, Iterable<C0650a> iterable);
}
