package sg;
/* compiled from: IAdapterNotifier.java */
/* loaded from: classes2.dex */
public interface e {

    /* renamed from: a  reason: collision with root package name */
    public static final e f52482a = new a();

    /* renamed from: b  reason: collision with root package name */
    public static final e f52483b = new b();

    /* compiled from: IAdapterNotifier.java */
    /* loaded from: classes2.dex */
    static class a implements e {
        a() {
        }

        @Override // sg.e
        public boolean a(sg.b bVar, int i10, int i11, int i12) {
            if (i10 > i11) {
                if (i11 > 0) {
                    bVar.X(i12, i11);
                }
                bVar.Z(i12 + i11, i10 - i11);
                return false;
            } else if (i10 > 0) {
                bVar.X(i12, i10);
                if (i10 < i11) {
                    bVar.a0(i12 + i10, i11 - i10);
                    return false;
                }
                return false;
            } else if (i10 == 0) {
                bVar.a0(i12, i11);
                return false;
            } else {
                bVar.T();
                return false;
            }
        }
    }

    /* compiled from: IAdapterNotifier.java */
    /* loaded from: classes2.dex */
    static class b implements e {
        b() {
        }

        @Override // sg.e
        public boolean a(sg.b bVar, int i10, int i11, int i12) {
            if (i10 > i11) {
                if (i11 > 0) {
                    bVar.X(i12, i11);
                }
                bVar.Z(i12 + i11, i10 - i11);
                return false;
            } else if (i10 > 0 && i10 < i11) {
                bVar.X(i12, i10);
                bVar.a0(i12 + i10, i11 - i10);
                return false;
            } else if (i10 == 0) {
                bVar.a0(i12, i11);
                return false;
            } else {
                bVar.T();
                return false;
            }
        }
    }

    boolean a(sg.b bVar, int i10, int i11, int i12);
}
