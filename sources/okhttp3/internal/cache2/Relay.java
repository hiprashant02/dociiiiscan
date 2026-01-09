package okhttp3.internal.cache2;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import okhttp3.internal.Util;
import okio.d0;
import okio.e;
import okio.e0;
import okio.h;
/* compiled from: Relay.kt */
/* loaded from: classes5.dex */
public final class Relay {
    public static final Companion Companion = new Companion(null);
    private static final long FILE_HEADER_SIZE = 32;
    public static final h PREFIX_CLEAN;
    public static final h PREFIX_DIRTY;
    private static final int SOURCE_FILE = 2;
    private static final int SOURCE_UPSTREAM = 1;
    private final e buffer;
    private final long bufferMaxSize;
    private boolean complete;
    private RandomAccessFile file;
    private final h metadata;
    private int sourceCount;
    private d0 upstream;
    private final e upstreamBuffer;
    private long upstreamPos;
    private Thread upstreamReader;

    /* compiled from: Relay.kt */
    /* loaded from: classes5.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(j jVar) {
            this();
        }

        public final Relay edit(File file, d0 upstream, h metadata, long j10) {
            r.g(file, "file");
            r.g(upstream, "upstream");
            r.g(metadata, "metadata");
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            Relay relay = new Relay(randomAccessFile, upstream, 0L, metadata, j10, null);
            randomAccessFile.setLength(0L);
            relay.writeHeader(Relay.PREFIX_DIRTY, -1L, -1L);
            return relay;
        }

        public final Relay read(File file) {
            r.g(file, "file");
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            FileChannel channel = randomAccessFile.getChannel();
            r.f(channel, "randomAccessFile.channel");
            FileOperator fileOperator = new FileOperator(channel);
            e eVar = new e();
            fileOperator.read(0L, eVar, Relay.FILE_HEADER_SIZE);
            h hVar = Relay.PREFIX_CLEAN;
            if (r.b(eVar.l0(hVar.u()), hVar)) {
                long readLong = eVar.readLong();
                long readLong2 = eVar.readLong();
                e eVar2 = new e();
                fileOperator.read(readLong + Relay.FILE_HEADER_SIZE, eVar2, readLong2);
                return new Relay(randomAccessFile, null, readLong, eVar2.O0(), 0L, null);
            }
            throw new IOException("unreadable cache file");
        }
    }

    /* compiled from: Relay.kt */
    /* loaded from: classes5.dex */
    public final class RelaySource implements d0 {
        private FileOperator fileOperator;
        private long sourcePos;
        private final e0 timeout = new e0();

        public RelaySource() {
            RandomAccessFile file = Relay.this.getFile();
            r.d(file);
            FileChannel channel = file.getChannel();
            r.f(channel, "file!!.channel");
            this.fileOperator = new FileOperator(channel);
        }

        @Override // okio.d0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.fileOperator == null) {
                return;
            }
            RandomAccessFile randomAccessFile = null;
            this.fileOperator = null;
            Relay relay = Relay.this;
            synchronized (relay) {
                relay.setSourceCount(relay.getSourceCount() - 1);
                if (relay.getSourceCount() == 0) {
                    RandomAccessFile file = relay.getFile();
                    relay.setFile(null);
                    randomAccessFile = file;
                }
                xj.e0 e0Var = xj.e0.f54843a;
            }
            if (randomAccessFile != null) {
                Util.closeQuietly(randomAccessFile);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x0058, code lost:
            if (r4 != true) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x005a, code lost:
            r8 = java.lang.Math.min(r21, r19.this$0.getUpstreamPos() - r19.sourcePos);
            r2 = r19.fileOperator;
            kotlin.jvm.internal.r.d(r2);
            r2.read(r19.sourcePos + okhttp3.internal.cache2.Relay.FILE_HEADER_SIZE, r20, r8);
            r19.sourcePos += r8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x007a, code lost:
            return r8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x007c, code lost:
            r0 = r19.this$0.getUpstream();
            kotlin.jvm.internal.r.d(r0);
            r14 = r0.read(r19.this$0.getUpstreamBuffer(), r19.this$0.getBufferMaxSize());
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0097, code lost:
            if (r14 != (-1)) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0099, code lost:
            r0 = r19.this$0;
            r0.commit(r0.getUpstreamPos());
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x00a2, code lost:
            r2 = r19.this$0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00a4, code lost:
            monitor-enter(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x00a5, code lost:
            r2.setUpstreamReader(null);
            kotlin.jvm.internal.r.e(r2, "null cannot be cast to non-null type java.lang.Object");
            r2.notifyAll();
            r0 = xj.e0.f54843a;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x00b2, code lost:
            monitor-exit(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00b3, code lost:
            return -1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00b7, code lost:
            r9 = java.lang.Math.min(r14, r21);
            r19.this$0.getUpstreamBuffer().r(r20, 0, r9);
            r19.sourcePos += r9;
            r13 = r19.fileOperator;
            kotlin.jvm.internal.r.d(r13);
            r13.write(r19.this$0.getUpstreamPos() + okhttp3.internal.cache2.Relay.FILE_HEADER_SIZE, r19.this$0.getUpstreamBuffer().clone(), r14);
            r2 = r19.this$0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x00ee, code lost:
            monitor-enter(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x00ef, code lost:
            r2.getBuffer().write(r2.getUpstreamBuffer(), r14);
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x0108, code lost:
            if (r2.getBuffer().C0() <= r2.getBufferMaxSize()) goto L42;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x010a, code lost:
            r2.getBuffer().skip(r2.getBuffer().C0() - r2.getBufferMaxSize());
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x011e, code lost:
            r2.setUpstreamPos(r2.getUpstreamPos() + r14);
            r0 = xj.e0.f54843a;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x0128, code lost:
            monitor-exit(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x0129, code lost:
            r2 = r19.this$0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x012b, code lost:
            monitor-enter(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x012c, code lost:
            r2.setUpstreamReader(null);
            kotlin.jvm.internal.r.e(r2, "null cannot be cast to non-null type java.lang.Object");
            r2.notifyAll();
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x0137, code lost:
            monitor-exit(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x0138, code lost:
            return r9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x013f, code lost:
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x0140, code lost:
            r2 = r19.this$0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x0142, code lost:
            monitor-enter(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:61:0x0143, code lost:
            r2.setUpstreamReader(null);
            kotlin.jvm.internal.r.e(r2, "null cannot be cast to non-null type java.lang.Object");
            r2.notifyAll();
            r3 = xj.e0.f54843a;
         */
        /* JADX WARN: Code restructure failed: missing block: B:63:0x0151, code lost:
            throw r0;
         */
        @Override // okio.d0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public long read(okio.e r20, long r21) {
            /*
                Method dump skipped, instructions count: 389
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache2.Relay.RelaySource.read(okio.e, long):long");
        }

        @Override // okio.d0
        public e0 timeout() {
            return this.timeout;
        }
    }

    static {
        h.a aVar = h.f49610d;
        PREFIX_CLEAN = aVar.d("OkHttp cache v1\n");
        PREFIX_DIRTY = aVar.d("OkHttp DIRTY :(\n");
    }

    public /* synthetic */ Relay(RandomAccessFile randomAccessFile, d0 d0Var, long j10, h hVar, long j11, j jVar) {
        this(randomAccessFile, d0Var, j10, hVar, j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void writeHeader(h hVar, long j10, long j11) {
        boolean z10;
        e eVar = new e();
        eVar.c1(hVar);
        eVar.s1(j10);
        eVar.s1(j11);
        if (eVar.C0() == FILE_HEADER_SIZE) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            RandomAccessFile randomAccessFile = this.file;
            r.d(randomAccessFile);
            FileChannel channel = randomAccessFile.getChannel();
            r.f(channel, "file!!.channel");
            new FileOperator(channel).write(0L, eVar, FILE_HEADER_SIZE);
            return;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    private final void writeMetadata(long j10) {
        e eVar = new e();
        eVar.c1(this.metadata);
        RandomAccessFile randomAccessFile = this.file;
        r.d(randomAccessFile);
        FileChannel channel = randomAccessFile.getChannel();
        r.f(channel, "file!!.channel");
        new FileOperator(channel).write(FILE_HEADER_SIZE + j10, eVar, this.metadata.u());
    }

    public final void commit(long j10) {
        writeMetadata(j10);
        RandomAccessFile randomAccessFile = this.file;
        r.d(randomAccessFile);
        randomAccessFile.getChannel().force(false);
        writeHeader(PREFIX_CLEAN, j10, this.metadata.u());
        RandomAccessFile randomAccessFile2 = this.file;
        r.d(randomAccessFile2);
        randomAccessFile2.getChannel().force(false);
        synchronized (this) {
            this.complete = true;
            xj.e0 e0Var = xj.e0.f54843a;
        }
        d0 d0Var = this.upstream;
        if (d0Var != null) {
            Util.closeQuietly(d0Var);
        }
        this.upstream = null;
    }

    public final e getBuffer() {
        return this.buffer;
    }

    public final long getBufferMaxSize() {
        return this.bufferMaxSize;
    }

    public final boolean getComplete() {
        return this.complete;
    }

    public final RandomAccessFile getFile() {
        return this.file;
    }

    public final int getSourceCount() {
        return this.sourceCount;
    }

    public final d0 getUpstream() {
        return this.upstream;
    }

    public final e getUpstreamBuffer() {
        return this.upstreamBuffer;
    }

    public final long getUpstreamPos() {
        return this.upstreamPos;
    }

    public final Thread getUpstreamReader() {
        return this.upstreamReader;
    }

    public final boolean isClosed() {
        if (this.file == null) {
            return true;
        }
        return false;
    }

    public final h metadata() {
        return this.metadata;
    }

    public final d0 newSource() {
        synchronized (this) {
            if (this.file == null) {
                return null;
            }
            this.sourceCount++;
            return new RelaySource();
        }
    }

    public final void setComplete(boolean z10) {
        this.complete = z10;
    }

    public final void setFile(RandomAccessFile randomAccessFile) {
        this.file = randomAccessFile;
    }

    public final void setSourceCount(int i10) {
        this.sourceCount = i10;
    }

    public final void setUpstream(d0 d0Var) {
        this.upstream = d0Var;
    }

    public final void setUpstreamPos(long j10) {
        this.upstreamPos = j10;
    }

    public final void setUpstreamReader(Thread thread) {
        this.upstreamReader = thread;
    }

    private Relay(RandomAccessFile randomAccessFile, d0 d0Var, long j10, h hVar, long j11) {
        this.file = randomAccessFile;
        this.upstream = d0Var;
        this.upstreamPos = j10;
        this.metadata = hVar;
        this.bufferMaxSize = j11;
        this.upstreamBuffer = new e();
        this.complete = this.upstream == null;
        this.buffer = new e();
    }
}
