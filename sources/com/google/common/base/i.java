package com.google.common.base;

import com.ironsource.cc;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
/* compiled from: MoreObjects.java */
/* loaded from: classes3.dex */
public final class i {

    /* compiled from: MoreObjects.java */
    /* loaded from: classes3.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final String f18173a;

        /* renamed from: b  reason: collision with root package name */
        private final C0345b f18174b;

        /* renamed from: c  reason: collision with root package name */
        private C0345b f18175c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f18176d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f18177e;

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: MoreObjects.java */
        /* loaded from: classes3.dex */
        public static final class a extends C0345b {
            private a() {
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: MoreObjects.java */
        /* renamed from: com.google.common.base.i$b$b  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public static class C0345b {

            /* renamed from: a  reason: collision with root package name */
            String f18178a;

            /* renamed from: b  reason: collision with root package name */
            Object f18179b;

            /* renamed from: c  reason: collision with root package name */
            C0345b f18180c;

            C0345b() {
            }
        }

        private C0345b f() {
            C0345b c0345b = new C0345b();
            this.f18175c.f18180c = c0345b;
            this.f18175c = c0345b;
            return c0345b;
        }

        private b g(Object obj) {
            f().f18179b = obj;
            return this;
        }

        private b h(String str, Object obj) {
            C0345b f10 = f();
            f10.f18179b = obj;
            f10.f18178a = (String) o.n(str);
            return this;
        }

        private a i() {
            a aVar = new a();
            this.f18175c.f18180c = aVar;
            this.f18175c = aVar;
            return aVar;
        }

        private b j(String str, Object obj) {
            a i10 = i();
            i10.f18179b = obj;
            i10.f18178a = (String) o.n(str);
            return this;
        }

        private static boolean l(Object obj) {
            if (obj instanceof CharSequence) {
                if (((CharSequence) obj).length() == 0) {
                    return true;
                }
                return false;
            } else if (obj instanceof Collection) {
                return ((Collection) obj).isEmpty();
            } else {
                if (obj instanceof Map) {
                    return ((Map) obj).isEmpty();
                }
                if (obj instanceof l) {
                    return !((l) obj).a();
                }
                if (obj.getClass().isArray() && Array.getLength(obj) == 0) {
                    return true;
                }
                return false;
            }
        }

        public b a(String str, double d10) {
            return j(str, String.valueOf(d10));
        }

        public b b(String str, int i10) {
            return j(str, String.valueOf(i10));
        }

        public b c(String str, long j10) {
            return j(str, String.valueOf(j10));
        }

        public b d(String str, Object obj) {
            return h(str, obj);
        }

        public b e(String str, boolean z10) {
            return j(str, String.valueOf(z10));
        }

        public b k(Object obj) {
            return g(obj);
        }

        public b m() {
            this.f18176d = true;
            return this;
        }

        public String toString() {
            boolean z10 = this.f18176d;
            boolean z11 = this.f18177e;
            StringBuilder sb2 = new StringBuilder(32);
            sb2.append(this.f18173a);
            sb2.append('{');
            String str = "";
            for (C0345b c0345b = this.f18174b.f18180c; c0345b != null; c0345b = c0345b.f18180c) {
                Object obj = c0345b.f18179b;
                if (!(c0345b instanceof a)) {
                    if (obj == null) {
                        if (z10) {
                        }
                    } else if (z11 && l(obj)) {
                    }
                }
                sb2.append(str);
                String str2 = c0345b.f18178a;
                if (str2 != null) {
                    sb2.append(str2);
                    sb2.append(cc.T);
                }
                if (obj != null && obj.getClass().isArray()) {
                    String deepToString = Arrays.deepToString(new Object[]{obj});
                    sb2.append((CharSequence) deepToString, 1, deepToString.length() - 1);
                } else {
                    sb2.append(obj);
                }
                str = ", ";
            }
            sb2.append('}');
            return sb2.toString();
        }

        private b(String str) {
            C0345b c0345b = new C0345b();
            this.f18174b = c0345b;
            this.f18175c = c0345b;
            this.f18176d = false;
            this.f18177e = false;
            this.f18173a = (String) o.n(str);
        }
    }

    public static <T> T a(T t10, T t11) {
        if (t10 != null) {
            return t10;
        }
        if (t11 != null) {
            return t11;
        }
        throw new NullPointerException("Both parameters are null");
    }

    public static b b(Class<?> cls) {
        return new b(cls.getSimpleName());
    }

    public static b c(Object obj) {
        return new b(obj.getClass().getSimpleName());
    }
}
