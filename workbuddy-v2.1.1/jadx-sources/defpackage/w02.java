package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class w02 extends qm implements v91 {
    public final boolean h;

    public w02(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.h = (i & 2) == 2;
    }

    @Override // defpackage.qm
    public final k71 compute() {
        return this.h ? this : super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof w02) {
            w02 w02Var = (w02) obj;
            return getOwner().equals(w02Var.getOwner()) && getName().equals(w02Var.getName()) && getSignature().equals(w02Var.getSignature()) && a21.h(getBoundReceiver(), w02Var.getBoundReceiver());
        }
        if (obj instanceof v91) {
            return obj.equals(compute());
        }
        return false;
    }

    public final int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    @Override // defpackage.qm
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final v91 getReflected() {
        if (this.h) {
            w82.t("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
            return null;
        }
        k71 compute = compute();
        if (compute != this) {
            return (v91) compute;
        }
        throw new iy();
    }

    public final String toString() {
        k71 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
