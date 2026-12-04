package com.swmansion.reanimated.view;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import defpackage.ay1;
import defpackage.go;
import defpackage.oa2;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ7\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0013\u0010\tJ\u000f\u0010\u0014\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0014\u0010\tJ/\u0010\u0017\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/swmansion/reanimated/view/REASharedTransitionBoundaryView;", "Landroid/view/ViewGroup;", "Loa2;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "coverParent", "()V", "", "changed", "", "l", "t", "r", "b", "onLayout", "(ZIIII)V", "onAttachedToWindow", "onDetachedFromWindow", "oldl", "oldt", "onScrollChanged", "(IIII)V", "Landroid/graphics/Rect;", "layoutFrame", "Landroid/graphics/Rect;", "Landroid/view/View$OnLayoutChangeListener;", "parentLayoutListener", "Landroid/view/View$OnLayoutChangeListener;", "Lay1;", "getPointerEvents", "()Lay1;", "pointerEvents", "react-native-reanimated_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class REASharedTransitionBoundaryView extends ViewGroup implements oa2 {
    private final Rect layoutFrame;
    private final View.OnLayoutChangeListener parentLayoutListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public REASharedTransitionBoundaryView(Context context) {
        super(context);
        context.getClass();
        this.layoutFrame = new Rect();
        this.parentLayoutListener = new go(2, this);
        setClipChildren(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void coverParent() {
        Object parent = getParent();
        View view = parent instanceof View ? (View) parent : null;
        if (view == null) {
            return;
        }
        int min = Math.min(this.layoutFrame.left, view.getScrollX());
        int min2 = Math.min(this.layoutFrame.top, view.getScrollY());
        setLeft(min);
        setTop(min2);
        setRight(Math.max(this.layoutFrame.right, view.getWidth() + view.getScrollX()));
        setBottom(Math.max(this.layoutFrame.bottom, view.getHeight() + view.getScrollY()));
        Rect rect = this.layoutFrame;
        scrollTo(min - rect.left, min2 - rect.top);
    }

    @Override // defpackage.oa2
    public ay1 getPointerEvents() {
        return ay1.j;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Object parent = getParent();
        View view = parent instanceof View ? (View) parent : null;
        if (view != null) {
            view.addOnLayoutChangeListener(this.parentLayoutListener);
        }
        coverParent();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        Object parent = getParent();
        View view = parent instanceof View ? (View) parent : null;
        if (view != null) {
            view.removeOnLayoutChangeListener(this.parentLayoutListener);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l, int t, int r, int b) {
        this.layoutFrame.set(l, t, r, b);
        coverParent();
    }

    @Override // android.view.View
    public void onScrollChanged(int l, int t, int oldl, int oldt) {
        super.onScrollChanged(l, t, oldl, oldt);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            REASharedTransitionBoundaryView rEASharedTransitionBoundaryView = childAt instanceof REASharedTransitionBoundaryView ? (REASharedTransitionBoundaryView) childAt : null;
            if (rEASharedTransitionBoundaryView != null) {
                rEASharedTransitionBoundaryView.coverParent();
            }
        }
    }
}
