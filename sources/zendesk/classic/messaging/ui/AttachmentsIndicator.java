package zendesk.classic.messaging.ui;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import zendesk.classic.messaging.R$attr;
import zendesk.classic.messaging.R$color;
import zendesk.classic.messaging.R$dimen;
import zendesk.classic.messaging.R$id;
import zendesk.classic.messaging.R$layout;
import zendesk.classic.messaging.R$string;
import zendesk.commonui.UiUtils;
/* loaded from: classes5.dex */
public class AttachmentsIndicator extends FrameLayout {

    /* renamed from: g  reason: collision with root package name */
    private static final String f56337g = String.valueOf(9) + "+";

    /* renamed from: a  reason: collision with root package name */
    private ImageView f56338a;

    /* renamed from: b  reason: collision with root package name */
    private View f56339b;

    /* renamed from: c  reason: collision with root package name */
    private TextView f56340c;

    /* renamed from: d  reason: collision with root package name */
    private int f56341d;

    /* renamed from: e  reason: collision with root package name */
    private int f56342e;

    /* renamed from: f  reason: collision with root package name */
    private int f56343f;

    public AttachmentsIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        c(context);
    }

    static String b(Context context, int i10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(context.getString(R$string.zui_attachment_indicator_accessibility));
        sb2.append(". ");
        if (i10 == 0) {
            sb2.append(context.getString(R$string.zui_attachment_indicator_no_attachments_selected_accessibility));
        } else if (i10 == 1) {
            sb2.append(context.getString(R$string.zui_attachment_indicator_one_attachments_selected_accessibility));
        } else {
            sb2.append(context.getString(R$string.zui_attachment_indicator_n_attachments_selected_accessibility, Integer.valueOf(i10)));
        }
        return sb2.toString();
    }

    void a(boolean z10) {
        int i10;
        if (z10) {
            i10 = this.f56341d;
        } else {
            i10 = this.f56342e;
        }
        UiUtils.b(i10, this.f56338a.getDrawable(), this.f56338a);
    }

    void c(Context context) {
        View.inflate(context, R$layout.zui_view_attachments_indicator, this);
        if (isInEditMode()) {
            return;
        }
        this.f56338a = (ImageView) findViewById(R$id.attachments_indicator_icon);
        this.f56339b = findViewById(R$id.attachments_indicator_bottom_border);
        this.f56340c = (TextView) findViewById(R$id.attachments_indicator_counter);
        this.f56341d = UiUtils.c(R$attr.colorPrimary, context, R$color.zui_color_primary);
        this.f56342e = UiUtils.a(R$color.zui_attachment_indicator_color_inactive, context);
        ((GradientDrawable) ((LayerDrawable) this.f56340c.getBackground()).findDrawableByLayerId(R$id.inner_circle)).setColor(this.f56341d);
        setContentDescription(b(getContext(), this.f56343f));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d() {
        setCounterVisible(false);
        setAttachmentsCount(0);
        setBottomBorderVisible(false);
        a(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getAttachmentsCount() {
        return this.f56343f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setAttachmentsCount(int i10) {
        int i11;
        String valueOf;
        boolean z10;
        this.f56343f = i10;
        if (i10 > 9) {
            i11 = R$dimen.zui_attachment_indicator_counter_width_double_digit;
        } else {
            i11 = R$dimen.zui_attachment_indicator_counter_width_single_digit;
        }
        ViewGroup.LayoutParams layoutParams = this.f56340c.getLayoutParams();
        layoutParams.width = getResources().getDimensionPixelSize(i11);
        this.f56340c.setLayoutParams(layoutParams);
        TextView textView = this.f56340c;
        if (i10 > 9) {
            valueOf = f56337g;
        } else {
            valueOf = String.valueOf(i10);
        }
        textView.setText(valueOf);
        if (i10 > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        setCounterVisible(z10);
        setBottomBorderVisible(z10);
        a(z10);
        setContentDescription(b(getContext(), i10));
    }

    void setBottomBorderVisible(boolean z10) {
        int i10;
        View view = this.f56339b;
        if (z10) {
            i10 = 0;
        } else {
            i10 = 4;
        }
        view.setVisibility(i10);
    }

    void setCounterVisible(boolean z10) {
        int i10;
        TextView textView = this.f56340c;
        if (z10) {
            i10 = 0;
        } else {
            i10 = 4;
        }
        textView.setVisibility(i10);
    }
}
