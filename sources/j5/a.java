package j5;

import android.view.Menu;
import android.view.MenuItem;
import androidx.appcompat.widget.Toolbar;
import com.cv.docscanner.newocr.OcrActivity;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class a implements Toolbar.h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OcrActivity f46927a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Menu f46928b;

    public /* synthetic */ a(OcrActivity ocrActivity, Menu menu) {
        this.f46927a = ocrActivity;
        this.f46928b = menu;
    }

    @Override // androidx.appcompat.widget.Toolbar.h
    public final boolean onMenuItemClick(MenuItem menuItem) {
        boolean X;
        X = this.f46927a.X(this.f46928b, menuItem);
        return X;
    }
}
