package m8;

import android.widget.CompoundButton;
import com.cv.lufick.pdfpreviewcompress.model.PDFShareSaveModel;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class g implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PDFShareSaveModel f48786a;

    public /* synthetic */ g(PDFShareSaveModel pDFShareSaveModel) {
        this.f48786a = pDFShareSaveModel;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        PDFShareSaveModel.b.r(this.f48786a, compoundButton, z10);
    }
}
