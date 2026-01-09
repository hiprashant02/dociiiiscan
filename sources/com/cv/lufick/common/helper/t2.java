package com.cv.lufick.common.helper;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.lufick.common.db.LocalDatabase;
import com.cv.lufick.common.enums.UploadFormatEnum;
import com.cv.lufick.common.enums.UploadStatusEnum;
import java.util.ArrayList;
import java.util.List;
/* compiled from: ManualUploadHelper.java */
/* loaded from: classes2.dex */
public class t2 {
    public static UploadFormatEnum b(String str) {
        try {
            return UploadFormatEnum.valueOf(str);
        } catch (Exception e10) {
            o6.a.h(e10);
            return UploadFormatEnum.JPG;
        }
    }

    public static UploadStatusEnum c(String str) {
        try {
            return UploadStatusEnum.valueOf(str);
        } catch (Exception e10) {
            o6.a.h(e10);
            return UploadStatusEnum.WAITING;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean d(i iVar, List list, MaterialDialog materialDialog, View view, int i10, CharSequence charSequence) {
        materialDialog.dismiss();
        if (iVar != null) {
            iVar.a((UploadFormatEnum) list.get(i10));
            return true;
        }
        return true;
    }

    public static void e(String str, String str2, long j10, UploadFormatEnum uploadFormatEnum) {
        com.cv.lufick.common.model.t tVar = new com.cv.lufick.common.model.t();
        tVar.f13983a = w4.L0();
        tVar.f13987e = uploadFormatEnum;
        tVar.f13988f = String.valueOf(System.currentTimeMillis());
        tVar.f13989g = UploadStatusEnum.WAITING;
        tVar.f13985c = str;
        if (!TextUtils.isEmpty(str2)) {
            tVar.f13986d = str2;
        }
        tVar.f13984b = j10;
        LocalDatabase.I0().d(tVar);
    }

    public static void f(Activity activity, int i10, final i iVar) {
        final ArrayList arrayList = new ArrayList();
        arrayList.add(UploadFormatEnum.PDF);
        arrayList.add(UploadFormatEnum.JPG);
        new MaterialDialog.e(activity).S(R.string.select_upload_format).y(arrayList).C(i10, new MaterialDialog.j() { // from class: com.cv.lufick.common.helper.s2
            @Override // com.afollestad.materialdialogs.MaterialDialog.j
            public final boolean a(MaterialDialog materialDialog, View view, int i11, CharSequence charSequence) {
                boolean d10;
                d10 = t2.d(i.this, arrayList, materialDialog, view, i11, charSequence);
                return d10;
            }
        }).L(R.string.select).P();
    }
}
