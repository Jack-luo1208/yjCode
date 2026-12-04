package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ni {
    public static final ni h;
    public static final ni i;
    public static final ni j;
    public static final ni k;
    public static final ni l;
    public static final ni m;
    public static final ni n;
    public static final ni o;
    public static final ni p;
    public static final ni q;
    public static final ni r;
    public static final ni s;
    public static final ni t;
    public static final /* synthetic */ ni[] u;
    public static final /* synthetic */ nd0 v;

    static {
        ni niVar = new ni("BORDER_RADIUS", 0);
        h = niVar;
        ni niVar2 = new ni("BORDER_TOP_LEFT_RADIUS", 1);
        i = niVar2;
        ni niVar3 = new ni("BORDER_TOP_RIGHT_RADIUS", 2);
        j = niVar3;
        ni niVar4 = new ni("BORDER_BOTTOM_RIGHT_RADIUS", 3);
        k = niVar4;
        ni niVar5 = new ni("BORDER_BOTTOM_LEFT_RADIUS", 4);
        l = niVar5;
        ni niVar6 = new ni("BORDER_TOP_START_RADIUS", 5);
        m = niVar6;
        ni niVar7 = new ni("BORDER_TOP_END_RADIUS", 6);
        n = niVar7;
        ni niVar8 = new ni("BORDER_BOTTOM_START_RADIUS", 7);
        o = niVar8;
        ni niVar9 = new ni("BORDER_BOTTOM_END_RADIUS", 8);
        p = niVar9;
        ni niVar10 = new ni("BORDER_END_END_RADIUS", 9);
        q = niVar10;
        ni niVar11 = new ni("BORDER_END_START_RADIUS", 10);
        r = niVar11;
        ni niVar12 = new ni("BORDER_START_END_RADIUS", 11);
        s = niVar12;
        ni niVar13 = new ni("BORDER_START_START_RADIUS", 12);
        t = niVar13;
        ni[] niVarArr = {niVar, niVar2, niVar3, niVar4, niVar5, niVar6, niVar7, niVar8, niVar9, niVar10, niVar11, niVar12, niVar13};
        u = niVarArr;
        v = new nd0(niVarArr);
    }

    public static ni valueOf(String str) {
        return (ni) Enum.valueOf(ni.class, str);
    }

    public static ni[] values() {
        return (ni[]) u.clone();
    }
}
