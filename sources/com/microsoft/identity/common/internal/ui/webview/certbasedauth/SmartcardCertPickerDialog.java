package com.microsoft.identity.common.internal.ui.webview.certbasedauth;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.app.c;
import com.microsoft.identity.common.R;
import com.microsoft.identity.common.logging.Logger;
import java.security.cert.X509Certificate;
import java.util.List;
/* loaded from: classes4.dex */
public class SmartcardCertPickerDialog extends SmartcardDialog {
    private static final String TAG = "SmartcardCertPickerDialog";
    private final ICancelCbaCallback mCancelCbaCallback;
    private final List<ICertDetails> mCertList;
    private final PositiveButtonListener mPositiveButtonListener;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardCertPickerDialog$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ CertDetailsAdapter val$certAdapter;
        final /* synthetic */ String val$methodTag;

        /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardCertPickerDialog$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: classes4.dex */
        class DialogInterface$OnClickListenerC04371 implements DialogInterface.OnClickListener {
            DialogInterface$OnClickListenerC04371() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                SmartcardCertPickerDialog.this.mCancelCbaCallback.onCancel();
            }
        }

        /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardCertPickerDialog$1$2  reason: invalid class name */
        /* loaded from: classes4.dex */
        class AnonymousClass2 implements DialogInterface.OnClickListener {
            AnonymousClass2() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                ICertDetails iCertDetails = (ICertDetails) AnonymousClass1.this.val$certAdapter.getItem(((c) dialogInterface).d().getCheckedItemPosition());
                if (iCertDetails != null) {
                    SmartcardCertPickerDialog.this.mPositiveButtonListener.onClick(iCertDetails);
                    return;
                }
                SmartcardCertPickerDialog.this.mCancelCbaCallback.onCancel();
                Logger.error(AnonymousClass1.this.val$methodTag, "Could not retrieve info for selected certificate entry.", null);
            }
        }

        /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardCertPickerDialog$1$3  reason: invalid class name */
        /* loaded from: classes4.dex */
        class AnonymousClass3 implements AdapterView.OnItemClickListener {
            final /* synthetic */ ListView val$listView;

            AnonymousClass3(ListView listView) {
                this.val$listView = listView;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
                this.val$listView.setItemChecked(i10, true);
                AnonymousClass1.this.val$certAdapter.notifyDataSetChanged();
            }
        }

        /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardCertPickerDialog$1$4  reason: invalid class name */
        /* loaded from: classes4.dex */
        class AnonymousClass4 implements DialogInterface.OnCancelListener {
            AnonymousClass4() {
            }

            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                SmartcardCertPickerDialog.this.mCancelCbaCallback.onCancel();
            }
        }

        AnonymousClass1(CertDetailsAdapter certDetailsAdapter, String str) {
            this.val$certAdapter = certDetailsAdapter;
            this.val$methodTag = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            c a10 = new c.a(SmartcardCertPickerDialog.this.mActivity, R.style.CertAlertDialogTheme).t(R.string.smartcard_cert_dialog_title).r(this.val$certAdapter, 0, null).p(R.string.smartcard_cert_dialog_positive_button, new AnonymousClass2()).k(R.string.smartcard_cert_dialog_negative_button, new DialogInterface$OnClickListenerC04371()).a();
            ListView d10 = a10.d();
            d10.setOnItemClickListener(new AnonymousClass3(d10));
            a10.setCanceledOnTouchOutside(false);
            a10.setOnCancelListener(new AnonymousClass4());
            SmartcardCertPickerDialog.this.mDialog = a10;
        }
    }

    /* loaded from: classes4.dex */
    public static class CertDetailsAdapter extends ArrayAdapter<ICertDetails> {
        public CertDetailsAdapter(Context context, List<ICertDetails> list) {
            super(context, 0, list);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            boolean z10 = false;
            if (view == null) {
                view = LayoutInflater.from(getContext()).inflate(R.layout.certificate_row_layout, viewGroup, false);
            }
            X509Certificate certificate = ((ICertDetails) getItem(i10)).getCertificate();
            ((TextView) view.findViewById(R.id.subjectText)).setText(certificate.getSubjectDN().getName());
            ((TextView) view.findViewById(R.id.issuerText)).setText(certificate.getIssuerDN().getName());
            RadioButton radioButton = (RadioButton) view.findViewById(R.id.radioButton);
            if (i10 == ((ListView) viewGroup).getCheckedItemPosition()) {
                z10 = true;
            }
            radioButton.setChecked(z10);
            return view;
        }
    }

    /* loaded from: classes4.dex */
    public interface PositiveButtonListener {
        void onClick(ICertDetails iCertDetails);
    }

    public SmartcardCertPickerDialog(List<ICertDetails> list, PositiveButtonListener positiveButtonListener, ICancelCbaCallback iCancelCbaCallback, Activity activity) {
        super(activity);
        this.mCertList = list;
        this.mPositiveButtonListener = positiveButtonListener;
        this.mCancelCbaCallback = iCancelCbaCallback;
        createDialog();
    }

    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardDialog
    protected void createDialog() {
        this.mActivity.runOnUiThread(new AnonymousClass1(new CertDetailsAdapter(this.mActivity, this.mCertList), TAG + ":createDialog"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardDialog
    public void onUnexpectedUnplug() {
        this.mCancelCbaCallback.onCancel();
    }
}
