package com.cv.lufick.common.helper;

import android.content.Context;
import com.cv.lufick.cloudsystem.sync.LocalBackupDBSync;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.exceptions.DSException;
import com.cv.lufick.qrgenratorpro.my_qr_db.MyQRData;
import com.cv.lufick.qrgenratorpro.my_qr_db.MyQRDbHandler;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;
/* compiled from: DBModelUtility.java */
/* loaded from: classes2.dex */
public class m0 {
    public static void a(long j10) {
        b(CVDatabaseHandler.c2().F1(j10));
    }

    public static void b(com.cv.lufick.common.model.e eVar) {
        com.cv.lufick.common.model.e eVar2;
        com.cv.lufick.common.model.q qVar;
        if (eVar != null && eVar.i() != 0) {
            r2.j("Bucket delete start.", 1);
            Stack stack = new Stack();
            stack.push(eVar);
            int i10 = 0;
            int i11 = 0;
            while (!stack.isEmpty()) {
                if (stack.lastElement() instanceof com.cv.lufick.common.model.e) {
                    long i12 = ((com.cv.lufick.common.model.e) stack.lastElement()).i();
                    ArrayList<com.cv.lufick.common.model.e> T0 = CVDatabaseHandler.c2().T0(new n6.a(i12, -1));
                    ArrayList<com.cv.lufick.common.model.q> t12 = CVDatabaseHandler.c2().t1(new n6.c(i12, -1).a(true));
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(T0);
                    arrayList.addAll(t12);
                    if (arrayList.size() > 0) {
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            stack.push(it2.next());
                        }
                    } else {
                        Object pop = stack.pop();
                        if (pop instanceof com.cv.lufick.common.model.e) {
                            CVDatabaseHandler.c2().s0(((com.cv.lufick.common.model.e) pop).i());
                            r2.j("Deleted bucket:" + eVar2.n(), 1);
                            i10++;
                        }
                    }
                } else {
                    Object pop2 = stack.pop();
                    if (pop2 instanceof com.cv.lufick.common.model.q) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add((com.cv.lufick.common.model.q) pop2);
                        c(c.d(), arrayList2);
                        r2.j("Deleted document:" + qVar.D(), 1);
                        i11++;
                    }
                }
            }
            r2.j("Bucket delete info: bucket:" + i10 + "|documents:" + i11, 1);
        }
    }

    public static void c(Context context, List<com.cv.lufick.common.model.q> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            com.cv.lufick.common.model.q qVar = list.get(i10);
            if (y0.h(qVar)) {
                d(CVDatabaseHandler.c2().u1(new com.cv.lufick.common.db.a(qVar.A(), com.cv.lufick.common.db.a.f13248h)));
                f(qVar.A());
            } else if (y0.f(qVar)) {
                File h10 = qVar.h(context);
                if (h10 != null && h10.exists()) {
                    h10.delete();
                }
                CVDatabaseHandler.c2().q0(qVar.A());
                LocalBackupDBSync.x(h10);
            }
        }
    }

    public static void d(List<com.cv.lufick.common.model.p> list) {
        if (list != null && list.size() != 0) {
            long z10 = list.get(0).z();
            for (com.cv.lufick.common.model.p pVar : list) {
                e(pVar);
            }
            if (z10 > 0) {
                if (CVDatabaseHandler.c2().u1(new com.cv.lufick.common.db.a(z10, com.cv.lufick.common.db.a.f13248h)).isEmpty()) {
                    CVDatabaseHandler.c2().q0(z10);
                } else {
                    CVDatabaseHandler.c2().b3(z10);
                }
            }
        }
    }

    public static void e(com.cv.lufick.common.model.p pVar) {
        File O = pVar.O();
        if (O.exists()) {
            O.delete();
        }
        File M = pVar.M();
        if (M.exists()) {
            M.delete();
        }
        CVDatabaseHandler.c2().c0(pVar);
        LocalBackupDBSync.x(M);
    }

    public static void f(long j10) {
        if (CVDatabaseHandler.c2().w1(new com.cv.lufick.common.db.a(j10, com.cv.lufick.common.db.a.f13248h)) == 0) {
            CVDatabaseHandler.c2().q0(j10);
            return;
        }
        throw new DSException("Deleting not empty document error.", true);
    }

    public static boolean g(MyQRData myQRData) {
        MyQRDbHandler.getInstance().deleteMyQR(myQRData.getQrNo());
        return new File(myQRData.getQrImagePath()).delete();
    }
}
