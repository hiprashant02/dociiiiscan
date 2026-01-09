package zendesk.support;

import com.google.gson.Gson;
import com.zendesk.logger.Logger;
import java.io.Closeable;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.lang.reflect.Type;
import okio.b0;
import okio.d0;
import okio.f;
import okio.g;
import okio.q;
/* loaded from: classes5.dex */
public class Streams {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* renamed from: zendesk.support.Streams$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass1<T> implements Use<T, Reader> {
        final /* synthetic */ Gson val$gson;
        final /* synthetic */ Type val$type;

        AnonymousClass1(Gson gson, Type type) {
            this.val$gson = gson;
            this.val$type = type;
        }

        @Override // zendesk.support.Streams.Use
        public T use(Reader reader) {
            return (T) this.val$gson.m(reader, this.val$type);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.Streams$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass2 implements Use<Void, Writer> {
        final /* synthetic */ Object val$data;
        final /* synthetic */ Gson val$gson;

        AnonymousClass2(Gson gson, Object obj) {
            this.val$gson = gson;
            this.val$data = obj;
        }

        @Override // zendesk.support.Streams.Use
        public Void use(Writer writer) {
            this.val$gson.B(this.val$data, writer);
            return null;
        }
    }

    /* loaded from: classes5.dex */
    public interface Use<R, P extends Closeable> {
        R use(P p10);
    }

    public static void closeQuietly(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception unused) {
            }
        }
    }

    public static <T> T fromJson(Gson gson, d0 d0Var, Type type) {
        return (T) use(toReader(d0Var), new AnonymousClass1(gson, type));
    }

    public static void toJson(Gson gson, b0 b0Var, Object obj) {
        use(toWriter(b0Var), new AnonymousClass2(gson, obj));
    }

    public static Reader toReader(d0 d0Var) {
        if (d0Var instanceof g) {
            return new InputStreamReader(((g) d0Var).p1());
        }
        return new InputStreamReader(q.d(d0Var).p1());
    }

    public static Writer toWriter(b0 b0Var) {
        if (b0Var instanceof f) {
            return new OutputStreamWriter(((f) b0Var).n1());
        }
        return new OutputStreamWriter(q.c(b0Var).n1());
    }

    public static <R, P extends Closeable> R use(P p10, Use<R, P> use) {
        if (p10 == null) {
            return null;
        }
        try {
            return use.use(p10);
        } catch (Exception e10) {
            Logger.f("Streams", "Error using stream", e10, new Object[0]);
            return null;
        } finally {
            closeQuietly(p10);
        }
    }
}
