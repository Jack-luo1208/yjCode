package defpackage;

import android.content.ClipData;
import android.content.ClipDescription;
import android.net.Uri;
import android.os.PersistableBundle;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.clipboard.SetImageOptions;
import expo.modules.filesystem.PickFileOptions;
import expo.modules.kotlin.records.Record;
import java.io.File;
import java.util.List;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class xr extends ez2 implements xr0 {
    public final /* synthetic */ int h;
    public int i;
    public /* synthetic */ Object[] j;
    public final /* synthetic */ Object k;
    public Record l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xr(int i, pw pwVar, Object obj) {
        super(3, pwVar);
        this.h = i;
        this.k = obj;
    }

    @Override // defpackage.xr0
    public final Object f(Object obj, Object obj2, Object obj3) {
        int i = this.h;
        Object obj4 = this.k;
        Object[] objArr = (Object[]) obj2;
        pw pwVar = (pw) obj3;
        switch (i) {
            case 0:
                xr xrVar = new xr(0, pwVar, (zr) obj4);
                xrVar.j = objArr;
                return xrVar.invokeSuspend(Unit.INSTANCE);
            default:
                xr xrVar2 = new xr(1, pwVar, (qf2) obj4);
                xrVar2.j = objArr;
                return xrVar2.invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // defpackage.mf
    public final Object invokeSuspend(Object obj) {
        SetImageOptions setImageOptions;
        List<String> list;
        PickFileOptions pickFileOptions;
        Boolean multipleFiles;
        int i = this.h;
        Object obj2 = this.k;
        fy fyVar = fy.h;
        switch (i) {
            case 0:
                zr zrVar = (zr) obj2;
                Object[] objArr = this.j;
                int i2 = this.i;
                try {
                    if (i2 == 0) {
                        f73.f0(obj);
                        Object obj3 = objArr[0];
                        SetImageOptions setImageOptions2 = (SetImageOptions) objArr[1];
                        String str = (String) obj3;
                        ReactApplicationContext f = zrVar.f();
                        File file = (File) zrVar.c.getValue();
                        this.j = null;
                        this.l = setImageOptions2;
                        this.i = 1;
                        obj = bq1.i(f, str, file, this);
                        if (obj == fyVar) {
                            return fyVar;
                        }
                        setImageOptions = setImageOptions2;
                    } else {
                        if (i2 != 1) {
                            w82.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        setImageOptions = (SetImageOptions) this.l;
                        f73.f0(obj);
                    }
                    ClipData clipData = (ClipData) obj;
                    boolean isSensitive = setImageOptions.getIsSensitive();
                    String str2 = as.a;
                    clipData.getClass();
                    if (isSensitive) {
                        ClipDescription description = clipData.getDescription();
                        PersistableBundle persistableBundle = new PersistableBundle();
                        persistableBundle.putBoolean("android.content.extra.IS_SENSITIVE", true);
                        description.setExtras(persistableBundle);
                    }
                    zrVar.e().setPrimaryClip(clipData);
                    return Unit.INSTANCE;
                } finally {
                }
            default:
                Object[] objArr2 = this.j;
                int i3 = this.i;
                if (i3 == 0) {
                    f73.f0(obj);
                    PickFileOptions pickFileOptions2 = (PickFileOptions) objArr2[0];
                    Object obj4 = ((qf2) obj2).h;
                    if (obj4 == null) {
                        a21.Z("filePickerLauncher");
                        throw null;
                    }
                    hb hbVar = (hb) obj4;
                    Uri initialUri = pickFileOptions2 != null ? pickFileOptions2.getInitialUri() : null;
                    if (pickFileOptions2 == null || (list = pickFileOptions2.getMimeTypes()) == null) {
                        list = zc0.h;
                    }
                    zh0 zh0Var = new zh0(initialUri, list, (pickFileOptions2 == null || (multipleFiles = pickFileOptions2.getMultipleFiles()) == null) ? false : multipleFiles.booleanValue(), hx1.h);
                    this.j = null;
                    this.l = pickFileOptions2;
                    this.i = 1;
                    Object a = hbVar.a(zh0Var, this);
                    if (a == fyVar) {
                        return fyVar;
                    }
                    obj = a;
                    pickFileOptions = pickFileOptions2;
                } else {
                    if (i3 != 1) {
                        w82.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    pickFileOptions = (PickFileOptions) this.l;
                    f73.f0(obj);
                }
                ci0 ci0Var = (ci0) obj;
                if (ci0Var instanceof bi0) {
                    return pickFileOptions != null ? a21.h(pickFileOptions.getMultipleFiles(), Boolean.TRUE) : false ? ((bi0) ci0Var).a : us.i0(((bi0) ci0Var).a);
                }
                if (ci0Var instanceof ai0) {
                    throw new hi0(29);
                }
                ka1.a();
                return null;
        }
    }
}
