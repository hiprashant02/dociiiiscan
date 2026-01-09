package m6;

import android.text.TextUtils;
import android.text.format.Formatter;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.x3;
import com.cv.lufick.common.helper.y0;
import com.cv.lufick.common.model.p;
import com.cv.lufick.common.model.q;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.io.File;
import java.util.ArrayList;
/* compiled from: BottomSheetUtils.java */
/* loaded from: classes2.dex */
public class e {
    public static dh.c e(hh.a aVar) {
        return new dh.c(com.cv.lufick.common.helper.c.d(), aVar).L(16).D(2).k(-65536);
    }

    public static void f(com.cv.lufick.common.model.e eVar, TextView textView) {
        m2.e.d(new c(eVar)).g(new d(textView), m2.e.f48664k);
    }

    public static String g(p pVar) {
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Formatter.formatFileSize(com.cv.lufick.common.helper.c.d(), pVar.Q().length()));
            if (!TextUtils.isEmpty(pVar.j())) {
                sb2.append(" | ");
                sb2.append(w4.N(pVar.j(), false));
            }
            return sb2.toString();
        } catch (Throwable th2) {
            o6.a.h(th2);
            return null;
        }
    }

    public static void h(q qVar, TextView textView) {
        m2.e.d(new a(qVar)).g(new b(textView), m2.e.f48664k);
    }

    public static dh.c i(hh.a aVar, int i10) {
        return new dh.c(com.cv.lufick.common.helper.c.d()).v(aVar).F(22).e(R.color.transparent).h(1).f(com.lufick.globalappsmodule.theme.b.f30230n).m(i10).D(10).L(40);
    }

    public static dh.c j(hh.a aVar, int i10) {
        return new dh.c(com.cv.lufick.common.helper.c.d()).v(aVar).F(22).e(i10).h(1).f(com.lufick.globalappsmodule.theme.b.f30230n).m(R.color.white).D(10).L(40);
    }

    public static dh.c k(hh.a aVar) {
        return new dh.c(com.cv.lufick.common.helper.c.d(), aVar).L(24).D(5).k(com.lufick.globalappsmodule.theme.b.f30219c);
    }

    public static dh.c l(hh.a aVar) {
        return new dh.c(com.cv.lufick.common.helper.c.d(), aVar).L(24).D(1).k(com.lufick.globalappsmodule.theme.b.f30222f);
    }

    public static /* synthetic */ String m(com.cv.lufick.common.model.e eVar) {
        String e10;
        try {
            n6.a aVar = new n6.a(eVar.i(), 0);
            n6.c a10 = new n6.c(eVar.i(), 0).a(true);
            ArrayList<com.cv.lufick.common.model.e> T0 = CVDatabaseHandler.c2().T0(aVar);
            ArrayList<q> t12 = CVDatabaseHandler.c2().t1(a10);
            StringBuilder sb2 = new StringBuilder();
            if (!T0.isEmpty()) {
                sb2.append(T0.size());
                sb2.append(TokenAuthenticationScheme.SCHEME_DELIMITER);
                if (T0.size() == 1) {
                    sb2.append(q3.e(R.string.folder));
                } else {
                    sb2.append(q3.e(R.string.folders));
                }
                if (!t12.isEmpty()) {
                    sb2.append("  |  ");
                }
            }
            if (!t12.isEmpty()) {
                sb2.append(t12.size());
                sb2.append(TokenAuthenticationScheme.SCHEME_DELIMITER);
                if (t12.size() == 1) {
                    e10 = q3.e(R.string.documents);
                } else {
                    e10 = q3.e(R.string.documents_multiple);
                }
                sb2.append(e10);
                sb2.append("  |  ");
            }
            if (!TextUtils.isEmpty(eVar.j())) {
                sb2.append(w4.N(eVar.j(), false));
            }
            return sb2.toString();
        } catch (Throwable th2) {
            throw o6.a.l(th2);
        }
    }

    public static /* synthetic */ Object n(TextView textView, m2.e eVar) {
        String str = (String) eVar.j();
        if (!eVar.m() && !TextUtils.isEmpty(str)) {
            if (textView != null && textView.isAttachedToWindow()) {
                textView.setText(str);
                return null;
            }
            return null;
        }
        o6.a.h(eVar.i());
        return null;
    }

    public static /* synthetic */ String o(q qVar) {
        long j10;
        String e10;
        String e11;
        try {
            String str = "";
            boolean z10 = true;
            long j11 = 0;
            if (y0.f(qVar)) {
                File h10 = qVar.h(com.cv.lufick.common.helper.c.d());
                if (h10 != null && h10.exists()) {
                    j11 = h10.length();
                }
                if (y0.g(qVar)) {
                    int l10 = qVar.l();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(l10);
                    sb2.append(TokenAuthenticationScheme.SCHEME_DELIMITER);
                    if (l10 > 1) {
                        e11 = q3.e(R.string.pages);
                    } else {
                        e11 = q3.e(R.string.page);
                    }
                    sb2.append(e11);
                    sb2.append(" | ");
                    str = sb2.toString();
                    z10 = false;
                }
                j10 = j11;
                j11 = 1;
            } else {
                ArrayList<p> u12 = CVDatabaseHandler.c2().u1(new com.cv.lufick.common.db.a(qVar.A(), Boolean.FALSE));
                String i10 = x3.i(com.cv.lufick.common.helper.c.d());
                File P = p.P(i10);
                File f10 = p.f(i10);
                j10 = 0;
                for (p pVar : u12) {
                    File R = pVar.R(P, f10);
                    if (R != null) {
                        j10 += R.length();
                    }
                    j11++;
                }
            }
            StringBuilder sb3 = new StringBuilder();
            if (z10) {
                sb3.append(j11);
                sb3.append(TokenAuthenticationScheme.SCHEME_DELIMITER);
                if (j11 > 1) {
                    e10 = q3.e(R.string.files);
                } else {
                    e10 = q3.e(R.string.file);
                }
                sb3.append(e10);
                sb3.append("  |  ");
            }
            if (!TextUtils.isEmpty(str.trim())) {
                sb3.append(str);
            }
            sb3.append(Formatter.formatFileSize(com.cv.lufick.common.helper.c.d(), j10));
            if (!TextUtils.isEmpty(qVar.j())) {
                sb3.append(" | ");
                sb3.append(w4.N(qVar.j(), false));
            }
            return sb3.toString();
        } catch (Throwable th2) {
            throw o6.a.l(th2);
        }
    }

    public static /* synthetic */ Object p(TextView textView, m2.e eVar) {
        String str = (String) eVar.j();
        if (!eVar.m() && !TextUtils.isEmpty(str)) {
            if (textView != null && textView.isAttachedToWindow()) {
                textView.setText(str);
                return null;
            }
            return null;
        }
        o6.a.h(eVar.i());
        return null;
    }
}
