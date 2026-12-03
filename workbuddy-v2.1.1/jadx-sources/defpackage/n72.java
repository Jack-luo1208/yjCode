package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import android.text.method.QwertyKeyListener;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class n72 implements TextWatcher {
    public final /* synthetic */ q72 h;

    public n72(q72 q72Var) {
        this.h = q72Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        editable.getClass();
        q72 q72Var = this.h;
        if (q72Var.p || (copyOnWriteArrayList = q72Var.t) == null) {
            return;
        }
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            ((TextWatcher) it.next()).afterTextChanged(editable);
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        charSequence.getClass();
        q72 q72Var = this.h;
        if (q72Var.p || (copyOnWriteArrayList = q72Var.t) == null) {
            return;
        }
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            ((TextWatcher) it.next()).beforeTextChanged(charSequence, i, i2, i3);
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        charSequence.getClass();
        QwertyKeyListener qwertyKeyListener = q72.a0;
        q72 q72Var = this.h;
        if (!q72Var.p && (copyOnWriteArrayList = q72Var.t) != null) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((TextWatcher) it.next()).onTextChanged(charSequence, i, i2, i3);
            }
        }
        q72Var.l();
        q72Var.i();
    }
}
