package ka;

import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.firebase.encoders.proto.Protobuf;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* compiled from: LogSourceMetrics.java */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: c  reason: collision with root package name */
    private static final c f47579c = new a().a();

    /* renamed from: a  reason: collision with root package name */
    private final String f47580a;

    /* renamed from: b  reason: collision with root package name */
    private final List<LogEventDropped> f47581b;

    /* compiled from: LogSourceMetrics.java */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private String f47582a = "";

        /* renamed from: b  reason: collision with root package name */
        private List<LogEventDropped> f47583b = new ArrayList();

        a() {
        }

        public c a() {
            return new c(this.f47582a, Collections.unmodifiableList(this.f47583b));
        }

        public a b(List<LogEventDropped> list) {
            this.f47583b = list;
            return this;
        }

        public a c(String str) {
            this.f47582a = str;
            return this;
        }
    }

    c(String str, List<LogEventDropped> list) {
        this.f47580a = str;
        this.f47581b = list;
    }

    public static a c() {
        return new a();
    }

    @Protobuf(tag = 2)
    public List<LogEventDropped> a() {
        return this.f47581b;
    }

    @Protobuf(tag = 1)
    public String b() {
        return this.f47580a;
    }
}
