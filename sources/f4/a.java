package f4;

import android.content.Context;
import android.media.MediaDataSource;
import android.text.TextUtils;
import g4.b;
import g4.c;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes.dex */
public class a extends MediaDataSource {

    /* renamed from: e  reason: collision with root package name */
    public static final ConcurrentHashMap<String, a> f42525e = new ConcurrentHashMap<>();

    /* renamed from: a  reason: collision with root package name */
    private final c f42526a;

    /* renamed from: b  reason: collision with root package name */
    private long f42527b = -2147483648L;

    /* renamed from: c  reason: collision with root package name */
    private final Context f42528c;

    /* renamed from: d  reason: collision with root package name */
    private final c4.c f42529d;

    public a(Context context, c4.c cVar) {
        this.f42528c = context;
        this.f42529d = cVar;
        this.f42526a = new b(context, cVar);
    }

    public static a c(Context context, c4.c cVar) {
        a aVar = new a(context, cVar);
        f42525e.put(cVar.fzd(), aVar);
        return aVar;
    }

    public c4.c b() {
        return this.f42529d;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f42529d.yN();
        c cVar = this.f42526a;
        if (cVar != null) {
            cVar.tU();
        }
        f42525e.remove(this.f42529d.fzd());
    }

    @Override // android.media.MediaDataSource
    public long getSize() {
        if (this.f42527b == -2147483648L) {
            if (this.f42528c != null && !TextUtils.isEmpty(this.f42529d.yN())) {
                this.f42527b = this.f42526a.zJ();
            } else {
                return -1L;
            }
        }
        return this.f42527b;
    }

    @Override // android.media.MediaDataSource
    public int readAt(long j10, byte[] bArr, int i10, int i11) {
        int a10 = this.f42526a.a(j10, bArr, i10, i11);
        int length = bArr.length;
        Objects.toString(Thread.currentThread());
        return a10;
    }
}
