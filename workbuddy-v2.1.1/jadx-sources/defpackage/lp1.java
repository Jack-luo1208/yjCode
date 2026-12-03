package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class lp1 {
    public static lp1[] i;

    /* JADX INFO: Fake field, exist only in values array */
    lp1 EF5;
    public static final /* synthetic */ lp1[] j = {new lp1("OP_CODE_CREATE_ANIMATED_NODE", 0), new lp1("OP_CODE_UPDATE_ANIMATED_NODE_CONFIG", 1), new lp1("OP_CODE_GET_VALUE", 2), new lp1("OP_START_LISTENING_TO_ANIMATED_NODE_VALUE", 3), new lp1("OP_STOP_LISTENING_TO_ANIMATED_NODE_VALUE", 4), new lp1("OP_CODE_CONNECT_ANIMATED_NODES", 5), new lp1("OP_CODE_DISCONNECT_ANIMATED_NODES", 6), new lp1("OP_CODE_START_ANIMATING_NODE", 7), new lp1("OP_CODE_STOP_ANIMATION", 8), new lp1("OP_CODE_SET_ANIMATED_NODE_VALUE", 9), new lp1("OP_CODE_SET_ANIMATED_NODE_OFFSET", 10), new lp1("OP_CODE_FLATTEN_ANIMATED_NODE_OFFSET", 11), new lp1("OP_CODE_EXTRACT_ANIMATED_NODE_OFFSET", 12), new lp1("OP_CODE_CONNECT_ANIMATED_NODE_TO_VIEW", 13), new lp1("OP_CODE_DISCONNECT_ANIMATED_NODE_FROM_VIEW", 14), new lp1("OP_CODE_RESTORE_DEFAULT_VALUES", 15), new lp1("OP_CODE_DROP_ANIMATED_NODE", 16), new lp1("OP_CODE_ADD_ANIMATED_EVENT_TO_VIEW", 17), new lp1("OP_CODE_REMOVE_ANIMATED_EVENT_FROM_VIEW", 18), new lp1("OP_CODE_ADD_LISTENER", 19), new lp1("OP_CODE_REMOVE_LISTENERS", 20)};
    public static final ks1 h = new ks1(22);

    public static lp1 valueOf(String str) {
        return (lp1) Enum.valueOf(lp1.class, str);
    }

    public static lp1[] values() {
        return (lp1[]) j.clone();
    }
}
