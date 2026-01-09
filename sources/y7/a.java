package y7;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.PointF;
import androidx.appcompat.widget.AppCompatImageView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
/* compiled from: CImageView.java */
/* loaded from: classes2.dex */
public class a extends AppCompatImageView {
    public a(Context context) {
        super(context);
    }

    private PointF getCP() {
        return new PointF(getCX(), getCY());
    }

    public void c(float f10, float f11) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "x", f10 - (getSWidth() / 2.0f));
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, "y", f11 - (getSHeight() / 2.0f));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ofFloat, ofFloat2);
        animatorSet.start();
    }

    public float getCX() {
        return getX() + (getSWidth() / 2.0f);
    }

    public float getCY() {
        return getY() + (getSHeight() / 2.0f);
    }

    public float getSHeight() {
        int height;
        if (getHeight() == 0) {
            height = q3.d(R.dimen.polygonViewCircleWidth) + (q3.d(R.dimen.polygonViewBubblePadding) * 2);
        } else {
            height = getHeight();
        }
        return height;
    }

    public float getSWidth() {
        int width;
        if (getWidth() == 0) {
            width = q3.d(R.dimen.polygonViewCircleWidth) + (q3.d(R.dimen.polygonViewBubblePadding) * 2);
        } else {
            width = getWidth();
        }
        return width;
    }

    public void setCX(float f10) {
        super.setX(f10 - (getSWidth() / 2.0f));
    }

    public void setCY(float f10) {
        super.setY(f10 - (getSHeight() / 2.0f));
    }
}
