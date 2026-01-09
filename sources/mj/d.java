package mj;

import com.box.androidsdk.content.models.BoxItem;
import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.im;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.microsoft.identity.common.java.AuthenticationConstants;
import com.microsoft.identity.common.java.marker.PerfConstants;
import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import okio.d0;
import okio.q;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Hpack.java */
/* loaded from: classes5.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private static final okio.h f48891a = okio.h.d(":");

    /* renamed from: b  reason: collision with root package name */
    private static final c[] f48892b;

    /* renamed from: c  reason: collision with root package name */
    private static final Map<okio.h, Integer> f48893c;

    /* compiled from: Hpack.java */
    /* loaded from: classes5.dex */
    static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final List<c> f48894a;

        /* renamed from: b  reason: collision with root package name */
        private final okio.g f48895b;

        /* renamed from: c  reason: collision with root package name */
        private int f48896c;

        /* renamed from: d  reason: collision with root package name */
        private int f48897d;

        /* renamed from: e  reason: collision with root package name */
        c[] f48898e;

        /* renamed from: f  reason: collision with root package name */
        int f48899f;

        /* renamed from: g  reason: collision with root package name */
        int f48900g;

        /* renamed from: h  reason: collision with root package name */
        int f48901h;

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(int i10, d0 d0Var) {
            this(i10, i10, d0Var);
        }

        private void a() {
            int i10 = this.f48897d;
            int i11 = this.f48901h;
            if (i10 < i11) {
                if (i10 == 0) {
                    b();
                } else {
                    d(i11 - i10);
                }
            }
        }

        private void b() {
            Arrays.fill(this.f48898e, (Object) null);
            this.f48899f = this.f48898e.length - 1;
            this.f48900g = 0;
            this.f48901h = 0;
        }

        private int c(int i10) {
            return this.f48899f + 1 + i10;
        }

        private int d(int i10) {
            int i11;
            int i12 = 0;
            if (i10 > 0) {
                int length = this.f48898e.length;
                while (true) {
                    length--;
                    i11 = this.f48899f;
                    if (length < i11 || i10 <= 0) {
                        break;
                    }
                    int i13 = this.f48898e[length].f48890c;
                    i10 -= i13;
                    this.f48901h -= i13;
                    this.f48900g--;
                    i12++;
                }
                c[] cVarArr = this.f48898e;
                System.arraycopy(cVarArr, i11 + 1, cVarArr, i11 + 1 + i12, this.f48900g);
                this.f48899f += i12;
            }
            return i12;
        }

        private okio.h f(int i10) {
            if (i(i10)) {
                return d.f48892b[i10].f48888a;
            }
            int c10 = c(i10 - d.f48892b.length);
            if (c10 >= 0) {
                c[] cVarArr = this.f48898e;
                if (c10 < cVarArr.length) {
                    return cVarArr[c10].f48888a;
                }
            }
            throw new IOException("Header index too large " + (i10 + 1));
        }

        private void h(int i10, c cVar) {
            this.f48894a.add(cVar);
            int i11 = cVar.f48890c;
            if (i10 != -1) {
                i11 -= this.f48898e[c(i10)].f48890c;
            }
            int i12 = this.f48897d;
            if (i11 > i12) {
                b();
                return;
            }
            int d10 = d((this.f48901h + i11) - i12);
            if (i10 == -1) {
                int i13 = this.f48900g + 1;
                c[] cVarArr = this.f48898e;
                if (i13 > cVarArr.length) {
                    c[] cVarArr2 = new c[cVarArr.length * 2];
                    System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                    this.f48899f = this.f48898e.length - 1;
                    this.f48898e = cVarArr2;
                }
                int i14 = this.f48899f;
                this.f48899f = i14 - 1;
                this.f48898e[i14] = cVar;
                this.f48900g++;
            } else {
                this.f48898e[i10 + c(i10) + d10] = cVar;
            }
            this.f48901h += i11;
        }

        private boolean i(int i10) {
            if (i10 >= 0 && i10 <= d.f48892b.length - 1) {
                return true;
            }
            return false;
        }

        private int j() {
            return this.f48895b.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        }

        private void m(int i10) {
            if (i(i10)) {
                this.f48894a.add(d.f48892b[i10]);
                return;
            }
            int c10 = c(i10 - d.f48892b.length);
            if (c10 >= 0) {
                c[] cVarArr = this.f48898e;
                if (c10 <= cVarArr.length - 1) {
                    this.f48894a.add(cVarArr[c10]);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i10 + 1));
        }

        private void o(int i10) {
            h(-1, new c(f(i10), k()));
        }

        private void p() {
            h(-1, new c(d.e(k()), k()));
        }

        private void q(int i10) {
            this.f48894a.add(new c(f(i10), k()));
        }

        private void r() {
            this.f48894a.add(new c(d.e(k()), k()));
        }

        public List<c> e() {
            ArrayList arrayList = new ArrayList(this.f48894a);
            this.f48894a.clear();
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void g(int i10) {
            this.f48896c = i10;
            this.f48897d = i10;
            a();
        }

        okio.h k() {
            boolean z10;
            int j10 = j();
            if ((j10 & 128) == 128) {
                z10 = true;
            } else {
                z10 = false;
            }
            int n10 = n(j10, 127);
            if (z10) {
                return okio.h.n(f.f().c(this.f48895b.Y(n10)));
            }
            return this.f48895b.l0(n10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void l() {
            while (!this.f48895b.v0()) {
                int readByte = this.f48895b.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                if (readByte != 128) {
                    if ((readByte & 128) == 128) {
                        m(n(readByte, 127) - 1);
                    } else if (readByte == 64) {
                        p();
                    } else if ((readByte & 64) == 64) {
                        o(n(readByte, 63) - 1);
                    } else if ((readByte & 32) == 32) {
                        int n10 = n(readByte, 31);
                        this.f48897d = n10;
                        if (n10 >= 0 && n10 <= this.f48896c) {
                            a();
                        } else {
                            throw new IOException("Invalid dynamic table size update " + this.f48897d);
                        }
                    } else if (readByte != 16 && readByte != 0) {
                        q(n(readByte, 15) - 1);
                    } else {
                        r();
                    }
                } else {
                    throw new IOException("index == 0");
                }
            }
        }

        int n(int i10, int i11) {
            int i12 = i10 & i11;
            if (i12 < i11) {
                return i12;
            }
            int i13 = 0;
            while (true) {
                int j10 = j();
                if ((j10 & 128) != 0) {
                    i11 += (j10 & 127) << i13;
                    i13 += 7;
                } else {
                    return i11 + (j10 << i13);
                }
            }
        }

        a(int i10, int i11, d0 d0Var) {
            this.f48894a = new ArrayList();
            c[] cVarArr = new c[8];
            this.f48898e = cVarArr;
            this.f48899f = cVarArr.length - 1;
            this.f48900g = 0;
            this.f48901h = 0;
            this.f48896c = i10;
            this.f48897d = i11;
            this.f48895b = q.d(d0Var);
        }
    }

    /* compiled from: Hpack.java */
    /* loaded from: classes5.dex */
    static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final okio.e f48902a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f48903b;

        /* renamed from: c  reason: collision with root package name */
        int f48904c;

        /* renamed from: d  reason: collision with root package name */
        private int f48905d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f48906e;

        /* renamed from: f  reason: collision with root package name */
        private int f48907f;

        /* renamed from: g  reason: collision with root package name */
        c[] f48908g;

        /* renamed from: h  reason: collision with root package name */
        int f48909h;

        /* renamed from: i  reason: collision with root package name */
        private int f48910i;

        /* renamed from: j  reason: collision with root package name */
        private int f48911j;

        /* JADX INFO: Access modifiers changed from: package-private */
        public b(okio.e eVar) {
            this(4096, false, eVar);
        }

        private void a() {
            Arrays.fill(this.f48908g, (Object) null);
            this.f48910i = this.f48908g.length - 1;
            this.f48909h = 0;
            this.f48911j = 0;
        }

        private int b(int i10) {
            int i11;
            int i12 = 0;
            if (i10 > 0) {
                int length = this.f48908g.length;
                while (true) {
                    length--;
                    i11 = this.f48910i;
                    if (length < i11 || i10 <= 0) {
                        break;
                    }
                    int i13 = this.f48908g[length].f48890c;
                    i10 -= i13;
                    this.f48911j -= i13;
                    this.f48909h--;
                    i12++;
                }
                c[] cVarArr = this.f48908g;
                System.arraycopy(cVarArr, i11 + 1, cVarArr, i11 + 1 + i12, this.f48909h);
                this.f48910i += i12;
            }
            return i12;
        }

        private void c(c cVar) {
            int i10 = cVar.f48890c;
            int i11 = this.f48907f;
            if (i10 > i11) {
                a();
                return;
            }
            b((this.f48911j + i10) - i11);
            int i12 = this.f48909h + 1;
            c[] cVarArr = this.f48908g;
            if (i12 > cVarArr.length) {
                c[] cVarArr2 = new c[cVarArr.length * 2];
                System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                this.f48910i = this.f48908g.length - 1;
                this.f48908g = cVarArr2;
            }
            int i13 = this.f48910i;
            this.f48910i = i13 - 1;
            this.f48908g[i13] = cVar;
            this.f48909h++;
            this.f48911j += i10;
        }

        void d(okio.h hVar) {
            if (this.f48903b && f.f().e(hVar.x()) < hVar.u()) {
                okio.e eVar = new okio.e();
                f.f().d(hVar.x(), eVar.n1());
                okio.h O0 = eVar.O0();
                f(O0.u(), 127, 128);
                this.f48902a.c1(O0);
                return;
            }
            f(hVar.u(), 127, 0);
            this.f48902a.c1(hVar);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0078  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00b0  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00b8  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void e(java.util.List<mj.c> r14) {
            /*
                Method dump skipped, instructions count: 246
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: mj.d.b.e(java.util.List):void");
        }

        void f(int i10, int i11, int i12) {
            if (i10 < i11) {
                this.f48902a.writeByte(i10 | i12);
                return;
            }
            this.f48902a.writeByte(i12 | i11);
            int i13 = i10 - i11;
            while (i13 >= 128) {
                this.f48902a.writeByte(128 | (i13 & 127));
                i13 >>>= 7;
            }
            this.f48902a.writeByte(i13);
        }

        b(int i10, boolean z10, okio.e eVar) {
            this.f48905d = Integer.MAX_VALUE;
            c[] cVarArr = new c[8];
            this.f48908g = cVarArr;
            this.f48910i = cVarArr.length - 1;
            this.f48904c = i10;
            this.f48907f = i10;
            this.f48903b = z10;
            this.f48902a = eVar;
        }
    }

    static {
        okio.h hVar = c.f48882e;
        okio.h hVar2 = c.f48883f;
        okio.h hVar3 = c.f48884g;
        okio.h hVar4 = c.f48881d;
        f48892b = new c[]{new c(c.f48885h, ""), new c(hVar, "GET"), new c(hVar, "POST"), new c(hVar2, "/"), new c(hVar2, "/index.html"), new c(hVar3, "http"), new c(hVar3, AuthenticationConstants.HTTPS_PROTOCOL_STRING), new c(hVar4, PerfConstants.ScenarioConstants.SCENARIO_BROKERED_ACQUIRE_TOKEN_SILENTLY), new c(hVar4, TelemetryEventStrings.Api.GET_BROKER_DEVICE_MODE), new c(hVar4, TelemetryEventStrings.Api.BROKER_GET_ACCOUNTS), new c(hVar4, "304"), new c(hVar4, "400"), new c(hVar4, "404"), new c(hVar4, "500"), new c("accept-charset", ""), new c("accept-encoding", "gzip, deflate"), new c("accept-language", ""), new c("accept-ranges", ""), new c("accept", ""), new c("access-control-allow-origin", ""), new c(IronSourceSegment.AGE, ""), new c("allow", ""), new c("authorization", ""), new c("cache-control", ""), new c("content-disposition", ""), new c("content-encoding", ""), new c("content-language", ""), new c("content-length", ""), new c("content-location", ""), new c("content-range", ""), new c("content-type", ""), new c("cookie", ""), new c("date", ""), new c(BoxItem.FIELD_ETAG, ""), new c("expect", ""), new c("expires", ""), new c("from", ""), new c("host", ""), new c("if-match", ""), new c("if-modified-since", ""), new c("if-none-match", ""), new c("if-range", ""), new c("if-unmodified-since", ""), new c("last-modified", ""), new c("link", ""), new c("location", ""), new c("max-forwards", ""), new c("proxy-authenticate", ""), new c("proxy-authorization", ""), new c("range", ""), new c("referer", ""), new c("refresh", ""), new c("retry-after", ""), new c(im.f24804a, ""), new c("set-cookie", ""), new c("strict-transport-security", ""), new c("transfer-encoding", ""), new c("user-agent", ""), new c("vary", ""), new c("via", ""), new c("www-authenticate", "")};
        f48893c = f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static okio.h e(okio.h hVar) {
        int u10 = hVar.u();
        for (int i10 = 0; i10 < u10; i10++) {
            byte e10 = hVar.e(i10);
            if (e10 >= 65 && e10 <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + hVar.y());
            }
        }
        return hVar;
    }

    private static Map<okio.h, Integer> f() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(f48892b.length);
        int i10 = 0;
        while (true) {
            c[] cVarArr = f48892b;
            if (i10 < cVarArr.length) {
                if (!linkedHashMap.containsKey(cVarArr[i10].f48888a)) {
                    linkedHashMap.put(cVarArr[i10].f48888a, Integer.valueOf(i10));
                }
                i10++;
            } else {
                return Collections.unmodifiableMap(linkedHashMap);
            }
        }
    }
}
