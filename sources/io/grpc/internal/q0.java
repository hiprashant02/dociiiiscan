package io.grpc.internal;

import io.grpc.Status;
import io.grpc.f0;
import io.grpc.internal.a;
import io.grpc.p0;
import java.nio.charset.Charset;
import okhttp3.internal.http2.Header;
/* compiled from: Http2ClientStreamTransportState.java */
/* loaded from: classes5.dex */
public abstract class q0 extends a.c {

    /* renamed from: w  reason: collision with root package name */
    private static final f0.a<Integer> f45911w;

    /* renamed from: x  reason: collision with root package name */
    private static final p0.g<Integer> f45912x;

    /* renamed from: s  reason: collision with root package name */
    private Status f45913s;

    /* renamed from: t  reason: collision with root package name */
    private io.grpc.p0 f45914t;

    /* renamed from: u  reason: collision with root package name */
    private Charset f45915u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f45916v;

    /* compiled from: Http2ClientStreamTransportState.java */
    /* loaded from: classes5.dex */
    class a implements f0.a<Integer> {
        a() {
        }

        @Override // io.grpc.p0.j
        /* renamed from: c */
        public Integer b(byte[] bArr) {
            if (bArr.length >= 3) {
                return Integer.valueOf(((bArr[0] - 48) * 100) + ((bArr[1] - 48) * 10) + (bArr[2] - 48));
            }
            throw new NumberFormatException("Malformed status code " + new String(bArr, io.grpc.f0.f45298a));
        }

        @Override // io.grpc.p0.j
        /* renamed from: d */
        public byte[] a(Integer num) {
            throw new UnsupportedOperationException();
        }
    }

    static {
        a aVar = new a();
        f45911w = aVar;
        f45912x = io.grpc.f0.b(Header.RESPONSE_STATUS_UTF8, aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public q0(int i10, b2 b2Var, h2 h2Var) {
        super(i10, b2Var, h2Var);
        this.f45915u = com.google.common.base.c.f18163c;
    }

    private static Charset O(io.grpc.p0 p0Var) {
        String str = (String) p0Var.g(GrpcUtil.f45347i);
        if (str != null) {
            String[] split = str.split("charset=", 2);
            try {
                return Charset.forName(split[split.length - 1].trim());
            } catch (Exception unused) {
            }
        }
        return com.google.common.base.c.f18163c;
    }

    private Status Q(io.grpc.p0 p0Var) {
        Status q10;
        Status status = (Status) p0Var.g(io.grpc.h0.f45301b);
        if (status != null) {
            return status.q((String) p0Var.g(io.grpc.h0.f45300a));
        }
        if (this.f45916v) {
            return Status.f45241h.q("missing GRPC status in response");
        }
        Integer num = (Integer) p0Var.g(f45912x);
        if (num != null) {
            q10 = GrpcUtil.l(num.intValue());
        } else {
            q10 = Status.f45253t.q("missing HTTP status code");
        }
        return q10.e("missing GRPC status, inferred error from HTTP status code");
    }

    private static void R(io.grpc.p0 p0Var) {
        p0Var.e(f45912x);
        p0Var.e(io.grpc.h0.f45301b);
        p0Var.e(io.grpc.h0.f45300a);
    }

    private Status V(io.grpc.p0 p0Var) {
        Integer num = (Integer) p0Var.g(f45912x);
        if (num == null) {
            return Status.f45253t.q("Missing HTTP status code");
        }
        String str = (String) p0Var.g(GrpcUtil.f45347i);
        if (!GrpcUtil.m(str)) {
            Status l10 = GrpcUtil.l(num.intValue());
            return l10.e("invalid content-type: " + str);
        }
        return null;
    }

    protected abstract void P(Status status, boolean z10, io.grpc.p0 p0Var);

    /* JADX INFO: Access modifiers changed from: protected */
    public void S(o1 o1Var, boolean z10) {
        Status status = this.f45913s;
        if (status != null) {
            this.f45913s = status.e("DATA-----------------------------\n" + p1.e(o1Var, this.f45915u));
            o1Var.close();
            if (this.f45913s.n().length() > 1000 || z10) {
                P(this.f45913s, false, this.f45914t);
            }
        } else if (!this.f45916v) {
            P(Status.f45253t.q("headers not received before payload"), false, new io.grpc.p0());
        } else {
            int A = o1Var.A();
            D(o1Var);
            if (z10) {
                if (A > 0) {
                    this.f45913s = Status.f45253t.q("Received unexpected EOS on non-empty DATA frame from server");
                } else {
                    this.f45913s = Status.f45253t.q("Received unexpected EOS on empty DATA frame from server");
                }
                io.grpc.p0 p0Var = new io.grpc.p0();
                this.f45914t = p0Var;
                N(this.f45913s, false, p0Var);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Finally extract failed */
    public void T(io.grpc.p0 p0Var) {
        com.google.common.base.o.o(p0Var, "headers");
        Status status = this.f45913s;
        if (status != null) {
            this.f45913s = status.e("headers: " + p0Var);
            return;
        }
        try {
            if (this.f45916v) {
                Status q10 = Status.f45253t.q("Received headers twice");
                this.f45913s = q10;
                if (q10 != null) {
                    this.f45913s = q10.e("headers: " + p0Var);
                    this.f45914t = p0Var;
                    this.f45915u = O(p0Var);
                    return;
                }
                return;
            }
            Integer num = (Integer) p0Var.g(f45912x);
            if (num != null && num.intValue() >= 100 && num.intValue() < 200) {
                Status status2 = this.f45913s;
                if (status2 != null) {
                    this.f45913s = status2.e("headers: " + p0Var);
                    this.f45914t = p0Var;
                    this.f45915u = O(p0Var);
                    return;
                }
                return;
            }
            this.f45916v = true;
            Status V = V(p0Var);
            this.f45913s = V;
            if (V != null) {
                if (V != null) {
                    this.f45913s = V.e("headers: " + p0Var);
                    this.f45914t = p0Var;
                    this.f45915u = O(p0Var);
                    return;
                }
                return;
            }
            R(p0Var);
            E(p0Var);
            Status status3 = this.f45913s;
            if (status3 != null) {
                this.f45913s = status3.e("headers: " + p0Var);
                this.f45914t = p0Var;
                this.f45915u = O(p0Var);
            }
        } catch (Throwable th2) {
            Status status4 = this.f45913s;
            if (status4 != null) {
                this.f45913s = status4.e("headers: " + p0Var);
                this.f45914t = p0Var;
                this.f45915u = O(p0Var);
            }
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void U(io.grpc.p0 p0Var) {
        com.google.common.base.o.o(p0Var, "trailers");
        if (this.f45913s == null && !this.f45916v) {
            Status V = V(p0Var);
            this.f45913s = V;
            if (V != null) {
                this.f45914t = p0Var;
            }
        }
        Status status = this.f45913s;
        if (status != null) {
            Status e10 = status.e("trailers: " + p0Var);
            this.f45913s = e10;
            P(e10, false, this.f45914t);
            return;
        }
        Status Q = Q(p0Var);
        R(p0Var);
        F(p0Var, Q);
    }

    @Override // io.grpc.internal.a.c, io.grpc.internal.MessageDeframer.b
    public /* bridge */ /* synthetic */ void d(boolean z10) {
        super.d(z10);
    }
}
