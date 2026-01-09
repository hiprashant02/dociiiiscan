package com.lowagie.text.pdf;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.FileInputStream;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.AccessController;
/* compiled from: MappedRandomAccessFile.java */
/* loaded from: classes4.dex */
public class c0 {

    /* renamed from: a */
    private MappedByteBuffer f29375a = null;

    /* renamed from: b */
    private FileChannel f29376b = null;

    public c0(String str, String str2) {
        if (str2.equals("rw")) {
            h(new RandomAccessFile(str, str2).getChannel(), FileChannel.MapMode.READ_WRITE);
        } else {
            h(new FileInputStream(str).getChannel(), FileChannel.MapMode.READ_ONLY);
        }
    }

    public static boolean c(ByteBuffer byteBuffer) {
        if (byteBuffer != null && byteBuffer.isDirect()) {
            if (d(byteBuffer)) {
                return true;
            }
            return e(byteBuffer);
        }
        return false;
    }

    private static boolean d(ByteBuffer byteBuffer) {
        return ((Boolean) AccessController.doPrivileged(new a0(byteBuffer))).booleanValue();
    }

    private static boolean e(ByteBuffer byteBuffer) {
        return ((Boolean) AccessController.doPrivileged(new b0(byteBuffer))).booleanValue();
    }

    private void h(FileChannel fileChannel, FileChannel.MapMode mapMode) {
        if (fileChannel.size() <= 2147483647L) {
            this.f29376b = fileChannel;
            MappedByteBuffer map = fileChannel.map(mapMode, 0L, fileChannel.size());
            this.f29375a = map;
            map.load();
            return;
        }
        throw new PdfException("The PDF file is too large. Max 2GB. Size: " + fileChannel.size());
    }

    public static /* synthetic */ Boolean i(ByteBuffer byteBuffer) {
        Boolean bool = Boolean.FALSE;
        try {
            Class<?> cls = Class.forName("sun.misc.Unsafe");
            Field declaredField = cls.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            cls.getMethod("invokeCleaner", ByteBuffer.class).invoke(declaredField.get(null), byteBuffer);
            return Boolean.TRUE;
        } catch (Exception unused) {
            return bool;
        }
    }

    public static /* synthetic */ Boolean j(ByteBuffer byteBuffer) {
        Boolean bool = Boolean.FALSE;
        try {
            Method method = byteBuffer.getClass().getMethod("cleaner", null);
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            Object invoke = method.invoke(byteBuffer, null);
            invoke.getClass().getMethod("clean", null).invoke(invoke, null);
            return Boolean.TRUE;
        } catch (Exception unused) {
            return bool;
        }
    }

    public void f() {
        c(this.f29375a);
        this.f29375a = null;
        FileChannel fileChannel = this.f29376b;
        if (fileChannel != null) {
            fileChannel.close();
        }
        this.f29376b = null;
    }

    protected void finalize() {
        f();
        super.finalize();
    }

    public long g() {
        return this.f29375a.position();
    }

    public long k() {
        return this.f29375a.limit();
    }

    public int l() {
        try {
            return this.f29375a.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        } catch (BufferUnderflowException unused) {
            return -1;
        }
    }

    public int m(byte[] bArr, int i10, int i11) {
        int position = this.f29375a.position();
        int limit = this.f29375a.limit();
        if (position == limit) {
            return -1;
        }
        if ((position + i11) - i10 > limit) {
            i11 = limit - position;
        }
        this.f29375a.get(bArr, i10, i11);
        return i11;
    }

    public void n(long j10) {
        this.f29375a.position((int) j10);
    }
}
