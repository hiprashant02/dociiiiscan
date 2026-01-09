package g5;

import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;
import android.widget.CompoundButton;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.SettingsNativeActivity;
import com.cv.lufick.imagepicker.NewGalleryActivity;
import java.util.ArrayList;
/* compiled from: SystemGalleryHelper.java */
/* loaded from: classes2.dex */
public class ha {

    /* renamed from: a  reason: collision with root package name */
    public static String f43136a = "SYSTEM_GALLERY_DIALOG_SHOW";

    /* renamed from: b  reason: collision with root package name */
    public static String f43137b = "SYSTEM_GALLERY_DIALOG_COUNT";

    /* renamed from: c  reason: collision with root package name */
    public static String f43138c = "SETTING_SCROLL_PREFERENCES_KEY";

    public static int d() {
        return com.cv.lufick.common.helper.c.d().f().f(f43137b, 0);
    }

    public static ArrayList<Uri> e(Intent intent) {
        Uri data = intent.getData();
        ClipData clipData = intent.getClipData();
        ArrayList<Uri> arrayList = new ArrayList<>();
        if (data == null && clipData == null) {
            return arrayList;
        }
        if (data != null) {
            arrayList.add(data);
        }
        if (clipData != null) {
            for (int i10 = 0; i10 < clipData.getItemCount(); i10++) {
                arrayList.add(clipData.getItemAt(i10).getUri());
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void g(NewGalleryActivity newGalleryActivity, MaterialDialog materialDialog, DialogAction dialogAction) {
        materialDialog.dismiss();
        com.cv.lufick.common.helper.c.d().f().k(f43136a, materialDialog.s());
        Intent intent = new Intent(newGalleryActivity, SettingsNativeActivity.class);
        intent.putExtra(f43138c, "start_gallery_screen");
        newGalleryActivity.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h(NewGalleryActivity newGalleryActivity, CompoundButton compoundButton, boolean z10) {
        newGalleryActivity.f14993o.edit().putBoolean("KEY_NEVER_REMIND", z10).apply();
    }

    public static boolean i() {
        return com.cv.lufick.common.helper.c.d().f().d(f43136a, false);
    }

    public static void j(NewGalleryActivity newGalleryActivity) {
        if (d() >= 2) {
            com.cv.lufick.common.helper.c.d().f().l(f43137b, 0);
        }
        new MaterialDialog.e(newGalleryActivity).m(com.cv.lufick.common.helper.q3.e(R.string.you_can_enable_system_gallery_option_from_setting)).f(true).M(com.cv.lufick.common.helper.q3.e(R.string.continu)).K(new ea(newGalleryActivity)).F(com.cv.lufick.common.helper.q3.e(R.string.open_setting)).I(new fa(newGalleryActivity)).h(com.cv.lufick.common.helper.q3.e(R.string.never_remind), i(), new ga(newGalleryActivity)).P();
    }

    public static void k(NewGalleryActivity newGalleryActivity) {
        Intent intent = new Intent();
        intent.setType("image/*");
        intent.setAction("android.intent.action.OPEN_DOCUMENT");
        intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        newGalleryActivity.f15002x.a(intent);
    }
}
