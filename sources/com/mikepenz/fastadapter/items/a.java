package com.mikepenz.fastadapter.items;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.e0;
import java.util.Collections;
import java.util.List;
import sg.f;
import sg.l;
import xg.h;
/* compiled from: AbstractItem.java */
/* loaded from: classes2.dex */
public abstract class a<Item extends l & f, VH extends RecyclerView.e0> implements l<Item, VH>, f<Item> {
    protected h<Item> mOnItemClickListener;
    protected h<Item> mOnItemPreClickListener;
    protected Object mTag;
    protected long mIdentifier = -1;
    protected boolean mEnabled = true;
    protected boolean mSelected = false;
    protected boolean mSelectable = true;

    @Override // sg.l
    public void bindView(VH vh2, List<Object> list) {
        vh2.itemView.setSelected(isSelected());
    }

    public View createView(Context context, ViewGroup viewGroup) {
        return LayoutInflater.from(context).inflate(getLayoutRes(), viewGroup, false);
    }

    public boolean equals(int i10) {
        return ((long) i10) == getIdentifier();
    }

    @Override // sg.l
    public boolean failedToRecycle(VH vh2) {
        return false;
    }

    public View generateView(Context context) {
        VH viewHolder = getViewHolder(createView(context, null));
        bindView(viewHolder, Collections.EMPTY_LIST);
        return viewHolder.itemView;
    }

    @Override // sg.j
    public long getIdentifier() {
        return this.mIdentifier;
    }

    @Override // sg.f
    public h<Item> getOnItemClickListener() {
        return this.mOnItemClickListener;
    }

    @Override // sg.f
    public h<Item> getOnPreItemClickListener() {
        return this.mOnItemPreClickListener;
    }

    public Object getTag() {
        return this.mTag;
    }

    public abstract VH getViewHolder(View view);

    @Override // sg.l
    public VH getViewHolder(ViewGroup viewGroup) {
        return getViewHolder(createView(viewGroup.getContext(), viewGroup));
    }

    public int hashCode() {
        return Long.valueOf(getIdentifier()).hashCode();
    }

    @Override // sg.l
    public boolean isEnabled() {
        return this.mEnabled;
    }

    @Override // sg.l
    public boolean isSelectable() {
        return this.mSelectable;
    }

    @Override // sg.l
    public boolean isSelected() {
        return this.mSelected;
    }

    public Item withOnItemClickListener(h<Item> hVar) {
        this.mOnItemClickListener = hVar;
        return this;
    }

    public Item withOnItemPreClickListener(h<Item> hVar) {
        this.mOnItemPreClickListener = hVar;
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && getIdentifier() == ((a) obj).getIdentifier();
    }

    public Item withEnabled(boolean z10) {
        this.mEnabled = z10;
        return this;
    }

    @Override // sg.j
    public Item withIdentifier(long j10) {
        this.mIdentifier = j10;
        return this;
    }

    public Item withSelectable(boolean z10) {
        this.mSelectable = z10;
        return this;
    }

    @Override // sg.l
    public Item withSetSelected(boolean z10) {
        this.mSelected = z10;
        return this;
    }

    public Item withTag(Object obj) {
        this.mTag = obj;
        return this;
    }

    public View generateView(Context context, ViewGroup viewGroup) {
        VH viewHolder = getViewHolder(createView(context, viewGroup));
        bindView(viewHolder, Collections.EMPTY_LIST);
        return viewHolder.itemView;
    }

    @Override // sg.l
    public void attachToWindow(VH vh2) {
    }

    @Override // sg.l
    public void detachFromWindow(VH vh2) {
    }

    @Override // sg.l
    public void unbindView(VH vh2) {
    }
}
