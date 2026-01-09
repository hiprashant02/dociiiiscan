package cj;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.MediaController;
import android.widget.RelativeLayout;
import android.widget.VideoView;
import androidx.fragment.app.Fragment;
import cv.com.appguide.R$drawable;
import cv.com.appguide.R$id;
import cv.com.appguide.R$layout;
/* compiled from: FilterHelp.java */
/* loaded from: classes5.dex */
public class b extends Fragment {

    /* renamed from: a  reason: collision with root package name */
    public VideoView f8139a;

    /* renamed from: b  reason: collision with root package name */
    public ImageView f8140b;

    /* renamed from: c  reason: collision with root package name */
    public RelativeLayout f8141c;

    /* compiled from: FilterHelp.java */
    /* loaded from: classes5.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            b.this.f8139a.start();
            b.this.f8140b.setVisibility(8);
            b.this.f8141c.setVisibility(0);
        }
    }

    /* compiled from: FilterHelp.java */
    /* renamed from: cj.b$b  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    class C0138b implements MediaPlayer.OnCompletionListener {
        C0138b() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            b.this.f8139a.pause();
            b.this.f8140b.setVisibility(0);
            b.this.f8141c.setVisibility(8);
        }
    }

    /* compiled from: FilterHelp.java */
    /* loaded from: classes5.dex */
    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            b.this.f8139a.pause();
            b.this.f8140b.setVisibility(0);
            b.this.f8141c.setVisibility(8);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R$layout.crop_video_layout, viewGroup, false);
        this.f8141c = (RelativeLayout) inflate.findViewById(R$id.pause);
        ImageView imageView = (ImageView) inflate.findViewById(R$id.play);
        this.f8140b = imageView;
        imageView.setImageResource(R$drawable.ic_play_circle_filled_black_24dp);
        this.f8139a = (VideoView) inflate.findViewById(R$id.videoview);
        MediaController mediaController = new MediaController(getContext());
        mediaController.setAnchorView(this.f8139a);
        try {
            this.f8139a.setMediaController(mediaController);
            this.f8139a.setVideoURI(null);
            this.f8139a.requestFocus();
            this.f8139a.setMediaController(null);
            this.f8139a.seekTo(1);
            this.f8139a.pause();
            this.f8140b.setOnClickListener(new a());
            this.f8139a.setOnCompletionListener(new C0138b());
            this.f8141c.setOnClickListener(new c());
        } catch (Exception unused) {
        }
        return inflate;
    }
}
