package e7;

import android.os.Parcel;
import android.os.Parcelable;
import com.cv.lufick.common.helper.r2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import l7.e;
/* compiled from: DrawPositionHandler.java */
/* loaded from: classes2.dex */
public class b implements com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.a<c>, Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    public c f41915a;

    /* renamed from: b  reason: collision with root package name */
    private e7.a f41916b;

    /* renamed from: c  reason: collision with root package name */
    private d f41917c;

    /* compiled from: DrawPositionHandler.java */
    /* loaded from: classes2.dex */
    class a implements Parcelable.Creator<b> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public b[] newArray(int i10) {
            return new b[i10];
        }
    }

    /* compiled from: DrawPositionHandler.java */
    /* renamed from: e7.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface InterfaceC0516b {
        void a(b bVar);

        void e(b bVar, e7.a aVar);

        void j(b bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DrawPositionHandler.java */
    /* loaded from: classes2.dex */
    public static final class d extends e<InterfaceC0516b> {
        private d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void k(b bVar) {
            Iterator<InterfaceC0516b> it2 = iterator();
            while (it2.hasNext()) {
                it2.next().a(bVar);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void l(b bVar, e7.a aVar) {
            Iterator<InterfaceC0516b> it2 = iterator();
            while (it2.hasNext()) {
                it2.next().e(bVar, aVar);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void m(b bVar) {
            Iterator<InterfaceC0516b> it2 = iterator();
            while (it2.hasNext()) {
                it2.next().j(bVar);
            }
        }

        /* synthetic */ d(a aVar) {
            this();
        }
    }

    public b() {
        this.f41917c = new d(null);
        this.f41915a = new c();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void e(InterfaceC0516b interfaceC0516b) {
        this.f41917c.d(interfaceC0516b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        c cVar = this.f41915a;
        c cVar2 = ((b) obj).f41915a;
        if (cVar != null) {
            return cVar.equals(cVar2);
        }
        if (cVar2 == null) {
            return true;
        }
        return false;
    }

    public void f(float f10, float f11) {
        e7.a aVar = this.f41916b;
        if (aVar != null) {
            aVar.a(f10, f11);
            this.f41917c.m(this);
            return;
        }
        throw new IllegalStateException("call strtPntChnk, before");
    }

    public void g(float[] fArr) {
        f(fArr[0], fArr[1]);
    }

    public boolean h() {
        e7.a aVar = this.f41916b;
        if (aVar != null) {
            aVar.e();
            this.f41916b = null;
            return true;
        }
        return false;
    }

    public int hashCode() {
        c cVar = this.f41915a;
        if (cVar != null) {
            return cVar.hashCode();
        }
        return 0;
    }

    public c i() {
        return this.f41915a;
    }

    public void j(InterfaceC0516b interfaceC0516b) {
        this.f41917c.g(interfaceC0516b);
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.a
    /* renamed from: l */
    public c saveState() {
        return new c(this.f41915a);
    }

    public synchronized e7.a m(e7.c cVar) {
        if (h()) {
            r2.m("BRUSH", "");
        }
        this.f41916b = new e7.a(cVar);
        this.f41915a.a();
        this.f41915a.add(this.f41916b);
        this.f41915a.c();
        this.f41917c.l(this, this.f41916b);
        return this.f41916b;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.a
    /* renamed from: n */
    public void a(c cVar) {
        this.f41915a.b(cVar);
        this.f41917c.k(this);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeList(this.f41915a);
    }

    /* compiled from: DrawPositionHandler.java */
    /* loaded from: classes2.dex */
    public static class c extends ArrayList<e7.a> {

        /* renamed from: a  reason: collision with root package name */
        private final Lock f41918a;

        public c() {
            this.f41918a = new ReentrantLock();
        }

        public c a() {
            this.f41918a.lock();
            return this;
        }

        public void b(c cVar) {
            a();
            cVar.a();
            clear();
            addAll(cVar);
            c();
            cVar.c();
        }

        public c c() {
            this.f41918a.unlock();
            return this;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            c cVar = (c) obj;
            cVar.a();
            a();
            if (cVar == this) {
                cVar.c();
                c();
                return true;
            } else if (cVar.size() != size()) {
                cVar.c();
                c();
                return false;
            } else {
                for (int i10 = 0; i10 < size(); i10++) {
                    if (cVar.get(i10) != get(i10)) {
                        cVar.c();
                        c();
                        return false;
                    }
                }
                cVar.c();
                c();
                return true;
            }
        }

        public c(c cVar) {
            super(cVar.a());
            this.f41918a = new ReentrantLock();
            cVar.c();
        }
    }

    protected b(Parcel parcel) {
        this.f41917c = new d(null);
        c cVar = new c();
        this.f41915a = cVar;
        parcel.readList(cVar, e7.a.class.getClassLoader());
    }
}
