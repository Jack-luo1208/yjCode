package defpackage;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import com.facebook.react.bridge.AssertionException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableMap;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.NavigationMenuItemView;
import io.github.expo.kolibri.binary.BinaryTag;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class bb2 extends j1 {
    public final /* synthetic */ int d;
    public final Object e;

    public bb2() {
        this.d = 0;
        this.e = bb2.class.getSimpleName();
    }

    public /* synthetic */ bb2(int i, Object obj) {
        this.d = i;
        this.e = obj;
    }

    public bb2(ga0 ga0Var) {
        this.d = 5;
        this.e = ga0Var;
        new Rect();
    }

    @Override // defpackage.j1
    public boolean a(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.d) {
            case BinaryTag.DOUBLE /* 5 */:
                ga0 ga0Var = (ga0) this.e;
                if (accessibilityEvent.getEventType() != 32) {
                    return this.a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
                }
                accessibilityEvent.getText();
                View e = ga0Var.e();
                if (e != null) {
                    int g = ga0Var.g(e);
                    WeakHashMap weakHashMap = tc3.a;
                    Gravity.getAbsoluteGravity(g, ga0Var.getLayoutDirection());
                }
                return true;
            default:
                return super.a(view, accessibilityEvent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.j1
    public void c(View view, AccessibilityEvent accessibilityEvent) {
        int i = this.d;
        Object obj = this.e;
        switch (i) {
            case 0:
                view.getClass();
                accessibilityEvent.getClass();
                super.c(view, accessibilityEvent);
                boolean z = view instanceof b62;
                if (!z) {
                    ReactSoftExceptionLogger.logSoftException((String) obj, new AssertionException("ReactScrollViewAccessibilityDelegate should only be used with ReactAccessibleScrollView, not with class: ".concat(view.getClass().getSimpleName())));
                    break;
                } else {
                    Object tag = view.getTag(R.id.accessibility_collection);
                    Integer num = null;
                    ReadableMap readableMap = tag instanceof ReadableMap ? (ReadableMap) tag : null;
                    if (readableMap != null) {
                        accessibilityEvent.setItemCount(readableMap.getInt("itemCount"));
                        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
                        View childAt = viewGroup != null ? viewGroup.getChildAt(0) : null;
                        ViewGroup viewGroup2 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
                        if (viewGroup2 != null) {
                            int childCount = viewGroup2.getChildCount();
                            Integer num2 = null;
                            for (int i2 = 0; i2 < childCount; i2++) {
                                View childAt2 = viewGroup2.getChildAt(i2);
                                if (!z) {
                                    break;
                                } else {
                                    childAt2.getClass();
                                    boolean h = ((b62) view).h(childAt2);
                                    Object tag2 = childAt2.getTag(R.id.accessibility_collection_item);
                                    tag2.getClass();
                                    ReadableMap readableMap2 = (ReadableMap) tag2;
                                    if (!(childAt2 instanceof ViewGroup)) {
                                        break;
                                    } else {
                                        ((ViewGroup) childAt2).getChildCount();
                                        if (h) {
                                            if (num == null) {
                                                num = Integer.valueOf(readableMap2.getInt("itemIndex"));
                                            }
                                            num2 = Integer.valueOf(readableMap2.getInt("itemIndex"));
                                        }
                                        if (num != null && num2 != null) {
                                            accessibilityEvent.setFromIndex(num.intValue());
                                            accessibilityEvent.setToIndex(num2.intValue());
                                        }
                                    }
                                }
                            }
                            break;
                        }
                    }
                }
                break;
            case 4:
                super.c(view, accessibilityEvent);
                accessibilityEvent.setChecked(((CheckableImageButton) obj).k);
                break;
            case BinaryTag.DOUBLE /* 5 */:
                super.c(view, accessibilityEvent);
                accessibilityEvent.setClassName("androidx.drawerlayout.widget.DrawerLayout");
                break;
            default:
                super.c(view, accessibilityEvent);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.j1
    public void d(View view, b2 b2Var) {
        int i;
        int i2 = this.d;
        Object obj = this.e;
        View.AccessibilityDelegate accessibilityDelegate = this.a;
        switch (i2) {
            case 0:
                view.getClass();
                AccessibilityNodeInfo accessibilityNodeInfo = b2Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                boolean z = view instanceof b62;
                if (z) {
                    x52.h.getClass();
                    x52 m = is1.m(view);
                    if (m != null) {
                        Map map = a62.u;
                        Context context = view.getContext();
                        context.getClass();
                        aq1.m0(b2Var, m, context);
                    }
                    Object tag = view.getTag(R.id.accessibility_collection);
                    ReadableMap readableMap = tag instanceof ReadableMap ? (ReadableMap) tag : null;
                    if (readableMap != null) {
                        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(readableMap.getInt("rowCount"), readableMap.getInt("columnCount"), readableMap.getBoolean("hierarchical")));
                    }
                    if (z) {
                        b2Var.p(((b62) view).getScrollEnabled());
                        break;
                    }
                } else {
                    ReactSoftExceptionLogger.logSoftException((String) obj, new AssertionException("ReactScrollViewAccessibilityDelegate should only be used with ReactAccessibleScrollView, not with class: ".concat(view.getClass().getSimpleName())));
                    break;
                }
                break;
            case 1:
                view.getClass();
                accessibilityDelegate.onInitializeAccessibilityNodeInfo((TextView) obj, b2Var.a);
                b2Var.n(true);
                break;
            case 2:
                AccessibilityNodeInfo accessibilityNodeInfo2 = b2Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo2);
                if (((wn0) obj).q) {
                    b2Var.a(1048576);
                    accessibilityNodeInfo2.setDismissable(true);
                    break;
                } else {
                    accessibilityNodeInfo2.setDismissable(false);
                    break;
                }
            case 3:
            default:
                super.d(view, b2Var);
                break;
            case 4:
                AccessibilityNodeInfo accessibilityNodeInfo3 = b2Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo3);
                CheckableImageButton checkableImageButton = (CheckableImageButton) obj;
                accessibilityNodeInfo3.setCheckable(checkableImageButton.l);
                accessibilityNodeInfo3.setChecked(checkableImageButton.k);
                break;
            case BinaryTag.DOUBLE /* 5 */:
                int[] iArr = ga0.J;
                AccessibilityNodeInfo accessibilityNodeInfo4 = b2Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo4);
                b2Var.k("androidx.drawerlayout.widget.DrawerLayout");
                accessibilityNodeInfo4.setFocusable(false);
                accessibilityNodeInfo4.setFocused(false);
                accessibilityNodeInfo4.removeAction((AccessibilityNodeInfo.AccessibilityAction) u1.e.a);
                accessibilityNodeInfo4.removeAction((AccessibilityNodeInfo.AccessibilityAction) u1.f.a);
                break;
            case BinaryTag.LIST /* 6 */:
                AccessibilityNodeInfo accessibilityNodeInfo5 = b2Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo5);
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) obj;
                int i3 = MaterialButtonToggleGroup.x;
                if (view instanceof MaterialButton) {
                    int i4 = 0;
                    for (int i5 = 0; i5 < materialButtonToggleGroup.getChildCount(); i5++) {
                        if (materialButtonToggleGroup.getChildAt(i5) == view) {
                            i = i4;
                            accessibilityNodeInfo5.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(0, 1, i, 1, false, ((MaterialButton) view).v));
                            break;
                        } else {
                            if ((materialButtonToggleGroup.getChildAt(i5) instanceof MaterialButton) && materialButtonToggleGroup.getChildAt(i5).getVisibility() != 8) {
                                i4++;
                            }
                        }
                    }
                }
                i = -1;
                accessibilityNodeInfo5.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(0, 1, i, 1, false, ((MaterialButton) view).v));
                break;
            case BinaryTag.MAP /* 7 */:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, b2Var.a);
                ok1 ok1Var = (ok1) obj;
                b2Var.b(new u1(16, ok1Var.p0.getVisibility() == 0 ? ok1Var.q(R.string.mtrl_picker_toggle_to_year_selection) : ok1Var.q(R.string.mtrl_picker_toggle_to_day_selection)));
                break;
            case 8:
                AccessibilityNodeInfo accessibilityNodeInfo6 = b2Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo6);
                accessibilityNodeInfo6.setCheckable(((NavigationMenuItemView) obj).E);
                break;
            case 9:
                view.getClass();
                AccessibilityNodeInfo accessibilityNodeInfo7 = b2Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo7);
                accessibilityNodeInfo7.setViewIdResourceName(((s03) obj).getTabBarItemTestID());
                break;
        }
    }

    @Override // defpackage.j1
    public void e(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.d) {
            case 3:
                super.e(view, accessibilityEvent);
                if (accessibilityEvent.getEventType() == 1) {
                    ((gj) this.e).b();
                    break;
                }
                break;
            default:
                super.e(view, accessibilityEvent);
                break;
        }
    }

    @Override // defpackage.j1
    public boolean f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        switch (this.d) {
            case BinaryTag.DOUBLE /* 5 */:
                int[] iArr = ga0.J;
                return this.a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
            default:
                return super.f(viewGroup, view, accessibilityEvent);
        }
    }

    @Override // defpackage.j1
    public boolean g(View view, int i, Bundle bundle) {
        switch (this.d) {
            case 2:
                if (i == 1048576) {
                    wn0 wn0Var = (wn0) this.e;
                    if (wn0Var.q) {
                        wn0Var.cancel();
                        break;
                    }
                }
                break;
        }
        return super.g(view, i, bundle);
    }
}
