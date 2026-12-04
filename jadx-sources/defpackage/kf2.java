package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class kf2 extends j1 {
    public final lf2 d;
    public final WeakHashMap e = new WeakHashMap();

    public kf2(lf2 lf2Var) {
        this.d = lf2Var;
    }

    @Override // defpackage.j1
    public final boolean a(View view, AccessibilityEvent accessibilityEvent) {
        j1 j1Var = (j1) this.e.get(view);
        return j1Var != null ? j1Var.a(view, accessibilityEvent) : this.a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // defpackage.j1
    public final tw2 b(View view) {
        j1 j1Var = (j1) this.e.get(view);
        return j1Var != null ? j1Var.b(view) : super.b(view);
    }

    @Override // defpackage.j1
    public final void c(View view, AccessibilityEvent accessibilityEvent) {
        j1 j1Var = (j1) this.e.get(view);
        if (j1Var != null) {
            j1Var.c(view, accessibilityEvent);
        } else {
            super.c(view, accessibilityEvent);
        }
    }

    @Override // defpackage.j1
    public final void d(View view, b2 b2Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = b2Var.a;
        lf2 lf2Var = this.d;
        RecyclerView recyclerView = lf2Var.d;
        RecyclerView recyclerView2 = lf2Var.d;
        boolean K = recyclerView.K();
        View.AccessibilityDelegate accessibilityDelegate = this.a;
        if (K || recyclerView2.getLayoutManager() == null) {
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            return;
        }
        recyclerView2.getLayoutManager().W(view, b2Var);
        j1 j1Var = (j1) this.e.get(view);
        if (j1Var != null) {
            j1Var.d(view, b2Var);
        } else {
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        }
    }

    @Override // defpackage.j1
    public final void e(View view, AccessibilityEvent accessibilityEvent) {
        j1 j1Var = (j1) this.e.get(view);
        if (j1Var != null) {
            j1Var.e(view, accessibilityEvent);
        } else {
            super.e(view, accessibilityEvent);
        }
    }

    @Override // defpackage.j1
    public final boolean f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        j1 j1Var = (j1) this.e.get(viewGroup);
        return j1Var != null ? j1Var.f(viewGroup, view, accessibilityEvent) : this.a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    @Override // defpackage.j1
    public final boolean g(View view, int i, Bundle bundle) {
        lf2 lf2Var = this.d;
        RecyclerView recyclerView = lf2Var.d;
        RecyclerView recyclerView2 = lf2Var.d;
        if (recyclerView.K() || recyclerView2.getLayoutManager() == null) {
            return super.g(view, i, bundle);
        }
        j1 j1Var = (j1) this.e.get(view);
        if (j1Var != null) {
            if (j1Var.g(view, i, bundle)) {
                return true;
            }
        } else if (super.g(view, i, bundle)) {
            return true;
        }
        bf2 bf2Var = recyclerView2.getLayoutManager().b.i;
        return false;
    }

    @Override // defpackage.j1
    public final void h(View view, int i) {
        j1 j1Var = (j1) this.e.get(view);
        if (j1Var != null) {
            j1Var.h(view, i);
        } else {
            super.h(view, i);
        }
    }

    @Override // defpackage.j1
    public final void i(View view, AccessibilityEvent accessibilityEvent) {
        j1 j1Var = (j1) this.e.get(view);
        if (j1Var != null) {
            j1Var.i(view, accessibilityEvent);
        } else {
            super.i(view, accessibilityEvent);
        }
    }
}
