package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class b43 extends ir0 {
    public final /* synthetic */ int f;
    public boolean g;
    public int h;
    public final /* synthetic */ Object i;

    public b43(c43 c43Var, int i) {
        this.f = 0;
        this.i = c43Var;
        this.h = i;
        this.g = false;
    }

    public b43(ni0 ni0Var) {
        this.f = 1;
        this.i = ni0Var;
        this.g = false;
        this.h = 0;
    }

    @Override // defpackage.ie3
    public final void a() {
        int i = this.f;
        Object obj = this.i;
        switch (i) {
            case 0:
                if (!this.g) {
                    ((c43) obj).a.setVisibility(this.h);
                    break;
                }
                break;
            default:
                int i2 = this.h + 1;
                this.h = i2;
                ni0 ni0Var = (ni0) obj;
                if (i2 == ((ArrayList) ni0Var.j).size()) {
                    ie3 ie3Var = (ie3) ni0Var.l;
                    if (ie3Var != null) {
                        ie3Var.a();
                    }
                    this.h = 0;
                    this.g = false;
                    ni0Var.i = false;
                    break;
                }
                break;
        }
    }

    @Override // defpackage.ir0, defpackage.ie3
    public void b() {
        switch (this.f) {
            case 0:
                this.g = true;
                break;
        }
    }

    @Override // defpackage.ir0, defpackage.ie3
    public final void d() {
        int i = this.f;
        Object obj = this.i;
        switch (i) {
            case 0:
                ((c43) obj).a.setVisibility(0);
                break;
            default:
                if (!this.g) {
                    this.g = true;
                    ie3 ie3Var = (ie3) ((ni0) obj).l;
                    if (ie3Var != null) {
                        ie3Var.d();
                        break;
                    }
                }
                break;
        }
    }
}
