package com.lowagie.text.pdf;

import java.nio.IntBuffer;
import java.util.Map;
/* compiled from: FopGlyphProcessor.java */
/* loaded from: classes4.dex */
public class t {

    /* renamed from: a  reason: collision with root package name */
    private static boolean f29951a;

    static {
        try {
            Class.forName("org.apache.fop.complexscripts.util.GlyphSequence");
            f29951a = true;
        } catch (ClassNotFoundException unused) {
            f29951a = false;
        }
    }

    public static byte[] a(c cVar, String str, String str2, Map<Integer, int[]> map, String str3) {
        char[] charArray;
        b4 b4Var = (b4) cVar;
        IntBuffer allocate = IntBuffer.allocate(str.length());
        IntBuffer allocate2 = IntBuffer.allocate(str.length());
        int length = str.length();
        for (char c10 : str.toCharArray()) {
            int[] X = b4Var.X(c10);
            if (X == null) {
                length--;
            } else {
                allocate.put(c10);
                allocate2.put(X[0]);
            }
        }
        allocate.limit(length);
        allocate2.limit(length);
        return new String("test").getBytes("UnicodeBigUnmarked");
    }

    public static boolean b() {
        return f29951a;
    }
}
