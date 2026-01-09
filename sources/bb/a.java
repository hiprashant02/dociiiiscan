package bb;

import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
/* compiled from: InsetDialogOnTouchListener.java */
/* loaded from: classes3.dex */
public class a implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    private final Dialog f7619a;

    /* renamed from: b  reason: collision with root package name */
    private final int f7620b;

    /* renamed from: c  reason: collision with root package name */
    private final int f7621c;

    /* renamed from: d  reason: collision with root package name */
    private final int f7622d;

    public a(Dialog dialog, Rect rect) {
        this.f7619a = dialog;
        this.f7620b = rect.left;
        this.f7621c = rect.top;
        this.f7622d = ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        View findViewById = view.findViewById(16908290);
        int left = this.f7620b + findViewById.getLeft();
        int width = findViewById.getWidth() + left;
        int top = this.f7621c + findViewById.getTop();
        if (new RectF(left, top, width, findViewById.getHeight() + top).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            obtain.setAction(4);
        }
        if (Build.VERSION.SDK_INT < 28) {
            obtain.setAction(0);
            int i10 = this.f7622d;
            obtain.setLocation((-i10) - 1, (-i10) - 1);
        }
        view.performClick();
        return this.f7619a.onTouchEvent(obtain);
    }
}
