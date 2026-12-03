package defpackage;

import android.graphics.Bitmap;
import android.util.SparseArray;
import com.facebook.imageutils.BitmapUtil;
import java.util.HashSet;
import java.util.LinkedList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class vi1 implements yh {
    public final m9 h = new m9(13);
    public final int i;
    public final hy1 j;
    public int k;

    public vi1(int i, ms1 ms1Var) {
        this.i = i;
        this.j = ms1Var;
    }

    @Override // defpackage.ri2
    public final void a(Object obj) {
        boolean add;
        Bitmap bitmap = (Bitmap) obj;
        this.h.getClass();
        bitmap.getClass();
        int sizeInBytes = BitmapUtil.getSizeInBytes(bitmap);
        if (sizeInBytes <= this.i) {
            this.j.getClass();
            m9 m9Var = this.h;
            m9Var.getClass();
            bitmap.getClass();
            if (m9.z(bitmap)) {
                synchronized (m9Var) {
                    add = ((HashSet) m9Var.i).add(bitmap);
                }
                if (add) {
                    rz rzVar = (rz) m9Var.j;
                    int sizeInBytes2 = BitmapUtil.getSizeInBytes(bitmap);
                    synchronized (rzVar) {
                        try {
                            dk dkVar = (dk) ((SparseArray) rzVar.i).get(sizeInBytes2);
                            if (dkVar == null) {
                                LinkedList linkedList = new LinkedList();
                                dkVar = new dk();
                                dkVar.a = null;
                                dkVar.b = sizeInBytes2;
                                dkVar.c = linkedList;
                                dkVar.d = null;
                                ((SparseArray) rzVar.i).put(sizeInBytes2, dkVar);
                            }
                            dkVar.c.addLast(bitmap);
                            if (((dk) rzVar.j) != dkVar) {
                                rzVar.Q(dkVar);
                                dk dkVar2 = (dk) rzVar.j;
                                if (dkVar2 == null) {
                                    rzVar.j = dkVar;
                                    rzVar.k = dkVar;
                                } else {
                                    dkVar.d = dkVar2;
                                    dkVar2.a = dkVar;
                                    rzVar.j = dkVar;
                                }
                            }
                        } finally {
                        }
                    }
                }
            }
            synchronized (this) {
                this.k += sizeInBytes;
            }
        }
    }

    public final synchronized void b() {
        Bitmap bitmap;
        while (this.k > 0 && (bitmap = (Bitmap) this.h.H()) != null) {
            this.h.getClass();
            this.k -= BitmapUtil.getSizeInBytes(bitmap);
            this.j.getClass();
        }
    }

    @Override // defpackage.cy1
    public final Object get(int i) {
        synchronized (this) {
            try {
                if (this.k > 0) {
                    b();
                }
                Bitmap w = this.h.w(i);
                if (w == null) {
                    this.j.getClass();
                    return Bitmap.createBitmap(1, i, Bitmap.Config.ALPHA_8);
                }
                this.h.getClass();
                this.k -= BitmapUtil.getSizeInBytes(w);
                this.j.getClass();
                return w;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
