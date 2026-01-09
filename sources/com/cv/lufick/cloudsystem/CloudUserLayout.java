package com.cv.lufick.cloudsystem;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.preference.Preference;
import androidx.preference.m;
import com.cv.docscanner.R;
import com.cv.lufick.cloudsystem.sync.CloudSyncWorker;
import com.cv.lufick.cloudsystem.sync.r0;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.model.i;
import z5.m0;
import z5.n0;
/* loaded from: classes2.dex */
public class CloudUserLayout extends Preference {
    ImageView P;
    TextView Q;
    TextView R;
    TextView S;
    Button T;
    public a U;
    public b V;

    /* loaded from: classes2.dex */
    public interface a {
        void a();
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a();
    }

    public CloudUserLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public /* synthetic */ void M0(View view) {
        Toast.makeText(k().getApplicationContext(), (int) R.string.enable_cloud_sync, 0).show();
        a aVar = this.U;
        if (aVar != null) {
            aVar.a();
        }
    }

    public /* synthetic */ void N0(View view) {
        b bVar = this.V;
        if (bVar != null) {
            bVar.a();
        }
    }

    public void O0() {
        i iVar;
        if (this.Q == null) {
            return;
        }
        try {
            iVar = CloudSyncWorker.a();
        } catch (Exception unused) {
            iVar = null;
        }
        if (iVar != null) {
            this.Q.setVisibility(0);
            this.T.setVisibility(8);
            this.Q.setText(iVar.i());
            if (w4.L(iVar.a(), iVar.getName())) {
                this.R.setText(iVar.a());
            } else {
                TextView textView = this.R;
                textView.setText(iVar.a() + "(" + iVar.getName() + ")");
            }
            if (!TextUtils.isEmpty(iVar.f())) {
                com.bumptech.glide.b.u(this.P.getContext()).u(iVar.f()).d0(R.drawable.user_profile_portrait).m(R.drawable.user_profile_portrait).m0(w4.u0(iVar.f())).I0(this.P);
            } else {
                this.P.setImageResource(R.drawable.user_profile_portrait);
            }
            if (r0.E()) {
                this.S.setVisibility(8);
                return;
            }
            this.S.setVisibility(0);
            this.S.setText(R.string.sync_paused);
            return;
        }
        this.Q.setVisibility(8);
        this.T.setVisibility(0);
        this.S.setVisibility(8);
        this.R.setText(R.string.sign_in_to_sync_documents);
        this.P.setImageResource(R.drawable.user_profile_portrait);
    }

    @Override // androidx.preference.Preference
    public void S(m mVar) {
        super.S(mVar);
        this.P = (ImageView) mVar.c(R.id.user_profile_img);
        this.Q = (TextView) mVar.c(R.id.user_name_txt);
        this.R = (TextView) mVar.c(R.id.email_txt);
        this.S = (TextView) mVar.c(R.id.online_txt);
        Button button = (Button) mVar.c(R.id.sign_in_button);
        this.T = button;
        button.setOnClickListener(new m0(this));
        this.P.setOnClickListener(new n0(this));
        O0();
    }

    public CloudUserLayout(Context context) {
        super(context);
    }
}
