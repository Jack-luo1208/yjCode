package com.facebook.react.views.view;

import ai.workbuddy.mobile.R;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.ViewGroupManager;
import defpackage.ad2;
import defpackage.qa2;
import defpackage.st2;
import defpackage.w82;
import defpackage.ya;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0011\u001a\u00020\t2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0015\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\t2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/facebook/react/views/view/ReactClippingViewManager;", "Lad2;", "T", "Lcom/facebook/react/uimanager/ViewGroupManager;", "<init>", "()V", "view", "", "removeClippedSubviews", "", "setRemoveClippedSubviews", "(Lad2;Z)V", "parent", "Landroid/view/View;", "child", "", "index", "addView", "(Lad2;Landroid/view/View;I)V", "getChildCount", "(Lad2;)I", "getChildAt", "(Lad2;I)Landroid/view/View;", "removeViewAt", "(Lad2;I)V", "removeAllViews", "(Lad2;)V", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public abstract class ReactClippingViewManager<T extends ad2> extends ViewGroupManager<T> {
    public ReactClippingViewManager() {
        super(null, 1, null);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void addView(T parent, View child, int index) {
        parent.getClass();
        child.getClass();
        UiThreadUtil.assertOnUiThread();
        if (!parent.getRemoveClippedSubviews()) {
            parent.addView(child, index);
            return;
        }
        if (!parent.j) {
            w82.r("Check failed.");
            return;
        }
        ViewGroup.LayoutParams layoutParams = ad2.C;
        child.setTag(R.id.view_clipped, Boolean.TRUE);
        View[] viewArr = parent.l;
        if (viewArr == null) {
            w82.r("Required value was null.");
            return;
        }
        int i = parent.m;
        int length = viewArr.length;
        if (index == i) {
            if (length == i) {
                View[] viewArr2 = new View[length + 12];
                System.arraycopy(viewArr, 0, viewArr2, 0, length);
                parent.l = viewArr2;
                viewArr = viewArr2;
            }
            int i2 = parent.m;
            parent.m = i2 + 1;
            viewArr[i2] = child;
        } else {
            if (index >= i) {
                ya.q(st2.e(index, i, "index=", " count="));
                return;
            }
            if (length == i) {
                View[] viewArr3 = new View[length + 12];
                System.arraycopy(viewArr, 0, viewArr3, 0, index);
                System.arraycopy(viewArr, index, viewArr3, index + 1, i - index);
                parent.l = viewArr3;
                viewArr = viewArr3;
            } else {
                System.arraycopy(viewArr, index, viewArr, index + 1, i - index);
            }
            viewArr[index] = child;
            parent.m++;
        }
        Rect rect = parent.n;
        if (rect == null) {
            w82.r("Required value was null.");
            return;
        }
        View[] viewArr4 = parent.l;
        if (viewArr4 == null) {
            w82.r("Required value was null.");
            return;
        }
        parent.k = true;
        int i3 = 0;
        for (int i4 = 0; i4 < index; i4++) {
            if (parent.i(viewArr4[i4], Integer.valueOf(i4))) {
                i3++;
            }
        }
        parent.p(rect, index, i3, null);
        parent.k = false;
        child.addOnLayoutChangeListener(parent.r);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public View getChildAt(T parent, int index) {
        parent.getClass();
        if (!parent.getRemoveClippedSubviews()) {
            return parent.getChildAt(index);
        }
        if (index >= 0 && index < parent.m) {
            View[] viewArr = parent.l;
            if (viewArr != null) {
                return viewArr[index];
            }
            w82.r("Required value was null.");
        }
        return null;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public int getChildCount(T parent) {
        parent.getClass();
        return parent.getRemoveClippedSubviews() ? parent.getAllChildrenCount$ReactAndroid() : parent.getChildCount();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.wx0
    public void removeAllViews(T parent) {
        parent.getClass();
        UiThreadUtil.assertOnUiThread();
        if (!parent.getRemoveClippedSubviews()) {
            parent.removeAllViews();
            return;
        }
        if (!parent.j) {
            w82.r("Check failed.");
            return;
        }
        View[] viewArr = parent.l;
        if (viewArr == null) {
            w82.r("Required value was null.");
            return;
        }
        int i = parent.m;
        for (int i2 = 0; i2 < i; i2++) {
            View view = viewArr[i2];
            if (view != null) {
                view.removeOnLayoutChangeListener(parent.r);
            }
        }
        parent.removeAllViewsInLayout();
        parent.m = 0;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeViewAt(T parent, int index) {
        parent.getClass();
        UiThreadUtil.assertOnUiThread();
        if (!parent.getRemoveClippedSubviews()) {
            parent.removeViewAt(index);
            return;
        }
        View childAt = getChildAt((ReactClippingViewManager<T>) parent, index);
        if (childAt != null) {
            UiThreadUtil.assertOnUiThread();
            if (!parent.j) {
                w82.r("Check failed.");
                return;
            }
            View[] viewArr = parent.l;
            if (viewArr == null) {
                w82.r("Required value was null.");
                return;
            }
            childAt.removeOnLayoutChangeListener(parent.r);
            int i = parent.m;
            View[] viewArr2 = parent.l;
            if (viewArr2 == null) {
                w82.r("Required value was null.");
                return;
            }
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    i2 = -1;
                    break;
                } else if (viewArr2[i2] == childAt) {
                    break;
                } else {
                    i2++;
                }
            }
            if (!parent.i(viewArr[i2], Integer.valueOf(i2))) {
                int i3 = 0;
                for (int i4 = 0; i4 < i2; i4++) {
                    if (parent.i(viewArr[i4], Integer.valueOf(i4))) {
                        i3++;
                    }
                }
                parent.removeViewsInLayout(i2 - i3, 1);
                parent.invalidate();
            }
            View[] viewArr3 = parent.l;
            if (viewArr3 == null) {
                w82.r("Required value was null.");
                return;
            }
            int i5 = parent.m;
            if (i2 == i5 - 1) {
                int i6 = i5 - 1;
                parent.m = i6;
                viewArr3[i6] = null;
            } else {
                if (i2 < 0 || i2 >= i5) {
                    throw new IndexOutOfBoundsException();
                }
                System.arraycopy(viewArr3, i2 + 1, viewArr3, i2, (i5 - i2) - 1);
                int i7 = parent.m - 1;
                parent.m = i7;
                viewArr3[i7] = null;
            }
        }
    }

    @qa2(name = "removeClippedSubviews")
    public void setRemoveClippedSubviews(T view, boolean removeClippedSubviews) {
        view.getClass();
        UiThreadUtil.assertOnUiThread();
        view.setRemoveClippedSubviews(removeClippedSubviews);
    }
}
