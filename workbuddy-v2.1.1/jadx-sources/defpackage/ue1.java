package defpackage;

import java.io.UnsupportedEncodingException;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ue1 extends AbstractList implements RandomAccess, ve1 {
    public static final r93 i = new r93(new ue1());
    public final ArrayList h;

    public ue1() {
        this.h = new ArrayList();
    }

    public ue1(ve1 ve1Var) {
        this.h = new ArrayList(ve1Var.size());
        addAll(ve1Var);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        this.h.add(i2, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i2, Collection collection) {
        if (collection instanceof ve1) {
            collection = ((ve1) collection).j();
        }
        boolean addAll = this.h.addAll(i2, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.h.size(), collection);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.h.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.ve1
    public final ol d(int i2) {
        ol ug1Var;
        ArrayList arrayList = this.h;
        Object obj = arrayList.get(i2);
        if (obj instanceof ol) {
            ug1Var = (ol) obj;
        } else if (obj instanceof String) {
            try {
                ug1Var = new ug1(((String) obj).getBytes("UTF-8"));
            } catch (UnsupportedEncodingException e) {
                w82.l("UTF-8 not supported?", e);
                return null;
            }
        } else {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, 0, bArr2, 0, length);
            ug1Var = new ug1(bArr2);
        }
        if (ug1Var != obj) {
            arrayList.set(i2, ug1Var);
        }
        return ug1Var;
    }

    @Override // defpackage.ve1
    public final r93 f() {
        return new r93(this);
    }

    @Override // defpackage.ve1
    public final void g(ug1 ug1Var) {
        this.h.add(ug1Var);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        ArrayList arrayList = this.h;
        Object obj = arrayList.get(i2);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof ol) {
            ol olVar = (ol) obj;
            String u = olVar.u();
            if (olVar.o()) {
                arrayList.set(i2, u);
            }
            return u;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = k11.a;
        try {
            String str = new String(bArr, "UTF-8");
            if (wa2.R(bArr, 0, bArr.length) == 0) {
                arrayList.set(i2, str);
            }
            return str;
        } catch (UnsupportedEncodingException e) {
            w82.l("UTF-8 not supported?", e);
            return null;
        }
    }

    @Override // defpackage.ve1
    public final List j() {
        return Collections.unmodifiableList(this.h);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i2) {
        Object remove = this.h.remove(i2);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (remove instanceof ol) {
            return ((ol) remove).u();
        }
        byte[] bArr = (byte[]) remove;
        byte[] bArr2 = k11.a;
        try {
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            w82.l("UTF-8 not supported?", e);
            return null;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        Object obj2 = this.h.set(i2, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof ol) {
            return ((ol) obj2).u();
        }
        byte[] bArr = (byte[]) obj2;
        byte[] bArr2 = k11.a;
        try {
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            w82.l("UTF-8 not supported?", e);
            return null;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.h.size();
    }
}
