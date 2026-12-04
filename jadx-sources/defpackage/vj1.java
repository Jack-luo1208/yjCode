package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Matcher;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class vj1 extends h0 {
    public final /* synthetic */ int h = 1;
    public final Object i;

    public vj1(List list) {
        list.getClass();
        this.i = list;
    }

    public vj1(jp0 jp0Var) {
        this.i = jp0Var;
    }

    @Override // defpackage.h0
    public final int c() {
        int i = this.h;
        Object obj = this.i;
        switch (i) {
            case 0:
                return ((Matcher) ((jp0) obj).i).groupCount() + 1;
            default:
                return ((List) obj).size();
        }
    }

    @Override // defpackage.h0, java.util.List, java.util.Collection
    public /* bridge */ boolean contains(Object obj) {
        switch (this.h) {
            case 0:
                if (obj instanceof String) {
                    return super.contains((String) obj);
                }
                return false;
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        int i2 = this.h;
        Object obj = this.i;
        switch (i2) {
            case 0:
                String group = ((Matcher) ((jp0) obj).i).group(i);
                return group == null ? "" : group;
            default:
                return ((List) obj).get(us.Y(i, this));
        }
    }

    @Override // defpackage.h0, java.util.List
    public /* bridge */ int indexOf(Object obj) {
        switch (this.h) {
            case 0:
                if (obj instanceof String) {
                    return super.indexOf((String) obj);
                }
                return -1;
            default:
                return super.indexOf(obj);
        }
    }

    @Override // defpackage.h0, java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        switch (this.h) {
            case 1:
                return new oj2(this, 0);
            default:
                return super.iterator();
        }
    }

    @Override // defpackage.h0, java.util.List
    public /* bridge */ int lastIndexOf(Object obj) {
        switch (this.h) {
            case 0:
                if (obj instanceof String) {
                    return super.lastIndexOf((String) obj);
                }
                return -1;
            default:
                return super.lastIndexOf(obj);
        }
    }

    @Override // defpackage.h0, java.util.List
    public ListIterator listIterator() {
        switch (this.h) {
            case 1:
                return new oj2(this, 0);
            default:
                return super.listIterator();
        }
    }

    @Override // defpackage.h0, java.util.List
    public ListIterator listIterator(int i) {
        switch (this.h) {
            case 1:
                return new oj2(this, i);
            default:
                return super.listIterator(i);
        }
    }
}
