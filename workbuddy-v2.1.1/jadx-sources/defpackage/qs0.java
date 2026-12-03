package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class qs0 extends qm implements gs0, k81 {
    private final int arity;
    private final int flags;

    public qs0(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = 0;
    }

    @Override // defpackage.qm
    public k71 computeReflected() {
        return ah2.a.a(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof qs0) {
            qs0 qs0Var = (qs0) obj;
            return getName().equals(qs0Var.getName()) && getSignature().equals(qs0Var.getSignature()) && this.flags == qs0Var.flags && this.arity == qs0Var.arity && a21.h(getBoundReceiver(), qs0Var.getBoundReceiver()) && a21.h(getOwner(), qs0Var.getOwner());
        }
        if (obj instanceof k81) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // defpackage.gs0
    public int getArity() {
        return this.arity;
    }

    @Override // defpackage.qm
    public k81 getReflected() {
        k71 compute = compute();
        if (compute != this) {
            return (k81) compute;
        }
        throw new iy();
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // defpackage.k81
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // defpackage.k81
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // defpackage.k81
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // defpackage.k81
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // defpackage.k71
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        k71 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
