package zendesk.core;

import bj.b;
import bj.g;
import com.zendesk.logger.Logger;
import ff.a;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.Locale;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.d0;
import okio.f;
import okio.q;
/* loaded from: classes5.dex */
class ZendeskDiskLruCache implements BaseStorage {
    private static final int CACHE_INDEX = 0;
    private static final int ITEMS_PER_KEY = 1;
    private static final String LOG_TAG = "DiskLruStorage";
    private static final int VERSION_ONE = 1;
    private final File directory;
    private final long maxSize;
    private final Serializer serializer;
    private a storage;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ZendeskDiskLruCache(File file, Serializer serializer, int i10) {
        this.directory = file;
        long j10 = i10;
        this.maxSize = j10;
        this.storage = openCache(file, j10);
        this.serializer = serializer;
    }

    private void close(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    private String getString(String str, int i10) {
        Closeable closeable;
        Throwable th2;
        d0 d0Var;
        String str2;
        Closeable closeable2 = null;
        try {
            a.e T = this.storage.T(key(str));
            if (T != null) {
                d0Var = q.l(T.b(i10));
                try {
                    closeable = q.d(d0Var);
                    try {
                        try {
                            closeable2 = d0Var;
                            str2 = closeable.Y0();
                        } catch (IOException e10) {
                            e = e10;
                            Logger.j(LOG_TAG, "Unable to read from cache", e, new Object[0]);
                            close(d0Var);
                            close(closeable);
                            return null;
                        }
                    } catch (Throwable th3) {
                        th2 = th3;
                        close(d0Var);
                        close(closeable);
                        throw th2;
                    }
                } catch (IOException e11) {
                    e = e11;
                    closeable = null;
                } catch (Throwable th4) {
                    th2 = th4;
                    closeable = null;
                    close(d0Var);
                    close(closeable);
                    throw th2;
                }
            } else {
                str2 = null;
                closeable = null;
            }
            close(closeable2);
            close(closeable);
            return str2;
        } catch (IOException e12) {
            e = e12;
            d0Var = null;
            closeable = null;
        } catch (Throwable th5) {
            closeable = null;
            th2 = th5;
            d0Var = null;
        }
    }

    private String key(String str) {
        return b.c(str);
    }

    private String keyMediaType(String str) {
        return key(String.format(Locale.US, "%s_content_type", str));
    }

    private a openCache(File file, long j10) {
        try {
            return a.c0(file, 1, 1, j10);
        } catch (IOException unused) {
            Logger.k(LOG_TAG, "Unable to open cache", new Object[0]);
            return null;
        }
    }

    private void putString(String str, int i10, String str2) {
        try {
            write(str, i10, q.l(new ByteArrayInputStream(str2.getBytes("UTF-8"))));
        } catch (UnsupportedEncodingException e10) {
            Logger.j(LOG_TAG, "Unable to encode string", e10, new Object[0]);
        }
    }

    private void write(String str, int i10, d0 d0Var) {
        Closeable closeable;
        a.c x10;
        f fVar = null;
        try {
            synchronized (this.directory) {
                x10 = this.storage.x(key(str));
            }
            if (x10 != null) {
                closeable = q.h(x10.f(i10));
                try {
                    try {
                        fVar = q.c(closeable);
                        fVar.S(d0Var);
                        fVar.flush();
                        x10.e();
                    } catch (IOException e10) {
                        e = e10;
                        Logger.j(LOG_TAG, "Unable to cache data", e, new Object[0]);
                        close(fVar);
                        close(closeable);
                        close(d0Var);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    close(fVar);
                    close(closeable);
                    close(d0Var);
                    throw th;
                }
            } else {
                closeable = null;
            }
        } catch (IOException e11) {
            e = e11;
            closeable = null;
        } catch (Throwable th3) {
            th = th3;
            closeable = null;
            close(fVar);
            close(closeable);
            close(d0Var);
            throw th;
        }
        close(fVar);
        close(closeable);
        close(d0Var);
    }

    @Override // zendesk.core.BaseStorage
    public void clear() {
        a aVar = this.storage;
        if (aVar == null) {
            return;
        }
        try {
            try {
                if (aVar.V() != null && this.storage.V().exists() && bj.a.j(this.storage.V().listFiles())) {
                    this.storage.v();
                } else {
                    this.storage.close();
                }
            } catch (IOException e10) {
                Logger.b(LOG_TAG, "Error clearing cache. Error: %s", e10.getMessage());
            }
        } finally {
            this.storage = openCache(this.directory, this.maxSize);
        }
    }

    @Override // zendesk.core.BaseStorage
    public String get(String str) {
        if (this.storage == null) {
            return null;
        }
        return getString(str, 0);
    }

    @Override // zendesk.core.BaseStorage
    public void put(String str, String str2) {
        if (this.storage == null || g.d(str2)) {
            return;
        }
        putString(str, 0, str2);
    }

    @Override // zendesk.core.BaseStorage
    public <E> E get(String str, Class<E> cls) {
        if (this.storage == null) {
            return null;
        }
        if (cls.equals(ResponseBody.class)) {
            try {
                a.e T = this.storage.T(key(str));
                if (T != null) {
                    d0 l10 = q.l(T.b(0));
                    long c10 = T.c(0);
                    String string = getString(keyMediaType(str), 0);
                    return (E) ResponseBody.create(g.b(string) ? MediaType.parse(string) : null, c10, q.d(l10));
                }
                return null;
            } catch (IOException e10) {
                Logger.j(LOG_TAG, "Unable to read from cache", e10, new Object[0]);
                return null;
            }
        }
        return (E) this.serializer.deserialize(getString(str, 0), cls);
    }

    @Override // zendesk.core.BaseStorage
    public void put(String str, Object obj) {
        if (this.storage == null) {
            return;
        }
        if (obj instanceof ResponseBody) {
            ResponseBody responseBody = (ResponseBody) obj;
            write(str, 0, responseBody.source());
            putString(keyMediaType(str), 0, responseBody.contentType().toString());
            return;
        }
        put(str, obj != null ? this.serializer.serialize(obj) : null);
    }

    ZendeskDiskLruCache(File file, long j10, a aVar, Serializer serializer) {
        this.directory = file;
        this.maxSize = j10;
        this.storage = aVar;
        this.serializer = serializer;
    }

    @Override // zendesk.core.BaseStorage
    public void remove(String str) {
    }
}
