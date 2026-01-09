package zendesk.support.request;

import android.content.Context;
import android.content.pm.ResolveInfo;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.squareup.picasso.Picasso;
import com.zendesk.sdk.R$id;
import com.zendesk.sdk.R$layout;
import com.zendesk.sdk.R$string;
import java.util.Collections;
import zendesk.support.suas.Dispatcher;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class AdapterAttachmentCarousel extends RecyclerView.Adapter<CarouselViewHolder> {
    private static final int FILE_ATTACHMENT = 1;
    private static final int IMAGE_ATTACHMENT = 2;

    /* renamed from: af  reason: collision with root package name */
    private final ActionFactory f56714af;
    private final AttachmentHelper attachmentHelper;
    private final Dispatcher dispatcher;
    private final Picasso picasso;
    private final CarouselViewHolder.OnRemoveListener removeListener = new AnonymousClass1();

    /* renamed from: zendesk.support.request.AdapterAttachmentCarousel$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass1 implements CarouselViewHolder.OnRemoveListener {
        AnonymousClass1() {
        }

        @Override // zendesk.support.request.AdapterAttachmentCarousel.CarouselViewHolder.OnRemoveListener
        public void onRemove(StateRequestAttachment stateRequestAttachment) {
            AdapterAttachmentCarousel.this.dispatcher.dispatch(AdapterAttachmentCarousel.this.f56714af.deselectAttachment(Collections.singletonList(StateRequestAttachment.convert(stateRequestAttachment))));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static abstract class CarouselViewHolder extends RecyclerView.e0 {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes5.dex */
        public interface OnRemoveListener {
            void onRemove(StateRequestAttachment stateRequestAttachment);
        }

        CarouselViewHolder(View view) {
            super(view);
        }

        abstract void bind(StateRequestAttachment stateRequestAttachment, OnRemoveListener onRemoveListener);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static class FileAttachmentViewHolder extends CarouselViewHolder {
        private final ImageView appIcon;
        private final TextView appName;
        private final View container;
        private final TextView name;
        private final View remove;

        /* renamed from: zendesk.support.request.AdapterAttachmentCarousel$FileAttachmentViewHolder$1  reason: invalid class name */
        /* loaded from: classes5.dex */
        class AnonymousClass1 implements View.OnClickListener {
            final /* synthetic */ CarouselViewHolder.OnRemoveListener val$onRemoveListener;
            final /* synthetic */ StateRequestAttachment val$requestAttachment;

            AnonymousClass1(CarouselViewHolder.OnRemoveListener onRemoveListener, StateRequestAttachment stateRequestAttachment) {
                this.val$onRemoveListener = onRemoveListener;
                this.val$requestAttachment = stateRequestAttachment;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.val$onRemoveListener.onRemove(this.val$requestAttachment);
            }
        }

        FileAttachmentViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(R$layout.zs_request_carousel_file, viewGroup, false));
            this.name = (TextView) this.itemView.findViewById(R$id.request_attachment_carousel_file_title);
            this.appIcon = (ImageView) this.itemView.findViewById(R$id.request_attachment_carousel_file_icon);
            this.appName = (TextView) this.itemView.findViewById(R$id.request_attachment_carousel_file_app_name);
            this.remove = this.itemView.findViewById(R$id.request_attachment_carousel_remove);
            this.container = this.itemView.findViewById(R$id.request_attachment_file_carousel_container);
        }

        @Override // zendesk.support.request.AdapterAttachmentCarousel.CarouselViewHolder
        void bind(StateRequestAttachment stateRequestAttachment, CarouselViewHolder.OnRemoveListener onRemoveListener) {
            Context context = this.itemView.getContext();
            ResolveInfo appInfoForFile = UtilsAttachment.getAppInfoForFile(context, stateRequestAttachment.getName());
            this.appIcon.setImageDrawable(UtilsAttachment.getAppIcon(context, appInfoForFile));
            this.appName.setText(UtilsAttachment.getAppName(context, appInfoForFile));
            this.name.setText(stateRequestAttachment.getName());
            this.remove.setOnClickListener(new AnonymousClass1(onRemoveListener, stateRequestAttachment));
            this.remove.setContentDescription(context.getString(R$string.zs_request_attachment_carousel_remove_attachment_accessibility, stateRequestAttachment.getName()));
            this.container.setContentDescription(context.getString(R$string.zs_request_attachment_carousel_attachment_accessibility, stateRequestAttachment.getName()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static class ImageAttachmentViewHolder extends CarouselViewHolder {
        private final View container;
        private final ImageView imageView;
        private final Picasso picasso;
        private final View remove;

        /* renamed from: zendesk.support.request.AdapterAttachmentCarousel$ImageAttachmentViewHolder$1  reason: invalid class name */
        /* loaded from: classes5.dex */
        class AnonymousClass1 implements View.OnClickListener {
            final /* synthetic */ CarouselViewHolder.OnRemoveListener val$onRemoveListener;
            final /* synthetic */ StateRequestAttachment val$requestAttachment;

            AnonymousClass1(CarouselViewHolder.OnRemoveListener onRemoveListener, StateRequestAttachment stateRequestAttachment) {
                this.val$onRemoveListener = onRemoveListener;
                this.val$requestAttachment = stateRequestAttachment;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.val$onRemoveListener.onRemove(this.val$requestAttachment);
            }
        }

        ImageAttachmentViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup, Picasso picasso) {
            super(layoutInflater.inflate(R$layout.zs_request_carousel_image, viewGroup, false));
            this.imageView = (ImageView) this.itemView.findViewById(R$id.request_attachment_carousel_image);
            this.remove = this.itemView.findViewById(R$id.request_attachment_carousel_remove);
            this.container = this.itemView.findViewById(R$id.request_attachment_image_carousel_container);
            this.picasso = picasso;
        }

        @Override // zendesk.support.request.AdapterAttachmentCarousel.CarouselViewHolder
        void bind(StateRequestAttachment stateRequestAttachment, CarouselViewHolder.OnRemoveListener onRemoveListener) {
            this.picasso.load(stateRequestAttachment.getParsedLocalUri()).fit().centerCrop().into(this.imageView);
            this.remove.setOnClickListener(new AnonymousClass1(onRemoveListener, stateRequestAttachment));
            Context context = this.itemView.getContext();
            this.remove.setContentDescription(context.getString(R$string.zs_request_attachment_carousel_remove_attachment_accessibility, stateRequestAttachment.getName()));
            this.container.setContentDescription(context.getString(R$string.zs_request_attachment_carousel_attachment_accessibility, stateRequestAttachment.getName()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AdapterAttachmentCarousel(AttachmentHelper attachmentHelper, Picasso picasso, ActionFactory actionFactory, Dispatcher dispatcher) {
        this.attachmentHelper = attachmentHelper;
        this.picasso = picasso;
        this.f56714af = actionFactory;
        this.dispatcher = dispatcher;
        setHasStableIds(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.attachmentHelper.getSelectedAttachments().size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i10) {
        return this.attachmentHelper.getSelectedAttachments().get(i10).getLocalUri().hashCode();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i10) {
        if (UtilsAttachment.isImageAttachment(this.attachmentHelper.getSelectedAttachments().get(i10))) {
            return 2;
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(CarouselViewHolder carouselViewHolder, int i10) {
        carouselViewHolder.bind(this.attachmentHelper.getSelectedAttachments().get(i10), this.removeListener);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public CarouselViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
        if (i10 != 1) {
            if (i10 != 2) {
                return null;
            }
            return new ImageAttachmentViewHolder(from, viewGroup, this.picasso);
        }
        return new FileAttachmentViewHolder(from, viewGroup);
    }
}
