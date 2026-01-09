package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import com.cv.lufick.common.misc.ExportModeEnum;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.FieldEnum;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import u6.n;
/* compiled from: SurfaceListState.java */
/* loaded from: classes2.dex */
public class m extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d {
    public static final Parcelable.Creator<m> CREATOR = new d();
    @d.b(strategy = FieldEnum.LIST_INV_PROCESSOR)

    /* renamed from: a  reason: collision with root package name */
    List<e> f14708a;

    /* renamed from: b  reason: collision with root package name */
    e f14709b;

    /* renamed from: c  reason: collision with root package name */
    private Lock f14710c;

    /* renamed from: d  reason: collision with root package name */
    e f14711d;

    /* renamed from: e  reason: collision with root package name */
    volatile boolean f14712e;

    /* renamed from: f  reason: collision with root package name */
    private Bitmap f14713f;

    /* renamed from: g  reason: collision with root package name */
    private Throwable f14714g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SurfaceListState.java */
    /* loaded from: classes2.dex */
    public class a implements m2.d<Object, Object> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ x7.a f14715a;

        a(x7.a aVar) {
            this.f14715a = aVar;
        }

        @Override // m2.d
        public Object a(m2.e<Object> eVar) {
            this.f14715a.a();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SurfaceListState.java */
    /* loaded from: classes2.dex */
    public class b implements Callable<Object> {
        b() {
        }

        @Override // java.util.concurrent.Callable
        public Object call() {
            Thread.sleep(1000L);
            return null;
        }
    }

    /* compiled from: SurfaceListState.java */
    /* loaded from: classes2.dex */
    class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.d f14718a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ExportModeEnum f14719b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ x7.a f14720c;

        c(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.d dVar, ExportModeEnum exportModeEnum, x7.a aVar) {
            this.f14718a = dVar;
            this.f14719b = exportModeEnum;
            this.f14720c = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                m.this.f14713f = this.f14718a.A(this.f14719b);
            } catch (Throwable th2) {
                m.this.f14714g = th2;
            }
            this.f14720c.a();
        }
    }

    /* compiled from: SurfaceListState.java */
    /* loaded from: classes2.dex */
    class d implements Parcelable.Creator<m> {
        d() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public m createFromParcel(Parcel parcel) {
            return new m(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public m[] newArray(int i10) {
            return new m[i10];
        }
    }

    /* compiled from: SurfaceListState.java */
    /* loaded from: classes2.dex */
    public interface e extends Parcelable {
        boolean X0();

        Class<? extends n7.a> Z0();

        v7.b c0(Context context);

        v7.b getLayer();

        boolean hasNonDefaults();

        void onDestroy();

        boolean q();

        void s0(boolean z10);
    }

    public m() {
        super(u6.n.class);
        init();
    }

    public m A(e eVar) {
        if (this.f14709b == eVar) {
            B(null);
        }
        this.f14710c.lock();
        this.f14708a.remove(eVar);
        this.f14710c.unlock();
        getEventBus().p(new n.b());
        return this;
    }

    public m B(e eVar) {
        e eVar2 = this.f14709b;
        if (eVar2 != eVar) {
            if (eVar2 != null) {
                eVar2.s0(false);
            }
            this.f14709b = eVar;
            if (eVar != null) {
                eVar.s0(true);
            }
            getEventBus().p(new n.c());
        }
        return this;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        m mVar = (m) obj;
        try {
            this.f14710c.lock();
            return this.f14708a.equals(mVar.f14708a);
        } finally {
            this.f14710c.unlock();
        }
    }

    public m g(int i10, e eVar) {
        this.f14710c.lock();
        this.f14708a.add(i10, eVar);
        this.f14710c.unlock();
        getEventBus().p(new n.b());
        return this;
    }

    public m h(e eVar) {
        this.f14710c.lock();
        this.f14708a.add(eVar);
        this.f14710c.unlock();
        getEventBus().p(new n.b());
        return this;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public boolean hasNonDefaults() {
        for (e eVar : this.f14708a) {
            if (eVar.hasNonDefaults()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (super.hashCode() * 31) + this.f14708a.hashCode();
    }

    public m i(e eVar) {
        this.f14710c.lock();
        if (this.f14708a.lastIndexOf(eVar) != this.f14708a.size() - 1) {
            this.f14708a.remove(eVar);
            this.f14708a.add(eVar);
            this.f14710c.unlock();
            getEventBus().p(new n.b());
        } else {
            this.f14710c.unlock();
        }
        return this;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d
    public void init() {
        this.f14710c = new ReentrantLock();
        this.f14712e = false;
        this.f14713f = null;
        this.f14708a = new ArrayList();
    }

    public void j() {
        n nVar = (n) getStateModel(n.class);
        if (!nVar.M()) {
            x7.a aVar = new x7.a();
            m2.e.d(new b()).f(new a(aVar));
            aVar.b();
            if (!nVar.M()) {
                throw new RuntimeException("Open GL not init yet");
            }
        }
    }

    public int l(Class<? extends e> cls) {
        List<e> p10 = p();
        int i10 = -1;
        for (int i11 = 0; i11 < p10.size(); i11++) {
            if (p10.get(i11).getClass().getName().equals(cls.getName())) {
                i10 = i11;
            }
        }
        return i10;
    }

    public Bitmap m(ExportModeEnum exportModeEnum) {
        j();
        com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.d dVar = (com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.d) this.f14711d.getLayer();
        x7.a aVar = new x7.a();
        this.f14714g = null;
        dVar.a(new c(dVar, exportModeEnum, aVar));
        aVar.b();
        Throwable th2 = this.f14714g;
        if (th2 == null) {
            Bitmap bitmap = this.f14713f;
            this.f14713f = null;
            return bitmap;
        }
        throw th2;
    }

    public com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.d o() {
        j();
        return (com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.d) this.f14711d.getLayer();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.c
    public void onBind(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        boolean z10;
        super.onBind(bVar);
        if (bVar.f14757c) {
            return;
        }
        if (this.f14711d == null) {
            this.f14711d = new t7.e();
        }
        t7.a aVar = new t7.a();
        e eVar = (e) bVar.e(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.e.class);
        e eVar2 = (e) bVar.e(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.a.class);
        e eVar3 = (e) bVar.g(t7.c.class);
        e eVar4 = (e) bVar.g(t7.d.class);
        e eVar5 = (e) bVar.g(t7.g.class);
        e eVar6 = (e) bVar.g(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.d.class);
        List<e> p10 = p();
        if (p10.size() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        for (int i10 = 2; i10 < p10.size(); i10++) {
            e eVar7 = p10.get(i10);
            if (eVar7 instanceof w7.k) {
                p10.set(i10, ((w7.k) eVar7).a(bVar));
            }
        }
        if (l(this.f14711d.getClass()) == -1) {
            g(0, this.f14711d);
        } else {
            p10.set(0, this.f14711d);
        }
        if (l(t7.a.class) == -1) {
            g(1, aVar);
        }
        if (l(eVar2.getClass()) == -1) {
            h(eVar2);
        }
        if (l(eVar5.getClass()) == -1) {
            h(eVar5);
        }
        if (l(eVar3.getClass()) == -1) {
            h(eVar3);
        }
        if (l(eVar4.getClass()) == -1) {
            h(eVar4);
        }
        if (l(eVar.getClass()) == -1) {
            h(eVar);
        }
        if (l(eVar6.getClass()) == -1) {
            h(eVar6);
        }
        saveInitState();
        if (z10) {
            getEventBus().p(new n.b());
        }
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public void onDestroy() {
        if (this.f14708a != null) {
            for (int i10 = 0; i10 < this.f14708a.size(); i10++) {
                this.f14708a.get(i10).onDestroy();
            }
        }
        e eVar = this.f14709b;
        if (eVar != null) {
            eVar.onDestroy();
        }
        e eVar2 = this.f14711d;
        if (eVar2 != null) {
            eVar2.onDestroy();
        }
        this.f14713f = null;
        this.f14714g = null;
    }

    public List<e> p() {
        return this.f14708a;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        ArrayList arrayList = new ArrayList(this.f14708a.size());
        for (int i11 = 0; i11 < this.f14708a.size(); i11++) {
            e eVar = this.f14708a.get(i11);
            if (eVar.X0() && (eVar instanceof com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d)) {
                arrayList.add(new w7.k((com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d) eVar));
            } else {
                arrayList.add(eVar);
            }
        }
        parcel.writeList(arrayList);
        parcel.writeParcelable(this.f14709b, i10);
    }

    public e z() {
        return this.f14709b;
    }

    protected m(Parcel parcel) {
        super(parcel);
        init();
        ArrayList arrayList = new ArrayList();
        this.f14708a = arrayList;
        parcel.readList(arrayList, e.class.getClassLoader());
        this.f14709b = (e) parcel.readParcelable(e.class.getClassLoader());
    }
}
