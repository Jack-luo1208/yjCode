package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class z30 implements x30 {
    public final kg3 d;
    public int f;
    public int g;
    public kg3 a = null;
    public boolean b = false;
    public boolean c = false;
    public int e = 1;
    public int h = 1;
    public b70 i = null;
    public boolean j = false;
    public final ArrayList k = new ArrayList();
    public final ArrayList l = new ArrayList();

    public z30(kg3 kg3Var) {
        this.d = kg3Var;
    }

    @Override // defpackage.x30
    public final void a(x30 x30Var) {
        ArrayList arrayList = this.l;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((z30) it.next()).j) {
                return;
            }
        }
        this.c = true;
        kg3 kg3Var = this.a;
        if (kg3Var != null) {
            kg3Var.a(this);
        }
        if (this.b) {
            this.d.a(this);
            return;
        }
        Iterator it2 = arrayList.iterator();
        z30 z30Var = null;
        int i = 0;
        while (it2.hasNext()) {
            z30 z30Var2 = (z30) it2.next();
            if (!(z30Var2 instanceof b70)) {
                i++;
                z30Var = z30Var2;
            }
        }
        if (z30Var != null && i == 1 && z30Var.j) {
            b70 b70Var = this.i;
            if (b70Var != null) {
                if (!b70Var.j) {
                    return;
                } else {
                    this.f = this.h * b70Var.g;
                }
            }
            d(z30Var.g + this.f);
        }
        kg3 kg3Var2 = this.a;
        if (kg3Var2 != null) {
            kg3Var2.a(this);
        }
    }

    public final void b(kg3 kg3Var) {
        this.k.add(kg3Var);
        if (this.j) {
            kg3Var.a(kg3Var);
        }
    }

    public final void c() {
        this.l.clear();
        this.k.clear();
        this.j = false;
        this.g = 0;
        this.c = false;
        this.b = false;
    }

    public void d(int i) {
        if (this.j) {
            return;
        }
        this.j = true;
        this.g = i;
        Iterator it = this.k.iterator();
        while (it.hasNext()) {
            x30 x30Var = (x30) it.next();
            x30Var.a(x30Var);
        }
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.d.b.g0);
        sb.append(":");
        switch (this.e) {
            case 1:
                str = "UNKNOWN";
                break;
            case 2:
                str = "HORIZONTAL_DIMENSION";
                break;
            case 3:
                str = "VERTICAL_DIMENSION";
                break;
            case 4:
                str = "LEFT";
                break;
            case BinaryTag.DOUBLE /* 5 */:
                str = "RIGHT";
                break;
            case BinaryTag.LIST /* 6 */:
                str = "TOP";
                break;
            case BinaryTag.MAP /* 7 */:
                str = "BOTTOM";
                break;
            case 8:
                str = "BASELINE";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append("(");
        sb.append(this.j ? Integer.valueOf(this.g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.l.size());
        sb.append(":d=");
        sb.append(this.k.size());
        sb.append(">");
        return sb.toString();
    }
}
