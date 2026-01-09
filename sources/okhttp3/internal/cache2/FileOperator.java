package okhttp3.internal.cache2;

import java.nio.channels.FileChannel;
import kotlin.jvm.internal.r;
import okio.e;
/* compiled from: FileOperator.kt */
/* loaded from: classes5.dex */
public final class FileOperator {
    private final FileChannel fileChannel;

    public FileOperator(FileChannel fileChannel) {
        r.g(fileChannel, "fileChannel");
        this.fileChannel = fileChannel;
    }

    public final void read(long j10, e sink, long j11) {
        r.g(sink, "sink");
        if (j11 >= 0) {
            while (j11 > 0) {
                long transferTo = this.fileChannel.transferTo(j10, j11, sink);
                j10 += transferTo;
                j11 -= transferTo;
            }
            return;
        }
        throw new IndexOutOfBoundsException();
    }

    public final void write(long j10, e source, long j11) {
        r.g(source, "source");
        if (j11 >= 0 && j11 <= source.C0()) {
            while (j11 > 0) {
                long transferFrom = this.fileChannel.transferFrom(source, j10, j11);
                j10 += transferFrom;
                j11 -= transferFrom;
            }
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
