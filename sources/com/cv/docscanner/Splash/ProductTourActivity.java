package com.cv.docscanner.Splash;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.d;
import androidx.core.content.b;
import androidx.viewpager2.widget.ViewPager2;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.AppMainActivity;
import com.cv.lufick.common.helper.c;
import com.cv.lufick.common.helper.q3;
import com.google.android.material.button.MaterialButton;
import com.tbuonomo.viewpagerdotsindicator.DotsIndicator;
import java.util.ArrayList;
/* loaded from: classes.dex */
public class ProductTourActivity extends d {

    /* renamed from: a */
    ViewPager2 f11067a;

    /* renamed from: b */
    ug.a<o4.a> f11068b;

    /* renamed from: c */
    MaterialButton f11069c;

    /* renamed from: d */
    MaterialButton f11070d;

    /* renamed from: e */
    DotsIndicator f11071e;

    /* loaded from: classes.dex */
    class a extends ViewPager2.i {
        a() {
            ProductTourActivity.this = r1;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void onPageSelected(int i10) {
            if (i10 == 4) {
                ProductTourActivity.this.f11070d.setVisibility(8);
                ProductTourActivity.this.f11069c.setVisibility(0);
            } else if (i10 < 4) {
                ProductTourActivity.this.f11070d.setVisibility(0);
                ProductTourActivity.this.f11069c.setVisibility(8);
            }
        }
    }

    private void N() {
        c.d().f().k(o4.d.f49388a, false);
        Intent intent = new Intent(this, AppMainActivity.class);
        intent.putExtra("TOUR_ACTIVITY_ENDED_KEY", true);
        startActivity(intent);
        overridePendingTransition(R.anim.abc_fade_in, R.anim.abc_fade_out);
        finish();
    }

    private void O() {
        ug.a<o4.a> aVar = new ug.a<>();
        this.f11068b = aVar;
        this.f11067a.setAdapter(aVar);
        P();
    }

    private void P() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o4.a("smart_AI.webp", q3.e(R.string.smart_ai_scan), q3.e(R.string.smart_ai_description)));
        arrayList.add(new o4.a("auto_color_correction1.webp", q3.e(R.string.automatic_color_correction), q3.e(R.string.auto_color_correction_description)));
        arrayList.add(new o4.a("signature.webp", q3.e(R.string.signature), q3.e(R.string.signature_description)));
        arrayList.add(new o4.a("id_photo.webp", q3.e(R.string.passport_id_photo), q3.e(R.string.passport_id_photo_description)));
        arrayList.add(new o4.a("ocr_text.webp", q3.e(R.string.ocr_text), q3.e(R.string.ocr_text_description)));
        this.f11068b.C0(arrayList);
    }

    public /* synthetic */ void lambda$onCreate$0(View view) {
        ViewPager2 viewPager2 = this.f11067a;
        viewPager2.j(viewPager2.getCurrentItem() + 1, true);
    }

    public /* synthetic */ void lambda$onCreate$1(View view) {
        N();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f11067a.getCurrentItem() == 0) {
            super.onBackPressed();
            return;
        }
        ViewPager2 viewPager2 = this.f11067a;
        viewPager2.setCurrentItem(viewPager2.getCurrentItem() - 1);
    }

    @Override // androidx.appcompat.app.d, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int currentItem = this.f11067a.getCurrentItem();
        O();
        if (currentItem > 0) {
            this.f11067a.j(currentItem, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(b.getColor(this, R.color.white));
        setContentView(R.layout.activity_tutorial);
        this.f11067a = (ViewPager2) findViewById(R.id.pager);
        O();
        DotsIndicator dotsIndicator = (DotsIndicator) findViewById(R.id.dots_indicator);
        this.f11071e = dotsIndicator;
        dotsIndicator.g(this.f11067a);
        this.f11067a.g(new a());
        MaterialButton materialButton = (MaterialButton) findViewById(R.id.next_btn);
        this.f11070d = materialButton;
        materialButton.setOnClickListener(new o4.b(this));
        MaterialButton materialButton2 = (MaterialButton) findViewById(R.id.finish_btn);
        this.f11069c = materialButton2;
        materialButton2.setOnClickListener(new o4.c(this));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ViewPager2 viewPager2 = this.f11067a;
        if (viewPager2 != null && Build.VERSION.SDK_INT >= 31) {
            viewPager2.clearViewTranslationCallback();
        }
    }
}
