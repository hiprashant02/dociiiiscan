package com.box.androidsdk.content.views;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.box.androidsdk.content.g;
import com.box.androidsdk.content.models.BoxCollaborator;
import com.box.androidsdk.content.models.BoxDownload;
import com.box.androidsdk.content.models.BoxUser;
import com.box.sdk.android.R$id;
import com.box.sdk.android.R$layout;
import java.io.File;
import java.io.Serializable;
import java.lang.ref.WeakReference;
/* loaded from: classes.dex */
public class BoxAvatarView extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    private BoxCollaborator f9447a;

    /* renamed from: b  reason: collision with root package name */
    private b f9448b;

    /* renamed from: c  reason: collision with root package name */
    private TextView f9449c;

    /* renamed from: d  reason: collision with root package name */
    private ImageView f9450d;

    /* renamed from: e  reason: collision with root package name */
    private WeakReference<g<BoxDownload>> f9451e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BoxAvatarView.this.b();
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        File a(String str);

        g<BoxDownload> b(String str, BoxAvatarView boxAvatarView);
    }

    public BoxAvatarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public <T extends Serializable & b> void a(BoxCollaborator boxCollaborator, T t10) {
        if (t10 != null) {
            this.f9448b = t10;
        }
        BoxCollaborator boxCollaborator2 = this.f9447a;
        if (boxCollaborator2 != null && boxCollaborator != null && TextUtils.equals(boxCollaborator2.getId(), boxCollaborator.getId())) {
            return;
        }
        this.f9447a = boxCollaborator;
        WeakReference<g<BoxDownload>> weakReference = this.f9451e;
        if (weakReference != null && weakReference.get() != null) {
            try {
                this.f9451e.get().cancel(true);
            } catch (Exception unused) {
            }
        }
        b();
    }

    protected void b() {
        String str;
        int i10;
        if (this.f9447a != null && this.f9448b != null) {
            if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
                post(new a());
                return;
            }
            File a10 = this.f9448b.a(this.f9447a.getId());
            if (a10.exists()) {
                this.f9450d.setImageDrawable(Drawable.createFromPath(a10.getAbsolutePath()));
                this.f9450d.setVisibility(0);
                this.f9449c.setVisibility(8);
                return;
            }
            BoxCollaborator boxCollaborator = this.f9447a;
            if (boxCollaborator instanceof BoxCollaborator) {
                str = boxCollaborator.getName();
            } else {
                str = "";
                if (w2.g.f("")) {
                    BoxCollaborator boxCollaborator2 = this.f9447a;
                    if (boxCollaborator2 instanceof BoxUser) {
                        str = ((BoxUser) boxCollaborator2).getLogin();
                    }
                }
            }
            try {
                i10 = Integer.parseInt(str);
            } catch (NumberFormatException unused) {
                i10 = 0;
            }
            if (i10 == 0) {
                w2.g.n(getContext(), this.f9449c, str);
            } else {
                w2.g.j(getContext(), this.f9449c, i10);
            }
            this.f9450d.setVisibility(8);
            this.f9449c.setVisibility(0);
            this.f9451e = new WeakReference<>(this.f9448b.b(this.f9447a.getId(), this));
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.f9448b = (b) bundle.getSerializable("extraAvatarController");
            this.f9447a = (BoxUser) bundle.getSerializable("extraUser");
            super.onRestoreInstanceState(bundle.getParcelable("extraParent"));
            if (this.f9447a != null) {
                b();
                return;
            }
            return;
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putSerializable("extraAvatarController", (Serializable) this.f9448b);
        bundle.putSerializable("extraUser", this.f9447a);
        bundle.putParcelable("extraParent", super.onSaveInstanceState());
        return bundle;
    }

    public BoxAvatarView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        View inflate = LayoutInflater.from(context).inflate(R$layout.boxsdk_avatar_item, (ViewGroup) this, true);
        this.f9449c = (TextView) inflate.findViewById(R$id.box_avatar_initials);
        this.f9450d = (ImageView) inflate.findViewById(R$id.box_avatar_image);
    }
}
