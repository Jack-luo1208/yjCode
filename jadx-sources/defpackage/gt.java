package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class gt {
    public static final gt h;
    public static final gt i;
    public static final gt j;
    public static final /* synthetic */ gt[] k;

    static {
        gt gtVar = new gt("INHERIT", 0);
        h = gtVar;
        gt gtVar2 = new gt("LIGHT", 1);
        i = gtVar2;
        gt gtVar3 = new gt("DARK", 2);
        j = gtVar3;
        k = new gt[]{gtVar, gtVar2, gtVar3};
    }

    public static gt valueOf(String str) {
        return (gt) Enum.valueOf(gt.class, str);
    }

    public static gt[] values() {
        return (gt[]) k.clone();
    }
}
