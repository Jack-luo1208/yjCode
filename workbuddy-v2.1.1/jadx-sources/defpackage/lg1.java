package defpackage;

import android.view.View;
import android.widget.AdapterView;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class lg1 implements AdapterView.OnItemSelectedListener {
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;

    public /* synthetic */ lg1(int i, Object obj) {
        this.h = i;
        this.i = obj;
    }

    private final void a(AdapterView adapterView) {
    }

    private final void b(AdapterView adapterView) {
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        oa0 oa0Var;
        int i2 = this.h;
        Object obj = this.i;
        switch (i2) {
            case 0:
                if (i != -1 && (oa0Var = ((rg1) obj).j) != null) {
                    oa0Var.setListSelectionHidden(false);
                    break;
                }
                break;
            default:
                ((fz) obj).o(i);
                break;
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
        int i = this.h;
    }
}
