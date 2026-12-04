package defpackage;

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class xy extends BaseAdapter implements Filterable {
    public boolean h;
    public boolean i;
    public Cursor j;
    public int k;
    public o1 l;
    public wy m;
    public yy n;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.j;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                o1 o1Var = this.l;
                if (o1Var != null) {
                    cursor2.unregisterContentObserver(o1Var);
                }
                wy wyVar = this.m;
                if (wyVar != null) {
                    cursor2.unregisterDataSetObserver(wyVar);
                }
            }
            this.j = cursor;
            if (cursor != null) {
                o1 o1Var2 = this.l;
                if (o1Var2 != null) {
                    cursor.registerContentObserver(o1Var2);
                }
                wy wyVar2 = this.m;
                if (wyVar2 != null) {
                    cursor.registerDataSetObserver(wyVar2);
                }
                this.k = cursor.getColumnIndexOrThrow("_id");
                this.h = true;
                notifyDataSetChanged();
            } else {
                this.k = -1;
                this.h = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    public abstract String c(Cursor cursor);

    public abstract View d(ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public final int getCount() {
        Cursor cursor;
        if (!this.h || (cursor = this.j) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        if (!this.h) {
            return null;
        }
        this.j.moveToPosition(i);
        if (view == null) {
            py2 py2Var = (py2) this;
            view = py2Var.q.inflate(py2Var.p, viewGroup, false);
        }
        a(view, this.j);
        return view;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        if (this.n == null) {
            yy yyVar = new yy();
            yyVar.a = this;
            this.n = yyVar;
        }
        return this.n;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        Cursor cursor;
        if (!this.h || (cursor = this.j) == null) {
            return null;
        }
        cursor.moveToPosition(i);
        return this.j;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        Cursor cursor;
        if (this.h && (cursor = this.j) != null && cursor.moveToPosition(i)) {
            return this.j.getLong(this.k);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (!this.h) {
            w82.r("this should only be called when the cursor is valid");
            return null;
        }
        if (!this.j.moveToPosition(i)) {
            w82.r(jv1.d(i, "couldn't move cursor to position "));
            return null;
        }
        if (view == null) {
            view = d(viewGroup);
        }
        a(view, this.j);
        return view;
    }
}
