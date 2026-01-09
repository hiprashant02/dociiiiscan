package zendesk.support.request;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.graphics.Rect;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.b;
import com.squareup.picasso.Picasso;
import com.zendesk.sdk.R$color;
import com.zendesk.sdk.R$integer;
import com.zendesk.sdk.R$string;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import zendesk.belvedere.a;
import zendesk.support.request.CellType;
import zendesk.support.suas.Dispatcher;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class CellBindHelper {

    /* renamed from: af  reason: collision with root package name */
    private final ActionFactory f56716af;
    private final CellAttachmentLoadingUtil attachmentUtil;
    private final Context context;
    private final Dispatcher dispatcher;
    private final String today;
    private final String yesterday;

    /* renamed from: zendesk.support.request.CellBindHelper$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass1 implements View.OnClickListener {
        final /* synthetic */ StateRequestAttachment val$requestAttachment;

        AnonymousClass1(StateRequestAttachment stateRequestAttachment) {
            this.val$requestAttachment = stateRequestAttachment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CellBindHelper.this.openAttachment(view.getContext(), this.val$requestAttachment);
        }
    }

    /* renamed from: zendesk.support.request.CellBindHelper$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass2 implements View.OnClickListener {
        private final String toastMessage;

        AnonymousClass2() {
            this.toastMessage = CellBindHelper.this.context.getString(R$string.request_file_attachment_download_in_progress);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Toast.makeText(view.getContext(), this.toastMessage, 0).show();
        }
    }

    /* renamed from: zendesk.support.request.CellBindHelper$3  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass3 implements View.OnClickListener {
        final /* synthetic */ StateRequestAttachment val$requestAttachment;

        AnonymousClass3(StateRequestAttachment stateRequestAttachment) {
            this.val$requestAttachment = stateRequestAttachment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CellBindHelper.this.openAttachment(view.getContext(), this.val$requestAttachment);
        }
    }

    /* renamed from: zendesk.support.request.CellBindHelper$4  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass4 implements View.OnClickListener {
        final /* synthetic */ List val$messages;

        AnonymousClass4(List list) {
            this.val$messages = list;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CellBindHelper.this.dispatcher.dispatch(CellBindHelper.this.f56716af.showRetryDialog(this.val$messages));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CellBindHelper(Context context, Picasso picasso, ActionFactory actionFactory, Dispatcher dispatcher) {
        this.context = context;
        this.f56716af = actionFactory;
        this.dispatcher = dispatcher;
        this.attachmentUtil = new CellAttachmentLoadingUtil(picasso, context);
        this.today = context.getString(R$string.request_message_date_today);
        this.yesterday = context.getString(R$string.request_message_date_yesterday);
    }

    private boolean basicCellChecks(CellType.Base base, CellType.Base base2) {
        if (base == base2) {
            return true;
        }
        if (base.getPositionType() == base2.getPositionType() && base.getClass().isInstance(base2)) {
            return true;
        }
        return false;
    }

    private int getPixelForDp(int i10) {
        if (i10 != 0) {
            return this.context.getResources().getDimensionPixelOffset(i10);
        }
        return 0;
    }

    private boolean nullSafeEquals(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj != null && obj2 != null) {
            return obj.equals(obj2);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openAttachment(Context context, StateRequestAttachment stateRequestAttachment) {
        Intent f10 = a.c(context).f(stateRequestAttachment.getParsedLocalUri(), stateRequestAttachment.getMimeType());
        if (context.getPackageManager().queryIntentActivities(f10, 0).size() > 0) {
            context.startActivity(f10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void addOnClickListenerForFileAttachment(View view, StateRequestAttachment stateRequestAttachment) {
        if (stateRequestAttachment.isAvailableLocally()) {
            view.setAlpha(1.0f);
            view.setOnClickListener(new AnonymousClass1(stateRequestAttachment));
            return;
        }
        view.setAlpha(this.context.getResources().getInteger(R$integer.zs_request_file_attachment_downloading_cell_alpha) / 100.0f);
        view.setOnClickListener(new AnonymousClass2());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void addOnClickListenerForImageAttachment(View view, StateRequestAttachment stateRequestAttachment) {
        if (stateRequestAttachment.isAvailableLocally()) {
            view.setOnClickListener(new AnonymousClass3(stateRequestAttachment));
        } else {
            view.setOnClickListener(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean areAgentCellContentsTheSame(CellType.Agent agent, CellType.Base base) {
        boolean z10;
        boolean z11;
        if (!basicCellChecks(agent, base) || !(base instanceof CellType.Agent)) {
            return false;
        }
        CellType.Agent agent2 = (CellType.Agent) base;
        if (agent.getAgent().getId() == agent2.getAgent().getId()) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean equals = agent.getAgent().getName().equals(agent2.getAgent().getName());
        if (agent.isAgentNameVisible() == agent2.isAgentNameVisible()) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z10 || !equals || !z11) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean areAttachmentCellContentsTheSame(CellType.Attachment attachment, CellType.Base base) {
        if (!basicCellChecks(attachment, base) || !(base instanceof CellType.Attachment)) {
            return false;
        }
        StateRequestAttachment attachment2 = attachment.getAttachment();
        StateRequestAttachment attachment3 = ((CellType.Attachment) base).getAttachment();
        boolean nullSafeEquals = nullSafeEquals(attachment2.getLocalFile(), attachment3.getLocalFile());
        boolean nullSafeEquals2 = nullSafeEquals(attachment2.getLocalUri(), attachment3.getLocalUri());
        boolean nullSafeEquals3 = nullSafeEquals(attachment2.getUrl(), attachment3.getUrl());
        if (!nullSafeEquals || !nullSafeEquals2 || !nullSafeEquals3) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean areMessageContentsTheSame(CellType.Message message, CellType.Base base) {
        if (!basicCellChecks(message, base) || !(base instanceof CellType.Message)) {
            return false;
        }
        return message.getMessage().equals(((CellType.Message) base).getMessage());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean areStatefulCellContentsTheSame(CellType.Stateful stateful, CellType.Base base) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        if (!basicCellChecks(stateful, base) || !(base instanceof CellType.Stateful)) {
            return false;
        }
        CellType.Stateful stateful2 = (CellType.Stateful) base;
        if (stateful.isErrorShown() == stateful2.isErrorShown()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (stateful.isMarkedAsDelivered() == stateful2.isMarkedAsDelivered()) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (stateful.getErrorGroupMessages().size() == stateful2.getErrorGroupMessages().size()) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (stateful.isLastErrorCellOfBlock() == stateful2.isLastErrorCellOfBlock()) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (!z10 || !z11 || !z12 || !z13) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void bindAgentName(TextView textView, boolean z10, StateRequestUser stateRequestUser) {
        if (z10) {
            textView.setVisibility(0);
            textView.setText(stateRequestUser.getName());
            return;
        }
        textView.setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void bindAppInfo(ResolveInfo resolveInfo, TextView textView, ImageView imageView) {
        textView.setText(UtilsAttachment.getAppName(this.context, resolveInfo));
        imageView.setImageDrawable(UtilsAttachment.getAppIcon(this.context, resolveInfo));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void bindDate(TextView textView, Date date) {
        String format;
        if (UtilsDate.isToday(date)) {
            format = this.today;
        } else if (UtilsDate.isYesterday(date)) {
            format = this.yesterday;
        } else {
            format = new SimpleDateFormat("d MMMM yyyy", Locale.getDefault()).format(date);
        }
        textView.setText(format.toUpperCase(Locale.getDefault()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void bindImage(ImageView imageView, StateRequestAttachment stateRequestAttachment) {
        this.attachmentUtil.bindImage(imageView, stateRequestAttachment);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void bindStatusLabel(TextView textView, boolean z10, boolean z11) {
        int i10;
        int i11;
        int i12 = 0;
        if (z10) {
            i10 = R$color.zs_request_cell_label_color_error;
            i11 = R$string.request_messages_status_error;
        } else if (z11) {
            i10 = R$color.zs_request_cell_label_color;
            i11 = R$string.request_message_status_delivered;
        } else {
            i10 = -1;
            i12 = 4;
            i11 = -1;
        }
        if (i10 > 0) {
            textView.setTextColor(b.getColor(this.context, i10));
        }
        if (i11 > 0) {
            textView.setText(i11);
        }
        textView.clearAnimation();
        if (i12 == 0 && i12 != textView.getVisibility()) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(250L);
            alphaAnimation.setInterpolator(androidx.core.view.animation.a.a(0.0f, 0.0f, 0.2f, 1.0f));
            textView.startAnimation(alphaAnimation);
        }
        textView.setVisibility(i12);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int colorForError(boolean z10) {
        int i10;
        if (z10) {
            i10 = R$color.zs_request_user_background_color_error;
        } else {
            i10 = R$color.zs_request_user_background_color;
        }
        return b.getColor(this.context, i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int colorForErrorImage(boolean z10) {
        if (z10) {
            return b.getColor(this.context, R$color.zs_request_user_background_image_color_error);
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View.OnClickListener errorClickListener(boolean z10, List<StateMessage> list) {
        if (z10) {
            return new AnonymousClass4(list);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ResolveInfo getAppInfo(String str) {
        return UtilsAttachment.getAppInfoForFile(this.context, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Rect getInsets(int i10, int i11, int i12, int i13) {
        return new Rect(getPixelForDp(i10), getPixelForDp(i11), getPixelForDp(i12), getPixelForDp(i13));
    }
}
