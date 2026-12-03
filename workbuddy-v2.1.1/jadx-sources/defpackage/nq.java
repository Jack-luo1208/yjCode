package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class nq {
    public static final nq h;
    public static final nq i;
    public static final nq j;
    public static final nq k;
    public static final nq l;
    public static final nq m;
    public static final /* synthetic */ nq[] n;

    static {
        nq nqVar = new nq("CLASS", 0);
        h = nqVar;
        nq nqVar2 = new nq("INTERFACE", 1);
        i = nqVar2;
        nq nqVar3 = new nq("ENUM_CLASS", 2);
        j = nqVar3;
        nq nqVar4 = new nq("ENUM_ENTRY", 3);
        k = nqVar4;
        nq nqVar5 = new nq("ANNOTATION_CLASS", 4);
        l = nqVar5;
        nq nqVar6 = new nq("OBJECT", 5);
        m = nqVar6;
        n = new nq[]{nqVar, nqVar2, nqVar3, nqVar4, nqVar5, nqVar6};
    }

    public static nq valueOf(String str) {
        return (nq) Enum.valueOf(nq.class, str);
    }

    public static nq[] values() {
        return (nq[]) n.clone();
    }

    public final boolean a() {
        return this == m || this == k;
    }
}
