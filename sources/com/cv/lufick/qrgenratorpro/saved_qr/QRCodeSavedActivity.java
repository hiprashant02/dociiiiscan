package com.cv.lufick.qrgenratorpro.saved_qr;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.qrgenratorpro.main_activity.QRMainActivity;
import com.cv.lufick.qrgenratorpro.util.QRUtils;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import g5.h3;
import g5.j8;
import java.io.File;
/* loaded from: classes2.dex */
public class QRCodeSavedActivity extends com.cv.lufick.common.activity.b {
    public static final String IMG_PATH = "img_path";
    Activity activity;
    ImageView facebookShare;
    ImageView fbMessengerShare;
    String imgPath;
    ImageView instagramShare;
    ImageView saveGallery;
    FrameLayout saveToGallery;
    ImageView savedQrCode;
    FrameLayout shareTo;
    ImageView shareToAny;
    FrameLayout shareToFacebook;
    FrameLayout shareToFbMessenger;
    FrameLayout shareToInstagram;
    FrameLayout shareToTwitter;
    FrameLayout shareToWhatsapp;
    Toolbar toolbar;
    ImageView twitterShare;
    ImageView whatsappShare;

    private void addIconsToViews() {
        this.saveGallery.setImageDrawable(new dh.c(getApplicationContext(), CommunityMaterial.Icon.cmd_content_save).k(q3.b(R.color.yellow_800)));
        this.shareToAny.setImageDrawable(new dh.c(getApplicationContext(), CommunityMaterial.Icon3.cmd_share_variant).k(q3.b(R.color.blue_500)));
        this.whatsappShare.setImageDrawable(new dh.c(getApplicationContext(), CommunityMaterial.Icon3.cmd_whatsapp).k(q3.b(R.color.green_500)));
        this.facebookShare.setImageDrawable(new dh.c(getApplicationContext(), CommunityMaterial.Icon2.cmd_facebook).k(q3.b(R.color.blue_900)));
        this.instagramShare.setImageDrawable(new dh.c(getApplicationContext(), CommunityMaterial.Icon2.cmd_instagram).k(q3.b(R.color.pink_500)));
        this.twitterShare.setImageDrawable(new dh.c(getApplicationContext(), CommunityMaterial.Icon3.cmd_twitter).k(q3.b(R.color.blue_400)));
        this.fbMessengerShare.setImageDrawable(new dh.c(getApplicationContext(), CommunityMaterial.Icon2.cmd_facebook_messenger).k(q3.b(R.color.purple_500)));
    }

    private static void addImageToGalleryUsingTask(File file, Activity activity) {
        m2.e.d(new k(file, activity)).g(new b(w4.B1(activity), activity), m2.e.f48664k);
    }

    private void addListenerToViews() {
        this.shareToWhatsapp.setOnClickListener(new c(this));
        this.shareToFacebook.setOnClickListener(new d(this));
        this.shareToInstagram.setOnClickListener(new e(this));
        this.shareToTwitter.setOnClickListener(new f(this));
        this.shareToFbMessenger.setOnClickListener(new g(this));
        this.shareTo.setOnClickListener(new h(this));
        this.saveToGallery.setOnClickListener(new i(this));
    }

    private void initializeViews() {
        this.activity = this;
        this.savedQrCode = (ImageView) findViewById(R.id.saved_qr_code);
        this.shareToWhatsapp = (FrameLayout) findViewById(R.id.share_to_whatsapp);
        this.shareToFacebook = (FrameLayout) findViewById(R.id.share_to_facebook);
        this.shareToInstagram = (FrameLayout) findViewById(R.id.share_to_instagram);
        this.shareToTwitter = (FrameLayout) findViewById(R.id.share_to_twitter);
        this.shareToFbMessenger = (FrameLayout) findViewById(R.id.share_to_fb_messenger);
        this.shareTo = (FrameLayout) findViewById(R.id.share_to);
        this.saveToGallery = (FrameLayout) findViewById(R.id.save_to_gallery);
        this.whatsappShare = (ImageView) findViewById(R.id.whatsapp_share);
        this.facebookShare = (ImageView) findViewById(R.id.facebook_share);
        this.instagramShare = (ImageView) findViewById(R.id.instagram_share);
        this.twitterShare = (ImageView) findViewById(R.id.twitter_share);
        this.fbMessengerShare = (ImageView) findViewById(R.id.fb_messenger_share);
        this.shareToAny = (ImageView) findViewById(R.id.share_to_any);
        this.saveGallery = (ImageView) findViewById(R.id.save_gallery);
    }

    public static /* synthetic */ Object lambda$addImageToGalleryUsingTask$10(MaterialDialog materialDialog, Activity activity, m2.e eVar) {
        w4.k(materialDialog);
        if (!eVar.m()) {
            Toast.makeText(activity, (int) R.string.saved_successfully, 0).show();
            return null;
        }
        Toast.makeText(activity, o6.a.h(eVar.i()), 1).show();
        return null;
    }

    public static /* synthetic */ Object lambda$addImageToGalleryUsingTask$9(File file, Activity activity) {
        w3.e(file, null, null, activity);
        return null;
    }

    public /* synthetic */ void lambda$addListenerToViews$1(View view) {
        QRUtils.shareImageToSocialMedia(this, this.imgPath, "com.whatsapp");
    }

    public /* synthetic */ void lambda$addListenerToViews$2(View view) {
        QRUtils.shareImageToSocialMedia(this, this.imgPath, "com.facebook.katana");
    }

    public /* synthetic */ void lambda$addListenerToViews$3(View view) {
        QRUtils.shareImageToSocialMedia(this, this.imgPath, "com.instagram.android");
    }

    public /* synthetic */ void lambda$addListenerToViews$4(View view) {
        QRUtils.shareImageToSocialMedia(this, this.imgPath, "com.twitter.android");
    }

    public /* synthetic */ void lambda$addListenerToViews$5(View view) {
        QRUtils.shareImageToSocialMedia(this, this.imgPath, "com.facebook.orca");
    }

    public /* synthetic */ void lambda$addListenerToViews$6(View view) {
        QRUtils.shareImageToSocialMedia(this, this.imgPath, null);
    }

    public /* synthetic */ void lambda$addListenerToViews$7(View view) {
        saveToGallery(new File(this.imgPath));
    }

    public /* synthetic */ void lambda$saveToGallery$8(File file) {
        addImageToGalleryUsingTask(file, this.activity);
    }

    public /* synthetic */ void lambda$setToolbar$0(View view) {
        finish();
    }

    private void setToolbar() {
        Toolbar toolbar = (Toolbar) findViewById(R.id.qr_share_toolbar);
        this.toolbar = toolbar;
        toolbar.setTitle(R.string.save_share_qr_code);
        setSupportActionBar(this.toolbar);
        getSupportActionBar().s(true);
        this.toolbar.setNavigationOnClickListener(new a(this));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_qr_code_saved);
        initializeViews();
        setToolbar();
        addIconsToViews();
        if (bundle != null) {
            this.imgPath = bundle.getString(IMG_PATH);
        } else {
            this.imgPath = getIntent().getStringExtra("QR_CODE_FILE_LOCATION");
        }
        com.bumptech.glide.b.v(this).u(this.imgPath).g(com.bumptech.glide.load.engine.i.f9681b).o0(true).I0(this.savedQrCode);
        addListenerToViews();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        ih.b.a(getMenuInflater(), this.activity, R.menu.menu_qr_share, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.goToHome_qr) {
            Intent intent = new Intent(this, QRMainActivity.class);
            intent.addFlags(335544320);
            startActivity(intent);
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString(IMG_PATH, this.imgPath);
    }

    public void saveToGallery(File file) {
        if (j8.m()) {
            h3.g(this.activity).f(new j(this, file));
        } else {
            addImageToGalleryUsingTask(file, this.activity);
        }
    }
}
