package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class mq {
    public static final mq i;
    public static final mq j;
    public static final /* synthetic */ mq[] k;
    public static final /* synthetic */ nd0 l;
    public final ql0 h;

    static {
        mq mqVar = new mq("CLASS", 0, 0);
        mq mqVar2 = new mq("INTERFACE", 1, 1);
        mq mqVar3 = new mq("ENUM_CLASS", 2, 2);
        mq mqVar4 = new mq("ENUM_ENTRY", 3, 3);
        mq mqVar5 = new mq("ANNOTATION_CLASS", 4, 4);
        mq mqVar6 = new mq("OBJECT", 5, 5);
        i = mqVar6;
        mq mqVar7 = new mq("COMPANION_OBJECT", 6, 6);
        j = mqVar7;
        mq[] mqVarArr = {mqVar, mqVar2, mqVar3, mqVar4, mqVar5, mqVar6, mqVar7};
        k = mqVarArr;
        l = new nd0(mqVarArr);
    }

    public mq(String str, int i2, int i3) {
        sl0 sl0Var = ul0.f;
        sl0Var.getClass();
        this.h = new ql0(sl0Var, i3);
    }

    public static mq valueOf(String str) {
        return (mq) Enum.valueOf(mq.class, str);
    }

    public static mq[] values() {
        return (mq[]) k.clone();
    }
}
