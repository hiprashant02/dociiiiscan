package com.pgl.ssdk;

import java.nio.ByteBuffer;
/* loaded from: classes3.dex */
public abstract class c {

    /* loaded from: classes3.dex */
    public static class a extends r {
        public a(long j10, long j11, int i10, long j12, ByteBuffer byteBuffer) {
            super(j10, j11, i10, j12, byteBuffer);
        }
    }

    public static a a(o oVar) {
        r a10 = d.a(oVar);
        return new a(a10.a(), a10.c(), a10.b(), a10.e(), a10.d());
    }
}
