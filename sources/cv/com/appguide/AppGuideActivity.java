package cv.com.appguide;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.d;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.b0;
import androidx.fragment.app.w;
import androidx.viewpager.widget.ViewPager;
import com.ironsource.b9;
/* loaded from: classes5.dex */
public class AppGuideActivity extends d {

    /* renamed from: a  reason: collision with root package name */
    ViewPager f41248a;

    /* renamed from: b  reason: collision with root package name */
    public int f41249b = 0;

    /* loaded from: classes5.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AppGuideActivity.this.finish();
        }
    }

    /* loaded from: classes5.dex */
    public class b extends b0 {
        public b(w wVar) {
            super(wVar);
        }

        @Override // androidx.fragment.app.b0
        public Fragment a(int i10) {
            if (i10 == 0) {
                return new cj.a();
            }
            return new cj.b();
        }

        @Override // androidx.viewpager.widget.a
        public int getCount() {
            return 2;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.video_help);
        this.f41248a = (ViewPager) findViewById(R$id.video_help_pager);
        Button button = (Button) findViewById(R$id.closeButton);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f41249b = extras.getInt(b9.h.L, 0);
        }
        button.setOnClickListener(new a());
        this.f41248a.setAdapter(new b(getSupportFragmentManager()));
        this.f41248a.M(this.f41249b, true);
    }
}
