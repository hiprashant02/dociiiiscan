package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.cv.lufick.common.helper.r2;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.FieldEnum;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.j;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.BrushState;
import com.google.common.collect.r;
import com.google.gson.Gson;
import java.lang.annotation.Annotation;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
/* compiled from: States.java */
/* loaded from: classes2.dex */
public abstract class d extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.c implements Cloneable, Parcelable {
    private Class<? extends u6.a> actionsInterfaceClass;
    Gson gson;
    private c initState;
    private boolean isFrozen;
    protected boolean isRevertible;
    Map<Field, b> revertibleFields;
    private c saveState;

    /* compiled from: States.java */
    /* loaded from: classes2.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f14759a;

        static {
            int[] iArr = new int[FieldEnum.values().length];
            f14759a = iArr;
            try {
                iArr[FieldEnum.CLONE_INV_PROCESSOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14759a[FieldEnum.LIST_INV_PROCESSOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14759a[FieldEnum.INTERF_INV_PROCESSOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: States.java */
    @Target({ElementType.FIELD})
    @Retention(RetentionPolicy.RUNTIME)
    /* loaded from: classes2.dex */
    public @interface b {
        boolean isNonHasChangesMarker() default false;

        boolean isOnlyHasChangesMarker() default false;

        FieldEnum strategy() default FieldEnum.FIELD_INV_PROCESSOR;
    }

    /* compiled from: States.java */
    /* loaded from: classes2.dex */
    public static class c extends ConcurrentHashMap<String, Object> {

        /* renamed from: a  reason: collision with root package name */
        private String f14760a;

        /* renamed from: b  reason: collision with root package name */
        private HashSet<String> f14761b = new HashSet<>();

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: States.java */
        /* loaded from: classes2.dex */
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            private final m.e f14762a;

            /* renamed from: b  reason: collision with root package name */
            private final c f14763b;

            public a(m.e eVar) {
                c cVar;
                this.f14762a = eVar;
                if ((eVar instanceof d) && !eVar.X0()) {
                    cVar = ((d) eVar).createSaveState();
                } else {
                    cVar = null;
                }
                this.f14763b = cVar;
            }

            public void b() {
                c cVar;
                m.e eVar = this.f14762a;
                if ((eVar instanceof d) && (cVar = this.f14763b) != null) {
                    ((d) eVar).revertState(cVar);
                }
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || a.class != obj.getClass() || (obj instanceof m.e)) {
                    return false;
                }
                if (!(obj instanceof a)) {
                    obj = new a((m.e) obj);
                }
                a aVar = (a) obj;
                if (this.f14762a.getClass() == aVar.f14762a.getClass()) {
                    c cVar = this.f14763b;
                    c cVar2 = aVar.f14763b;
                    if (cVar == null) {
                        if (cVar2 == null) {
                            return true;
                        }
                    } else if (!cVar.c(cVar2)) {
                        return true;
                    }
                }
                return false;
            }

            public int hashCode() {
                int i10;
                int hashCode = this.f14762a.hashCode() * 31;
                c cVar = this.f14763b;
                if (cVar != null) {
                    i10 = cVar.hashCode();
                } else {
                    i10 = 0;
                }
                return hashCode + i10;
            }

            public String toString() {
                return "SettingsListHistoryItem{layerSettings=" + this.f14762a.getClass() + ", saveState=" + this.f14763b + '}';
            }
        }

        c(d dVar) {
            this.f14760a = dVar.getClass().toString();
            for (Map.Entry<Field, b> entry : dVar.revertibleFields.entrySet()) {
                Field key = entry.getKey();
                b value = entry.getValue();
                try {
                    Object obj = key.get(dVar);
                    int i10 = a.f14759a[value.strategy().ordinal()];
                    if (i10 != 1) {
                        if (i10 != 2) {
                            if (i10 == 3) {
                                obj = ((com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.a) obj).saveState();
                            }
                        } else {
                            obj = b(obj);
                        }
                    } else {
                        obj = a(obj);
                    }
                    if (key.getName() != null && obj != null) {
                        if (value.isNonHasChangesMarker()) {
                            this.f14761b.add(key.getName());
                        }
                        put(key.getName(), obj);
                    }
                } catch (IllegalAccessException e10) {
                    o6.a.h(e10);
                }
            }
        }

        private static Object a(Object obj) {
            try {
                Parcel obtain = Parcel.obtain();
                obtain.writeValue(obj);
                obtain.setDataPosition(0);
                Object readValue = obtain.readValue(obj.getClass().getClassLoader());
                obtain.recycle();
                return readValue;
            } catch (Exception e10) {
                o6.a.h(e10);
                throw new RuntimeException(e10);
            }
        }

        private static Object b(Object obj) {
            if (obj == null) {
                return null;
            }
            if (obj instanceof List) {
                List<m.e> list = (List) obj;
                ArrayList arrayList = new ArrayList(list.size());
                for (m.e eVar : list) {
                    arrayList.add(new a(eVar));
                }
                return arrayList;
            }
            throw new RuntimeException("SET_LIST_RVRT Strategy for type " + obj.getClass() + " is not possible");
        }

        private boolean f(Object obj, Object obj2, String str) {
            if ((obj == null || obj2 == null) && obj != obj2) {
                return true;
            }
            if ((obj instanceof List) && (obj2 instanceof List)) {
                List list = (List) obj;
                List list2 = (List) obj2;
                if (list.size() != list2.size()) {
                    return true;
                }
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (f(list.get(i10), list2.get(i10), str)) {
                        return true;
                    }
                }
                return false;
            } else if ((obj instanceof Map) && (obj2 instanceof Map)) {
                Map map = (Map) obj;
                Map map2 = (Map) obj2;
                if (map.size() != map2.size()) {
                    return true;
                }
                for (Object obj3 : map.keySet()) {
                    if (f(map.get(obj3), map2.get(obj3), str)) {
                        return true;
                    }
                }
                return false;
            } else if ((obj instanceof Set) && (obj2 instanceof Set)) {
                Set<Object> set = (Set) obj;
                Set set2 = (Set) obj2;
                if (set.size() != set2.size()) {
                    return true;
                }
                for (Object obj4 : set) {
                    if (!set2.contains(obj4)) {
                        return true;
                    }
                }
                return false;
            } else if ((obj instanceof d) && (obj2 instanceof d)) {
                d dVar = (d) obj;
                d dVar2 = (d) obj2;
                if (obj.getClass() != obj2.getClass() || new c(dVar).c(new c(dVar2))) {
                    return true;
                }
                return false;
            } else if ((!(obj instanceof m.e) || !(obj2 instanceof m.e) || obj.getClass() != obj2.getClass()) && obj != obj2 && !obj.equals(obj2) && (!(obj instanceof g7.a) || !(obj2 instanceof g7.a) || !((g7.a) obj).z(obj2))) {
                return true;
            } else {
                return false;
            }
        }

        public boolean c(c cVar) {
            if (entrySet().size() != cVar.entrySet().size()) {
                return true;
            }
            for (Map.Entry<String, Object> entry : entrySet()) {
                String key = entry.getKey();
                if (!this.f14761b.contains(key) && f(entry.getValue(), cVar.get(key), entry.getKey())) {
                    return true;
                }
            }
            return false;
        }

        public boolean d(d dVar) {
            List list;
            boolean z10 = false;
            for (Map.Entry<Field, b> entry : dVar.revertibleFields.entrySet()) {
                Field key = entry.getKey();
                b value = entry.getValue();
                if (!value.isOnlyHasChangesMarker()) {
                    try {
                        String name = key.getName();
                        Object obj = get(name);
                        Object obj2 = key.get(dVar);
                        if (f(obj2, obj, name)) {
                            z10 = true;
                            if (value.strategy() == FieldEnum.CLONE_INV_PROCESSOR) {
                                key.set(dVar, a(obj));
                            } else if (value.strategy() == FieldEnum.INTERF_INV_PROCESSOR) {
                                ((com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.a) obj2).a(obj);
                            } else if (value.strategy() == FieldEnum.LIST_INV_PROCESSOR) {
                                if ((obj instanceof List) && (list = (List) key.get(dVar)) != null) {
                                    list.clear();
                                    for (Object obj3 : (List) obj) {
                                        if (obj3 instanceof a) {
                                            a aVar = (a) obj3;
                                            aVar.b();
                                            list.add(aVar.f14762a);
                                        }
                                    }
                                }
                            } else if (!key.getType().isPrimitive() || obj != null) {
                                key.set(dVar, obj);
                            }
                        }
                    } catch (IllegalAccessException e10) {
                        o6.a.h(e10);
                    }
                }
            }
            return z10;
        }
    }

    public d(Class<? extends u6.a> cls) {
        this.actionsInterfaceClass = cls;
        this.revertibleFields = new ConcurrentHashMap();
        this.initState = null;
        this.isFrozen = false;
        this.isRevertible = true;
        searchRevertibleFields();
    }

    private void notifyChanges() {
        Class<? extends u6.a> cls = this.actionsInterfaceClass;
        if (cls == null) {
            return;
        }
        try {
            u6.a newInstance = cls.newInstance();
            newInstance.a(getEventBus());
            newInstance.b(getEventBus());
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    private void searchRevertibleFields() {
        b bVar;
        boolean z10;
        Class<?> cls = getClass();
        Field[] declaredFields = cls.getDeclaredFields();
        if ((this instanceof BrushState) && cls.getSuperclass() != null) {
            declaredFields = (Field[]) r.b(declaredFields, cls.getSuperclass().getDeclaredFields(), Field.class);
        }
        for (Field field : declaredFields) {
            try {
                Annotation[] declaredAnnotations = field.getDeclaredAnnotations();
                int length = declaredAnnotations.length;
                int i10 = 0;
                while (true) {
                    if (i10 < length) {
                        Annotation annotation = declaredAnnotations[i10];
                        if (annotation.annotationType() == b.class) {
                            bVar = (b) annotation;
                            z10 = true;
                            break;
                        }
                        i10++;
                    } else {
                        bVar = null;
                        z10 = false;
                        break;
                    }
                }
                if (z10) {
                    field.setAccessible(true);
                    this.revertibleFields.put(field, bVar);
                }
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }
    }

    public c createSaveState() {
        return new c(this);
    }

    public int describeContents() {
        return 0;
    }

    public <StateClass extends d> StateClass getSettingsModel(Class<StateClass> cls) {
        return (StateClass) super.getStateModel(cls);
    }

    public boolean hasChanges() {
        c cVar = this.initState;
        if (!this.isConfigObject && this.isRevertible && cVar != null && cVar.c(new c(this))) {
            return true;
        }
        return false;
    }

    public abstract boolean hasNonDefaults();

    public abstract void init();

    public abstract void onDestroy();

    /* JADX INFO: Access modifiers changed from: protected */
    public void readDefaultValues(String str) {
        try {
            String i10 = com.cv.lufick.common.helper.c.d().f().i(str);
            if (TextUtils.isEmpty(i10)) {
                return;
            }
            Gson j02 = w4.j0(this);
            this.gson = j02;
            d dVar = (d) j02.o(i10, getClass());
        } catch (Throwable th2) {
            o6.a.h(th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void revertState() {
        if (this.isFrozen) {
            return;
        }
        if (this.isRevertible) {
            c cVar = this.saveState;
            if (cVar == null) {
                r2.m("Settings", "undo without a persistState are ignored.");
            } else if (cVar.d(this)) {
                notifyChanges();
            }
            this.saveState = null;
            return;
        }
        throw new RuntimeException("Not supported redo undo");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void saveInitState() {
        if (!this.isConfigObject && this.isRevertible) {
            this.initState = new c(this);
            ((j) getStateModel(j.class)).C(getClass(), this.initState);
        }
    }

    public void saveToDefaultValue(String str) {
        try {
            if (this.gson == null) {
                this.gson = w4.j0(this);
            }
            com.cv.lufick.common.helper.c.d().f().o(str, this.gson.x(this));
            r2.n("Saving Default Value to Preference " + getClass().getName());
        } catch (Throwable th2) {
            o6.a.h(th2);
        }
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeSerializable(this.actionsInterfaceClass);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public d(Parcel parcel) {
        this((Class) parcel.readSerializable());
    }

    public void revertState(c cVar) {
        if (this.isFrozen) {
            return;
        }
        if (!this.isRevertible) {
            throw new RuntimeException("Not supported redo undo");
        }
        if (cVar == null) {
            r2.m("States", "undo without a persistState are ignored.");
        } else if (cVar.d(this)) {
            notifyChanges();
        }
    }
}
