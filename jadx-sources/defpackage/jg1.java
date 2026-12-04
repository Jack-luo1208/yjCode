package defpackage;

import ai.workbuddy.mobile.R;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class jg1 extends BaseAdapter {
    public int h = -1;
    public final /* synthetic */ kg1 i;

    public jg1(kg1 kg1Var) {
        this.i = kg1Var;
        a();
    }

    public final void a() {
        hm1 hm1Var = this.i.j;
        lm1 lm1Var = hm1Var.v;
        if (lm1Var != null) {
            hm1Var.i();
            ArrayList arrayList = hm1Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((lm1) arrayList.get(i)) == lm1Var) {
                    this.h = i;
                    return;
                }
            }
        }
        this.h = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final lm1 getItem(int i) {
        kg1 kg1Var = this.i;
        hm1 hm1Var = kg1Var.j;
        hm1Var.i();
        ArrayList arrayList = hm1Var.j;
        kg1Var.getClass();
        int i2 = this.h;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (lm1) arrayList.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        kg1 kg1Var = this.i;
        hm1 hm1Var = kg1Var.j;
        hm1Var.i();
        int size = hm1Var.j.size();
        kg1Var.getClass();
        return this.h < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.i.i.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
        }
        ((zm1) view).c(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
