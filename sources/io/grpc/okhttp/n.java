package io.grpc.okhttp;

import io.grpc.f0;
import io.grpc.internal.f2;
import io.grpc.p0;
import java.util.List;
import java.util.logging.Logger;
/* compiled from: Utils.java */
/* loaded from: classes5.dex */
class n {

    /* renamed from: a  reason: collision with root package name */
    private static final Logger f46496a = Logger.getLogger(n.class.getName());

    private n() {
    }

    public static p0 a(List<mj.c> list) {
        return f0.c(b(list));
    }

    private static byte[][] b(List<mj.c> list) {
        byte[][] bArr = new byte[list.size() * 2];
        int i10 = 0;
        for (mj.c cVar : list) {
            int i11 = i10 + 1;
            bArr[i10] = cVar.f48888a.x();
            i10 = i11 + 1;
            bArr[i11] = cVar.f48889b.x();
        }
        return f2.e(bArr);
    }

    public static p0 c(List<mj.c> list) {
        return f0.c(b(list));
    }
}
