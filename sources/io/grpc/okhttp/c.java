package io.grpc.okhttp;

import com.google.common.base.o;
import com.microsoft.identity.common.java.AuthenticationConstants;
import io.grpc.f0;
import io.grpc.internal.GrpcUtil;
import io.grpc.internal.f2;
import io.grpc.p0;
import java.util.ArrayList;
import java.util.List;
/* compiled from: Headers.java */
/* loaded from: classes5.dex */
class c {

    /* renamed from: a  reason: collision with root package name */
    public static final mj.c f46353a;

    /* renamed from: b  reason: collision with root package name */
    public static final mj.c f46354b;

    /* renamed from: c  reason: collision with root package name */
    public static final mj.c f46355c;

    /* renamed from: d  reason: collision with root package name */
    public static final mj.c f46356d;

    /* renamed from: e  reason: collision with root package name */
    public static final mj.c f46357e;

    /* renamed from: f  reason: collision with root package name */
    public static final mj.c f46358f;

    static {
        okio.h hVar = mj.c.f48884g;
        f46353a = new mj.c(hVar, AuthenticationConstants.HTTPS_PROTOCOL_STRING);
        f46354b = new mj.c(hVar, "http");
        okio.h hVar2 = mj.c.f48882e;
        f46355c = new mj.c(hVar2, "POST");
        f46356d = new mj.c(hVar2, "GET");
        f46357e = new mj.c(GrpcUtil.f45347i.d(), "application/grpc");
        f46358f = new mj.c("te", "trailers");
    }

    public static List<mj.c> a(p0 p0Var, String str, String str2, String str3, boolean z10, boolean z11) {
        o.o(p0Var, "headers");
        o.o(str, "defaultPath");
        o.o(str2, "authority");
        p0Var.e(GrpcUtil.f45347i);
        p0Var.e(GrpcUtil.f45348j);
        p0.g<String> gVar = GrpcUtil.f45349k;
        p0Var.e(gVar);
        ArrayList arrayList = new ArrayList(f0.a(p0Var) + 7);
        if (z11) {
            arrayList.add(f46354b);
        } else {
            arrayList.add(f46353a);
        }
        if (z10) {
            arrayList.add(f46356d);
        } else {
            arrayList.add(f46355c);
        }
        arrayList.add(new mj.c(mj.c.f48885h, str2));
        arrayList.add(new mj.c(mj.c.f48883f, str));
        arrayList.add(new mj.c(gVar.d(), str3));
        arrayList.add(f46357e);
        arrayList.add(f46358f);
        byte[][] d10 = f2.d(p0Var);
        for (int i10 = 0; i10 < d10.length; i10 += 2) {
            okio.h n10 = okio.h.n(d10[i10]);
            if (b(n10.y())) {
                arrayList.add(new mj.c(n10, okio.h.n(d10[i10 + 1])));
            }
        }
        return arrayList;
    }

    private static boolean b(String str) {
        if (!str.startsWith(":") && !GrpcUtil.f45347i.d().equalsIgnoreCase(str) && !GrpcUtil.f45349k.d().equalsIgnoreCase(str)) {
            return true;
        }
        return false;
    }
}
