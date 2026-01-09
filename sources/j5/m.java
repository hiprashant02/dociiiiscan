package j5;

import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.newocr.AFTER_OCR_ACTION;
import java.util.ArrayList;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class m implements MaterialDialog.k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s f46946a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ArrayList f46947b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ArrayList f46948c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ AFTER_OCR_ACTION f46949d;

    public /* synthetic */ m(s sVar, ArrayList arrayList, ArrayList arrayList2, AFTER_OCR_ACTION after_ocr_action) {
        this.f46946a = sVar;
        this.f46947b = arrayList;
        this.f46948c = arrayList2;
        this.f46949d = after_ocr_action;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.k
    public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
        this.f46946a.A(this.f46947b, this.f46948c, this.f46949d, materialDialog, dialogAction);
    }
}
