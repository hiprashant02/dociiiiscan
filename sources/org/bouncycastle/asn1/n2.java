package org.bouncycastle.asn1;

import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class n2 {

    /* renamed from: a  reason: collision with root package name */
    private static final long f49796a = Runtime.getRuntime().maxMemory();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(InputStream inputStream) {
        long j10;
        if (inputStream instanceof m2) {
            return ((m2) inputStream).b();
        }
        if (inputStream instanceof l) {
            return ((l) inputStream).q();
        }
        if (inputStream instanceof ByteArrayInputStream) {
            return ((ByteArrayInputStream) inputStream).available();
        }
        if (inputStream instanceof FileInputStream) {
            try {
                FileChannel channel = ((FileInputStream) inputStream).getChannel();
                if (channel != null) {
                    j10 = channel.size();
                } else {
                    j10 = 2147483647L;
                }
                if (j10 < 2147483647L) {
                    return (int) j10;
                }
            } catch (IOException unused) {
            }
        }
        long j11 = f49796a;
        if (j11 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) j11;
    }
}
