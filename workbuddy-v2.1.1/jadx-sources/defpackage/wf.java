package defpackage;

import com.facebook.react.bridge.ModuleHolder;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class wf implements Iterator, n81 {
    public Map.Entry h;
    public final /* synthetic */ Iterator i;
    public final /* synthetic */ xf j;
    public final /* synthetic */ ReactApplicationContext k;

    public wf(Iterator it, xf xfVar, ReactApplicationContext reactApplicationContext) {
        this.i = it;
        this.j = xfVar;
        this.k = reactApplicationContext;
    }

    public final void c() {
        Map.Entry entry;
        do {
            Iterator it = this.i;
            if (!it.hasNext()) {
                this.h = null;
                return;
            }
            entry = (Map.Entry) it.next();
        } while (((ReactModuleInfo) entry.getValue()).e);
        this.h = entry;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.h == null) {
            c();
        }
        return this.h != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.h == null) {
            c();
        }
        Map.Entry entry = this.h;
        if (entry == null) {
            throw new NoSuchElementException("ModuleHolder not found");
        }
        c();
        return new ModuleHolder((ReactModuleInfo) entry.getValue(), new rz(this.j, (String) entry.getKey(), this.k));
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
