package com.google.common.reflect;

import com.google.common.base.h;
import com.google.common.base.k;
import com.google.common.base.o;
import com.google.common.collect.j;
import java.io.Serializable;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.Map;
import java.util.Objects;
import okhttp3.HttpUrl;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public final class Types {

    /* renamed from: a  reason: collision with root package name */
    private static final h f18417a = h.g(", ").i("null");

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes3.dex */
    private static abstract class ClassOwnership {
        public static final ClassOwnership OWNED_BY_ENCLOSING_CLASS = new AnonymousClass1("OWNED_BY_ENCLOSING_CLASS", 0);
        public static final ClassOwnership LOCAL_CLASS_HAS_NO_OWNER = new AnonymousClass2("LOCAL_CLASS_HAS_NO_OWNER", 1);
        private static final /* synthetic */ ClassOwnership[] $VALUES = $values();
        static final ClassOwnership JVM_BEHAVIOR = detectJvmBehavior();

        /* renamed from: com.google.common.reflect.Types$ClassOwnership$1  reason: invalid class name */
        /* loaded from: classes3.dex */
        enum AnonymousClass1 extends ClassOwnership {
            AnonymousClass1(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.google.common.reflect.Types.ClassOwnership
            Class<?> getOwnerType(Class<?> cls) {
                return cls.getEnclosingClass();
            }
        }

        /* renamed from: com.google.common.reflect.Types$ClassOwnership$2  reason: invalid class name */
        /* loaded from: classes3.dex */
        enum AnonymousClass2 extends ClassOwnership {
            AnonymousClass2(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.google.common.reflect.Types.ClassOwnership
            Class<?> getOwnerType(Class<?> cls) {
                if (cls.isLocalClass()) {
                    return null;
                }
                return cls.getEnclosingClass();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes3.dex */
        public class a<T> {
            a() {
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes3.dex */
        public class b extends a<String> {
            b() {
            }
        }

        private static /* synthetic */ ClassOwnership[] $values() {
            return new ClassOwnership[]{OWNED_BY_ENCLOSING_CLASS, LOCAL_CLASS_HAS_NO_OWNER};
        }

        private ClassOwnership(String str, int i10) {
        }

        private static ClassOwnership detectJvmBehavior() {
            ClassOwnership[] values;
            new b();
            ParameterizedType parameterizedType = (ParameterizedType) b.class.getGenericSuperclass();
            Objects.requireNonNull(parameterizedType);
            ParameterizedType parameterizedType2 = parameterizedType;
            for (ClassOwnership classOwnership : values()) {
                if (classOwnership.getOwnerType(a.class) == parameterizedType2.getOwnerType()) {
                    return classOwnership;
                }
            }
            throw new AssertionError();
        }

        public static ClassOwnership valueOf(String str) {
            return (ClassOwnership) Enum.valueOf(ClassOwnership.class, str);
        }

        public static ClassOwnership[] values() {
            return (ClassOwnership[]) $VALUES.clone();
        }

        abstract Class<?> getOwnerType(Class<?> cls);

        /* synthetic */ ClassOwnership(String str, int i10, e eVar) {
            this(str, i10);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes3.dex */
    static abstract class JavaVersion {
        private static final /* synthetic */ JavaVersion[] $VALUES;
        static final JavaVersion CURRENT;
        public static final JavaVersion JAVA6;
        public static final JavaVersion JAVA7;
        public static final JavaVersion JAVA8;
        public static final JavaVersion JAVA9;

        /* renamed from: com.google.common.reflect.Types$JavaVersion$1  reason: invalid class name */
        /* loaded from: classes3.dex */
        enum AnonymousClass1 extends JavaVersion {
            AnonymousClass1(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.google.common.reflect.Types.JavaVersion
            Type usedInGenericType(Type type) {
                o.n(type);
                if (type instanceof Class) {
                    Class cls = (Class) type;
                    if (cls.isArray()) {
                        return new a(cls.getComponentType());
                    }
                    return type;
                }
                return type;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.reflect.Types.JavaVersion
            public GenericArrayType newArrayType(Type type) {
                return new a(type);
            }
        }

        /* renamed from: com.google.common.reflect.Types$JavaVersion$2  reason: invalid class name */
        /* loaded from: classes3.dex */
        enum AnonymousClass2 extends JavaVersion {
            AnonymousClass2(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.google.common.reflect.Types.JavaVersion
            Type newArrayType(Type type) {
                if (type instanceof Class) {
                    return Types.a((Class) type);
                }
                return new a(type);
            }

            @Override // com.google.common.reflect.Types.JavaVersion
            Type usedInGenericType(Type type) {
                return (Type) o.n(type);
            }
        }

        /* renamed from: com.google.common.reflect.Types$JavaVersion$3  reason: invalid class name */
        /* loaded from: classes3.dex */
        enum AnonymousClass3 extends JavaVersion {
            AnonymousClass3(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.google.common.reflect.Types.JavaVersion
            Type newArrayType(Type type) {
                return JavaVersion.JAVA7.newArrayType(type);
            }

            @Override // com.google.common.reflect.Types.JavaVersion
            String typeName(Type type) {
                try {
                    return (String) Type.class.getMethod("getTypeName", new Class[0]).invoke(type, new Object[0]);
                } catch (IllegalAccessException e10) {
                    throw new RuntimeException(e10);
                } catch (NoSuchMethodException unused) {
                    throw new AssertionError("Type.getTypeName should be available in Java 8");
                } catch (InvocationTargetException e11) {
                    throw new RuntimeException(e11);
                }
            }

            @Override // com.google.common.reflect.Types.JavaVersion
            Type usedInGenericType(Type type) {
                return JavaVersion.JAVA7.usedInGenericType(type);
            }
        }

        /* renamed from: com.google.common.reflect.Types$JavaVersion$4  reason: invalid class name */
        /* loaded from: classes3.dex */
        enum AnonymousClass4 extends JavaVersion {
            AnonymousClass4(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.google.common.reflect.Types.JavaVersion
            boolean jdkTypeDuplicatesOwnerName() {
                return false;
            }

            @Override // com.google.common.reflect.Types.JavaVersion
            Type newArrayType(Type type) {
                return JavaVersion.JAVA8.newArrayType(type);
            }

            @Override // com.google.common.reflect.Types.JavaVersion
            String typeName(Type type) {
                return JavaVersion.JAVA8.typeName(type);
            }

            @Override // com.google.common.reflect.Types.JavaVersion
            Type usedInGenericType(Type type) {
                return JavaVersion.JAVA8.usedInGenericType(type);
            }
        }

        /* loaded from: classes3.dex */
        class a extends com.google.common.reflect.b<Map.Entry<String, int[][]>> {
            a() {
            }
        }

        /* loaded from: classes3.dex */
        class b extends com.google.common.reflect.b<int[]> {
            b() {
            }
        }

        private static /* synthetic */ JavaVersion[] $values() {
            return new JavaVersion[]{JAVA6, JAVA7, JAVA8, JAVA9};
        }

        static {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1("JAVA6", 0);
            JAVA6 = anonymousClass1;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2("JAVA7", 1);
            JAVA7 = anonymousClass2;
            AnonymousClass3 anonymousClass3 = new AnonymousClass3("JAVA8", 2);
            JAVA8 = anonymousClass3;
            AnonymousClass4 anonymousClass4 = new AnonymousClass4("JAVA9", 3);
            JAVA9 = anonymousClass4;
            $VALUES = $values();
            if (AnnotatedElement.class.isAssignableFrom(TypeVariable.class)) {
                if (new a().a().toString().contains("java.util.Map.java.util.Map")) {
                    CURRENT = anonymousClass3;
                } else {
                    CURRENT = anonymousClass4;
                }
            } else if (new b().a() instanceof Class) {
                CURRENT = anonymousClass2;
            } else {
                CURRENT = anonymousClass1;
            }
        }

        private JavaVersion(String str, int i10) {
        }

        public static JavaVersion valueOf(String str) {
            return (JavaVersion) Enum.valueOf(JavaVersion.class, str);
        }

        public static JavaVersion[] values() {
            return (JavaVersion[]) $VALUES.clone();
        }

        boolean jdkTypeDuplicatesOwnerName() {
            return true;
        }

        abstract Type newArrayType(Type type);

        String typeName(Type type) {
            return Types.b(type);
        }

        final j<Type> usedInGenericType(Type[] typeArr) {
            j.a i10 = j.i();
            for (Type type : typeArr) {
                i10.d(usedInGenericType(type));
            }
            return i10.e();
        }

        abstract Type usedInGenericType(Type type);

        /* synthetic */ JavaVersion(String str, int i10, e eVar) {
            this(str, i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public static final class a implements GenericArrayType, Serializable {

        /* renamed from: a  reason: collision with root package name */
        private final Type f18418a;

        a(Type type) {
            this.f18418a = JavaVersion.CURRENT.usedInGenericType(type);
        }

        public boolean equals(Object obj) {
            if (obj instanceof GenericArrayType) {
                return k.a(getGenericComponentType(), ((GenericArrayType) obj).getGenericComponentType());
            }
            return false;
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.f18418a;
        }

        public int hashCode() {
            return this.f18418a.hashCode();
        }

        public String toString() {
            return Types.b(this.f18418a) + HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Class<?> a(Class<?> cls) {
        return Array.newInstance(cls, 0).getClass();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String b(Type type) {
        if (type instanceof Class) {
            return ((Class) type).getName();
        }
        return type.toString();
    }
}
