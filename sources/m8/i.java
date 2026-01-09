package m8;

import android.widget.CompoundButton;
import com.cv.lufick.pdfpreviewcompress.model.PDFShareSaveModel;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class i implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PDFShareSaveModel.b f48788a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PDFShareSaveModel f48789b;

    public /* synthetic */ i(PDFShareSaveModel.b bVar, PDFShareSaveModel pDFShareSaveModel) {
        this.f48788a = bVar;
        this.f48789b = pDFShareSaveModel;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        this.f48788a.t(this.f48789b, compoundButton, z10);
    }
}
