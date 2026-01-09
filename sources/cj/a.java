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
/* compiled from: CropHelp.java */
/* loaded from: classes5.dex */
public class a extends Fragment {

    /* renamed from: a  reason: collision with root package name */
    public VideoView f8133a;

    /* renamed from: b  reason: collision with root package name */
    public ImageView f8134b;

    /* renamed from: c  reason: collision with root package name */
    public RelativeLayout f8135c;

    /* compiled from: CropHelp.java */
    /* renamed from: cj.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    class View$OnClickListenerC0137a implements View.OnClickListener {
        View$OnClickListenerC0137a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.f8133a.start();
            a.this.f8134b.setVisibility(8);
            a.this.f8135c.setVisibility(0);
        }
    }

    /* compiled from: CropHelp.java */
    /* loaded from: classes5.dex */
    class b implements MediaPlayer.OnCompletionListener {
        b() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            a.this.f8133a.pause();
            a.this.f8134b.setVisibility(0);
            a.this.f8135c.setVisibility(8);
        }
    }

    /* compiled from: CropHelp.java */
    /* loaded from: classes5.dex */
    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.f8133a.pause();
            a.this.f8134b.setVisibility(0);
            a.this.f8135c.setVisibility(8);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R$layout.crop_video_layout, viewGroup, false);
        this.f8135c = (RelativeLayout) inflate.findViewById(R$id.pause);
        ImageView imageView = (ImageView) inflate.findViewById(R$id.play);
        this.f8134b = imageView;
        imageView.setImageResource(R$drawable.ic_play_circle_filled_black_24dp);
        this.f8133a = (VideoView) inflate.findViewById(R$id.videoview);
        MediaController mediaController = new MediaController(getContext());
        mediaController.setAnchorView(this.f8133a);
        try {
            this.f8133a.setMediaController(mediaController);
            this.f8133a.setVideoURI(null);
            this.f8133a.setMediaController(null);
            this.f8133a.requestFocus();
            this.f8133a.seekTo(1);
            this.f8133a.pause();
            this.f8134b.setOnClickListener(new View$OnClickListenerC0137a());
            this.f8133a.setOnCompletionListener(new b());
            this.f8135c.setOnClickListener(new c());
        } catch (Exception unused) {
        }
        return inflate;
    }
}
