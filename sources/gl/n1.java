package gl;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.KotlinNothingValueException;
/* compiled from: Platform.kt */
/* loaded from: classes5.dex */
public final class n1 {
    private static final Object a(Class<?> cls) {
        try {
            Field declaredField = cls.getDeclaredField("Companion");
            declaredField.setAccessible(true);
            return declaredField.get(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final <T> cl.c<T> b(pk.c<T> cVar) {
        kotlin.jvm.internal.r.g(cVar, "<this>");
        return d(cVar, new cl.c[0]);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0063, code lost:
        if (r3 == false) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0082 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> cl.c<T> c(java.lang.Class<T> r8, cl.c<java.lang.Object>... r9) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.r.g(r8, r0)
            java.lang.String r0 = "args"
            kotlin.jvm.internal.r.g(r9, r0)
            boolean r0 = r8.isEnum()
            if (r0 == 0) goto L1b
            boolean r0 = j(r8)
            if (r0 == 0) goto L1b
            cl.c r8 = e(r8)
            return r8
        L1b:
            boolean r0 = r8.isInterface()
            if (r0 == 0) goto L28
            cl.c r0 = g(r8)
            if (r0 == 0) goto L28
            return r0
        L28:
            int r0 = r9.length
            java.lang.Object[] r9 = java.util.Arrays.copyOf(r9, r0)
            cl.c[] r9 = (cl.c[]) r9
            cl.c r9 = h(r8, r9)
            if (r9 == 0) goto L36
            return r9
        L36:
            cl.c r9 = f(r8)
            if (r9 == 0) goto L3d
            return r9
        L3d:
            r9 = 0
            java.lang.Class[] r0 = r8.getDeclaredClasses()     // Catch: java.lang.NoSuchFieldException -> L7f
            java.lang.String r1 = "declaredClasses"
            kotlin.jvm.internal.r.f(r0, r1)     // Catch: java.lang.NoSuchFieldException -> L7f
            int r1 = r0.length     // Catch: java.lang.NoSuchFieldException -> L7f
            r2 = 0
            r4 = r9
            r3 = r2
        L4b:
            if (r2 >= r1) goto L63
            r5 = r0[r2]     // Catch: java.lang.NoSuchFieldException -> L7f
            java.lang.String r6 = r5.getSimpleName()     // Catch: java.lang.NoSuchFieldException -> L7f
            java.lang.String r7 = "$serializer"
            boolean r6 = kotlin.jvm.internal.r.b(r6, r7)     // Catch: java.lang.NoSuchFieldException -> L7f
            if (r6 == 0) goto L60
            if (r3 == 0) goto L5e
            goto L65
        L5e:
            r3 = 1
            r4 = r5
        L60:
            int r2 = r2 + 1
            goto L4b
        L63:
            if (r3 != 0) goto L66
        L65:
            r4 = r9
        L66:
            java.lang.Class r4 = (java.lang.Class) r4     // Catch: java.lang.NoSuchFieldException -> L7f
            if (r4 == 0) goto L77
            java.lang.String r0 = "INSTANCE"
            java.lang.reflect.Field r0 = r4.getField(r0)     // Catch: java.lang.NoSuchFieldException -> L7f
            if (r0 == 0) goto L77
            java.lang.Object r0 = r0.get(r9)     // Catch: java.lang.NoSuchFieldException -> L7f
            goto L78
        L77:
            r0 = r9
        L78:
            boolean r1 = r0 instanceof cl.c     // Catch: java.lang.NoSuchFieldException -> L7f
            if (r1 == 0) goto L7f
            cl.c r0 = (cl.c) r0     // Catch: java.lang.NoSuchFieldException -> L7f
            goto L80
        L7f:
            r0 = r9
        L80:
            if (r0 == 0) goto L83
            return r0
        L83:
            boolean r0 = k(r8)
            if (r0 == 0) goto L92
            cl.e r9 = new cl.e
            pk.c r8 = ik.a.c(r8)
            r9.<init>(r8)
        L92:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: gl.n1.c(java.lang.Class, cl.c[]):cl.c");
    }

    public static final <T> cl.c<T> d(pk.c<T> cVar, cl.c<Object>... args) {
        kotlin.jvm.internal.r.g(cVar, "<this>");
        kotlin.jvm.internal.r.g(args, "args");
        return c(ik.a.a(cVar), (cl.c[]) Arrays.copyOf(args, args.length));
    }

    private static final <T> cl.c<T> e(Class<T> cls) {
        T[] enumConstants = cls.getEnumConstants();
        String canonicalName = cls.getCanonicalName();
        kotlin.jvm.internal.r.f(canonicalName, "canonicalName");
        kotlin.jvm.internal.r.e(enumConstants, "null cannot be cast to non-null type kotlin.Array<out kotlin.Enum<*>>");
        return new e0(canonicalName, (Enum[]) enumConstants);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0041, code lost:
        if (r5 == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0094, code lost:
        if (r5 == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0096, code lost:
        r6 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0091 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final <T> cl.c<T> f(java.lang.Class<T> r11) {
        /*
            java.lang.reflect.Field[] r0 = r11.getDeclaredFields()
            java.lang.String r1 = "declaredFields"
            kotlin.jvm.internal.r.f(r0, r1)
            int r1 = r0.length
            r2 = 0
            r3 = 0
            r6 = r2
            r4 = r3
            r5 = r4
        Lf:
            r7 = 1
            if (r4 >= r1) goto L41
            r8 = r0[r4]
            java.lang.String r9 = r8.getName()
            java.lang.String r10 = "INSTANCE"
            boolean r9 = kotlin.jvm.internal.r.b(r9, r10)
            if (r9 == 0) goto L36
            java.lang.Class r9 = r8.getType()
            boolean r9 = kotlin.jvm.internal.r.b(r9, r11)
            if (r9 == 0) goto L36
            int r9 = r8.getModifiers()
            boolean r9 = java.lang.reflect.Modifier.isStatic(r9)
            if (r9 == 0) goto L36
            r9 = r7
            goto L37
        L36:
            r9 = r3
        L37:
            if (r9 == 0) goto L3e
            if (r5 == 0) goto L3c
            goto L43
        L3c:
            r5 = r7
            r6 = r8
        L3e:
            int r4 = r4 + 1
            goto Lf
        L41:
            if (r5 != 0) goto L44
        L43:
            r6 = r2
        L44:
            java.lang.reflect.Field r6 = (java.lang.reflect.Field) r6
            if (r6 != 0) goto L49
            return r2
        L49:
            java.lang.Object r0 = r6.get(r2)
            java.lang.reflect.Method[] r11 = r11.getMethods()
            java.lang.String r1 = "methods"
            kotlin.jvm.internal.r.f(r11, r1)
            int r1 = r11.length
            r6 = r2
            r4 = r3
            r5 = r4
        L5a:
            if (r4 >= r1) goto L94
            r8 = r11[r4]
            java.lang.String r9 = r8.getName()
            java.lang.String r10 = "serializer"
            boolean r9 = kotlin.jvm.internal.r.b(r9, r10)
            if (r9 == 0) goto L89
            java.lang.Class[] r9 = r8.getParameterTypes()
            java.lang.String r10 = "it.parameterTypes"
            kotlin.jvm.internal.r.f(r9, r10)
            int r9 = r9.length
            if (r9 != 0) goto L78
            r9 = r7
            goto L79
        L78:
            r9 = r3
        L79:
            if (r9 == 0) goto L89
            java.lang.Class r9 = r8.getReturnType()
            java.lang.Class<cl.c> r10 = cl.c.class
            boolean r9 = kotlin.jvm.internal.r.b(r9, r10)
            if (r9 == 0) goto L89
            r9 = r7
            goto L8a
        L89:
            r9 = r3
        L8a:
            if (r9 == 0) goto L91
            if (r5 == 0) goto L8f
            goto L96
        L8f:
            r5 = r7
            r6 = r8
        L91:
            int r4 = r4 + 1
            goto L5a
        L94:
            if (r5 != 0) goto L97
        L96:
            r6 = r2
        L97:
            java.lang.reflect.Method r6 = (java.lang.reflect.Method) r6
            if (r6 != 0) goto L9c
            return r2
        L9c:
            java.lang.Object[] r11 = new java.lang.Object[r3]
            java.lang.Object r11 = r6.invoke(r0, r11)
            boolean r0 = r11 instanceof cl.c
            if (r0 == 0) goto La9
            r2 = r11
            cl.c r2 = (cl.c) r2
        La9:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: gl.n1.f(java.lang.Class):cl.c");
    }

    private static final <T> cl.c<T> g(Class<T> cls) {
        cl.h hVar = (cl.h) cls.getAnnotation(cl.h.class);
        if (hVar != null && !kotlin.jvm.internal.r.b(kotlin.jvm.internal.g0.b(hVar.with()), kotlin.jvm.internal.g0.b(cl.e.class))) {
            return null;
        }
        return new cl.e(ik.a.c(cls));
    }

    private static final <T> cl.c<T> h(Class<?> cls, cl.c<Object>... cVarArr) {
        boolean z10;
        Class[] clsArr;
        Object a10 = a(cls);
        if (a10 == null) {
            return null;
        }
        try {
            if (cVarArr.length == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                clsArr = new Class[0];
            } else {
                int length = cVarArr.length;
                Class[] clsArr2 = new Class[length];
                for (int i10 = 0; i10 < length; i10++) {
                    clsArr2[i10] = cl.c.class;
                }
                clsArr = clsArr2;
            }
            Object invoke = a10.getClass().getDeclaredMethod("serializer", (Class[]) Arrays.copyOf(clsArr, clsArr.length)).invoke(a10, Arrays.copyOf(cVarArr, cVarArr.length));
            if (!(invoke instanceof cl.c)) {
                return null;
            }
            return (cl.c) invoke;
        } catch (NoSuchMethodException unused) {
            return null;
        } catch (InvocationTargetException e10) {
            Throwable cause = e10.getCause();
            if (cause != null) {
                String message = cause.getMessage();
                if (message == null) {
                    message = e10.getMessage();
                }
                throw new InvocationTargetException(cause, message);
            }
            throw e10;
        }
    }

    public static final boolean i(Object obj, pk.c<?> kclass) {
        kotlin.jvm.internal.r.g(obj, "<this>");
        kotlin.jvm.internal.r.g(kclass, "kclass");
        return ik.a.b(kclass).isInstance(obj);
    }

    private static final <T> boolean j(Class<T> cls) {
        if (cls.getAnnotation(cl.h.class) == null && cls.getAnnotation(cl.d.class) == null) {
            return true;
        }
        return false;
    }

    private static final <T> boolean k(Class<T> cls) {
        if (cls.getAnnotation(cl.d.class) != null) {
            return true;
        }
        cl.h hVar = (cl.h) cls.getAnnotation(cl.h.class);
        if (hVar != null && kotlin.jvm.internal.r.b(kotlin.jvm.internal.g0.b(hVar.with()), kotlin.jvm.internal.g0.b(cl.e.class))) {
            return true;
        }
        return false;
    }

    public static final boolean l(pk.c<Object> rootClass) {
        kotlin.jvm.internal.r.g(rootClass, "rootClass");
        return ik.a.a(rootClass).isArray();
    }

    public static final Void m(pk.c<?> cVar) {
        kotlin.jvm.internal.r.g(cVar, "<this>");
        o1.d(cVar);
        throw new KotlinNothingValueException();
    }

    public static final <T, E extends T> E[] n(ArrayList<E> arrayList, pk.c<T> eClass) {
        kotlin.jvm.internal.r.g(arrayList, "<this>");
        kotlin.jvm.internal.r.g(eClass, "eClass");
        Object newInstance = Array.newInstance(ik.a.a(eClass), arrayList.size());
        kotlin.jvm.internal.r.e(newInstance, "null cannot be cast to non-null type kotlin.Array<E of kotlinx.serialization.internal.PlatformKt.toNativeArrayImpl>");
        E[] eArr = (E[]) arrayList.toArray((Object[]) newInstance);
        kotlin.jvm.internal.r.f(eArr, "toArray(java.lang.reflec….java, size) as Array<E>)");
        return eArr;
    }
}
