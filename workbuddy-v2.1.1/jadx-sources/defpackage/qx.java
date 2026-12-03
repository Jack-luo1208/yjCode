package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class qx {
    public static final qx h;
    public static final qx i;
    public static final qx j;
    public static final /* synthetic */ qx[] k;

    static {
        qx qxVar = new qx("NONE", 0);
        h = qxVar;
        qx qxVar2 = new qx("VERTICAL", 1);
        i = qxVar2;
        qx qxVar3 = new qx("HORIZONTAL", 2);
        j = qxVar3;
        k = new qx[]{qxVar, qxVar2, qxVar3};
    }

    public static qx valueOf(String str) {
        return (qx) Enum.valueOf(qx.class, str);
    }

    public static qx[] values() {
        return (qx[]) k.clone();
    }
}
