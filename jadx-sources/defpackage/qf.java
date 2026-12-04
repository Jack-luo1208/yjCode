package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class qf extends RuntimeException {
    public qf() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public /* synthetic */ qf(Exception exc) {
        super("An exception was thrown by an Executor", exc);
    }

    public qf(Integer num) {
        super("Invalid size: " + num);
    }

    public qf(String str) {
        super("Invalid request builder: ".concat(str));
    }
}
