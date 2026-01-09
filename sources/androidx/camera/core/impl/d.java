package androidx.camera.core.impl;

import androidx.camera.core.impl.Config;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AutoValue_Config_Option.java */
/* loaded from: classes.dex */
public final class d<T> extends Config.a<T> {

    /* renamed from: a  reason: collision with root package name */
    private final String f2888a;

    /* renamed from: b  reason: collision with root package name */
    private final Class<T> f2889b;

    /* renamed from: c  reason: collision with root package name */
    private final Object f2890c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(String str, Class<T> cls, Object obj) {
        if (str != null) {
            this.f2888a = str;
            if (cls != null) {
                this.f2889b = cls;
                this.f2890c = obj;
                return;
            }
            throw new NullPointerException("Null valueClass");
        }
        throw new NullPointerException("Null id");
    }

    @Override // androidx.camera.core.impl.Config.a
    public String c() {
        return this.f2888a;
    }

    @Override // androidx.camera.core.impl.Config.a
    public Object d() {
        return this.f2890c;
    }

    @Override // androidx.camera.core.impl.Config.a
    public Class<T> e() {
        return this.f2889b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Config.a)) {
            return false;
        }
        Config.a aVar = (Config.a) obj;
        if (this.f2888a.equals(aVar.c()) && this.f2889b.equals(aVar.e())) {
            Object obj2 = this.f2890c;
            if (obj2 == null) {
                if (aVar.d() == null) {
                    return true;
                }
            } else if (obj2.equals(aVar.d())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = (((this.f2888a.hashCode() ^ 1000003) * 1000003) ^ this.f2889b.hashCode()) * 1000003;
        Object obj = this.f2890c;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        return hashCode2 ^ hashCode;
    }

    public String toString() {
        return "Option{id=" + this.f2888a + ", valueClass=" + this.f2889b + ", token=" + this.f2890c + "}";
    }
}
