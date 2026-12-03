package defpackage;

import android.content.res.AssetManager;
import android.os.Build;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class o60 {
    public final Executor a;
    public final vz1 b;
    public final byte[] c;
    public final File d;
    public final String e;
    public boolean f = false;
    public p60[] g;
    public byte[] h;

    public o60(AssetManager assetManager, Executor executor, vz1 vz1Var, String str, File file) {
        this.a = executor;
        this.b = vz1Var;
        this.e = str;
        this.d = file;
        int i = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i <= 34) {
            switch (i) {
                case 24:
                case 25:
                    bArr = fr0.m;
                    break;
                case 26:
                    bArr = fr0.l;
                    break;
                case 27:
                    bArr = fr0.k;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = fr0.j;
                    break;
                case 31:
                case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                case 33:
                case 34:
                    bArr = fr0.i;
                    break;
            }
        }
        this.c = bArr;
    }

    public final FileInputStream a(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message == null || !message.contains("compressed")) {
                return null;
            }
            this.b.h();
            return null;
        }
    }

    public final void b(int i, Serializable serializable) {
        this.a.execute(new db(this, i, serializable, 1));
    }
}
