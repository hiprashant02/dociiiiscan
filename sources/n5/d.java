package n5;

import android.app.Activity;
import android.text.TextUtils;
import androidx.biometric.BiometricPrompt;
import androidx.biometric.u;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.c3;
import com.cv.lufick.common.helper.m3;
import com.cv.lufick.common.helper.q2;
import com.cv.lufick.common.helper.q3;
import java.util.concurrent.Executor;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: BiometricManagerHelper.java */
/* loaded from: classes2.dex */
public class d {

    /* renamed from: a */
    private Executor f49069a;

    /* renamed from: b */
    private BiometricPrompt f49070b;

    /* renamed from: c */
    private BiometricPrompt.d f49071c;

    /* renamed from: d */
    androidx.appcompat.app.d f49072d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BiometricManagerHelper.java */
    /* loaded from: classes2.dex */
    public class a extends BiometricPrompt.a {

        /* renamed from: a */
        final /* synthetic */ b f49073a;

        /* renamed from: b */
        final /* synthetic */ q2 f49074b;

        /* renamed from: c */
        final /* synthetic */ c3 f49075c;

        a(b bVar, q2 q2Var, c3 c3Var) {
            d.this = r1;
            this.f49073a = bVar;
            this.f49074b = q2Var;
            this.f49075c = c3Var;
        }

        @Override // androidx.biometric.BiometricPrompt.a
        public void a(int i10, CharSequence charSequence) {
            super.a(i10, charSequence);
            if (this.f49073a != null && TextUtils.equals(q3.e(R.string.use_account_password), charSequence)) {
                this.f49073a.a();
            } else if (i10 == 7) {
                d dVar = d.this;
                dVar.k(dVar.f49072d, this.f49074b, this.f49075c);
            } else {
                o6.a.h(new Throwable(i10 + " : " + ((Object) charSequence)));
            }
        }

        @Override // androidx.biometric.BiometricPrompt.a
        public void b() {
            super.b();
        }

        @Override // androidx.biometric.BiometricPrompt.a
        public void c(BiometricPrompt.b bVar) {
            super.c(bVar);
            q2 q2Var = this.f49074b;
            if (q2Var != null) {
                m3.f13518a.put(Long.valueOf(q2Var.a()), Boolean.TRUE);
            }
            this.f49075c.a(true);
        }
    }

    /* compiled from: BiometricManagerHelper.java */
    /* loaded from: classes2.dex */
    public interface b {
        void a();
    }

    public d(androidx.appcompat.app.d dVar) {
        this.f49072d = dVar;
    }

    public static boolean e(Activity activity) {
        try {
            if (u.g(activity).a(LoaderCallbackInterface.INIT_FAILED) == 11) {
                return true;
            }
            return false;
        } catch (Exception e10) {
            o6.a.h(e10);
            return false;
        }
    }

    public static boolean f(Activity activity) {
        try {
            if (u.g(activity).a(LoaderCallbackInterface.INIT_FAILED) == 0) {
                return true;
            }
            return false;
        } catch (Exception e10) {
            o6.a.h(e10);
            return false;
        }
    }

    public void k(Activity activity, q2 q2Var, c3 c3Var) {
        new bb.b(activity).t(R.string.too_many_attempts).h(R.string.too_many_attempts_msg).q(q3.e(R.string.f11025ok), new n5.a(activity, q2Var, c3Var)).l(q3.e(R.string.cancel), new n5.b()).L(q3.e(R.string.forgot), new c(activity)).w();
    }

    public void j(q2 q2Var, c3 c3Var, b bVar) {
        String e10;
        String e11;
        Executor mainExecutor = androidx.core.content.b.getMainExecutor(this.f49072d);
        this.f49069a = mainExecutor;
        this.f49070b = new BiometricPrompt(this.f49072d, mainExecutor, new a(bVar, q2Var, c3Var));
        if (q2Var != null && !q2Var.e()) {
            e10 = q3.e(R.string.lock_doc_scanner);
            e11 = q3.e(R.string.use_fingerprint_to_lock);
        } else {
            e10 = q3.e(R.string.unlock_doc_scanner);
            e11 = q3.e(R.string.use_fingerprint_to_unlock);
        }
        BiometricPrompt.d a10 = new BiometricPrompt.d.a().d(e10).c(e11).b(q3.e(R.string.use_account_password)).a();
        this.f49071c = a10;
        this.f49070b.a(a10);
    }
}
