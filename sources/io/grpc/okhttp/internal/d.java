package io.grpc.okhttp.internal;

import java.util.ArrayList;
import java.util.List;
/* compiled from: Headers.java */
/* loaded from: classes5.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private final String[] f46468a;

    /* compiled from: Headers.java */
    /* loaded from: classes5.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final List<String> f46469a = new ArrayList(20);

        private void d(String str, String str2) {
            if (str != null) {
                if (!str.isEmpty()) {
                    int length = str.length();
                    for (int i10 = 0; i10 < length; i10++) {
                        char charAt = str.charAt(i10);
                        if (charAt <= 31 || charAt >= 127) {
                            throw new IllegalArgumentException(String.format("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i10), str));
                        }
                    }
                    if (str2 != null) {
                        int length2 = str2.length();
                        for (int i11 = 0; i11 < length2; i11++) {
                            char charAt2 = str2.charAt(i11);
                            if (charAt2 <= 31 || charAt2 >= 127) {
                                throw new IllegalArgumentException(String.format("Unexpected char %#04x at %d in header value: %s", Integer.valueOf(charAt2), Integer.valueOf(i11), str2));
                            }
                        }
                        return;
                    }
                    throw new IllegalArgumentException("value == null");
                }
                throw new IllegalArgumentException("name is empty");
            }
            throw new IllegalArgumentException("name == null");
        }

        b b(String str, String str2) {
            this.f46469a.add(str);
            this.f46469a.add(str2.trim());
            return this;
        }

        public d c() {
            return new d(this);
        }

        public b e(String str) {
            int i10 = 0;
            while (i10 < this.f46469a.size()) {
                if (str.equalsIgnoreCase(this.f46469a.get(i10))) {
                    this.f46469a.remove(i10);
                    this.f46469a.remove(i10);
                    i10 -= 2;
                }
                i10 += 2;
            }
            return this;
        }

        public b f(String str, String str2) {
            d(str, str2);
            e(str);
            b(str, str2);
            return this;
        }
    }

    public String a(int i10) {
        int i11 = i10 * 2;
        if (i11 >= 0) {
            String[] strArr = this.f46468a;
            if (i11 < strArr.length) {
                return strArr[i11];
            }
            return null;
        }
        return null;
    }

    public int b() {
        return this.f46468a.length / 2;
    }

    public String c(int i10) {
        int i11 = (i10 * 2) + 1;
        if (i11 >= 0) {
            String[] strArr = this.f46468a;
            if (i11 < strArr.length) {
                return strArr[i11];
            }
            return null;
        }
        return null;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        int b10 = b();
        for (int i10 = 0; i10 < b10; i10++) {
            sb2.append(a(i10));
            sb2.append(": ");
            sb2.append(c(i10));
            sb2.append("\n");
        }
        return sb2.toString();
    }

    private d(b bVar) {
        this.f46468a = (String[]) bVar.f46469a.toArray(new String[bVar.f46469a.size()]);
    }
}
