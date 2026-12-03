package defpackage;

import android.graphics.Typeface;
import com.google.android.material.chip.Chip;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class kp extends aq1 {
    public final /* synthetic */ int u;
    public final /* synthetic */ Object v;

    public /* synthetic */ kp(int i, Object obj) {
        this.u = i;
        this.v = obj;
    }

    private final void G0(int i) {
    }

    @Override // defpackage.aq1
    public final void U(int i) {
        switch (this.u) {
            case 0:
                break;
            default:
                c23 c23Var = (c23) this.v;
                c23Var.e = true;
                b23 b23Var = (b23) c23Var.f.get();
                if (b23Var != null) {
                    b23Var.a();
                    break;
                }
                break;
        }
    }

    @Override // defpackage.aq1
    public final void V(Typeface typeface, boolean z) {
        int i = this.u;
        Object obj = this.v;
        switch (i) {
            case 0:
                Chip chip = (Chip) obj;
                np npVar = chip.l;
                chip.setText(npVar.T0 ? npVar.V : chip.getText());
                chip.requestLayout();
                chip.invalidate();
                break;
            default:
                if (!z) {
                    c23 c23Var = (c23) obj;
                    c23Var.e = true;
                    b23 b23Var = (b23) c23Var.f.get();
                    if (b23Var != null) {
                        b23Var.a();
                        break;
                    }
                }
                break;
        }
    }
}
