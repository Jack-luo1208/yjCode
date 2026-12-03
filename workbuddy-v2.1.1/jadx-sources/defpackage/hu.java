package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class hu {
    public final rx a;
    public final rx b;
    public final rx c;
    public final rx d;

    public hu(rx rxVar, rx rxVar2, rx rxVar3, rx rxVar4) {
        this.a = rxVar;
        this.b = rxVar2;
        this.c = rxVar3;
        this.d = rxVar4;
    }

    public final boolean a() {
        rx rxVar = this.a;
        if (rxVar.a > 0.0f || rxVar.b > 0.0f) {
            return true;
        }
        rx rxVar2 = this.b;
        if (rxVar2.a > 0.0f || rxVar2.b > 0.0f) {
            return true;
        }
        rx rxVar3 = this.c;
        return rxVar3.a > 0.0f || rxVar3.b > 0.0f || this.d.a > 0.0f;
    }

    public final boolean b() {
        rx rxVar = this.b;
        rx rxVar2 = this.a;
        return rxVar2.equals(rxVar) && rxVar2.equals(this.c) && rxVar2.equals(this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hu)) {
            return false;
        }
        hu huVar = (hu) obj;
        return this.a.equals(huVar.a) && this.b.equals(huVar.b) && this.c.equals(huVar.c) && this.d.equals(huVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ComputedBorderRadius(topLeft=" + this.a + ", topRight=" + this.b + ", bottomLeft=" + this.c + ", bottomRight=" + this.d + ")";
    }
}
