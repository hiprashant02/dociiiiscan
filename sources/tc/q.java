package tc;

import com.google.firebase.firestore.core.DocumentViewChange;
import com.google.firebase.firestore.core.ViewSnapshot;
import java.util.ArrayList;
/* compiled from: LocalViewChanges.java */
/* loaded from: classes2.dex */
public final class q {

    /* renamed from: a  reason: collision with root package name */
    private final int f53031a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f53032b;

    /* renamed from: c  reason: collision with root package name */
    private final com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> f53033c;

    /* renamed from: d  reason: collision with root package name */
    private final com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> f53034d;

    /* compiled from: LocalViewChanges.java */
    /* loaded from: classes2.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f53035a;

        static {
            int[] iArr = new int[DocumentViewChange.Type.values().length];
            f53035a = iArr;
            try {
                iArr[DocumentViewChange.Type.ADDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f53035a[DocumentViewChange.Type.REMOVED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public q(int i10, boolean z10, com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> dVar, com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> dVar2) {
        this.f53031a = i10;
        this.f53032b = z10;
        this.f53033c = dVar;
        this.f53034d = dVar2;
    }

    public static q a(int i10, ViewSnapshot viewSnapshot) {
        com.google.firebase.database.collection.d dVar = new com.google.firebase.database.collection.d(new ArrayList(), com.google.firebase.firestore.model.k.a());
        com.google.firebase.database.collection.d dVar2 = new com.google.firebase.database.collection.d(new ArrayList(), com.google.firebase.firestore.model.k.a());
        for (DocumentViewChange documentViewChange : viewSnapshot.d()) {
            int i11 = a.f53035a[documentViewChange.c().ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    dVar2 = dVar2.c(documentViewChange.b().getKey());
                }
            } else {
                dVar = dVar.c(documentViewChange.b().getKey());
            }
        }
        return new q(i10, viewSnapshot.j(), dVar, dVar2);
    }

    public com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> b() {
        return this.f53033c;
    }

    public com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> c() {
        return this.f53034d;
    }

    public int d() {
        return this.f53031a;
    }

    public boolean e() {
        return this.f53032b;
    }
}
