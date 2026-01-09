package zendesk.classic.messaging.ui;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import zendesk.classic.messaging.MessagingItem;
import zendesk.classic.messaging.R$attr;
import zendesk.classic.messaging.R$color;
import zendesk.classic.messaging.R$drawable;
import zendesk.commonui.UiUtils;
/* loaded from: classes5.dex */
public class MessageStatusView extends AppCompatImageView {

    /* renamed from: a  reason: collision with root package name */
    private int f56408a;

    /* renamed from: b  reason: collision with root package name */
    private int f56409b;

    /* renamed from: c  reason: collision with root package name */
    private int f56410c;

    /* loaded from: classes5.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f56411a;

        static {
            int[] iArr = new int[MessagingItem.Query.Status.values().length];
            f56411a = iArr;
            try {
                iArr[MessagingItem.Query.Status.FAILED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f56411a[MessagingItem.Query.Status.FAILED_NO_RETRY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f56411a[MessagingItem.Query.Status.DELIVERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f56411a[MessagingItem.Query.Status.PENDING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public MessageStatusView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        c();
    }

    private void c() {
        this.f56409b = UiUtils.c(R$attr.colorPrimary, getContext(), R$color.zui_color_primary);
        this.f56408a = UiUtils.a(R$color.zui_error_text_color, getContext());
        this.f56410c = UiUtils.a(R$color.zui_cell_pending_indicator_color, getContext());
    }

    public void setStatus(MessagingItem.Query.Status status) {
        int i10 = a.f56411a[status.ordinal()];
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                if (i10 != 4) {
                    setImageResource(0);
                    return;
                }
                androidx.core.widget.i.c(this, ColorStateList.valueOf(this.f56410c));
                setImageResource(R$drawable.zui_ic_status_pending);
                return;
            }
            androidx.core.widget.i.c(this, ColorStateList.valueOf(this.f56409b));
            setImageResource(R$drawable.zui_ic_status_sent);
            return;
        }
        androidx.core.widget.i.c(this, ColorStateList.valueOf(this.f56408a));
        setImageResource(R$drawable.zui_ic_status_fail);
    }
}
