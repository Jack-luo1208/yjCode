package defpackage;

import android.view.ViewGroup;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class g70 {
    public final d70 a;
    public final float b;
    public f70 c;

    public g70(v23 v23Var, pm2 pm2Var) {
        v23Var.getClass();
        d70 d70Var = new d70(v23Var, this.b);
        d70Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        d70Var.setOnClickListener(new fr(2, pm2Var));
        this.a = d70Var;
        this.b = 0.3f;
    }
}
