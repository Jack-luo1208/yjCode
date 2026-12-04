package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;
import com.swmansion.worklets.networking.WorkletsWebSocket;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class kg1 implements ym1, AdapterView.OnItemClickListener {
    public Context h;
    public LayoutInflater i;
    public hm1 j;
    public ExpandedMenuView k;
    public xm1 l;
    public jg1 m;

    public kg1(ContextWrapper contextWrapper) {
        this.h = contextWrapper;
        this.i = LayoutInflater.from(contextWrapper);
    }

    @Override // defpackage.ym1
    public final void b(hm1 hm1Var, boolean z) {
        xm1 xm1Var = this.l;
        if (xm1Var != null) {
            xm1Var.b(hm1Var, z);
        }
    }

    @Override // defpackage.ym1
    public final boolean d(lm1 lm1Var) {
        return false;
    }

    @Override // defpackage.ym1
    public final void e(Parcelable parcelable) {
        SparseArray<Parcelable> sparseParcelableArray = ((Bundle) parcelable).getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.k.restoreHierarchyState(sparseParcelableArray);
        }
    }

    @Override // defpackage.ym1
    public final void f(xm1 xm1Var) {
        throw null;
    }

    @Override // defpackage.ym1
    public final boolean g(lm1 lm1Var) {
        return false;
    }

    @Override // defpackage.ym1
    public final int getId() {
        return 0;
    }

    @Override // defpackage.ym1
    public final void i(Context context, hm1 hm1Var) {
        if (this.h != null) {
            this.h = context;
            if (this.i == null) {
                this.i = LayoutInflater.from(context);
            }
        }
        this.j = hm1Var;
        jg1 jg1Var = this.m;
        if (jg1Var != null) {
            jg1Var.notifyDataSetChanged();
        }
    }

    @Override // defpackage.ym1
    public final void j(boolean z) {
        jg1 jg1Var = this.m;
        if (jg1Var != null) {
            jg1Var.notifyDataSetChanged();
        }
    }

    @Override // defpackage.ym1
    public final boolean k(jy2 jy2Var) {
        boolean hasVisibleItems = jy2Var.hasVisibleItems();
        Context context = jy2Var.a;
        if (!hasVisibleItems) {
            return false;
        }
        im1 im1Var = new im1();
        im1Var.h = jy2Var;
        f4 f4Var = new f4(context);
        b4 b4Var = (b4) f4Var.j;
        kg1 kg1Var = new kg1(b4Var.a);
        im1Var.j = kg1Var;
        kg1Var.l = im1Var;
        jy2Var.b(kg1Var, context);
        kg1 kg1Var2 = im1Var.j;
        if (kg1Var2.m == null) {
            kg1Var2.m = new jg1(kg1Var2);
        }
        b4Var.o = kg1Var2.m;
        b4Var.p = im1Var;
        View view = jy2Var.o;
        if (view != null) {
            b4Var.e = view;
        } else {
            b4Var.c = jy2Var.n;
            b4Var.d = jy2Var.m;
        }
        b4Var.m = im1Var;
        g4 j = f4Var.j();
        im1Var.i = j;
        j.setOnDismissListener(im1Var);
        WindowManager.LayoutParams attributes = im1Var.i.getWindow().getAttributes();
        attributes.type = WorkletsWebSocket.CLOSE_UNSUPPORTED_DATA;
        attributes.flags |= 131072;
        im1Var.i.show();
        xm1 xm1Var = this.l;
        if (xm1Var == null) {
            return true;
        }
        xm1Var.r(jy2Var);
        return true;
    }

    @Override // defpackage.ym1
    public final boolean l() {
        return false;
    }

    @Override // defpackage.ym1
    public final Parcelable m() {
        if (this.k == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.k;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        return bundle;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.j.q(this.m.getItem(i), this, 0);
    }
}
