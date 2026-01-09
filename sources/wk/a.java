package wk;

import bk.i;
import bk.j;
import java.util.ArrayList;
import jk.p;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.channels.BufferOverflow;
import sk.g0;
import sk.h0;
import sk.j0;
import uk.m;
import uk.o;
import xj.e0;
import xj.q;
import yj.z;
/* compiled from: ChannelFlow.kt */
/* loaded from: classes5.dex */
public abstract class a<T> implements vk.d {

    /* renamed from: a  reason: collision with root package name */
    public final i f54361a;

    /* renamed from: b  reason: collision with root package name */
    public final int f54362b;

    /* renamed from: c  reason: collision with root package name */
    public final BufferOverflow f54363c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ChannelFlow.kt */
    @f(c = "kotlinx.coroutines.flow.internal.ChannelFlow$collect$2", f = "ChannelFlow.kt", l = {119}, m = "invokeSuspend")
    /* renamed from: wk.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static final class C0739a extends l implements p<g0, bk.e<? super e0>, Object> {

        /* renamed from: f  reason: collision with root package name */
        int f54364f;

        /* renamed from: g  reason: collision with root package name */
        private /* synthetic */ Object f54365g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ vk.e<T> f54366h;

        /* renamed from: i  reason: collision with root package name */
        final /* synthetic */ a<T> f54367i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C0739a(vk.e<? super T> eVar, a<T> aVar, bk.e<? super C0739a> eVar2) {
            super(2, eVar2);
            this.f54366h = eVar;
            this.f54367i = aVar;
        }

        @Override // jk.p
        /* renamed from: b */
        public final Object invoke(g0 g0Var, bk.e<? super e0> eVar) {
            return ((C0739a) create(g0Var, eVar)).invokeSuspend(e0.f54843a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final bk.e<e0> create(Object obj, bk.e<?> eVar) {
            C0739a c0739a = new C0739a(this.f54366h, this.f54367i, eVar);
            c0739a.f54365g = obj;
            return c0739a;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object f10;
            f10 = ck.c.f();
            int i10 = this.f54364f;
            if (i10 != 0) {
                if (i10 == 1) {
                    q.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                q.b(obj);
                vk.e<T> eVar = this.f54366h;
                uk.q<T> g10 = this.f54367i.g((g0) this.f54365g);
                this.f54364f = 1;
                if (vk.f.c(eVar, g10, this) == f10) {
                    return f10;
                }
            }
            return e0.f54843a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ChannelFlow.kt */
    @f(c = "kotlinx.coroutines.flow.internal.ChannelFlow$collectToFun$1", f = "ChannelFlow.kt", l = {56}, m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class b extends l implements p<o<? super T>, bk.e<? super e0>, Object> {

        /* renamed from: f  reason: collision with root package name */
        int f54368f;

        /* renamed from: g  reason: collision with root package name */
        /* synthetic */ Object f54369g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ a<T> f54370h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(a<T> aVar, bk.e<? super b> eVar) {
            super(2, eVar);
            this.f54370h = aVar;
        }

        @Override // jk.p
        /* renamed from: a */
        public final Object invoke(o<? super T> oVar, bk.e<? super e0> eVar) {
            return ((b) create(oVar, eVar)).invokeSuspend(e0.f54843a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final bk.e<e0> create(Object obj, bk.e<?> eVar) {
            b bVar = new b(this.f54370h, eVar);
            bVar.f54369g = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object f10;
            f10 = ck.c.f();
            int i10 = this.f54368f;
            if (i10 != 0) {
                if (i10 == 1) {
                    q.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                q.b(obj);
                a<T> aVar = this.f54370h;
                this.f54368f = 1;
                if (aVar.d((o) this.f54369g, this) == f10) {
                    return f10;
                }
            }
            return e0.f54843a;
        }
    }

    public a(i iVar, int i10, BufferOverflow bufferOverflow) {
        this.f54361a = iVar;
        this.f54362b = i10;
        this.f54363c = bufferOverflow;
    }

    static /* synthetic */ <T> Object c(a<T> aVar, vk.e<? super T> eVar, bk.e<? super e0> eVar2) {
        Object f10;
        Object b10 = h0.b(new C0739a(eVar, aVar, null), eVar2);
        f10 = ck.c.f();
        if (b10 == f10) {
            return b10;
        }
        return e0.f54843a;
    }

    @Override // vk.d
    public Object a(vk.e<? super T> eVar, bk.e<? super e0> eVar2) {
        return c(this, eVar, eVar2);
    }

    protected String b() {
        return null;
    }

    protected abstract Object d(o<? super T> oVar, bk.e<? super e0> eVar);

    public final p<o<? super T>, bk.e<? super e0>, Object> e() {
        return new b(this, null);
    }

    public final int f() {
        int i10 = this.f54362b;
        if (i10 == -3) {
            return -2;
        }
        return i10;
    }

    public uk.q<T> g(g0 g0Var) {
        return m.c(g0Var, this.f54361a, f(), this.f54363c, CoroutineStart.ATOMIC, null, e(), 16, null);
    }

    public String toString() {
        String S;
        ArrayList arrayList = new ArrayList(4);
        String b10 = b();
        if (b10 != null) {
            arrayList.add(b10);
        }
        if (this.f54361a != j.f7725a) {
            arrayList.add("context=" + this.f54361a);
        }
        if (this.f54362b != -3) {
            arrayList.add("capacity=" + this.f54362b);
        }
        if (this.f54363c != BufferOverflow.SUSPEND) {
            arrayList.add("onBufferOverflow=" + this.f54363c);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(j0.a(this));
        sb2.append('[');
        S = z.S(arrayList, ", ", null, null, 0, null, null, 62, null);
        sb2.append(S);
        sb2.append(']');
        return sb2.toString();
    }
}
