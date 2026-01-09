package okhttp3.internal.http2;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import okhttp3.internal.Util;
import okhttp3.internal.http2.Hpack;
import okio.e;
import okio.f;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: Http2Writer.kt */
/* loaded from: classes5.dex */
public final class Http2Writer implements Closeable {
    public static final Companion Companion = new Companion(null);
    private static final Logger logger = Logger.getLogger(Http2.class.getName());
    private final boolean client;
    private boolean closed;
    private final e hpackBuffer;
    private final Hpack.Writer hpackWriter;
    private int maxFrameSize;
    private final f sink;

    /* compiled from: Http2Writer.kt */
    /* loaded from: classes5.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(j jVar) {
            this();
        }
    }

    public Http2Writer(f sink, boolean z10) {
        r.g(sink, "sink");
        this.sink = sink;
        this.client = z10;
        e eVar = new e();
        this.hpackBuffer = eVar;
        this.maxFrameSize = Http2.INITIAL_MAX_FRAME_SIZE;
        this.hpackWriter = new Hpack.Writer(0, false, eVar, 3, null);
    }

    private final void writeContinuationFrames(int i10, long j10) {
        int i11;
        while (j10 > 0) {
            long min = Math.min(this.maxFrameSize, j10);
            j10 -= min;
            int i12 = (int) min;
            if (j10 == 0) {
                i11 = 4;
            } else {
                i11 = 0;
            }
            frameHeader(i10, i12, 9, i11);
            this.sink.write(this.hpackBuffer, min);
        }
    }

    public final synchronized void applyAndAckSettings(Settings peerSettings) {
        r.g(peerSettings, "peerSettings");
        if (!this.closed) {
            this.maxFrameSize = peerSettings.getMaxFrameSize(this.maxFrameSize);
            if (peerSettings.getHeaderTableSize() != -1) {
                this.hpackWriter.resizeHeaderTable(peerSettings.getHeaderTableSize());
            }
            frameHeader(0, 0, 4, 1);
            this.sink.flush();
        } else {
            throw new IOException("closed");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.closed = true;
        this.sink.close();
    }

    public final synchronized void connectionPreface() {
        if (!this.closed) {
            if (!this.client) {
                return;
            }
            Logger logger2 = logger;
            if (logger2.isLoggable(Level.FINE)) {
                logger2.fine(Util.format(">> CONNECTION " + Http2.CONNECTION_PREFACE.j(), new Object[0]));
            }
            this.sink.c1(Http2.CONNECTION_PREFACE);
            this.sink.flush();
            return;
        }
        throw new IOException("closed");
    }

    public final synchronized void data(boolean z10, int i10, e eVar, int i11) {
        if (!this.closed) {
            dataFrame(i10, z10 ? 1 : 0, eVar, i11);
        } else {
            throw new IOException("closed");
        }
    }

    public final void dataFrame(int i10, int i11, e eVar, int i12) {
        frameHeader(i10, i12, 0, i11);
        if (i12 > 0) {
            f fVar = this.sink;
            r.d(eVar);
            fVar.write(eVar, i12);
        }
    }

    public final synchronized void flush() {
        if (!this.closed) {
            this.sink.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public final void frameHeader(int i10, int i11, int i12, int i13) {
        boolean z10;
        Logger logger2 = logger;
        if (logger2.isLoggable(Level.FINE)) {
            logger2.fine(Http2.INSTANCE.frameLog(false, i10, i11, i12, i13));
        }
        boolean z11 = true;
        if (i11 <= this.maxFrameSize) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if ((Integer.MIN_VALUE & i10) != 0) {
                z11 = false;
            }
            if (z11) {
                Util.writeMedium(this.sink, i11);
                this.sink.writeByte(i12 & LoaderCallbackInterface.INIT_FAILED);
                this.sink.writeByte(i13 & LoaderCallbackInterface.INIT_FAILED);
                this.sink.writeInt(i10 & Integer.MAX_VALUE);
                return;
            }
            throw new IllegalArgumentException(("reserved bit set: " + i10).toString());
        }
        throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.maxFrameSize + ": " + i11).toString());
    }

    public final Hpack.Writer getHpackWriter() {
        return this.hpackWriter;
    }

    public final synchronized void goAway(int i10, ErrorCode errorCode, byte[] debugData) {
        boolean z10;
        r.g(errorCode, "errorCode");
        r.g(debugData, "debugData");
        if (!this.closed) {
            boolean z11 = false;
            if (errorCode.getHttpCode() != -1) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                frameHeader(0, debugData.length + 8, 7, 0);
                this.sink.writeInt(i10);
                this.sink.writeInt(errorCode.getHttpCode());
                if (debugData.length == 0) {
                    z11 = true;
                }
                if (!z11) {
                    this.sink.write(debugData);
                }
                this.sink.flush();
            } else {
                throw new IllegalArgumentException("errorCode.httpCode == -1".toString());
            }
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void headers(boolean z10, int i10, List<Header> headerBlock) {
        int i11;
        r.g(headerBlock, "headerBlock");
        if (!this.closed) {
            this.hpackWriter.writeHeaders(headerBlock);
            long C0 = this.hpackBuffer.C0();
            long min = Math.min(this.maxFrameSize, C0);
            int i12 = (C0 > min ? 1 : (C0 == min ? 0 : -1));
            if (i12 == 0) {
                i11 = 4;
            } else {
                i11 = 0;
            }
            if (z10) {
                i11 |= 1;
            }
            frameHeader(i10, (int) min, 1, i11);
            this.sink.write(this.hpackBuffer, min);
            if (i12 > 0) {
                writeContinuationFrames(i10, C0 - min);
            }
        } else {
            throw new IOException("closed");
        }
    }

    public final int maxDataLength() {
        return this.maxFrameSize;
    }

    public final synchronized void ping(boolean z10, int i10, int i11) {
        int i12;
        if (!this.closed) {
            if (z10) {
                i12 = 1;
            } else {
                i12 = 0;
            }
            frameHeader(0, 8, 6, i12);
            this.sink.writeInt(i10);
            this.sink.writeInt(i11);
            this.sink.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void pushPromise(int i10, int i11, List<Header> requestHeaders) {
        int i12;
        r.g(requestHeaders, "requestHeaders");
        if (!this.closed) {
            this.hpackWriter.writeHeaders(requestHeaders);
            long C0 = this.hpackBuffer.C0();
            int min = (int) Math.min(this.maxFrameSize - 4, C0);
            int i13 = min + 4;
            long j10 = min;
            int i14 = (C0 > j10 ? 1 : (C0 == j10 ? 0 : -1));
            if (i14 == 0) {
                i12 = 4;
            } else {
                i12 = 0;
            }
            frameHeader(i10, i13, 5, i12);
            this.sink.writeInt(i11 & Integer.MAX_VALUE);
            this.sink.write(this.hpackBuffer, j10);
            if (i14 > 0) {
                writeContinuationFrames(i10, C0 - j10);
            }
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void rstStream(int i10, ErrorCode errorCode) {
        boolean z10;
        r.g(errorCode, "errorCode");
        if (!this.closed) {
            if (errorCode.getHttpCode() != -1) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                frameHeader(i10, 4, 3, 0);
                this.sink.writeInt(errorCode.getHttpCode());
                this.sink.flush();
            } else {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void settings(Settings settings) {
        int i10;
        r.g(settings, "settings");
        if (!this.closed) {
            frameHeader(0, settings.size() * 6, 4, 0);
            for (int i11 = 0; i11 < 10; i11++) {
                if (settings.isSet(i11)) {
                    if (i11 != 4) {
                        if (i11 != 7) {
                            i10 = i11;
                        } else {
                            i10 = 4;
                        }
                    } else {
                        i10 = 3;
                    }
                    this.sink.writeShort(i10);
                    this.sink.writeInt(settings.get(i11));
                }
            }
            this.sink.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void windowUpdate(int i10, long j10) {
        boolean z10;
        if (!this.closed) {
            if (j10 != 0 && j10 <= 2147483647L) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                frameHeader(i10, 4, 8, 0);
                this.sink.writeInt((int) j10);
                this.sink.flush();
            } else {
                throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j10).toString());
            }
        } else {
            throw new IOException("closed");
        }
    }
}
