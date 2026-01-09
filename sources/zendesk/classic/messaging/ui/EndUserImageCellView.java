package zendesk.classic.messaging.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import zendesk.classic.messaging.MessagingItem;
import zendesk.classic.messaging.R$dimen;
import zendesk.classic.messaging.R$id;
import zendesk.classic.messaging.R$layout;
/* loaded from: classes5.dex */
public class EndUserImageCellView extends LinearLayout implements c0<i> {

    /* renamed from: a  reason: collision with root package name */
    private ImageView f56358a;

    /* renamed from: b  reason: collision with root package name */
    private FileUploadProgressView f56359b;

    /* renamed from: c  reason: collision with root package name */
    private MessageStatusView f56360c;

    /* renamed from: d  reason: collision with root package name */
    private TextView f56361d;

    /* renamed from: e  reason: collision with root package name */
    private int f56362e;

    public EndUserImageCellView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    private void a() {
        setOrientation(1);
        setGravity(8388693);
        View.inflate(getContext(), R$layout.zui_view_end_user_image_cell_content, this);
        this.f56362e = getResources().getDimensionPixelSize(R$dimen.zui_cell_bubble_corner_radius);
    }

    private void b(i iVar) {
        e0.d(getContext());
        iVar.e();
        throw null;
    }

    @Override // zendesk.classic.messaging.ui.c0
    /* renamed from: c */
    public void update(i iVar) {
        b(iVar);
        if (iVar.d() == MessagingItem.Query.Status.PENDING) {
            this.f56359b.setVisibility(0);
        } else {
            this.f56359b.setVisibility(8);
        }
        this.f56360c.setStatus(iVar.d());
        e0.j(iVar, this.f56358a, getContext());
        e0.k(iVar, this.f56361d, getContext());
        e0.i(iVar, this);
        e0.l(iVar, this);
        iVar.c().b(this, this.f56360c);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f56358a = (ImageView) findViewById(R$id.zui_image_cell_image);
        this.f56359b = (FileUploadProgressView) findViewById(R$id.zui_cell_file_upload_progress);
        this.f56360c = (MessageStatusView) findViewById(R$id.zui_cell_status_view);
        this.f56361d = (TextView) findViewById(R$id.zui_cell_label_message);
    }
}
