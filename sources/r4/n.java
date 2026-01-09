package r4;

import com.cv.docscanner.activity.AppMainActivity;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.enums.DocumentCategoryEnum;
import java.util.ArrayList;
import java.util.List;
/* compiled from: BucketDataManager.java */
/* loaded from: classes.dex */
public class n {

    /* renamed from: a  reason: collision with root package name */
    public ug.a f51519a;

    /* renamed from: b  reason: collision with root package name */
    AppMainActivity f51520b;

    /* renamed from: c  reason: collision with root package name */
    public int f51521c = -1;

    public n(AppMainActivity appMainActivity) {
        this.f51520b = appMainActivity;
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x00f0, code lost:
        r0.add(r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.util.List<com.cv.lufick.common.model.q> c(java.util.List<com.cv.lufick.common.model.q> r9) {
        /*
            r8 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.cv.lufick.common.helper.c r1 = com.cv.lufick.common.helper.c.d()
            java.io.File r1 = com.cv.lufick.common.helper.x3.o(r1)
            java.util.Set<com.cv.docscanner.DocumentSubTypeEnum> r2 = h6.v.f44300d
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L4f
            java.util.Set<com.cv.lufick.common.enums.DocumentCategoryEnum> r2 = h6.v.f44301e
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L4f
            java.util.Iterator r9 = r9.iterator()
        L21:
            boolean r2 = r9.hasNext()
            if (r2 == 0) goto L4e
            java.lang.Object r2 = r9.next()
            com.cv.lufick.common.model.q r2 = (com.cv.lufick.common.model.q) r2
            boolean r3 = com.cv.lufick.common.helper.y0.f(r2)
            if (r3 == 0) goto L4a
            com.cv.lufick.common.helper.c r3 = com.cv.lufick.common.helper.c.d()
            java.io.File r3 = r2.i(r3, r1)
            boolean r4 = r2.L()
            if (r4 == 0) goto L4a
            if (r3 == 0) goto L21
            boolean r3 = r3.exists()
            if (r3 != 0) goto L4a
            goto L21
        L4a:
            r0.add(r2)
            goto L21
        L4e:
            return r0
        L4f:
            java.util.Iterator r9 = r9.iterator()
        L53:
            boolean r2 = r9.hasNext()
            if (r2 == 0) goto Lf5
            java.lang.Object r2 = r9.next()
            com.cv.lufick.common.model.q r2 = (com.cv.lufick.common.model.q) r2
            boolean r3 = com.cv.lufick.common.helper.y0.f(r2)
            if (r3 == 0) goto L7c
            com.cv.lufick.common.helper.c r3 = com.cv.lufick.common.helper.c.d()
            java.io.File r3 = r2.i(r3, r1)
            boolean r4 = r2.L()
            if (r4 == 0) goto L7c
            if (r3 == 0) goto L53
            boolean r3 = r3.exists()
            if (r3 != 0) goto L7c
            goto L53
        L7c:
            java.util.Set<com.cv.lufick.common.enums.DocumentCategoryEnum> r3 = h6.v.f44301e
            com.cv.lufick.common.enums.DocumentCategoryEnum r4 = com.cv.lufick.common.enums.DocumentCategoryEnum.ALL_DOCUMENT
            boolean r3 = r3.contains(r4)
            r4 = 1
            if (r3 == 0) goto L88
            goto Lee
        L88:
            java.util.Set<com.cv.lufick.common.enums.DocumentCategoryEnum> r3 = h6.v.f44301e
            com.cv.lufick.common.enums.DocumentCategoryEnum r5 = com.cv.lufick.common.enums.DocumentCategoryEnum.SCANNED_DOCUMENT_CATEGORY
            boolean r3 = r3.contains(r5)
            if (r3 == 0) goto L99
            com.cv.lufick.common.enums.DocumentCategoryEnum r3 = r2.m()
            if (r3 != r5) goto L99
            goto Lee
        L99:
            java.util.Set<com.cv.docscanner.DocumentSubTypeEnum> r3 = h6.v.f44300d
            java.util.Iterator r3 = r3.iterator()
        L9f:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto Led
            java.lang.Object r5 = r3.next()
            com.cv.docscanner.DocumentSubTypeEnum r5 = (com.cv.docscanner.DocumentSubTypeEnum) r5
            com.cv.docscanner.DocumentSubTypeEnum r6 = com.cv.docscanner.DocumentSubTypeEnum.DEFAULT
            if (r5 != r6) goto Lb0
            goto L9f
        Lb0:
            com.cv.docscanner.DocumentSubTypeEnum r6 = com.cv.docscanner.DocumentSubTypeEnum.DOC
            if (r5 != r6) goto Lc2
            com.cv.docscanner.DocumentSubTypeEnum r7 = r2.n()
            if (r7 == r6) goto Lee
            com.cv.docscanner.DocumentSubTypeEnum r6 = r2.n()
            com.cv.docscanner.DocumentSubTypeEnum r7 = com.cv.docscanner.DocumentSubTypeEnum.DOCX
            if (r6 == r7) goto Lee
        Lc2:
            com.cv.docscanner.DocumentSubTypeEnum r6 = com.cv.docscanner.DocumentSubTypeEnum.PPT
            if (r5 != r6) goto Ld4
            com.cv.docscanner.DocumentSubTypeEnum r7 = r2.n()
            if (r7 == r6) goto Lee
            com.cv.docscanner.DocumentSubTypeEnum r6 = r2.n()
            com.cv.docscanner.DocumentSubTypeEnum r7 = com.cv.docscanner.DocumentSubTypeEnum.PPTX
            if (r6 == r7) goto Lee
        Ld4:
            com.cv.docscanner.DocumentSubTypeEnum r6 = com.cv.docscanner.DocumentSubTypeEnum.XLS
            if (r5 != r6) goto Le6
            com.cv.docscanner.DocumentSubTypeEnum r7 = r2.n()
            if (r7 == r6) goto Lee
            com.cv.docscanner.DocumentSubTypeEnum r6 = r2.n()
            com.cv.docscanner.DocumentSubTypeEnum r7 = com.cv.docscanner.DocumentSubTypeEnum.XLSX
            if (r6 == r7) goto Lee
        Le6:
            com.cv.docscanner.DocumentSubTypeEnum r6 = r2.n()
            if (r6 != r5) goto L9f
            goto Lee
        Led:
            r4 = 0
        Lee:
            if (r4 == 0) goto L53
            r0.add(r2)
            goto L53
        Lf5:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: r4.n.c(java.util.List):java.util.List");
    }

    public static ArrayList<com.cv.lufick.common.model.e> e(List<com.mikepenz.fastadapter.items.a> list) {
        ArrayList<com.cv.lufick.common.model.e> arrayList = new ArrayList<>();
        for (com.mikepenz.fastadapter.items.a aVar : list) {
            if (aVar instanceof com.cv.lufick.common.model.e) {
                arrayList.add((com.cv.lufick.common.model.e) aVar);
            }
        }
        return arrayList;
    }

    public static ArrayList<com.cv.lufick.common.model.q> g(List<com.mikepenz.fastadapter.items.a> list, boolean z10) {
        ArrayList<com.cv.lufick.common.model.q> arrayList = new ArrayList<>();
        for (com.mikepenz.fastadapter.items.a aVar : list) {
            if (aVar instanceof com.cv.lufick.common.model.q) {
                if (z10) {
                    com.cv.lufick.common.model.q qVar = (com.cv.lufick.common.model.q) aVar;
                    if (com.cv.lufick.common.helper.y0.h(qVar)) {
                        arrayList.add(qVar);
                    }
                } else {
                    arrayList.add((com.cv.lufick.common.model.q) aVar);
                }
            }
        }
        return arrayList;
    }

    private void h(AppMainActivity appMainActivity, List<com.mikepenz.fastadapter.items.a> list) {
        ArrayList<com.cv.lufick.common.model.q> z12 = CVDatabaseHandler.c2().z1(new n6.c(-1L, -1));
        if (z12.size() > 0) {
            list.add(new com.cv.docscanner.common.h(appMainActivity, "Documents", z12.size(), false).withSelectable(false).withEnabled(false));
        }
        list.addAll(z12);
    }

    public static int i() {
        com.cv.lufick.common.helper.u4 f10 = com.cv.lufick.common.helper.c.d().f();
        if (f10 == null) {
            return 0;
        }
        return f10.e("SIZE_OF_ROOT_DOCUMENT_COUNT") + f10.e("SIZE_OF_ROOT_FOLDER_COUNT");
    }

    public boolean a() {
        if (this.f51520b.f11081h == 0) {
            return false;
        }
        return true;
    }

    public boolean b() {
        if (h6.v.f44301e.isEmpty()) {
            return true;
        }
        return h6.v.f44301e.contains(DocumentCategoryEnum.ALL_DOCUMENT);
    }

    public List<com.mikepenz.fastadapter.items.a> d(long j10) {
        List<com.mikepenz.fastadapter.items.a> arrayList = new ArrayList<>();
        int i10 = 0;
        n6.a aVar = new n6.a(j10, 0);
        n6.c a10 = new n6.c(j10, 0).a(false);
        int i11 = (j10 > 0L ? 1 : (j10 == 0L ? 0 : -1));
        if (i11 == 0) {
            this.f51520b.f11096w.a(arrayList);
            this.f51520b.f11095v.a(arrayList);
            if (this.f51520b.f11095v.c()) {
                long j11 = s6.a.f52285a.f13850a;
                if (j11 == 1) {
                    aVar.f49102a = 0L;
                    h(this.f51520b, arrayList);
                    r6.c.a(arrayList);
                    return arrayList;
                } else if (j11 == 2) {
                    aVar.f49102a = 0L;
                    g5.n5.a(this.f51520b, arrayList);
                    r6.c.a(arrayList);
                    return arrayList;
                } else {
                    aVar.f49102a = -1L;
                    a10 = new n6.c(-1L, -1);
                }
            }
        }
        ArrayList<com.cv.lufick.common.model.e> T0 = CVDatabaseHandler.c2().T0(aVar);
        if (!T0.isEmpty() && b()) {
            arrayList.add(new com.cv.docscanner.common.h(this.f51520b, "Folders", T0.size(), true).withSelectable(false).withEnabled(false));
            arrayList.addAll(T0);
        }
        List<com.cv.lufick.common.model.q> t12 = CVDatabaseHandler.c2().t1(a10);
        List<com.cv.lufick.common.model.q> c10 = c(t12);
        if (!c10.isEmpty()) {
            arrayList.add(new com.cv.docscanner.common.h(this.f51520b, "Documents", c10.size(), false).withSelectable(false).withEnabled(false));
            arrayList.addAll(c10);
        }
        if (com.cv.lufick.common.helper.c.d().f().d("recent_count_refresh", false)) {
            com.cv.lufick.common.helper.c.d().f().k("recent_count_refresh", false);
            this.f51520b.f11095v.d();
        }
        r6.c.a(arrayList);
        if (!com.cv.lufick.common.model.q.A.isEmpty()) {
            while (true) {
                if (i10 >= arrayList.size()) {
                    break;
                }
                com.mikepenz.fastadapter.items.a aVar2 = arrayList.get(i10);
                if ((aVar2 instanceof com.cv.lufick.common.model.q) && com.cv.lufick.common.model.q.A.contains(Long.valueOf(((com.cv.lufick.common.model.q) aVar2).A()))) {
                    this.f51521c = i10;
                    break;
                }
                i10++;
            }
        }
        if (i11 == 0) {
            com.cv.lufick.common.helper.c.d().f().l("SIZE_OF_ROOT_DOCUMENT_COUNT", T0.size());
            com.cv.lufick.common.helper.c.d().f().l("SIZE_OF_ROOT_FOLDER_COUNT", t12.size());
            return this.f51520b.f11095v.b(arrayList);
        }
        return arrayList;
    }

    public com.cv.lufick.common.model.e f() {
        return CVDatabaseHandler.c2().F1(this.f51520b.f11081h);
    }

    public void j() {
        com.cv.lufick.common.model.e F1 = CVDatabaseHandler.c2().F1(this.f51520b.f11081h);
        if (F1 != null) {
            this.f51520b.i0(F1.o(), false);
        }
    }
}
