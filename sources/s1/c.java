package s1;

import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import kotlin.jvm.internal.r;
/* compiled from: FileUtil.kt */
/* loaded from: classes.dex */
public final class c {
    public static final void a(ReadableByteChannel input, FileChannel output) {
        r.g(input, "input");
        r.g(output, "output");
        try {
            output.transferFrom(input, 0L, Long.MAX_VALUE);
            output.force(false);
        } finally {
            input.close();
            output.close();
        }
    }
}
