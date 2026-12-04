package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class sj {
    public final float a;
    public final float b;
    public final Integer c;
    public final Float d;
    public final Float e;
    public final Boolean f;

    public sj(float f, float f2, Integer num, Float f3, Float f4, Boolean bool) {
        this.a = f;
        this.b = f2;
        this.c = num;
        this.d = f3;
        this.e = f4;
        this.f = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sj)) {
            return false;
        }
        sj sjVar = (sj) obj;
        return Float.compare(this.a, sjVar.a) == 0 && Float.compare(this.b, sjVar.b) == 0 && a21.h(this.c, sjVar.c) && a21.h(this.d, sjVar.d) && a21.h(this.e, sjVar.e) && a21.h(this.f, sjVar.f);
    }

    public final int hashCode() {
        int hashCode = (Float.hashCode(this.b) + (Float.hashCode(this.a) * 31)) * 31;
        Integer num = this.c;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Float f = this.d;
        int hashCode3 = (hashCode2 + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.e;
        int hashCode4 = (hashCode3 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Boolean bool = this.f;
        return hashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "BoxShadow(offsetX=" + this.a + ", offsetY=" + this.b + ", color=" + this.c + ", blurRadius=" + this.d + ", spreadDistance=" + this.e + ", inset=" + this.f + ")";
    }
}
