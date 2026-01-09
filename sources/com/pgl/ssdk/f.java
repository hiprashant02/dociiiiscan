package com.pgl.ssdk;

import com.pgl.ssdk.c;
import java.nio.ByteBuffer;
/* loaded from: classes3.dex */
public class f {

    /* loaded from: classes3.dex */
    public static class a extends Exception {
        public a(String str) {
            super(str);
        }
    }

    public static ByteBuffer a(ByteBuffer byteBuffer) {
        return g.b(byteBuffer);
    }

    public static byte[] b(ByteBuffer byteBuffer) {
        return g.c(byteBuffer);
    }

    public static h a(o oVar, c.a aVar, int i10) {
        try {
            return g.a(oVar, aVar, i10);
        } catch (i e10) {
            throw new a(e10.getMessage());
        }
    }
}
