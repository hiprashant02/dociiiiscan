package zendesk.support;

import bj.b;
import com.google.gson.Gson;
import com.zendesk.logger.Logger;
import ff.a;
import java.io.IOException;
import java.lang.reflect.Type;
import okio.q;
import zendesk.support.Streams;
/* loaded from: classes5.dex */
public class SupportUiStorage {
    private static final int CACHE_INDEX = 0;
    private static final String LOG_TAG = "SupportUiStorage";
    public static final String REQUEST_MAPPER = "request_id_mapper";
    private final Gson gson;
    private final a storage;

    /* JADX INFO: Add missing generic type declarations: [E] */
    /* renamed from: zendesk.support.SupportUiStorage$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass1<E> implements Streams.Use<E, a.e> {
        final /* synthetic */ Type val$type;

        AnonymousClass1(Type type) {
            this.val$type = type;
        }

        @Override // zendesk.support.Streams.Use
        public E use(a.e eVar) {
            return (E) SupportUiStorage.this.gson.m(Streams.toReader(q.l(eVar.b(0))), this.val$type);
        }
    }

    public SupportUiStorage(a aVar, Gson gson) {
        this.storage = aVar;
        this.gson = gson;
    }

    private static void abortEdit(a.c cVar) {
        Logger.k(LOG_TAG, "Unable to cache data", new Object[0]);
        if (cVar != null) {
            try {
                cVar.a();
            } catch (IOException e10) {
                Logger.j(LOG_TAG, "Unable to abort write", e10, new Object[0]);
            }
        }
    }

    private static String key(String str) {
        return b.c(str);
    }

    public <E> E read(String str, Type type) {
        E e10;
        try {
            synchronized (this.storage) {
                e10 = (E) Streams.use(this.storage.T(key(str)), new AnonymousClass1(type));
            }
            return e10;
        } catch (IOException unused) {
            Logger.k(LOG_TAG, "Unable to read from cache", new Object[0]);
            return null;
        }
    }

    public void write(String str, Object obj) {
        a.c cVar = null;
        try {
            synchronized (this.storage) {
                cVar = this.storage.x(key(str));
            }
            if (cVar != null) {
                Streams.toJson(this.gson, q.h(cVar.f(0)), obj);
                cVar.e();
            }
        } catch (IOException unused) {
            abortEdit(cVar);
        }
    }
}
