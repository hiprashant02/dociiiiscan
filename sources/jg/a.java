package jg;

import com.microsoft.graph.serializer.e;
import com.microsoft.graph.serializer.g0;
import com.microsoft.identity.common.internal.ui.webview.ProcessUtil;
import java.util.Objects;
import kg.h;
import kg.k;
import okhttp3.Call;
/* compiled from: BaseClient.java */
/* loaded from: classes4.dex */
public class a<nativeRequestType> implements c<nativeRequestType> {

    /* renamed from: a  reason: collision with root package name */
    private String f47150a;

    /* renamed from: b  reason: collision with root package name */
    private k<nativeRequestType> f47151b;

    /* renamed from: c  reason: collision with root package name */
    private ng.b f47152c;

    /* renamed from: d  reason: collision with root package name */
    private g0 f47153d;

    /* compiled from: BaseClient.java */
    /* renamed from: jg.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static class C0598a<httpClientType, nativeRequestType> {

        /* renamed from: a  reason: collision with root package name */
        private g0 f47154a;

        /* renamed from: b  reason: collision with root package name */
        private k<nativeRequestType> f47155b;

        /* renamed from: c  reason: collision with root package name */
        private ng.b f47156c;

        /* renamed from: d  reason: collision with root package name */
        private httpClientType f47157d;

        /* renamed from: e  reason: collision with root package name */
        private ig.b f47158e;

        private ig.b c() {
            ig.b bVar = this.f47158e;
            if (bVar != null) {
                return bVar;
            }
            throw new NullPointerException(ProcessUtil.AuthServiceProcess);
        }

        private httpClientType d() {
            httpClientType httpclienttype = this.f47157d;
            if (httpclienttype == null) {
                return (httpClientType) lg.c.a(c());
            }
            return httpclienttype;
        }

        private k<nativeRequestType> e() {
            k<nativeRequestType> kVar = this.f47155b;
            if (kVar == null) {
                return new h(g(), f(), (Call.Factory) d());
            }
            return kVar;
        }

        private ng.b f() {
            ng.b bVar = this.f47156c;
            if (bVar == null) {
                return new ng.a();
            }
            return bVar;
        }

        private g0 g() {
            g0 g0Var = this.f47154a;
            if (g0Var == null) {
                return new e(f());
            }
            return g0Var;
        }

        public C0598a<httpClientType, nativeRequestType> a(ig.b bVar) {
            Objects.requireNonNull(bVar, "parameter auth cannot be null");
            this.f47158e = bVar;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public <ClientType extends a<nativeRequestType>> ClientType b(ClientType clienttype) {
            Objects.requireNonNull(clienttype, "The instance cannot be null");
            clienttype.c(e());
            clienttype.d(f());
            clienttype.e(g());
            return clienttype;
        }
    }

    public String b() {
        if (this.f47150a == null) {
            this.f47150a = "https://graph.microsoft.com/v1.0";
        }
        return this.f47150a;
    }

    protected void c(k<nativeRequestType> kVar) {
        Objects.requireNonNull(kVar, "parameter httpProvider cannot be null");
        this.f47151b = kVar;
    }

    protected void d(ng.b bVar) {
        Objects.requireNonNull(bVar, "parameter logger cannot be null");
        this.f47152c = bVar;
    }

    public void e(g0 g0Var) {
        Objects.requireNonNull(g0Var, "parameter serializer cannot be null");
        this.f47153d = g0Var;
    }

    public void f(String str) {
        Objects.requireNonNull(str, "value parameter cannot be null");
        this.f47150a = str;
    }

    @Override // jg.c
    public k<nativeRequestType> getHttpProvider() {
        return this.f47151b;
    }
}
