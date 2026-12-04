package defpackage;

import android.content.ClipData;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import expo.modules.kotlin.jni.JNIFunctionBody;
import expo.modules.kotlin.jni.JNINoArgsFunctionBody;
import io.github.expo.kolibri.binary.BinaryTag;
import java.lang.reflect.Constructor;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class ej implements l2, JNINoArgsFunctionBody, ap2, ri2, az1, JNIFunctionBody, ir1, qx2, y93 {
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;

    public /* synthetic */ ej(int i, Object obj) {
        this.h = i;
        this.i = obj;
    }

    @Override // defpackage.ri2
    public void a(Object obj) {
        oc0 oc0Var = (oc0) this.i;
        byte[] bArr = (byte[]) obj;
        bArr.getClass();
        ((vl0) oc0Var.i).a(bArr);
    }

    @Override // defpackage.az1
    public boolean apply(Object obj) {
        Uri uri = (Uri) this.i;
        gm gmVar = (gm) obj;
        gmVar.getClass();
        return gmVar.b(uri);
    }

    @Override // defpackage.y93
    public Object b() {
        throw new IllegalArgumentException(jv1.f("Cannot allocate ", (Class) this.i));
    }

    @Override // defpackage.ap2
    public boolean c() {
        int i = this.h;
        Object obj = this.i;
        switch (i) {
            case 2:
                fz fzVar = (fz) obj;
                ap2 ap2Var = fzVar.r0;
                boolean c = ap2Var != null ? ap2Var.c() : false;
                ru ruVar = fzVar.t0;
                if (ruVar.a) {
                    ((ez) ruVar.d).g();
                    ruVar.a = false;
                }
                return c;
            default:
                to2.r((to2) obj);
                return false;
        }
    }

    public Object d() {
        int i = this.h;
        Object obj = this.i;
        switch (i) {
            case 9:
                return ((y93) obj).b();
            case 10:
                return ((Constructor) obj).newInstance(null);
            default:
                return ((k81) obj).callBy(ad0.h);
        }
    }

    @Override // defpackage.l2
    public boolean e(View view) {
        return ((gj) this.i).b();
    }

    public boolean f(oc0 oc0Var, int i, Bundle bundle) {
        bw bwVar;
        f9 f9Var = (f9) this.i;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((i01) oc0Var.i).j();
                Parcelable parcelable = (Parcelable) ((i01) oc0Var.i).g();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e);
                return false;
            }
        }
        i01 i01Var = (i01) oc0Var.i;
        ClipData clipData = new ClipData(i01Var.b(), new ClipData.Item(i01Var.h()));
        if (i2 >= 31) {
            bwVar = new tw2(clipData, 2);
        } else {
            cw cwVar = new cw();
            cwVar.i = clipData;
            cwVar.j = 2;
            bwVar = cwVar;
        }
        bwVar.o(i01Var.k());
        bwVar.setExtras(bundle);
        return tc3.l(f9Var, bwVar.build()) == null;
    }

    @Override // expo.modules.kotlin.jni.JNINoArgsFunctionBody
    public Object invoke() {
        return is1.f(6, ((zu) this.i).b.invoke());
    }

    @Override // expo.modules.kotlin.jni.JNIFunctionBody
    public Object invoke(Object[] objArr) {
        int i = this.h;
        Object obj = this.i;
        switch (i) {
            case BinaryTag.LIST /* 6 */:
                String str = (String) obj;
                objArr.getClass();
                return str;
            default:
                objArr.getClass();
                ((wa) obj).invoke();
                return Unit.INSTANCE;
        }
    }
}
