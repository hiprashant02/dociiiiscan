package r4;

import android.app.Activity;
import android.content.DialogInterface;
import com.cv.docscanner.activity.ImportExportSettings;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class r0 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Activity f51570a;

    public /* synthetic */ r0(Activity activity) {
        this.f51570a = activity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        ImportExportSettings.a.Z(this.f51570a, dialogInterface, i10);
    }
}
