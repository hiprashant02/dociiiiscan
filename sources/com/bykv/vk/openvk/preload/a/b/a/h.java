package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.o;
import com.bykv.vk.openvk.preload.a.q;
import com.bykv.vk.openvk.preload.a.r;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
/* compiled from: ReflectiveTypeAdapterFactory.java */
/* loaded from: classes.dex */
public final class h implements r {

    /* renamed from: a  reason: collision with root package name */
    private final com.bykv.vk.openvk.preload.a.b.b f10098a;

    /* renamed from: b  reason: collision with root package name */
    private final com.bykv.vk.openvk.preload.a.c f10099b;

    /* renamed from: c  reason: collision with root package name */
    private final com.bykv.vk.openvk.preload.a.b.c f10100c;

    /* renamed from: d  reason: collision with root package name */
    private final d f10101d;

    /* renamed from: e  reason: collision with root package name */
    private final com.bykv.vk.openvk.preload.a.b.b.b f10102e = com.bykv.vk.openvk.preload.a.b.b.b.a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ReflectiveTypeAdapterFactory.java */
    /* loaded from: classes.dex */
    public static abstract class b {

        /* renamed from: a  reason: collision with root package name */
        final String f10112a;

        /* renamed from: b  reason: collision with root package name */
        final boolean f10113b;

        /* renamed from: c  reason: collision with root package name */
        final boolean f10114c;

        protected b(String str, boolean z10, boolean z11) {
            this.f10112a = str;
            this.f10113b = z10;
            this.f10114c = z11;
        }

        abstract void a(com.bykv.vk.openvk.preload.a.d.a aVar, Object obj);

        abstract void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj);

        abstract boolean a(Object obj);
    }

    public h(com.bykv.vk.openvk.preload.a.b.b bVar, com.bykv.vk.openvk.preload.a.c cVar, com.bykv.vk.openvk.preload.a.b.c cVar2, d dVar) {
        this.f10098a = bVar;
        this.f10099b = cVar;
        this.f10100c = cVar2;
        this.f10101d = dVar;
    }

    private boolean a(Field field, boolean z10) {
        com.bykv.vk.openvk.preload.a.b.c cVar = this.f10100c;
        return (cVar.a(field.getType(), z10) || cVar.a(field, z10)) ? false : true;
    }

    private List<String> a(Field field) {
        com.bykv.vk.openvk.preload.a.a.b bVar = (com.bykv.vk.openvk.preload.a.a.b) field.getAnnotation(com.bykv.vk.openvk.preload.a.a.b.class);
        if (bVar == null) {
            return Collections.singletonList(this.f10099b.a(field));
        }
        String a10 = bVar.a();
        String[] b10 = bVar.b();
        if (b10.length == 0) {
            return Collections.singletonList(a10);
        }
        ArrayList arrayList = new ArrayList(b10.length + 1);
        arrayList.add(a10);
        for (String str : b10) {
            arrayList.add(str);
        }
        return arrayList;
    }

    /* compiled from: ReflectiveTypeAdapterFactory.java */
    /* loaded from: classes.dex */
    public static final class a<T> extends q<T> {

        /* renamed from: a  reason: collision with root package name */
        private final com.bykv.vk.openvk.preload.a.b.h<T> f10110a;

        /* renamed from: b  reason: collision with root package name */
        private final Map<String, b> f10111b;

        a(com.bykv.vk.openvk.preload.a.b.h<T> hVar, Map<String, b> map) {
            this.f10110a = hVar;
            this.f10111b = map;
        }

        @Override // com.bykv.vk.openvk.preload.a.q
        public final T a(com.bykv.vk.openvk.preload.a.d.a aVar) {
            if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                aVar.j();
                return null;
            }
            T a10 = this.f10110a.a();
            try {
                aVar.c();
                while (aVar.e()) {
                    b bVar = this.f10111b.get(aVar.g());
                    if (bVar != null && bVar.f10114c) {
                        bVar.a(aVar, a10);
                    }
                    aVar.n();
                }
                aVar.d();
                return a10;
            } catch (IllegalAccessException e10) {
                throw new AssertionError(e10);
            } catch (IllegalStateException e11) {
                throw new o(e11);
            }
        }

        @Override // com.bykv.vk.openvk.preload.a.q
        public final void a(com.bykv.vk.openvk.preload.a.d.c cVar, T t10) {
            if (t10 == null) {
                cVar.h();
                return;
            }
            cVar.f();
            try {
                for (b bVar : this.f10111b.values()) {
                    if (bVar.a(t10)) {
                        cVar.a(bVar.f10112a);
                        bVar.a(cVar, t10);
                    }
                }
                cVar.g();
            } catch (IllegalAccessException e10) {
                throw new AssertionError(e10);
            }
        }
    }

    @Override // com.bykv.vk.openvk.preload.a.r
    public final <T> q<T> a(com.bykv.vk.openvk.preload.a.d dVar, com.bykv.vk.openvk.preload.a.c.a<T> aVar) {
        Class<? super T> a10 = aVar.a();
        if (Object.class.isAssignableFrom(a10)) {
            return new a(this.f10098a.a(aVar), a(dVar, aVar, a10));
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    private Map<String, b> a(final com.bykv.vk.openvk.preload.a.d dVar, com.bykv.vk.openvk.preload.a.c.a<?> aVar, Class<?> cls) {
        com.bykv.vk.openvk.preload.a.c.a<?> aVar2;
        int i10;
        boolean z10;
        int i11;
        Field[] fieldArr;
        Class<?> cls2;
        Type type;
        h hVar = this;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (cls.isInterface()) {
            return linkedHashMap;
        }
        Type b10 = aVar.b();
        com.bykv.vk.openvk.preload.a.c.a<?> aVar3 = aVar;
        Class<?> cls3 = cls;
        while (cls3 != Object.class) {
            Field[] declaredFields = cls3.getDeclaredFields();
            int length = declaredFields.length;
            boolean z11 = false;
            int i12 = 0;
            while (i12 < length) {
                final Field field = declaredFields[i12];
                boolean a10 = hVar.a(field, true);
                boolean a11 = hVar.a(field, z11);
                if (a10 || a11) {
                    hVar.f10102e.a(field);
                    Type a12 = com.bykv.vk.openvk.preload.a.b.a.a(aVar3.b(), cls3, field.getGenericType());
                    List<String> a13 = hVar.a(field);
                    int size = a13.size();
                    int i13 = z11;
                    aVar2 = aVar3;
                    b bVar = null;
                    while (i13 < size) {
                        Type type2 = b10;
                        String str = a13.get(i13);
                        boolean z12 = i13 != 0 ? z11 : a10;
                        final com.bykv.vk.openvk.preload.a.c.a<?> a14 = com.bykv.vk.openvk.preload.a.c.a.a(a12);
                        Class<? super Object> a15 = a14.a();
                        boolean z13 = (a15 instanceof Class) && a15.isPrimitive();
                        com.bykv.vk.openvk.preload.a.a.a aVar4 = (com.bykv.vk.openvk.preload.a.a.a) field.getAnnotation(com.bykv.vk.openvk.preload.a.a.a.class);
                        q<?> a16 = aVar4 != null ? d.a(hVar.f10098a, dVar, a14, aVar4) : null;
                        boolean z14 = a16 != null;
                        if (a16 == null) {
                            a16 = dVar.a((com.bykv.vk.openvk.preload.a.c.a) a14);
                        }
                        final q<?> qVar = a16;
                        int i14 = i13;
                        int i15 = size;
                        List<String> list = a13;
                        Field field2 = field;
                        int i16 = i12;
                        final boolean z15 = z14;
                        int i17 = length;
                        Field[] fieldArr2 = declaredFields;
                        Class<?> cls4 = cls3;
                        final boolean z16 = z13;
                        b bVar2 = (b) linkedHashMap.put(str, new b(str, z12, a11) { // from class: com.bykv.vk.openvk.preload.a.b.a.h.1
                            @Override // com.bykv.vk.openvk.preload.a.b.a.h.b
                            final void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj) {
                                (z15 ? qVar : new l(dVar, qVar, a14.b())).a(cVar, field.get(obj));
                            }

                            @Override // com.bykv.vk.openvk.preload.a.b.a.h.b
                            final void a(com.bykv.vk.openvk.preload.a.d.a aVar5, Object obj) {
                                Object a17 = qVar.a(aVar5);
                                if (a17 == null && z16) {
                                    return;
                                }
                                field.set(obj, a17);
                            }

                            @Override // com.bykv.vk.openvk.preload.a.b.a.h.b
                            public final boolean a(Object obj) {
                                return this.f10113b && field.get(obj) != obj;
                            }
                        });
                        if (bVar == null) {
                            bVar = bVar2;
                        }
                        hVar = this;
                        cls3 = cls4;
                        a10 = z12;
                        b10 = type2;
                        z11 = false;
                        length = i17;
                        size = i15;
                        a13 = list;
                        field = field2;
                        i12 = i16;
                        declaredFields = fieldArr2;
                        i13 = i14 + 1;
                    }
                    i10 = i12;
                    z10 = z11;
                    i11 = length;
                    fieldArr = declaredFields;
                    cls2 = cls3;
                    type = b10;
                    if (bVar != null) {
                        throw new IllegalArgumentException(type + " declares multiple JSON fields named " + bVar.f10112a);
                    }
                } else {
                    i10 = i12;
                    z10 = z11;
                    i11 = length;
                    fieldArr = declaredFields;
                    cls2 = cls3;
                    type = b10;
                    aVar2 = aVar3;
                }
                i12 = i10 + 1;
                hVar = this;
                aVar3 = aVar2;
                cls3 = cls2;
                b10 = type;
                z11 = z10;
                length = i11;
                declaredFields = fieldArr;
            }
            Class<?> cls5 = cls3;
            aVar3 = com.bykv.vk.openvk.preload.a.c.a.a(com.bykv.vk.openvk.preload.a.b.a.a(aVar3.b(), cls5, cls5.getGenericSuperclass()));
            cls3 = aVar3.a();
            hVar = this;
        }
        return linkedHashMap;
    }
}
