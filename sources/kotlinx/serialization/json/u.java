package kotlinx.serialization.json;

import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import hl.t0;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;
/* compiled from: JsonElement.kt */
@cl.h(with = w.class)
/* loaded from: classes5.dex */
public final class u extends h implements Map<String, h>, kk.a {

    /* renamed from: c  reason: collision with root package name */
    public static final a f48193c = new a(null);

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, h> f48194b;

    /* compiled from: JsonElement.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    /* compiled from: JsonElement.kt */
    /* loaded from: classes5.dex */
    static final class b extends kotlin.jvm.internal.s implements jk.l<Map.Entry<? extends String, ? extends h>, CharSequence> {

        /* renamed from: e  reason: collision with root package name */
        public static final b f48195e = new b();

        b() {
            super(1);
        }

        @Override // jk.l
        /* renamed from: a */
        public final CharSequence invoke(Map.Entry<String, ? extends h> entry) {
            kotlin.jvm.internal.r.g(entry, "<name for destructuring parameter 0>");
            StringBuilder sb2 = new StringBuilder();
            t0.c(sb2, entry.getKey());
            sb2.append(':');
            sb2.append(entry.getValue());
            String sb3 = sb2.toString();
            kotlin.jvm.internal.r.f(sb3, "StringBuilder().apply(builderAction).toString()");
            return sb3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public u(Map<String, ? extends h> content) {
        super(null);
        kotlin.jvm.internal.r.g(content, "content");
        this.f48194b = content;
    }

    public boolean a(String key) {
        kotlin.jvm.internal.r.g(key, "key");
        return this.f48194b.containsKey(key);
    }

    public boolean b(h value) {
        kotlin.jvm.internal.r.g(value, "value");
        return this.f48194b.containsValue(value);
    }

    public h c(String key) {
        kotlin.jvm.internal.r.g(key, "key");
        return this.f48194b.get(key);
    }

    @Override // java.util.Map
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ h compute(String str, BiFunction<? super String, ? super h, ? extends h> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ h computeIfAbsent(String str, Function<? super String, ? extends h> function) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ h computeIfPresent(String str, BiFunction<? super String, ? super h, ? extends h> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return a((String) obj);
    }

    @Override // java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        return b((h) obj);
    }

    public Set<Map.Entry<String, h>> d() {
        return this.f48194b.entrySet();
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry<String, h>> entrySet() {
        return d();
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return kotlin.jvm.internal.r.b(this.f48194b, obj);
    }

    public Set<String> f() {
        return this.f48194b.keySet();
    }

    public int g() {
        return this.f48194b.size();
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ h get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return c((String) obj);
    }

    public Collection<h> h() {
        return this.f48194b.values();
    }

    @Override // java.util.Map
    public int hashCode() {
        return this.f48194b.hashCode();
    }

    @Override // java.util.Map
    /* renamed from: i */
    public h remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.f48194b.isEmpty();
    }

    @Override // java.util.Map
    public final /* bridge */ Set<String> keySet() {
        return f();
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ h merge(String str, h hVar, BiFunction<? super h, ? super h, ? extends h> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ h put(String str, h hVar) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public void putAll(Map<? extends String, ? extends h> map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ h putIfAbsent(String str, h hVar) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ h replace(String str, h hVar) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public void replaceAll(BiFunction<? super String, ? super h, ? extends h> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return g();
    }

    public String toString() {
        String S;
        S = yj.z.S(this.f48194b.entrySet(), SchemaConstants.SEPARATOR_COMMA, "{", "}", 0, null, b.f48195e, 24, null);
        return S;
    }

    @Override // java.util.Map
    public final /* bridge */ Collection<h> values() {
        return h();
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ boolean replace(String str, h hVar, h hVar2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
