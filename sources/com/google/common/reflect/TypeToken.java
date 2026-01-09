package com.google.common.reflect;

import com.google.common.base.o;
import com.google.common.base.p;
import com.google.common.collect.l;
import java.io.Serializable;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
/* loaded from: classes3.dex */
public abstract class TypeToken<T> extends com.google.common.reflect.b<T> implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    private final Type f18415a;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes3.dex */
    private static abstract class TypeFilter implements p<TypeToken<?>> {
        public static final TypeFilter IGNORE_TYPE_VARIABLE_OR_WILDCARD = new AnonymousClass1("IGNORE_TYPE_VARIABLE_OR_WILDCARD", 0);
        public static final TypeFilter INTERFACE_ONLY = new AnonymousClass2("INTERFACE_ONLY", 1);
        private static final /* synthetic */ TypeFilter[] $VALUES = $values();

        /* renamed from: com.google.common.reflect.TypeToken$TypeFilter$1  reason: invalid class name */
        /* loaded from: classes3.dex */
        enum AnonymousClass1 extends TypeFilter {
            AnonymousClass1(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.google.common.reflect.TypeToken.TypeFilter
            public boolean apply(TypeToken<?> typeToken) {
                return ((((TypeToken) typeToken).f18415a instanceof TypeVariable) || (((TypeToken) typeToken).f18415a instanceof WildcardType)) ? false : true;
            }
        }

        /* renamed from: com.google.common.reflect.TypeToken$TypeFilter$2  reason: invalid class name */
        /* loaded from: classes3.dex */
        enum AnonymousClass2 extends TypeFilter {
            AnonymousClass2(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.google.common.reflect.TypeToken.TypeFilter
            public boolean apply(TypeToken<?> typeToken) {
                return typeToken.c().isInterface();
            }
        }

        private static /* synthetic */ TypeFilter[] $values() {
            return new TypeFilter[]{IGNORE_TYPE_VARIABLE_OR_WILDCARD, INTERFACE_ONLY};
        }

        private TypeFilter(String str, int i10) {
        }

        public static TypeFilter valueOf(String str) {
            return (TypeFilter) Enum.valueOf(TypeFilter.class, str);
        }

        public static TypeFilter[] values() {
            return (TypeFilter[]) $VALUES.clone();
        }

        public abstract /* synthetic */ boolean apply(Object obj);

        /* synthetic */ TypeFilter(String str, int i10, c cVar) {
            this(str, i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public class a extends d {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ l.a f18416b;

        a(TypeToken typeToken, l.a aVar) {
            this.f18416b = aVar;
        }

        @Override // com.google.common.reflect.d
        void b(Class<?> cls) {
            this.f18416b.d(cls);
        }

        @Override // com.google.common.reflect.d
        void c(GenericArrayType genericArrayType) {
            this.f18416b.d(Types.a(TypeToken.f(genericArrayType.getGenericComponentType()).c()));
        }

        @Override // com.google.common.reflect.d
        void d(ParameterizedType parameterizedType) {
            this.f18416b.d((Class) parameterizedType.getRawType());
        }

        @Override // com.google.common.reflect.d
        void e(TypeVariable<?> typeVariable) {
            a(typeVariable.getBounds());
        }

        @Override // com.google.common.reflect.d
        void f(WildcardType wildcardType) {
            a(wildcardType.getUpperBounds());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public static final class b<T> extends TypeToken<T> {
        b(Type type) {
            super(type, null);
        }
    }

    /* synthetic */ TypeToken(Type type, c cVar) {
        this(type);
    }

    private l<Class<? super T>> d() {
        l.a j10 = l.j();
        new a(this, j10).a(this.f18415a);
        return j10.f();
    }

    public static TypeToken<?> f(Type type) {
        return new b(type);
    }

    public final Class<? super T> c() {
        return d().iterator().next();
    }

    public final Type e() {
        return this.f18415a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof TypeToken) {
            return this.f18415a.equals(((TypeToken) obj).f18415a);
        }
        return false;
    }

    public int hashCode() {
        return this.f18415a.hashCode();
    }

    public String toString() {
        return Types.b(this.f18415a);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public TypeToken() {
        Type a10 = a();
        this.f18415a = a10;
        o.w(!(a10 instanceof TypeVariable), "Cannot construct a TypeToken for a type variable.\nYou probably meant to call new TypeToken<%s>(getClass()) that can resolve the type variable for you.\nIf you do need to create a TypeToken of a type variable, please use TypeToken.of() instead.", a10);
    }

    private TypeToken(Type type) {
        this.f18415a = (Type) o.n(type);
    }
}
