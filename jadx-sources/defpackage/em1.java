package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class em1 extends BaseAdapter {
    public final hm1 h;
    public int i = -1;
    public boolean j;
    public final boolean k;
    public final LayoutInflater l;
    public final int m;

    public em1(hm1 hm1Var, LayoutInflater layoutInflater, boolean z, int i) {
        this.k = z;
        this.l = layoutInflater;
        this.h = hm1Var;
        this.m = i;
        a();
    }

    public final void a() {
        hm1 hm1Var = this.h;
        lm1 lm1Var = hm1Var.v;
        if (lm1Var != null) {
            hm1Var.i();
            ArrayList arrayList = hm1Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((lm1) arrayList.get(i)) == lm1Var) {
                    this.i = i;
                    return;
                }
            }
        }
        this.i = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final lm1 getItem(int i) {
        ArrayList l;
        boolean z = this.k;
        hm1 hm1Var = this.h;
        if (z) {
            hm1Var.i();
            l = hm1Var.j;
        } else {
            l = hm1Var.l();
        }
        int i2 = this.i;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (lm1) l.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList l;
        boolean z = this.k;
        hm1 hm1Var = this.h;
        if (z) {
            hm1Var.i();
            l = hm1Var.j;
        } else {
            l = hm1Var.l();
        }
        return this.i < 0 ? l.size() : l.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        boolean z = false;
        if (view == null) {
            view = this.l.inflate(this.m, viewGroup, false);
        }
        int i2 = getItem(i).b;
        int i3 = i - 1;
        int i4 = i3 >= 0 ? getItem(i3).b : i2;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.h.m() && i2 != i4) {
            z = true;
        }
        listMenuItemView.setGroupDividerEnabled(z);
        zm1 zm1Var = (zm1) view;
        if (this.j) {
            listMenuItemView.setForceShowIcon(true);
        }
        zm1Var.c(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
