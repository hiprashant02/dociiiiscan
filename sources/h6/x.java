package h6;

import android.app.Activity;
import android.text.TextUtils;
import com.cv.lufick.common.helper.e0;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.y0;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
/* compiled from: ViewLayoutHelperNew.java */
/* loaded from: classes2.dex */
public class x {
    public static void a(IconicsImageView iconicsImageView, e eVar, com.cv.lufick.common.model.q qVar) {
        if (w4.c1()) {
            if (y0.f(qVar)) {
                if (qVar.J()) {
                    iconicsImageView.setVisibility(0);
                    iconicsImageView.setIcon(new dh.c(com.cv.lufick.common.helper.c.d()).v(CommunityMaterial.Icon.cmd_cloud_check).k(com.lufick.globalappsmodule.theme.b.f30219c));
                    return;
                } else if (qVar.L()) {
                    iconicsImageView.setVisibility(0);
                    iconicsImageView.setIcon(new dh.c(com.cv.lufick.common.helper.c.d()).v(CommunityMaterial.Icon.cmd_cloud_alert).k(-65536));
                    return;
                } else {
                    iconicsImageView.setVisibility(8);
                    return;
                }
            } else if (eVar.f44233e >= eVar.f44230b) {
                iconicsImageView.setVisibility(0);
                iconicsImageView.setIcon(new dh.c(com.cv.lufick.common.helper.c.d()).v(CommunityMaterial.Icon.cmd_cloud_check).k(com.lufick.globalappsmodule.theme.b.f30219c));
                return;
            } else {
                iconicsImageView.setVisibility(8);
                return;
            }
        }
        iconicsImageView.setVisibility(8);
    }

    public static void b(IconicsImageView iconicsImageView, int i10) {
        Activity l10 = e0.l(iconicsImageView);
        if (l10 != null && l10.getClass().getName().equals(com.cv.lufick.common.helper.c.f13332i.getName())) {
            iconicsImageView.setVisibility(8);
        } else if (i10 == 1) {
            iconicsImageView.setVisibility(0);
            iconicsImageView.setIcon(new dh.c(com.cv.lufick.common.helper.c.d()).v(CommunityMaterial.Icon2.cmd_heart).k(com.lufick.globalappsmodule.theme.b.f30219c));
        } else {
            iconicsImageView.setVisibility(8);
        }
    }

    public static void c(IconicsImageView iconicsImageView, String str) {
        if (!TextUtils.isEmpty(str)) {
            iconicsImageView.setVisibility(0);
            iconicsImageView.setIcon(new dh.c(com.cv.lufick.common.helper.c.d()).v(CommunityMaterial.Icon2.cmd_file_document_outline).k(com.lufick.globalappsmodule.theme.b.f30219c).D(1));
            return;
        }
        iconicsImageView.setVisibility(8);
    }

    public static void d(IconicsImageView iconicsImageView, int i10) {
        if (i10 == 1) {
            if (w4.c1()) {
                iconicsImageView.setVisibility(0);
                iconicsImageView.setIcon(new dh.c(com.cv.lufick.common.helper.c.d()).v(CommunityMaterial.Icon.cmd_cloud_check).k(com.lufick.globalappsmodule.theme.b.f30219c));
                return;
            }
            iconicsImageView.setVisibility(8);
            return;
        }
        iconicsImageView.setVisibility(8);
    }
}
