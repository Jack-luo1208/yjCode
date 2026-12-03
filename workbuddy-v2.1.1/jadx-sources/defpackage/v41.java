package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class v41 extends CancellationException {
    public final transient e51 h;

    public v41(String str, Throwable th, e51 e51Var) {
        super(str);
        this.h = e51Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v41)) {
            return false;
        }
        v41 v41Var = (v41) obj;
        if (!a21.h(v41Var.getMessage(), getMessage())) {
            return false;
        }
        Object obj2 = v41Var.h;
        if (obj2 == null) {
            obj2 = ps1.h;
        }
        Object obj3 = this.h;
        if (obj3 == null) {
            obj3 = ps1.h;
        }
        return a21.h(obj2, obj3) && a21.h(v41Var.getCause(), getCause());
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        String message = getMessage();
        message.getClass();
        int hashCode = message.hashCode() * 31;
        Object obj = this.h;
        if (obj == null) {
            obj = ps1.h;
        }
        int hashCode2 = (hashCode + (obj != null ? obj.hashCode() : 0)) * 31;
        Throwable cause = getCause();
        return hashCode2 + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("; job=");
        Object obj = this.h;
        if (obj == null) {
            obj = ps1.h;
        }
        sb.append(obj);
        return sb.toString();
    }
}
