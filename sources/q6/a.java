package q6;

import android.os.AsyncTask;
import android.util.Base64;
import com.cv.lufick.common.helper.u4;
import com.cv.lufick.common.helper.w4;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
/* compiled from: AM.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static final String f50945a = d();

    /* renamed from: b  reason: collision with root package name */
    private static boolean f50946b = false;

    /* compiled from: AM.java */
    /* renamed from: q6.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class AsyncTaskC0677a extends AsyncTask<Void, Void, Boolean> {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: a */
        public Boolean doInBackground(Void... voidArr) {
            try {
                new c(a.c("a3Jpc3Rlbi5pdGRldkBnbWFpbC5jb20="), a.c("aW5kaWFAOTk1OA==")).a(a.f50945a, com.cv.lufick.common.helper.c.d().getPackageName(), a.c("a3Jpc3Rlbi5pdGRldkBnbWFpbC5jb20="), a.c("c2hhc2hpQGN2aW5mb3RlY2guY29t") + SchemaConstants.SEPARATOR_COMMA + a.c("Z3Vsc2hhbnNpbmdoLmRldkBnbWFpbC5jb20="));
                return Boolean.TRUE;
            } catch (Exception e10) {
                o6.a.h(e10);
                return Boolean.FALSE;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: b */
        public void onPostExecute(Boolean bool) {
            if (bool != null && bool.booleanValue()) {
                com.cv.lufick.common.helper.c.d().f().k("IS_ES", false);
            }
        }
    }

    public static void a() {
        if (f50946b) {
            return;
        }
        f50946b = true;
        try {
            u4 f10 = com.cv.lufick.common.helper.c.d().f();
            if (w4.U0() && !w4.s(d(), com.cv.lufick.common.helper.c.d().getPackageName()) && f10.d("IS_ES", true)) {
                new AsyncTaskC0677a().execute(new Void[0]);
            }
        } catch (Throwable th2) {
            o6.a.h(th2);
        }
    }

    public static String c(String str) {
        try {
            return new String(Base64.decode(str, 2), "UTF-8");
        } catch (Exception e10) {
            o6.a.h(e10);
            return null;
        }
    }

    public static String d() {
        return c("Y29tLmN2LmRvY3NjYW5uZXI=");
    }
}
