package zendesk.support.request;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.material.R$id;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.a;
import com.zendesk.sdk.R$layout;
import java.util.List;
/* loaded from: classes5.dex */
class RetryDialog extends a {
    private BottomSheetBehavior<FrameLayout> bottomSheetBehavior;
    private Listener listener;
    private final List<StateMessage> message;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.request.RetryDialog$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass1 implements View.OnClickListener {
        AnonymousClass1() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (RetryDialog.this.listener != null) {
                RetryDialog.this.listener.onDeleteMessage(RetryDialog.this.message);
            }
            RetryDialog.this.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.request.RetryDialog$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass2 implements View.OnClickListener {
        AnonymousClass2() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (RetryDialog.this.listener != null) {
                RetryDialog.this.listener.onRetryMessage(RetryDialog.this.message);
            }
            RetryDialog.this.dismiss();
        }
    }

    /* loaded from: classes5.dex */
    interface Listener {
        void onDeleteMessage(List<StateMessage> list);

        void onRetryMessage(List<StateMessage> list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RetryDialog(Context context, List<StateMessage> list) {
        super(context);
        this.message = list;
        init();
    }

    private void init() {
        setContentView(R$layout.zs_request_dialog_retry);
        setCancelable(true);
        setCanceledOnTouchOutside(true);
        this.bottomSheetBehavior = initBottomSheet();
        initListener();
    }

    private BottomSheetBehavior<FrameLayout> initBottomSheet() {
        FrameLayout frameLayout = (FrameLayout) findViewById(R$id.design_bottom_sheet);
        if (frameLayout != null) {
            try {
                return BottomSheetBehavior.G(frameLayout);
            } catch (Exception unused) {
                return null;
            }
        }
        return null;
    }

    private void initListener() {
        View findViewById = findViewById(com.zendesk.sdk.R$id.request_dialog_retry_delete);
        View findViewById2 = findViewById(com.zendesk.sdk.R$id.request_dialog_retry_retry);
        if (findViewById2 != null && findViewById != null) {
            findViewById.setOnClickListener(new AnonymousClass1());
            findViewById2.setOnClickListener(new AnonymousClass2());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.material.bottomsheet.a, androidx.activity.g, android.app.Dialog
    public void onStart() {
        super.onStart();
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.bottomSheetBehavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.n0(3);
        }
    }

    public void setListener(Listener listener) {
        this.listener = listener;
    }
}
