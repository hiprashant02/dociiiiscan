package com.cv.lufick.qrgenratorpro.create_qr_activity;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.g;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.qrgeneratorpro.util.QRTypes;
import com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type.CreateBhimUpiQRCodeLayout;
import com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type.CreateCalenderQRCodeLayout;
import com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type.CreateContactQRCodeLayout;
import com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type.CreateEmailQRCodeLayout;
import com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type.CreateFacebookQRCodeLayout;
import com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type.CreateGeoLocationQRCodeLayout;
import com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type.CreateGooglePayQRCodeLayout;
import com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type.CreateInstagramQRCodeLayout;
import com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type.CreateLinkedInQRCodeLayout;
import com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type.CreatePhonePeQRCodeLayout;
import com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type.CreatePhoneQRCodeLayout;
import com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type.CreateSMSQRCodeLayout;
import com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type.CreateTextQRCodeLayout;
import com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type.CreateTwitterQRCodeLayout;
import com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type.CreateWebsiteQRCodeLayout;
import com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type.CreateWhatsappQRCodeLayout;
import com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type.CreateWifiQRCodeLayout;
import com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type.CreateYoutubeQRCodeLayout;
import com.cv.lufick.qrgenratorpro.edit_qr_activity.EditQRActivity;
import com.cv.lufick.qrgenratorpro.my_qr_db.QRContract;
import com.cv.lufick.qrgenratorpro.util.QRUtils;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes2.dex */
public class CreateQRActivity extends com.cv.lufick.common.activity.b implements CreateBtnVisible {
    private static final String SELECTED_INDEX = "selectedIndex";
    ImageView btnBack;
    Button createBtn;
    LinearLayout createLinearLayout;
    ug.a<QRTypeItem> fastItemAdapter;
    LinearLayout linearLayoutRoot;
    String qrData;
    QRGeneratorLayout qrGeneratorLayout;
    FrameLayout qrInformationFrameLayout;
    RecyclerView recyclerView;
    int selectedIndex = 0;

    /* renamed from: com.cv.lufick.qrgenratorpro.create_qr_activity.CreateQRActivity$1 */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$cv$lufick$qrgeneratorpro$util$QRTypes;

        static {
            int[] iArr = new int[QRTypes.values().length];
            $SwitchMap$com$cv$lufick$qrgeneratorpro$util$QRTypes = iArr;
            try {
                iArr[QRTypes.TEXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$cv$lufick$qrgeneratorpro$util$QRTypes[QRTypes.EMAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$cv$lufick$qrgeneratorpro$util$QRTypes[QRTypes.WIFI.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$cv$lufick$qrgeneratorpro$util$QRTypes[QRTypes.PHONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$cv$lufick$qrgeneratorpro$util$QRTypes[QRTypes.CONTACT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$cv$lufick$qrgeneratorpro$util$QRTypes[QRTypes.FACEBOOK.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$cv$lufick$qrgeneratorpro$util$QRTypes[QRTypes.TWITTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$cv$lufick$qrgeneratorpro$util$QRTypes[QRTypes.WHATSAPP.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$cv$lufick$qrgeneratorpro$util$QRTypes[QRTypes.SMS.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$cv$lufick$qrgeneratorpro$util$QRTypes[QRTypes.INSTAGRAM.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$cv$lufick$qrgeneratorpro$util$QRTypes[QRTypes.LINKEDIN.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$cv$lufick$qrgeneratorpro$util$QRTypes[QRTypes.WEBSITE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$cv$lufick$qrgeneratorpro$util$QRTypes[QRTypes.CALENDER.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$cv$lufick$qrgeneratorpro$util$QRTypes[QRTypes.PHONEPE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$cv$lufick$qrgeneratorpro$util$QRTypes[QRTypes.GOOGLEPAY.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$cv$lufick$qrgeneratorpro$util$QRTypes[QRTypes.BHIMUPI.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$cv$lufick$qrgeneratorpro$util$QRTypes[QRTypes.LOCATION.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$com$cv$lufick$qrgeneratorpro$util$QRTypes[QRTypes.YOUTUBE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    private void applyQRLayout(FrameLayout frameLayout, QRTypeItem qRTypeItem) {
        switch (AnonymousClass1.$SwitchMap$com$cv$lufick$qrgeneratorpro$util$QRTypes[qRTypeItem.qrType.ordinal()]) {
            case 1:
                this.selectedIndex = 0;
                this.qrGeneratorLayout = new CreateTextQRCodeLayout(this, null, 0, 0);
                break;
            case 2:
                this.selectedIndex = 1;
                this.qrGeneratorLayout = new CreateEmailQRCodeLayout(this, null, 0, 0);
                break;
            case 3:
                this.selectedIndex = 2;
                this.qrGeneratorLayout = new CreateWifiQRCodeLayout(this, null, 0, 0);
                break;
            case 4:
                this.selectedIndex = 3;
                this.qrGeneratorLayout = new CreatePhoneQRCodeLayout(this, null, 0, 0);
                break;
            case 5:
                this.selectedIndex = 4;
                this.qrGeneratorLayout = new CreateContactQRCodeLayout(this, null, 0, 0);
                break;
            case 6:
                this.selectedIndex = 5;
                this.qrGeneratorLayout = new CreateFacebookQRCodeLayout(this, null, 0, 0);
                break;
            case 7:
                this.selectedIndex = 6;
                this.qrGeneratorLayout = new CreateTwitterQRCodeLayout(this, null, 0, 0);
                break;
            case 8:
                this.selectedIndex = 7;
                this.qrGeneratorLayout = new CreateWhatsappQRCodeLayout(this, null, 0, 0);
                break;
            case 9:
                this.selectedIndex = 8;
                this.qrGeneratorLayout = new CreateSMSQRCodeLayout(this, null, 0, 0);
                break;
            case 10:
                this.selectedIndex = 9;
                this.qrGeneratorLayout = new CreateInstagramQRCodeLayout(this, null, 0, 0);
                break;
            case 11:
                this.selectedIndex = 10;
                this.qrGeneratorLayout = new CreateLinkedInQRCodeLayout(this, null, 0, 0);
                break;
            case 12:
                this.selectedIndex = 11;
                this.qrGeneratorLayout = new CreateWebsiteQRCodeLayout(this, null, 0, 0);
                break;
            case 13:
                this.selectedIndex = 12;
                this.qrGeneratorLayout = new CreateCalenderQRCodeLayout(this, null, 0, 0);
                break;
            case 14:
                this.selectedIndex = 13;
                this.qrGeneratorLayout = new CreatePhonePeQRCodeLayout(this, null, 0, 0);
                break;
            case 15:
                this.selectedIndex = 14;
                this.qrGeneratorLayout = new CreateGooglePayQRCodeLayout(this, null, 0, 0);
                break;
            case 16:
                this.selectedIndex = 15;
                this.qrGeneratorLayout = new CreateBhimUpiQRCodeLayout(this, null, 0, 0);
                break;
            case 17:
                this.selectedIndex = 16;
                this.qrGeneratorLayout = new CreateGeoLocationQRCodeLayout(this, null, 0, 0);
                break;
            case 18:
                this.selectedIndex = 17;
                this.qrGeneratorLayout = new CreateYoutubeQRCodeLayout(this, null, 0, 0);
                break;
        }
        frameLayout.removeAllViews();
        frameLayout.addView((View) this.qrGeneratorLayout);
    }

    private void initializeViews() {
        this.createBtn = (Button) findViewById(R.id.create_qr_btn);
        ImageView imageView = (ImageView) findViewById(R.id.create_qr_btn_back);
        this.btnBack = imageView;
        imageView.setImageDrawable(QRUtils.getIcons(this, com.lufick.globalappsmodule.theme.b.f30220d, CommunityMaterial.Icon2.cmd_keyboard_backspace));
        this.recyclerView = (RecyclerView) findViewById(R.id.create_qr_type_recycler_view);
        this.qrInformationFrameLayout = (FrameLayout) findViewById(R.id.qr_information);
        this.createLinearLayout = (LinearLayout) findViewById(R.id.create_layout);
        this.linearLayoutRoot = (LinearLayout) findViewById(R.id.linear_layout_qr_create);
    }

    public /* synthetic */ void lambda$onCreate$0(View view, boolean z10) {
        if (z10) {
            ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public /* synthetic */ void lambda$onCreate$1(View view) {
        InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
        if (inputMethodManager.isAcceptingText()) {
            inputMethodManager.hideSoftInputFromWindow(getCurrentFocus().getWindowToken(), 0);
        }
        onBackPressed();
    }

    public /* synthetic */ void lambda$onCreate$2(QRTypeItem qRTypeItem, boolean z10) {
        applyQRLayout(this.qrInformationFrameLayout, qRTypeItem);
    }

    public /* synthetic */ void lambda$onCreate$3(String str, View view) {
        String str2 = this.qrGeneratorLayout.createQr().qrData;
        this.qrData = str2;
        if (!str2.isEmpty()) {
            ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(getCurrentFocus().getWindowToken(), 0);
            Intent intent = new Intent(this, EditQRActivity.class);
            intent.putExtra("QR_DATA", this.qrData);
            intent.putExtra(QRContract.Columns.QR_TYPE_TITLE, this.qrGeneratorLayout.createQr().qrTypeTitle);
            intent.putExtra(QRContract.Columns.QR_CONTENT, this.qrGeneratorLayout.createQr().qrContent);
            if (!TextUtils.isEmpty(str)) {
                intent.putExtra("QR_JSON_TEMPLATE_DATA", str);
            } else {
                intent.putExtra("QR_JSON_TEMPLATE_DATA", "frame_00000.json");
            }
            startActivity(intent);
        }
    }

    private void setQRTypeOptions(List<QRTypeItem> list) {
        list.add(new QRTypeItem(QRTypes.TEXT, new dh.c(getApplicationContext(), CommunityMaterial.Icon3.cmd_text_shadow).k(q3.b(R.color.orange_500))));
        list.add(new QRTypeItem(QRTypes.EMAIL, new dh.c(getApplicationContext(), CommunityMaterial.Icon3.cmd_mail).k(q3.b(R.color.blue_500))));
        list.add(new QRTypeItem(QRTypes.PHONE, new dh.c(getApplicationContext(), CommunityMaterial.Icon3.cmd_phone).k(q3.b(R.color.blue_A700))));
        list.add(new QRTypeItem(QRTypes.WIFI, new dh.c(getApplicationContext(), CommunityMaterial.Icon3.cmd_wifi).k(q3.b(R.color.light_blue_500))));
        list.add(new QRTypeItem(QRTypes.CONTACT, new dh.c(getApplicationContext(), CommunityMaterial.Icon.cmd_contacts).k(q3.b(R.color.green_400))));
        list.add(new QRTypeItem(QRTypes.FACEBOOK, new dh.c(getApplicationContext(), CommunityMaterial.Icon2.cmd_facebook).k(q3.b(R.color.blue_900))));
        list.add(new QRTypeItem(QRTypes.TWITTER, new dh.c(getApplicationContext(), CommunityMaterial.Icon3.cmd_twitter).k(q3.b(R.color.blue_600))));
        list.add(new QRTypeItem(QRTypes.WHATSAPP, new dh.c(getApplicationContext(), CommunityMaterial.Icon3.cmd_whatsapp).k(q3.b(R.color.green_600))));
        list.add(new QRTypeItem(QRTypes.SMS, new dh.c(getApplicationContext(), CommunityMaterial.Icon3.cmd_message_text).k(q3.b(R.color.yellow_500))));
        list.add(new QRTypeItem(QRTypes.INSTAGRAM, new dh.c(getApplicationContext(), CommunityMaterial.Icon2.cmd_instagram).k(q3.b(R.color.pink_600))));
        list.add(new QRTypeItem(QRTypes.LINKEDIN, new dh.c(getApplicationContext(), CommunityMaterial.Icon2.cmd_linkedin).k(q3.b(R.color.blue_A700))));
        list.add(new QRTypeItem(QRTypes.WEBSITE, new dh.c(getApplicationContext(), CommunityMaterial.Icon2.cmd_link).k(q3.b(R.color.blue_500))));
        list.add(new QRTypeItem(QRTypes.CALENDER, new dh.c(getApplicationContext(), CommunityMaterial.Icon.cmd_calendar_blank).k(q3.b(R.color.yellow_800))));
        list.add(new QRTypeItem(QRTypes.GOOGLEPAY, g.a.b(this, R.drawable.ic_google_pay)));
        list.add(new QRTypeItem(QRTypes.BHIMUPI, g.a.b(this, R.drawable.ic_bhim_upi)));
        list.add(new QRTypeItem(QRTypes.PHONEPE, g.a.b(this, R.drawable.ic_phonepe)));
        list.add(new QRTypeItem(QRTypes.LOCATION, new dh.c(getApplicationContext(), CommunityMaterial.Icon3.cmd_map_marker).k(q3.b(R.color.blue_600))));
        list.add(new QRTypeItem(QRTypes.YOUTUBE, new dh.c(getApplicationContext(), CommunityMaterial.Icon3.cmd_youtube).k(q3.b(R.color.red_900))));
    }

    private void setUpUIWithConfig(Configuration configuration) {
        if (configuration.orientation == 2) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            int i10 = displayMetrics.widthPixels;
            this.createLinearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
            this.createLinearLayout.setWeightSum(1.0f);
            this.createLinearLayout.setOrientation(0);
            ViewGroup.LayoutParams layoutParams = this.recyclerView.getLayoutParams();
            layoutParams.height = -1;
            int i11 = i10 / 2;
            layoutParams.width = i11;
            this.recyclerView.setLayoutParams(layoutParams);
            ViewGroup.LayoutParams layoutParams2 = this.qrInformationFrameLayout.getLayoutParams();
            layoutParams2.height = -1;
            layoutParams2.width = i11;
            return;
        }
        this.createLinearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        this.createLinearLayout.setWeightSum(1.0f);
        this.createLinearLayout.setOrientation(1);
        ViewGroup.LayoutParams layoutParams3 = this.recyclerView.getLayoutParams();
        layoutParams3.height = -2;
        layoutParams3.width = -1;
        this.recyclerView.setLayoutParams(layoutParams3);
        ViewGroup.LayoutParams layoutParams4 = this.qrInformationFrameLayout.getLayoutParams();
        layoutParams4.height = -1;
        layoutParams4.width = -1;
    }

    @Override // com.cv.lufick.qrgenratorpro.create_qr_activity.CreateBtnVisible
    public void inVisible() {
        this.createBtn.setEnabled(false);
    }

    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.appcompat.app.d, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        setUpUIWithConfig(configuration);
        super.onConfigurationChanged(configuration);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_create_qractivity);
        initializeViews();
        setUpUIWithConfig(getResources().getConfiguration());
        this.linearLayoutRoot.setOnFocusChangeListener(new a(this));
        this.btnBack.setOnClickListener(new b(this));
        ug.a<QRTypeItem> aVar = new ug.a<>();
        this.fastItemAdapter = aVar;
        aVar.z0(true);
        this.fastItemAdapter.m0(false);
        this.fastItemAdapter.p0(false);
        this.fastItemAdapter.y0(true);
        String stringExtra = getIntent().getStringExtra("JSON_NAME");
        ArrayList arrayList = new ArrayList();
        setQRTypeOptions(arrayList);
        this.fastItemAdapter.A0(new c(this));
        this.fastItemAdapter.C0(arrayList);
        this.recyclerView.setItemAnimator(new g());
        this.recyclerView.setAdapter(this.fastItemAdapter);
        if (bundle != null) {
            this.selectedIndex = bundle.getInt(SELECTED_INDEX);
            this.fastItemAdapter.v0(bundle);
        }
        this.fastItemAdapter.O().y(this.selectedIndex);
        this.createBtn.setOnClickListener(new d(this, stringExtra));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt(SELECTED_INDEX, this.selectedIndex);
        this.fastItemAdapter.g0(bundle);
    }

    @Override // com.cv.lufick.qrgenratorpro.create_qr_activity.CreateBtnVisible
    public void visible() {
        this.createBtn.setEnabled(true);
    }
}
