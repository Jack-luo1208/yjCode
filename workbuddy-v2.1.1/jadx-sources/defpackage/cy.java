package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class cy {
    public static final cy h;
    public static final cy i;
    public static final cy j;
    public static final cy k;
    public static final cy l;
    public static final /* synthetic */ cy[] m;

    static {
        cy cyVar = new cy("CPU_ACQUIRED", 0);
        h = cyVar;
        cy cyVar2 = new cy("BLOCKING", 1);
        i = cyVar2;
        cy cyVar3 = new cy("PARKING", 2);
        j = cyVar3;
        cy cyVar4 = new cy("DORMANT", 3);
        k = cyVar4;
        cy cyVar5 = new cy("TERMINATED", 4);
        l = cyVar5;
        m = new cy[]{cyVar, cyVar2, cyVar3, cyVar4, cyVar5};
    }

    public static cy valueOf(String str) {
        return (cy) Enum.valueOf(cy.class, str);
    }

    public static cy[] values() {
        return (cy[]) m.clone();
    }
}
