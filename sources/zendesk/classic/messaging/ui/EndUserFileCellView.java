package zendesk.classic.messaging.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import zendesk.classic.messaging.R$attr;
import zendesk.classic.messaging.R$color;
import zendesk.classic.messaging.R$drawable;
import zendesk.classic.messaging.R$id;
import zendesk.classic.messaging.R$layout;
import zendesk.commonui.UiUtils;
/* loaded from: classes5.dex */
public class EndUserFileCellView extends LinearLayout implements c0<h> {

    /* renamed from: a  reason: collision with root package name */
    private LinearLayout f56350a;

    /* renamed from: b  reason: collision with root package name */
    private TextView f56351b;

    /* renamed from: c  reason: collision with root package name */
    private TextView f56352c;

    /* renamed from: d  reason: collision with root package name */
    private ImageView f56353d;

    /* renamed from: e  reason: collision with root package name */
    private FileUploadProgressView f56354e;

    /* renamed from: f  reason: collision with root package name */
    private MessageStatusView f56355f;

    /* renamed from: g  reason: collision with root package name */
    private TextView f56356g;

    /* renamed from: h  reason: collision with root package name */
    private Drawable f56357h;

    public EndUserFileCellView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    private void a() {
        setOrientation(1);
        setGravity(8388693);
        View.inflate(getContext(), R$layout.zui_view_end_user_file_cell_content, this);
    }

    @Override // zendesk.classic.messaging.ui.c0
    /* renamed from: b */
    public void update(h hVar) {
        e0.h(hVar, this.f56350a);
        e0.k(hVar, this.f56356g, getContext());
        e0.i(hVar, this);
        e0.l(hVar, this);
        this.f56355f.setStatus(hVar.d());
        hVar.e();
        throw null;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f56350a = (LinearLayout) findViewById(R$id.zui_cell_file_container);
        this.f56351b = (TextView) findViewById(R$id.zui_file_cell_name);
        this.f56352c = (TextView) findViewById(R$id.zui_cell_file_description);
        this.f56353d = (ImageView) findViewById(R$id.zui_cell_file_app_icon);
        this.f56354e = (FileUploadProgressView) findViewById(R$id.zui_cell_file_upload_progress);
        this.f56355f = (MessageStatusView) findViewById(R$id.zui_cell_status_view);
        this.f56356g = (TextView) findViewById(R$id.zui_cell_label_message);
        Drawable drawable = androidx.core.content.b.getDrawable(getContext(), R$drawable.zui_ic_insert_drive_file);
        this.f56357h = drawable;
        if (drawable != null) {
            UiUtils.b(UiUtils.c(R$attr.colorPrimary, getContext(), R$color.zui_color_primary), this.f56357h, this.f56353d);
        }
    }
}
