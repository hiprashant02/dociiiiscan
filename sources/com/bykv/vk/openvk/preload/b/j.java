package com.bykv.vk.openvk.preload.b;

import com.bykv.vk.openvk.preload.b.i;
import com.bykv.vk.openvk.preload.b.l;
import java.util.List;
/* compiled from: RetryBranchInterceptor.java */
/* loaded from: classes.dex */
public abstract class j<IN, OUT> extends l<IN, OUT> {

    /* renamed from: d  reason: collision with root package name */
    private String f10363d;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bykv.vk.openvk.preload.b.d
    public final Object a(b<OUT> bVar, IN in2) {
        new c(bVar);
        this.f10363d = a((j<IN, OUT>) in2);
        l.a aVar = a().get(this.f10363d);
        while (aVar != null) {
            List<h> list = aVar.f10366a;
            try {
                Object a10 = c.a(list, bVar.f10359a, this).a((b) in2);
                return !l.a(list) ? a10 : bVar.a((b<OUT>) a10);
            } catch (i.a e10) {
                Throwable cause = e10.getCause();
                new c(bVar);
                this.f10363d = a(in2, cause, this.f10363d);
                aVar = a().get(this.f10363d);
            } catch (Throwable th2) {
                new c(bVar);
                this.f10363d = a(in2, th2, this.f10363d);
                aVar = a().get(this.f10363d);
            }
        }
        throw new IllegalArgumentException("can not found branch，branch name is：" + this.f10363d);
    }

    protected abstract String a(IN in2);

    protected abstract String a(IN in2, Throwable th2, String str);
}
