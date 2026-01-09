package javax.mail.util;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import javax.mail.internet.SharedInputStream;
/* loaded from: classes5.dex */
public class SharedFileInputStream extends BufferedInputStream implements SharedInputStream {
    private static int defaultBufferSize = 2048;
    protected long bufpos;
    protected int bufsize;
    protected long datalen;

    /* renamed from: in  reason: collision with root package name */
    protected RandomAccessFile f47101in;
    private boolean master;

    /* renamed from: sf  reason: collision with root package name */
    private SharedFile f47102sf;
    protected long start;

    public SharedFileInputStream(File file) {
        this(file, defaultBufferSize);
    }

    private void ensureOpen() {
        if (this.f47101in != null) {
            return;
        }
        throw new IOException("Stream closed");
    }

    private void fill() {
        if (((BufferedInputStream) this).markpos < 0) {
            ((BufferedInputStream) this).pos = 0;
            this.bufpos += ((BufferedInputStream) this).count;
        } else if (((BufferedInputStream) this).pos >= ((BufferedInputStream) this).buf.length) {
            int i10 = ((BufferedInputStream) this).markpos;
            if (i10 > 0) {
                int i11 = ((BufferedInputStream) this).pos - i10;
                System.arraycopy(((BufferedInputStream) this).buf, ((BufferedInputStream) this).markpos, ((BufferedInputStream) this).buf, 0, i11);
                ((BufferedInputStream) this).pos = i11;
                this.bufpos += ((BufferedInputStream) this).markpos;
                ((BufferedInputStream) this).markpos = 0;
            } else {
                int length = ((BufferedInputStream) this).buf.length;
                int i12 = ((BufferedInputStream) this).marklimit;
                if (length >= i12) {
                    ((BufferedInputStream) this).markpos = -1;
                    ((BufferedInputStream) this).pos = 0;
                    this.bufpos += ((BufferedInputStream) this).count;
                } else {
                    int i13 = ((BufferedInputStream) this).pos * 2;
                    if (i13 <= i12) {
                        i12 = i13;
                    }
                    byte[] bArr = new byte[i12];
                    System.arraycopy(((BufferedInputStream) this).buf, 0, bArr, 0, ((BufferedInputStream) this).pos);
                    ((BufferedInputStream) this).buf = bArr;
                }
            }
        }
        int i14 = ((BufferedInputStream) this).pos;
        ((BufferedInputStream) this).count = i14;
        this.f47101in.seek(this.bufpos + i14);
        int length2 = ((BufferedInputStream) this).buf.length;
        int i15 = ((BufferedInputStream) this).pos;
        int i16 = length2 - i15;
        long j10 = this.bufpos;
        long j11 = this.start;
        long j12 = (j10 - j11) + i15 + i16;
        long j13 = this.datalen;
        if (j12 > j13) {
            i16 = (int) (j13 - ((j10 - j11) + i15));
        }
        int read = this.f47101in.read(((BufferedInputStream) this).buf, ((BufferedInputStream) this).pos, i16);
        if (read > 0) {
            ((BufferedInputStream) this).count = read + ((BufferedInputStream) this).pos;
        }
    }

    private int in_available() {
        return (int) ((this.start + this.datalen) - (this.bufpos + ((BufferedInputStream) this).count));
    }

    private void init(SharedFile sharedFile, int i10) {
        this.f47102sf = sharedFile;
        RandomAccessFile open = sharedFile.open();
        this.f47101in = open;
        this.start = 0L;
        this.datalen = open.length();
        this.bufsize = i10;
        ((BufferedInputStream) this).buf = new byte[i10];
    }

    private int read1(byte[] bArr, int i10, int i11) {
        int i12 = ((BufferedInputStream) this).count - ((BufferedInputStream) this).pos;
        if (i12 <= 0) {
            fill();
            i12 = ((BufferedInputStream) this).count - ((BufferedInputStream) this).pos;
            if (i12 <= 0) {
                return -1;
            }
        }
        if (i12 < i11) {
            i11 = i12;
        }
        System.arraycopy(((BufferedInputStream) this).buf, ((BufferedInputStream) this).pos, bArr, i10, i11);
        ((BufferedInputStream) this).pos += i11;
        return i11;
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        ensureOpen();
        return (((BufferedInputStream) this).count - ((BufferedInputStream) this).pos) + in_available();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [javax.mail.util.SharedFileInputStream$SharedFile, java.io.RandomAccessFile, byte[]] */
    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f47101in == null) {
            return;
        }
        try {
            if (this.master) {
                this.f47102sf.forceClose();
            } else {
                this.f47102sf.close();
            }
        } finally {
            this.f47102sf = null;
            this.f47101in = null;
            ((BufferedInputStream) this).buf = null;
        }
    }

    protected void finalize() {
        super.finalize();
        close();
    }

    @Override // javax.mail.internet.SharedInputStream
    public long getPosition() {
        if (this.f47101in != null) {
            return (this.bufpos + ((BufferedInputStream) this).pos) - this.start;
        }
        throw new RuntimeException("Stream closed");
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i10) {
        ((BufferedInputStream) this).marklimit = i10;
        ((BufferedInputStream) this).markpos = ((BufferedInputStream) this).pos;
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // javax.mail.internet.SharedInputStream
    public InputStream newStream(long j10, long j11) {
        if (this.f47101in != null) {
            if (j10 >= 0) {
                if (j11 == -1) {
                    j11 = this.datalen;
                }
                return new SharedFileInputStream(this.f47102sf, this.start + ((int) j10), (int) (j11 - j10), this.bufsize);
            }
            throw new IllegalArgumentException("start < 0");
        }
        throw new RuntimeException("Stream closed");
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        ensureOpen();
        if (((BufferedInputStream) this).pos >= ((BufferedInputStream) this).count) {
            fill();
            if (((BufferedInputStream) this).pos >= ((BufferedInputStream) this).count) {
                return -1;
            }
        }
        byte[] bArr = ((BufferedInputStream) this).buf;
        int i10 = ((BufferedInputStream) this).pos;
        ((BufferedInputStream) this).pos = i10 + 1;
        return bArr[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        ensureOpen();
        int i10 = ((BufferedInputStream) this).markpos;
        if (i10 >= 0) {
            ((BufferedInputStream) this).pos = i10;
        } else {
            throw new IOException("Resetting to invalid mark");
        }
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j10) {
        ensureOpen();
        if (j10 <= 0) {
            return 0L;
        }
        long j11 = ((BufferedInputStream) this).count - ((BufferedInputStream) this).pos;
        if (j11 <= 0) {
            fill();
            j11 = ((BufferedInputStream) this).count - ((BufferedInputStream) this).pos;
            if (j11 <= 0) {
                return 0L;
            }
        }
        if (j11 < j10) {
            j10 = j11;
        }
        ((BufferedInputStream) this).pos = (int) (((BufferedInputStream) this).pos + j10);
        return j10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static class SharedFile {
        private int cnt;

        /* renamed from: in  reason: collision with root package name */
        private RandomAccessFile f47103in;

        SharedFile(String str) {
            this.f47103in = new RandomAccessFile(str, "r");
        }

        public synchronized void close() {
            int i10 = this.cnt;
            if (i10 > 0) {
                int i11 = i10 - 1;
                this.cnt = i11;
                if (i11 <= 0) {
                    this.f47103in.close();
                }
            }
        }

        protected void finalize() {
            super.finalize();
            this.f47103in.close();
        }

        public synchronized void forceClose() {
            if (this.cnt > 0) {
                this.cnt = 0;
                this.f47103in.close();
            } else {
                try {
                    this.f47103in.close();
                } catch (IOException unused) {
                }
            }
        }

        public RandomAccessFile open() {
            this.cnt++;
            return this.f47103in;
        }

        SharedFile(File file) {
            this.f47103in = new RandomAccessFile(file, "r");
        }
    }

    public SharedFileInputStream(String str) {
        this(str, defaultBufferSize);
    }

    public SharedFileInputStream(File file, int i10) {
        super(null);
        this.start = 0L;
        this.master = true;
        if (i10 > 0) {
            init(new SharedFile(file), i10);
            return;
        }
        throw new IllegalArgumentException("Buffer size <= 0");
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i10, int i11) {
        ensureOpen();
        int i12 = i10 + i11;
        if ((i10 | i11 | i12 | (bArr.length - i12)) >= 0) {
            if (i11 == 0) {
                return 0;
            }
            int read1 = read1(bArr, i10, i11);
            if (read1 <= 0) {
                return read1;
            }
            while (read1 < i11) {
                int read12 = read1(bArr, i10 + read1, i11 - read1);
                if (read12 <= 0) {
                    break;
                }
                read1 += read12;
            }
            return read1;
        }
        throw new IndexOutOfBoundsException();
    }

    public SharedFileInputStream(String str, int i10) {
        super(null);
        this.start = 0L;
        this.master = true;
        if (i10 > 0) {
            init(new SharedFile(str), i10);
            return;
        }
        throw new IllegalArgumentException("Buffer size <= 0");
    }

    private SharedFileInputStream(SharedFile sharedFile, long j10, long j11, int i10) {
        super(null);
        this.start = 0L;
        this.master = false;
        this.f47102sf = sharedFile;
        this.f47101in = sharedFile.open();
        this.start = j10;
        this.bufpos = j10;
        this.datalen = j11;
        this.bufsize = i10;
        ((BufferedInputStream) this).buf = new byte[i10];
    }
}
