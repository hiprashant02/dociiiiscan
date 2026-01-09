package q9;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import okhttp3.internal.ws.WebSocketProtocol;
/* compiled from: ElfParser.java */
/* loaded from: classes2.dex */
public class i implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    private final int f51006a = 1179403647;

    /* renamed from: b  reason: collision with root package name */
    private final FileChannel f51007b;

    public i(File file) {
        if (file != null && file.exists()) {
            this.f51007b = new FileInputStream(file).getChannel();
            return;
        }
        throw new IllegalArgumentException("File is null or does not exist");
    }

    private long b(d dVar, long j10, long j11) {
        for (long j12 = 0; j12 < j10; j12++) {
            e b10 = dVar.b(j12);
            if (b10.f50999a == 1) {
                long j13 = b10.f51001c;
                if (j13 <= j11 && j11 <= b10.f51002d + j13) {
                    return (j11 - j13) + b10.f51000b;
                }
            }
        }
        throw new IllegalStateException("Could not map vma to file offset!");
    }

    public d c() {
        boolean z10;
        this.f51007b.position(0L);
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        if (s(allocate, 0L) == 1179403647) {
            short k10 = k(allocate, 4L);
            if (k(allocate, 5L) == 2) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (k10 == 1) {
                return new g(z10, this);
            }
            if (k10 == 2) {
                return new h(z10, this);
            }
            throw new IllegalStateException("Invalid class type!");
        }
        throw new IllegalArgumentException("Invalid ELF Magic!");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f51007b.close();
    }

    public List<String> d() {
        ByteOrder byteOrder;
        long j10;
        this.f51007b.position(0L);
        ArrayList arrayList = new ArrayList();
        d c10 = c();
        ByteBuffer allocate = ByteBuffer.allocate(8);
        if (c10.f50990a) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        allocate.order(byteOrder);
        long j11 = c10.f50995f;
        int i10 = 0;
        if (j11 == WebSocketProtocol.PAYLOAD_SHORT_MAX) {
            j11 = c10.c(0).f51003a;
        }
        long j12 = 0;
        while (true) {
            if (j12 < j11) {
                e b10 = c10.b(j12);
                if (b10.f50999a == 2) {
                    j10 = b10.f51000b;
                    break;
                }
                j12++;
            } else {
                j10 = 0;
                break;
            }
        }
        if (j10 == 0) {
            return Collections.unmodifiableList(arrayList);
        }
        ArrayList<Long> arrayList2 = new ArrayList();
        long j13 = 0;
        while (true) {
            c a10 = c10.a(j10, i10);
            long j14 = a10.f50988a;
            if (j14 == 1) {
                arrayList2.add(Long.valueOf(a10.f50989b));
            } else if (j14 == 5) {
                j13 = a10.f50989b;
            }
            i10++;
            if (a10.f50988a == 0) {
                break;
            }
        }
        if (j13 != 0) {
            long b11 = b(c10, j11, j13);
            for (Long l10 : arrayList2) {
                arrayList.add(r(allocate, l10.longValue() + b11));
            }
            return arrayList;
        }
        throw new IllegalStateException("String table offset not found!");
    }

    protected void f(ByteBuffer byteBuffer, long j10, int i10) {
        byteBuffer.position(0);
        byteBuffer.limit(i10);
        long j11 = 0;
        while (j11 < i10) {
            int read = this.f51007b.read(byteBuffer, j10 + j11);
            if (read != -1) {
                j11 += read;
            } else {
                throw new EOFException();
            }
        }
        byteBuffer.position(0);
    }

    protected short k(ByteBuffer byteBuffer, long j10) {
        f(byteBuffer, j10, 1);
        return (short) (byteBuffer.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int n(ByteBuffer byteBuffer, long j10) {
        f(byteBuffer, j10, 2);
        return byteBuffer.getShort() & 65535;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public long q(ByteBuffer byteBuffer, long j10) {
        f(byteBuffer, j10, 8);
        return byteBuffer.getLong();
    }

    protected String r(ByteBuffer byteBuffer, long j10) {
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            long j11 = 1 + j10;
            short k10 = k(byteBuffer, j10);
            if (k10 != 0) {
                sb2.append((char) k10);
                j10 = j11;
            } else {
                return sb2.toString();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public long s(ByteBuffer byteBuffer, long j10) {
        f(byteBuffer, j10, 4);
        return byteBuffer.getInt() & 4294967295L;
    }
}
