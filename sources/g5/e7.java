package g5;

import android.app.Activity;
import android.content.Intent;
import android.widget.TextView;
import com.cv.docscanner.activity.MoveDocumentsActivity;
import com.cv.lufick.common.app_enums.TRANSFER_TYPE;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.enums.DocumentCategoryEnum;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
/* compiled from: MoveCopyHelper.java */
/* loaded from: classes2.dex */
public class e7 {
    public static File a(String str, long j10, long j11) {
        File F = com.cv.lufick.common.helper.e0.F(j10, j11);
        com.cv.lufick.common.helper.j.f(new File(str), F);
        if (F.exists() && F.length() > 0) {
            return F;
        }
        throw new RuntimeException("Unable to copy file :" + F.getPath());
    }

    public static com.cv.lufick.common.model.q b(com.cv.lufick.common.model.q qVar, String str, long j10, String str2) {
        com.cv.lufick.common.model.q f10 = h6.a.f();
        f10.Y(com.cv.lufick.common.helper.w4.L0());
        f10.g0(str);
        f10.P(str2);
        f10.M(j10);
        f10.e0(0);
        f10.f0(com.cv.lufick.common.helper.w4.T());
        f10.U(0);
        if (qVar != null) {
            f10.Q(qVar.l());
            f10.R(qVar.m());
            f10.S(qVar.n());
            f10.d0(qVar.L());
        }
        CVDatabaseHandler.c2().f(f10);
        s6.a.b(f10);
        com.cv.lufick.common.model.q.A.add(Long.valueOf(f10.A()));
        return f10;
    }

    public static com.cv.lufick.common.model.p c(long j10, long j11, com.cv.lufick.common.model.p pVar) {
        com.cv.lufick.common.model.p d10 = h6.a.d();
        d10.j0(j11);
        d10.g0(j10);
        d10.n0(pVar.F());
        d10.p0(pVar.G());
        d10.w0(pVar.W());
        d10.Y(0);
        d10.m0(pVar.E());
        d10.v0(pVar.K());
        d10.b0(pVar.j());
        CVDatabaseHandler.c2().d(d10, 0);
        return d10;
    }

    public static void d(ArrayList<com.cv.lufick.common.model.e> arrayList) {
        Iterator<com.cv.lufick.common.model.e> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            it2.next().f13836n = true;
        }
    }

    public static void e(ArrayList<com.cv.lufick.common.model.q> arrayList, ia iaVar) {
        Iterator<com.cv.lufick.common.model.q> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            com.cv.lufick.common.model.q next = it2.next();
            if (iaVar.e().isEmpty()) {
                next.f13963p = true;
            } else if (iaVar.e().get(0).z() == next.A()) {
                next.f13963p = true;
            } else if (next.m() == DocumentCategoryEnum.FILE_DOCUMENT_CATEGORY) {
                next.f13963p = true;
            }
            next.f13964q = true;
        }
    }

    public static void f(ia iaVar, TextView textView) {
        int i10;
        if (iaVar.f43157a != null) {
            i10 = 1;
        } else if (!iaVar.f().isEmpty()) {
            i10 = iaVar.f().size();
        } else if (!iaVar.e().isEmpty()) {
            i10 = iaVar.e().size();
        } else {
            i10 = 0;
        }
        textView.setText(iaVar.f43163g.getButtonText() + " (" + i10 + ")");
    }

    public static void g(Activity activity, com.cv.lufick.common.model.e eVar) {
        Intent intent = new Intent(activity, MoveDocumentsActivity.class);
        ia iaVar = new ia();
        iaVar.f43163g = TRANSFER_TYPE.MOVE;
        iaVar.f43157a = eVar;
        intent.putExtra("TRANSFER_MODEL_KEY", iaVar);
        activity.startActivity(intent);
    }

    public static void h(Activity activity, ArrayList<com.cv.lufick.common.model.p> arrayList, com.cv.lufick.common.model.q qVar, TRANSFER_TYPE transfer_type) {
        if (qVar != null && qVar.A() != 0 && arrayList != null) {
            Intent intent = new Intent(activity, MoveDocumentsActivity.class);
            ia iaVar = new ia();
            iaVar.f43163g = transfer_type;
            ArrayList<Long> arrayList2 = new ArrayList<>();
            Iterator<com.cv.lufick.common.model.p> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Long.valueOf(it2.next().B()));
            }
            iaVar.g(arrayList2);
            iaVar.f43162f = qVar.A();
            intent.putExtra("TRANSFER_MODEL_KEY", iaVar);
            activity.startActivity(intent);
        }
    }

    public static void i(Activity activity, ArrayList<com.cv.lufick.common.model.q> arrayList, TRANSFER_TYPE transfer_type) {
        Intent intent = new Intent(activity, MoveDocumentsActivity.class);
        ia iaVar = new ia();
        iaVar.f43163g = transfer_type;
        ArrayList<Long> arrayList2 = new ArrayList<>();
        Iterator<com.cv.lufick.common.model.q> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Long.valueOf(it2.next().A()));
        }
        iaVar.h(arrayList2);
        intent.putExtra("TRANSFER_MODEL_KEY", iaVar);
        activity.startActivity(intent);
    }

    public static ArrayList<com.cv.lufick.common.model.p> j(com.cv.lufick.common.model.q qVar, ArrayList<com.cv.lufick.common.model.p> arrayList, TRANSFER_TYPE transfer_type) {
        ArrayList<com.cv.lufick.common.model.p> arrayList2 = new ArrayList<>();
        long j10 = 0;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            com.cv.lufick.common.model.p pVar = arrayList.get(i10);
            if (pVar.z() != qVar.A() || transfer_type == TRANSFER_TYPE.DUPLICATE) {
                long L0 = com.cv.lufick.common.helper.w4.L0();
                long z10 = pVar.z();
                File M = pVar.M();
                if (M.exists()) {
                    com.cv.lufick.common.helper.j.c(M, qVar.A(), L0);
                }
                File O = pVar.O();
                if (O.exists()) {
                    a(O.getPath(), qVar.A(), L0);
                }
                if (transfer_type == TRANSFER_TYPE.COPY) {
                    pVar.b0(com.cv.lufick.common.helper.w4.T());
                }
                arrayList2.add(c(qVar.A(), L0, pVar));
                if (transfer_type == TRANSFER_TYPE.MOVE) {
                    com.cv.lufick.common.helper.m0.e(pVar);
                    CVDatabaseHandler.c2().R2(pVar.B());
                }
                j10 = z10;
            }
        }
        if (j10 > 0 && transfer_type == TRANSFER_TYPE.MOVE) {
            CVDatabaseHandler.c2().b3(j10);
        }
        CVDatabaseHandler.c2().b3(qVar.A());
        return arrayList2;
    }
}
