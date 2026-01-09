package com.ironsource.mediationsdk.demandOnly;

import com.ironsource.m5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.r;
import yj.z;
/* loaded from: classes4.dex */
public interface a {

    /* renamed from: com.ironsource.mediationsdk.demandOnly.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static final class C0408a implements a {

        /* renamed from: a  reason: collision with root package name */
        private final List<m5> f25475a;

        public C0408a() {
            this(null, 1, null);
        }

        @Override // com.ironsource.mediationsdk.demandOnly.a
        public m5 a(String instanceName) {
            Object obj;
            r.g(instanceName, "instanceName");
            Iterator<T> it2 = this.f25475a.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it2.next();
                if (r.b(((m5) obj).c(), instanceName)) {
                    break;
                }
            }
            return (m5) obj;
        }

        @Override // com.ironsource.mediationsdk.demandOnly.a
        public String b() {
            Object K;
            if (this.f25475a.isEmpty()) {
                return "";
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append('1');
            K = z.K(this.f25475a);
            sb2.append(((m5) K).c());
            return sb2.toString();
        }

        @Override // com.ironsource.mediationsdk.demandOnly.a
        public m5 get(int i10) {
            if (i10 >= 0 && i10 < this.f25475a.size()) {
                return this.f25475a.get(i10);
            }
            return null;
        }

        @Override // com.ironsource.mediationsdk.demandOnly.a
        public boolean isEmpty() {
            return this.f25475a.isEmpty();
        }

        public C0408a(List<m5> waterfall) {
            r.g(waterfall, "waterfall");
            this.f25475a = waterfall;
        }

        @Override // com.ironsource.mediationsdk.demandOnly.a
        public List<m5> a() {
            return this.f25475a;
        }

        public /* synthetic */ C0408a(List list, int i10, kotlin.jvm.internal.j jVar) {
            this((i10 & 1) != 0 ? new ArrayList() : list);
        }
    }

    m5 a(String str);

    List<m5> a();

    String b();

    m5 get(int i10);

    boolean isEmpty();
}
