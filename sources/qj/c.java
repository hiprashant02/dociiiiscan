package qj;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Pattern;
/* compiled from: RegexCache.java */
/* loaded from: classes5.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private a<String, Pattern> f51126a;

    /* compiled from: RegexCache.java */
    /* loaded from: classes5.dex */
    private static class a<K, V> {

        /* renamed from: a  reason: collision with root package name */
        private LinkedHashMap<K, V> f51127a;

        /* renamed from: b  reason: collision with root package name */
        private int f51128b;

        /* compiled from: RegexCache.java */
        /* renamed from: qj.c$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        class C0683a extends LinkedHashMap<K, V> {
            C0683a(int i10, float f10, boolean z10) {
                super(i10, f10, z10);
            }

            @Override // java.util.LinkedHashMap
            protected boolean removeEldestEntry(Map.Entry<K, V> entry) {
                if (size() > a.this.f51128b) {
                    return true;
                }
                return false;
            }
        }

        public a(int i10) {
            this.f51128b = i10;
            this.f51127a = new C0683a(((i10 * 4) / 3) + 1, 0.75f, true);
        }

        public synchronized V b(K k10) {
            return this.f51127a.get(k10);
        }

        public synchronized void c(K k10, V v10) {
            this.f51127a.put(k10, v10);
        }
    }

    public c(int i10) {
        this.f51126a = new a<>(i10);
    }

    public Pattern a(String str) {
        Pattern b10 = this.f51126a.b(str);
        if (b10 == null) {
            Pattern compile = Pattern.compile(str);
            this.f51126a.c(str, compile);
            return compile;
        }
        return b10;
    }
}
