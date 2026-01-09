package com.vungle.ads.internal.model;

import com.box.androidsdk.content.models.BoxUser;
import com.ironsource.b9;
import com.vungle.ads.internal.model.e;
import com.vungle.ads.internal.model.f;
import com.vungle.ads.internal.model.j;
import gl.a2;
import gl.i0;
import gl.p1;
import gl.q1;
import gl.r0;
import kotlin.jvm.internal.r;
import kotlinx.serialization.UnknownFieldException;
/* compiled from: RtbToken.kt */
@cl.h
/* loaded from: classes5.dex */
public final class k {
    public static final b Companion = new b(null);
    private final f device;
    private final e.h ext;
    private final int ordinalView;
    private final j request;
    private final e.j user;

    /* compiled from: RtbToken.kt */
    /* loaded from: classes5.dex */
    public static final class a implements i0<k> {
        public static final a INSTANCE;
        public static final /* synthetic */ el.f descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            q1 q1Var = new q1("com.vungle.ads.internal.model.RtbToken", aVar, 5);
            q1Var.l(b9.h.G, false);
            q1Var.l(BoxUser.TYPE, true);
            q1Var.l("ext", true);
            q1Var.l(com.vungle.ads.internal.ui.b.REQUEST_KEY_EXTRA, true);
            q1Var.l("ordinal_view", false);
            descriptor = q1Var;
        }

        private a() {
        }

        @Override // gl.i0
        public cl.c<?>[] childSerializers() {
            return new cl.c[]{f.a.INSTANCE, dl.a.s(e.j.a.INSTANCE), dl.a.s(e.h.a.INSTANCE), dl.a.s(j.a.INSTANCE), r0.f43954a};
        }

        @Override // cl.b
        public k deserialize(fl.e decoder) {
            Object obj;
            int i10;
            Object obj2;
            Object obj3;
            int i11;
            Object obj4;
            r.g(decoder, "decoder");
            el.f descriptor2 = getDescriptor();
            fl.c c10 = decoder.c(descriptor2);
            if (c10.n()) {
                obj4 = c10.G(descriptor2, 0, f.a.INSTANCE, null);
                obj2 = c10.D(descriptor2, 1, e.j.a.INSTANCE, null);
                Object D = c10.D(descriptor2, 2, e.h.a.INSTANCE, null);
                obj3 = c10.D(descriptor2, 3, j.a.INSTANCE, null);
                i11 = c10.y(descriptor2, 4);
                obj = D;
                i10 = 31;
            } else {
                boolean z10 = true;
                int i12 = 0;
                Object obj5 = null;
                Object obj6 = null;
                obj = null;
                Object obj7 = null;
                int i13 = 0;
                while (z10) {
                    int E = c10.E(descriptor2);
                    if (E == -1) {
                        z10 = false;
                    } else if (E == 0) {
                        obj5 = c10.G(descriptor2, 0, f.a.INSTANCE, obj5);
                        i13 |= 1;
                    } else if (E == 1) {
                        obj6 = c10.D(descriptor2, 1, e.j.a.INSTANCE, obj6);
                        i13 |= 2;
                    } else if (E == 2) {
                        obj = c10.D(descriptor2, 2, e.h.a.INSTANCE, obj);
                        i13 |= 4;
                    } else if (E == 3) {
                        obj7 = c10.D(descriptor2, 3, j.a.INSTANCE, obj7);
                        i13 |= 8;
                    } else if (E != 4) {
                        throw new UnknownFieldException(E);
                    } else {
                        i12 = c10.y(descriptor2, 4);
                        i13 |= 16;
                    }
                }
                i10 = i13;
                obj2 = obj6;
                obj3 = obj7;
                i11 = i12;
                obj4 = obj5;
            }
            c10.b(descriptor2);
            return new k(i10, (f) obj4, (e.j) obj2, (e.h) obj, (j) obj3, i11, (a2) null);
        }

        @Override // cl.c, cl.i, cl.b
        public el.f getDescriptor() {
            return descriptor;
        }

        @Override // cl.i
        public void serialize(fl.f encoder, k value) {
            r.g(encoder, "encoder");
            r.g(value, "value");
            el.f descriptor2 = getDescriptor();
            fl.d c10 = encoder.c(descriptor2);
            k.write$Self(value, c10, descriptor2);
            c10.b(descriptor2);
        }

        @Override // gl.i0
        public cl.c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }
    }

    /* compiled from: RtbToken.kt */
    /* loaded from: classes5.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final cl.c<k> serializer() {
            return a.INSTANCE;
        }
    }

    public /* synthetic */ k(int i10, f fVar, e.j jVar, e.h hVar, j jVar2, int i11, a2 a2Var) {
        if (17 != (i10 & 17)) {
            p1.a(i10, 17, a.INSTANCE.getDescriptor());
        }
        this.device = fVar;
        if ((i10 & 2) == 0) {
            this.user = null;
        } else {
            this.user = jVar;
        }
        if ((i10 & 4) == 0) {
            this.ext = null;
        } else {
            this.ext = hVar;
        }
        if ((i10 & 8) == 0) {
            this.request = null;
        } else {
            this.request = jVar2;
        }
        this.ordinalView = i11;
    }

    public static /* synthetic */ k copy$default(k kVar, f fVar, e.j jVar, e.h hVar, j jVar2, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            fVar = kVar.device;
        }
        if ((i11 & 2) != 0) {
            jVar = kVar.user;
        }
        e.j jVar3 = jVar;
        if ((i11 & 4) != 0) {
            hVar = kVar.ext;
        }
        e.h hVar2 = hVar;
        if ((i11 & 8) != 0) {
            jVar2 = kVar.request;
        }
        j jVar4 = jVar2;
        if ((i11 & 16) != 0) {
            i10 = kVar.ordinalView;
        }
        return kVar.copy(fVar, jVar3, hVar2, jVar4, i10);
    }

    public static final void write$Self(k self, fl.d output, el.f serialDesc) {
        boolean z10;
        boolean z11;
        r.g(self, "self");
        r.g(output, "output");
        r.g(serialDesc, "serialDesc");
        boolean z12 = false;
        output.z(serialDesc, 0, f.a.INSTANCE, self.device);
        if (output.m(serialDesc, 1) || self.user != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            output.k(serialDesc, 1, e.j.a.INSTANCE, self.user);
        }
        if (output.m(serialDesc, 2) || self.ext != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            output.k(serialDesc, 2, e.h.a.INSTANCE, self.ext);
        }
        if (output.m(serialDesc, 3) || self.request != null) {
            z12 = true;
        }
        if (z12) {
            output.k(serialDesc, 3, j.a.INSTANCE, self.request);
        }
        output.i(serialDesc, 4, self.ordinalView);
    }

    public final f component1() {
        return this.device;
    }

    public final e.j component2() {
        return this.user;
    }

    public final e.h component3() {
        return this.ext;
    }

    public final j component4() {
        return this.request;
    }

    public final int component5() {
        return this.ordinalView;
    }

    public final k copy(f device, e.j jVar, e.h hVar, j jVar2, int i10) {
        r.g(device, "device");
        return new k(device, jVar, hVar, jVar2, i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (r.b(this.device, kVar.device) && r.b(this.user, kVar.user) && r.b(this.ext, kVar.ext) && r.b(this.request, kVar.request) && this.ordinalView == kVar.ordinalView) {
            return true;
        }
        return false;
    }

    public final f getDevice() {
        return this.device;
    }

    public final e.h getExt() {
        return this.ext;
    }

    public final int getOrdinalView() {
        return this.ordinalView;
    }

    public final j getRequest() {
        return this.request;
    }

    public final e.j getUser() {
        return this.user;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3 = this.device.hashCode() * 31;
        e.j jVar = this.user;
        int i10 = 0;
        if (jVar == null) {
            hashCode = 0;
        } else {
            hashCode = jVar.hashCode();
        }
        int i11 = (hashCode3 + hashCode) * 31;
        e.h hVar = this.ext;
        if (hVar == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = hVar.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        j jVar2 = this.request;
        if (jVar2 != null) {
            i10 = jVar2.hashCode();
        }
        return ((i12 + i10) * 31) + Integer.hashCode(this.ordinalView);
    }

    public String toString() {
        return "RtbToken(device=" + this.device + ", user=" + this.user + ", ext=" + this.ext + ", request=" + this.request + ", ordinalView=" + this.ordinalView + ')';
    }

    public k(f device, e.j jVar, e.h hVar, j jVar2, int i10) {
        r.g(device, "device");
        this.device = device;
        this.user = jVar;
        this.ext = hVar;
        this.request = jVar2;
        this.ordinalView = i10;
    }

    public /* synthetic */ k(f fVar, e.j jVar, e.h hVar, j jVar2, int i10, int i11, kotlin.jvm.internal.j jVar3) {
        this(fVar, (i11 & 2) != 0 ? null : jVar, (i11 & 4) != 0 ? null : hVar, (i11 & 8) != 0 ? null : jVar2, i10);
    }

    public static /* synthetic */ void getOrdinalView$annotations() {
    }
}
