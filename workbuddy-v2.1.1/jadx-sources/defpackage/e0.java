package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class e0 implements Iterator, n81 {
    public final /* synthetic */ int h;
    public int i;
    public final Object j;

    public /* synthetic */ e0(int i, Object obj) {
        this.h = i;
        this.j = obj;
    }

    public e0(qt0 qt0Var) {
        this.h = 2;
        qt0Var.getClass();
        this.j = qt0Var;
    }

    public e0(Object[] objArr) {
        this.h = 1;
        objArr.getClass();
        this.j = objArr;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.h) {
            case 0:
                if (this.i < ((h0) this.j).c()) {
                }
                break;
            case 1:
                if (this.i < ((Object[]) this.j).length) {
                }
                break;
            case 2:
                if (this.i < ((qt0) this.j).c()) {
                }
                break;
            default:
                if (this.i < ((ViewGroup) this.j).getChildCount()) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.h;
        Object obj = this.j;
        switch (i) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i2 = this.i;
                this.i = i2 + 1;
                return ((h0) obj).get(i2);
            case 1:
                try {
                    int i3 = this.i;
                    this.i = i3 + 1;
                    return ((Object[]) obj)[i3];
                } catch (ArrayIndexOutOfBoundsException e) {
                    this.i--;
                    throw new NoSuchElementException(e.getMessage());
                }
            case 2:
                int i4 = this.i;
                this.i = i4 + 1;
                return ((qt0) obj).get(i4);
            default:
                int i5 = this.i;
                this.i = i5 + 1;
                View childAt = ((ViewGroup) obj).getChildAt(i5);
                if (childAt != null) {
                    return childAt;
                }
                throw new IndexOutOfBoundsException();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.h) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                ViewGroup viewGroup = (ViewGroup) this.j;
                int i = this.i - 1;
                this.i = i;
                viewGroup.removeViewAt(i);
                return;
        }
    }
}
