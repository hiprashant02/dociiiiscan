package androidx.constraintlayout.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.view.View;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.microsoft.identity.client.internal.MsalUtils;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: Placeholder.java */
/* loaded from: classes.dex */
public class f extends View {

    /* renamed from: a  reason: collision with root package name */
    private int f4348a;

    /* renamed from: b  reason: collision with root package name */
    private View f4349b;

    /* renamed from: c  reason: collision with root package name */
    private int f4350c;

    public void a(ConstraintLayout constraintLayout) {
        if (this.f4349b == null) {
            return;
        }
        ConstraintLayout.b bVar = (ConstraintLayout.b) getLayoutParams();
        ConstraintLayout.b bVar2 = (ConstraintLayout.b) this.f4349b.getLayoutParams();
        bVar2.f4195v0.j1(0);
        ConstraintWidget.DimensionBehaviour A = bVar.f4195v0.A();
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.FIXED;
        if (A != dimensionBehaviour) {
            bVar.f4195v0.k1(bVar2.f4195v0.W());
        }
        if (bVar.f4195v0.T() != dimensionBehaviour) {
            bVar.f4195v0.L0(bVar2.f4195v0.x());
        }
        bVar2.f4195v0.j1(8);
    }

    public void b(ConstraintLayout constraintLayout) {
        if (this.f4348a == -1 && !isInEditMode()) {
            setVisibility(this.f4350c);
        }
        View findViewById = constraintLayout.findViewById(this.f4348a);
        this.f4349b = findViewById;
        if (findViewById != null) {
            ((ConstraintLayout.b) findViewById.getLayoutParams()).f4171j0 = true;
            this.f4349b.setVisibility(0);
            setVisibility(0);
        }
    }

    public View getContent() {
        return this.f4349b;
    }

    public int getEmptyVisibility() {
        return this.f4350c;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(Sdk$SDKError.Reason.STALE_CACHED_RESPONSE_VALUE, Sdk$SDKError.Reason.STALE_CACHED_RESPONSE_VALUE, Sdk$SDKError.Reason.STALE_CACHED_RESPONSE_VALUE);
            Paint paint = new Paint();
            paint.setARGB(LoaderCallbackInterface.INIT_FAILED, Sdk$SDKError.Reason.AD_NOT_LOADED_VALUE, Sdk$SDKError.Reason.AD_NOT_LOADED_VALUE, Sdk$SDKError.Reason.AD_NOT_LOADED_VALUE);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize(rect.height());
            int height = rect.height();
            int width = rect.width();
            paint.setTextAlign(Paint.Align.LEFT);
            paint.getTextBounds(MsalUtils.QUERY_STRING_SYMBOL, 0, 1, rect);
            canvas.drawText(MsalUtils.QUERY_STRING_SYMBOL, ((width / 2.0f) - (rect.width() / 2.0f)) - rect.left, ((height / 2.0f) + (rect.height() / 2.0f)) - rect.bottom, paint);
        }
    }

    public void setContentId(int i10) {
        View findViewById;
        if (this.f4348a == i10) {
            return;
        }
        View view = this.f4349b;
        if (view != null) {
            view.setVisibility(0);
            ((ConstraintLayout.b) this.f4349b.getLayoutParams()).f4171j0 = false;
            this.f4349b = null;
        }
        this.f4348a = i10;
        if (i10 != -1 && (findViewById = ((View) getParent()).findViewById(i10)) != null) {
            findViewById.setVisibility(8);
        }
    }

    public void setEmptyVisibility(int i10) {
        this.f4350c = i10;
    }
}
