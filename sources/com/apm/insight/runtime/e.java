package com.apm.insight.runtime;

import com.apm.insight.entity.Header;
/* compiled from: ConfigPropGetter.java */
/* loaded from: classes.dex */
public class e {

    /* renamed from: b  reason: collision with root package name */
    private static final e f9221b = new e() { // from class: com.apm.insight.runtime.e.1

        /* renamed from: a  reason: collision with root package name */
        private Header f9223a = null;

        @Override // com.apm.insight.runtime.e
        public final Object b(String str) {
            if (this.f9223a == null) {
                this.f9223a = Header.b(com.apm.insight.e.g());
            }
            return this.f9223a.f().opt(str);
        }
    };

    /* renamed from: a  reason: collision with root package name */
    private e f9222a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e() {
        this(f9221b);
    }

    public Object a(String str) {
        e eVar = this.f9222a;
        if (eVar != null) {
            return eVar.a(str);
        }
        return null;
    }

    public Object b(String str) {
        e eVar = this.f9222a;
        if (eVar != null) {
            return eVar.b(str);
        }
        return null;
    }

    private e(e eVar) {
        this.f9222a = eVar;
    }
}
