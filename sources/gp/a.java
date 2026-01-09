package gp;

import java.util.ArrayList;
import java.util.List;
/* compiled from: Timber.java */
/* loaded from: classes5.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static final b[] f44071a;

    /* renamed from: c  reason: collision with root package name */
    static volatile b[] f44073c;

    /* renamed from: b  reason: collision with root package name */
    private static final List<b> f44072b = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private static final b f44074d = new C0558a();

    /* compiled from: Timber.java */
    /* renamed from: gp.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    static class C0558a extends b {
        C0558a() {
        }

        @Override // gp.a.b
        public void a(String str, Object... objArr) {
            for (b bVar : a.f44073c) {
                bVar.a(str, objArr);
            }
        }

        @Override // gp.a.b
        public void b(String str, Object... objArr) {
            for (b bVar : a.f44073c) {
                bVar.b(str, objArr);
            }
        }

        @Override // gp.a.b
        public void c(String str, Object... objArr) {
            for (b bVar : a.f44073c) {
                bVar.c(str, objArr);
            }
        }

        @Override // gp.a.b
        public void d(String str, Object... objArr) {
            for (b bVar : a.f44073c) {
                bVar.d(str, objArr);
            }
        }

        @Override // gp.a.b
        public void e(String str, Object... objArr) {
            for (b bVar : a.f44073c) {
                bVar.e(str, objArr);
            }
        }
    }

    /* compiled from: Timber.java */
    /* loaded from: classes5.dex */
    public static abstract class b {

        /* renamed from: a  reason: collision with root package name */
        final ThreadLocal<String> f44075a = new ThreadLocal<>();

        public abstract void a(String str, Object... objArr);

        public abstract void b(String str, Object... objArr);

        public abstract void c(String str, Object... objArr);

        public abstract void d(String str, Object... objArr);

        public abstract void e(String str, Object... objArr);
    }

    static {
        b[] bVarArr = new b[0];
        f44071a = bVarArr;
        f44073c = bVarArr;
    }

    public static void a(String str, Object... objArr) {
        f44074d.a(str, objArr);
    }

    public static void b(String str, Object... objArr) {
        f44074d.b(str, objArr);
    }

    public static void c(String str, Object... objArr) {
        f44074d.c(str, objArr);
    }

    public static void d(String str, Object... objArr) {
        f44074d.d(str, objArr);
    }

    public static void e(String str, Object... objArr) {
        f44074d.e(str, objArr);
    }
}
