package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public enum ba3 {
    /* JADX INFO: Fake field, exist only in values array */
    UBYTE(f00.A("kotlin/UByte", false)),
    /* JADX INFO: Fake field, exist only in values array */
    USHORT(f00.A("kotlin/UShort", false)),
    /* JADX INFO: Fake field, exist only in values array */
    UINT(f00.A("kotlin/UInt", false)),
    /* JADX INFO: Fake field, exist only in values array */
    ULONG(f00.A("kotlin/ULong", false));

    public final lq h;
    public final gp1 i;
    public final lq j;

    ba3(lq lqVar) {
        this.h = lqVar;
        gp1 f = lqVar.f();
        this.i = f;
        this.j = new lq(lqVar.a, gp1.e(f.b() + "Array"));
    }
}
