package g5;

import android.content.DialogInterface;
import com.cv.lufick.common.helper.PDFOperation;
import java.util.ArrayList;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class z3 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r4 f43653a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PDFOperation f43654b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ArrayList f43655c;

    public /* synthetic */ z3(r4 r4Var, PDFOperation pDFOperation, ArrayList arrayList) {
        this.f43653a = r4Var;
        this.f43654b = pDFOperation;
        this.f43655c = arrayList;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f43653a.f0(this.f43654b, this.f43655c, dialogInterface, i10);
    }
}
