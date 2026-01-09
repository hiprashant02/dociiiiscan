package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler;

import android.content.Context;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.j;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.l;
import java.util.HashMap;
import l7.i;
/* compiled from: StateHandler.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: b  reason: collision with root package name */
    private to.c f14756b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f14757c = false;

    /* renamed from: d  reason: collision with root package name */
    private s7.c f14758d = new s7.c();

    /* renamed from: a  reason: collision with root package name */
    private final HashMap<Class<? extends c>, c> f14755a = new HashMap<>();

    public b(to.c cVar) {
        this.f14756b = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private synchronized void a(c cVar) {
        if (this.f14755a.get(cVar.getClass()) == null) {
            this.f14755a.put(cVar.getClass(), cVar);
            cVar.onBind(this);
            if (cVar instanceof d) {
                ((d) cVar).saveInitState();
            }
        }
    }

    public static b b(Context context) {
        if (context instanceof a8.a) {
            return ((a8.a) context).w();
        }
        throw new RuntimeException("State Handler not found");
    }

    public static to.c d(Context context) {
        if (context instanceof a8.a) {
            return ((a8.a) context).s();
        }
        throw new RuntimeException("Event bus not found in context");
    }

    public to.c c() {
        return this.f14756b;
    }

    public <StateClass extends d> StateClass e(Class<StateClass> cls) {
        return (StateClass) g(cls);
    }

    public HashMap<Class<? extends c>, c> f() {
        return this.f14755a;
    }

    protected void finalize() {
        k();
    }

    public <StateClass extends c> StateClass g(Class<StateClass> cls) {
        if (cls == null) {
            return null;
        }
        StateClass stateclass = (StateClass) this.f14755a.get(cls);
        if (stateclass == null) {
            synchronized (this.f14755a) {
                stateclass = (StateClass) this.f14755a.get(cls);
            }
            if (stateclass == null) {
                try {
                    stateclass = cls.newInstance();
                    a(stateclass);
                } catch (Exception e10) {
                    o6.a.h(e10);
                    throw new RuntimeException(e10);
                }
            }
        }
        return stateclass;
    }

    public s7.c h() {
        this.f14758d.f(this);
        return this.f14758d;
    }

    public boolean i() {
        if (((l) e(l.class)).F() || !((j) g(j.class)).m(0)) {
            return false;
        }
        return true;
    }

    public void j(Object obj) {
        try {
            if (!c().k(obj)) {
                c().r(obj);
            }
        } catch (Exception unused) {
        }
    }

    public synchronized void k() {
        i.m();
    }

    public void l(Object obj) {
        try {
            if (c().k(obj)) {
                c().w(obj);
            }
        } catch (Exception unused) {
        }
    }
}
