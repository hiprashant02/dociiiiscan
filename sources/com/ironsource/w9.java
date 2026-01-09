package com.ironsource;
/* loaded from: classes4.dex */
public enum w9 {
    IADS("iads"),
    UADS("uads"),
    SHARED("shared"),
    NONE("none");
    

    /* renamed from: b  reason: collision with root package name */
    public static final a f28224b = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private final String f28230a;

    /* loaded from: classes4.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final w9 a(String str) {
            w9 w9Var;
            w9[] values = w9.values();
            int length = values.length;
            int i10 = 0;
            while (true) {
                if (i10 < length) {
                    w9Var = values[i10];
                    if (kotlin.jvm.internal.r.b(w9Var.b(), str)) {
                        break;
                    }
                    i10++;
                } else {
                    w9Var = null;
                    break;
                }
            }
            if (w9Var == null) {
                return w9.NONE;
            }
            return w9Var;
        }
    }

    w9(String str) {
        this.f28230a = str;
    }

    public static final w9 a(String str) {
        return f28224b.a(str);
    }

    public final String b() {
        return this.f28230a;
    }
}
