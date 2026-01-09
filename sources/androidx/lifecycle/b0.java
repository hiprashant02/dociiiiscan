package androidx.lifecycle;

import android.os.Binder;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import t1.b;
/* compiled from: SavedStateHandle.kt */
/* loaded from: classes.dex */
public final class b0 {

    /* renamed from: f  reason: collision with root package name */
    public static final a f5709f = new a(null);

    /* renamed from: g  reason: collision with root package name */
    private static final Class<? extends Object>[] f5710g = {Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, Object> f5711a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, b.c> f5712b;

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, Object> f5713c;

    /* renamed from: d  reason: collision with root package name */
    private final Map<String, vk.k<Object>> f5714d;

    /* renamed from: e  reason: collision with root package name */
    private final b.c f5715e;

    /* compiled from: SavedStateHandle.kt */
    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final b0 a(Bundle bundle, Bundle bundle2) {
            boolean z10;
            if (bundle == null) {
                if (bundle2 == null) {
                    return new b0();
                }
                HashMap hashMap = new HashMap();
                for (String key : bundle2.keySet()) {
                    kotlin.jvm.internal.r.f(key, "key");
                    hashMap.put(key, bundle2.get(key));
                }
                return new b0(hashMap);
            }
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(UserMetadata.KEYDATA_FILENAME);
            ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
            if (parcelableArrayList != null && parcelableArrayList2 != null && parcelableArrayList.size() == parcelableArrayList2.size()) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int size = parcelableArrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    Object obj = parcelableArrayList.get(i10);
                    kotlin.jvm.internal.r.e(obj, "null cannot be cast to non-null type kotlin.String");
                    linkedHashMap.put((String) obj, parcelableArrayList2.get(i10));
                }
                return new b0(linkedHashMap);
            }
            throw new IllegalStateException("Invalid bundle passed as restored state".toString());
        }

        public final boolean b(Object obj) {
            Class[] clsArr;
            if (obj == null) {
                return true;
            }
            for (Class cls : b0.f5710g) {
                kotlin.jvm.internal.r.d(cls);
                if (cls.isInstance(obj)) {
                    return true;
                }
            }
            return false;
        }
    }

    public b0(Map<String, ? extends Object> initialState) {
        kotlin.jvm.internal.r.g(initialState, "initialState");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f5711a = linkedHashMap;
        this.f5712b = new LinkedHashMap();
        this.f5713c = new LinkedHashMap();
        this.f5714d = new LinkedHashMap();
        this.f5715e = new b.c() { // from class: androidx.lifecycle.a0
            @Override // t1.b.c
            public final Bundle saveState() {
                Bundle d10;
                d10 = b0.d(b0.this);
                return d10;
            }
        };
        linkedHashMap.putAll(initialState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle d(b0 this$0) {
        Map t10;
        kotlin.jvm.internal.r.g(this$0, "this$0");
        t10 = yj.m0.t(this$0.f5712b);
        for (Map.Entry entry : t10.entrySet()) {
            this$0.e((String) entry.getKey(), ((b.c) entry.getValue()).saveState());
        }
        Set<String> keySet = this$0.f5711a.keySet();
        ArrayList arrayList = new ArrayList(keySet.size());
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (String str : keySet) {
            arrayList.add(str);
            arrayList2.add(this$0.f5711a.get(str));
        }
        return androidx.core.os.d.a(xj.u.a(UserMetadata.KEYDATA_FILENAME, arrayList), xj.u.a("values", arrayList2));
    }

    public final b.c c() {
        return this.f5715e;
    }

    public final <T> void e(String key, T t10) {
        t tVar;
        kotlin.jvm.internal.r.g(key, "key");
        if (f5709f.b(t10)) {
            Object obj = this.f5713c.get(key);
            if (obj instanceof t) {
                tVar = (t) obj;
            } else {
                tVar = null;
            }
            if (tVar != null) {
                tVar.o(t10);
            } else {
                this.f5711a.put(key, t10);
            }
            vk.k<Object> kVar = this.f5714d.get(key);
            if (kVar != null) {
                kVar.setValue(t10);
                return;
            }
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Can't put value with type ");
        kotlin.jvm.internal.r.d(t10);
        sb2.append(t10.getClass());
        sb2.append(" into saved state");
        throw new IllegalArgumentException(sb2.toString());
    }

    public b0() {
        this.f5711a = new LinkedHashMap();
        this.f5712b = new LinkedHashMap();
        this.f5713c = new LinkedHashMap();
        this.f5714d = new LinkedHashMap();
        this.f5715e = new b.c() { // from class: androidx.lifecycle.a0
            @Override // t1.b.c
            public final Bundle saveState() {
                Bundle d10;
                d10 = b0.d(b0.this);
                return d10;
            }
        };
    }
}
