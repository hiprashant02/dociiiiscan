package il;

import cl.i;
import gl.n1;
import il.a;
import java.util.List;
import java.util.Map;
import jk.l;
import kotlin.jvm.internal.g0;
import kotlin.jvm.internal.k0;
import kotlin.jvm.internal.r;
/* compiled from: SerializersModule.kt */
/* loaded from: classes5.dex */
public final class b extends c {

    /* renamed from: a  reason: collision with root package name */
    private final Map<pk.c<?>, a> f45179a;

    /* renamed from: b  reason: collision with root package name */
    public final Map<pk.c<?>, Map<pk.c<?>, cl.c<?>>> f45180b;

    /* renamed from: c  reason: collision with root package name */
    private final Map<pk.c<?>, l<?, i<?>>> f45181c;

    /* renamed from: d  reason: collision with root package name */
    private final Map<pk.c<?>, Map<String, cl.c<?>>> f45182d;

    /* renamed from: e  reason: collision with root package name */
    private final Map<pk.c<?>, l<String, cl.b<?>>> f45183e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public b(Map<pk.c<?>, ? extends a> class2ContextualFactory, Map<pk.c<?>, ? extends Map<pk.c<?>, ? extends cl.c<?>>> polyBase2Serializers, Map<pk.c<?>, ? extends l<?, ? extends i<?>>> polyBase2DefaultSerializerProvider, Map<pk.c<?>, ? extends Map<String, ? extends cl.c<?>>> polyBase2NamedSerializers, Map<pk.c<?>, ? extends l<? super String, ? extends cl.b<?>>> polyBase2DefaultDeserializerProvider) {
        super(null);
        r.g(class2ContextualFactory, "class2ContextualFactory");
        r.g(polyBase2Serializers, "polyBase2Serializers");
        r.g(polyBase2DefaultSerializerProvider, "polyBase2DefaultSerializerProvider");
        r.g(polyBase2NamedSerializers, "polyBase2NamedSerializers");
        r.g(polyBase2DefaultDeserializerProvider, "polyBase2DefaultDeserializerProvider");
        this.f45179a = class2ContextualFactory;
        this.f45180b = polyBase2Serializers;
        this.f45181c = polyBase2DefaultSerializerProvider;
        this.f45182d = polyBase2NamedSerializers;
        this.f45183e = polyBase2DefaultDeserializerProvider;
    }

    @Override // il.c
    public void a(e collector) {
        r.g(collector, "collector");
        for (Map.Entry<pk.c<?>, a> entry : this.f45179a.entrySet()) {
            pk.c<?> key = entry.getKey();
            a value = entry.getValue();
            if (value instanceof a.C0579a) {
                r.e(key, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                cl.c<?> b10 = ((a.C0579a) value).b();
                r.e(b10, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
                collector.a(key, b10);
            } else if (value instanceof a.b) {
                collector.b(key, ((a.b) value).b());
            }
        }
        for (Map.Entry<pk.c<?>, Map<pk.c<?>, cl.c<?>>> entry2 : this.f45180b.entrySet()) {
            pk.c<?> key2 = entry2.getKey();
            for (Map.Entry<pk.c<?>, cl.c<?>> entry3 : entry2.getValue().entrySet()) {
                pk.c<?> key3 = entry3.getKey();
                cl.c<?> value2 = entry3.getValue();
                r.e(key2, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                r.e(key3, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                r.e(value2, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
                collector.d(key2, key3, value2);
            }
        }
        for (Map.Entry<pk.c<?>, l<?, i<?>>> entry4 : this.f45181c.entrySet()) {
            pk.c<?> key4 = entry4.getKey();
            l<?, i<?>> value3 = entry4.getValue();
            r.e(key4, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
            r.e(value3, "null cannot be cast to non-null type kotlin.Function1<@[ParameterName(name = 'value')] kotlin.Any, kotlinx.serialization.SerializationStrategy<kotlin.Any>?>{ kotlinx.serialization.modules.SerializersModuleKt.PolymorphicSerializerProvider<kotlin.Any> }");
            collector.e(key4, (l) k0.d(value3, 1));
        }
        for (Map.Entry<pk.c<?>, l<String, cl.b<?>>> entry5 : this.f45183e.entrySet()) {
            pk.c<?> key5 = entry5.getKey();
            l<String, cl.b<?>> value4 = entry5.getValue();
            r.e(key5, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
            r.e(value4, "null cannot be cast to non-null type kotlin.Function1<@[ParameterName(name = 'className')] kotlin.String?, kotlinx.serialization.DeserializationStrategy<out kotlin.Any>?>{ kotlinx.serialization.modules.SerializersModuleKt.PolymorphicDeserializerProvider<out kotlin.Any> }");
            collector.c(key5, (l) k0.d(value4, 1));
        }
    }

    @Override // il.c
    public <T> cl.c<T> b(pk.c<T> kClass, List<? extends cl.c<?>> typeArgumentsSerializers) {
        cl.c<?> cVar;
        r.g(kClass, "kClass");
        r.g(typeArgumentsSerializers, "typeArgumentsSerializers");
        a aVar = this.f45179a.get(kClass);
        if (aVar != null) {
            cVar = aVar.a(typeArgumentsSerializers);
        } else {
            cVar = null;
        }
        if (!(cVar instanceof cl.c)) {
            return null;
        }
        return (cl.c<T>) cVar;
    }

    @Override // il.c
    public <T> cl.b<? extends T> d(pk.c<? super T> baseClass, String str) {
        cl.c<?> cVar;
        l<String, cl.b<?>> lVar;
        r.g(baseClass, "baseClass");
        Map<String, cl.c<?>> map = this.f45182d.get(baseClass);
        if (map != null) {
            cVar = map.get(str);
        } else {
            cVar = null;
        }
        if (!(cVar instanceof cl.c)) {
            cVar = null;
        }
        if (cVar != null) {
            return cVar;
        }
        l<String, cl.b<?>> lVar2 = this.f45183e.get(baseClass);
        if (k0.i(lVar2, 1)) {
            lVar = lVar2;
        } else {
            lVar = null;
        }
        if (lVar == null) {
            return null;
        }
        return (cl.b<? extends T>) lVar.invoke(str);
    }

    @Override // il.c
    public <T> i<T> e(pk.c<? super T> baseClass, T value) {
        cl.c<?> cVar;
        l<?, i<?>> lVar;
        r.g(baseClass, "baseClass");
        r.g(value, "value");
        if (!n1.i(value, baseClass)) {
            return null;
        }
        Map<pk.c<?>, cl.c<?>> map = this.f45180b.get(baseClass);
        if (map != null) {
            cVar = map.get(g0.b(value.getClass()));
        } else {
            cVar = null;
        }
        if (!(cVar instanceof i)) {
            cVar = null;
        }
        if (cVar != null) {
            return cVar;
        }
        l<?, i<?>> lVar2 = this.f45181c.get(baseClass);
        if (k0.i(lVar2, 1)) {
            lVar = lVar2;
        } else {
            lVar = null;
        }
        if (lVar == null) {
            return null;
        }
        return (i<T>) lVar.invoke(value);
    }
}
