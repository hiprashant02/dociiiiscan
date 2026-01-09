package g5;

import android.app.Activity;
import android.os.Bundle;
import com.cv.docscanner.R;
import o7.e;
/* compiled from: OcrLanguageDialogHelper.java */
/* loaded from: classes2.dex */
public class r7 {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OcrLanguageDialogHelper.java */
    /* loaded from: classes2.dex */
    public class a implements e.i {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ s7 f43406a;

        a(s7 s7Var) {
            this.f43406a = s7Var;
        }

        @Override // o7.e.i
        public void E() {
            s7 s7Var = this.f43406a;
            if (s7Var != null) {
                s7Var.onSuccess(com.cv.lufick.common.helper.c.d().f().j("CURRENT_OCR_LANGUAGE", "English"));
            }
        }
    }

    public static void a(androidx.appcompat.app.d dVar, s7 s7Var) {
        new e.f((Activity) dVar).x(R.string.available_language_list).p(true).y(true).u(true).w(new a(s7Var)).t(com.cv.docscanner.views.e0.class, new Bundle()).o().show(dVar.getSupportFragmentManager(), "tag");
    }
}
