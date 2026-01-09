package g5;

import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.style.BulletSpan;
import com.box.androidsdk.content.models.BoxFolder;
import com.cv.docscanner.R;
import com.cv.lufick.common.db.LocalDatabase;
/* compiled from: MissingFilesHelper.java */
/* loaded from: classes2.dex */
public class d7 {

    /* renamed from: a  reason: collision with root package name */
    Activity f42974a;

    public d7(Activity activity) {
        this.f42974a = activity;
    }

    public static SpannableStringBuilder a(com.cv.lufick.common.model.q qVar, String[] strArr) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "⚠️ Oops—some files are missing.\n\n");
        spannableStringBuilder.append((CharSequence) "Possible causes:\n\n");
        for (String str : strArr) {
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) str).append((CharSequence) "\n");
            spannableStringBuilder.setSpan(new BulletSpan(16), length, spannableStringBuilder.length(), 33);
        }
        spannableStringBuilder.append((CharSequence) "\nDocument created date: ").append((CharSequence) com.cv.lufick.common.helper.w4.N(qVar.j(), false));
        return spannableStringBuilder;
    }

    public static String[] b(com.cv.lufick.cloudsystem.sync.m0 m0Var) {
        if (m0Var != null) {
            if (m0Var.f13143c) {
                return new String[]{"Download issue: It looks like the document synced(uploaded) from another device, but wasn't downloaded properly on this device. Please ensure it’s fully synced on this device. Retry sync process.", "Still stuck? Send us a screenshot and steps to reproduce the problem so we can help."};
            }
            return new String[]{"This document was synced from another device, but the file was not uploaded properly. Please ensure it’s fully synced on the other device."};
        }
        return new String[]{"This document was synced from another device, but the upload wasn’t completed successfully. Please try syncing again on that device and make sure the file is fully uploaded before syncing here.", "The document was imported/scanned incorrectly. You may delete it and try importing/scanning again.", "If none of the above apply, please report the issue to us with screenshots and steps to reproduce the problem."};
    }

    public void c(com.cv.lufick.common.model.q qVar) {
        LocalDatabase I0 = LocalDatabase.I0();
        new bb.b(this.f42974a).i(a(qVar, b(I0.X0(BoxFolder.TYPE, qVar.A() + "")))).p(R.string.close, null).w();
    }
}
