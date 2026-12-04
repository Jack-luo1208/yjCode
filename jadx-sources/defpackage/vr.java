package defpackage;

import android.app.Activity;
import android.content.ClipData;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.net.Uri;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import expo.modules.adapters.react.NativeModulesProxy;
import expo.modules.clipboard.GetStringOptions;
import expo.modules.font.RenderToImageOptions;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.JavaCallback;
import expo.modules.kotlin.jni.PromiseImpl;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class vr implements Function2 {
    public final /* synthetic */ int h;
    public final /* synthetic */ qn1 i;

    public /* synthetic */ vr(qn1 qn1Var, int i) {
        this.h = i;
        this.i = qn1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        e72 reactDelegate;
        float f;
        NativeModulesProxy nativeModulesProxy;
        int i = this.h;
        qn1 qn1Var = this.i;
        switch (i) {
            case 0:
                h02 h02Var = (h02) obj2;
                ((Object[]) obj).getClass();
                h02Var.getClass();
                zr zrVar = (zr) qn1Var;
                ClipData.Item d = zr.d(zrVar, zrVar.e());
                int i2 = ur.a[((GetStringOptions) h02Var).getPreferredFormat().ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        ka1.a();
                        return null;
                    }
                    if (d != null) {
                        d.coerceToHtmlText(zrVar.f());
                    }
                } else if (d != null) {
                    ReactApplicationContext f2 = zrVar.f();
                    String str = as.a;
                    if (d.getText() != null || d.getHtmlText() == null) {
                        d.coerceToText(f2).toString();
                    } else {
                        String htmlText = d.getHtmlText();
                        htmlText.getClass();
                        Spanned fromHtml = Html.fromHtml(htmlText, 0);
                        fromHtml.getClass();
                        char[] cArr = new char[fromHtml.length()];
                        TextUtils.getChars(fromHtml, 0, fromHtml.length(), cArr, 0);
                        new String(cArr);
                    }
                }
                return Unit.INSTANCE;
            case 1:
                h02 h02Var2 = (h02) obj2;
                ((Object[]) obj).getClass();
                h02Var2.getClass();
                Activity d2 = ((nx) qn1Var).b().d();
                c62 c62Var = d2 instanceof c62 ? (c62) d2 : null;
                if (c62Var != null && (reactDelegate = c62Var.F.getReactDelegate()) != null) {
                    reactDelegate.d();
                }
                return Unit.INSTANCE;
            case 2:
                Object[] objArr = (Object[]) obj;
                h02 h02Var3 = (h02) obj2;
                objArr.getClass();
                h02Var3.getClass();
                Object obj3 = objArr[0];
                RenderToImageOptions renderToImageOptions = (RenderToImageOptions) objArr[1];
                String str2 = (String) obj3;
                v72 v72Var = v72.e;
                String fontFamily = renderToImageOptions.getFontFamily();
                gn0 gn0Var = (gn0) qn1Var;
                ReactApplicationContext f3 = gn0Var.b().b.f();
                if (f3 == null) {
                    throw new bs(16);
                }
                AssetManager assets = f3.getAssets();
                v72Var.getClass();
                fontFamily.getClass();
                Typeface a = v72Var.a(fontFamily, new u72(0, -1), assets);
                ReactApplicationContext f4 = gn0Var.b().b.f();
                if (f4 == null) {
                    throw new bs(16);
                }
                float f5 = f4.getResources().getDisplayMetrics().density;
                float size = renderToImageOptions.getSize() * f5;
                Float lineHeight = renderToImageOptions.getLineHeight();
                Float valueOf = lineHeight != null ? Float.valueOf(lineHeight.floatValue() * f5) : null;
                Paint paint = new Paint();
                paint.setTypeface(a);
                paint.setColor(renderToImageOptions.getColor());
                paint.setTextSize(size);
                paint.setAntiAlias(true);
                Paint.FontMetrics fontMetrics = paint.getFontMetrics();
                Bitmap createBitmap = Bitmap.createBitmap((int) Math.ceil(paint.measureText(str2)), (int) (valueOf != null ? valueOf.floatValue() : (float) Math.ceil(fontMetrics.descent - fontMetrics.ascent)), Bitmap.Config.ARGB_8888);
                createBitmap.getClass();
                Canvas canvas = new Canvas(createBitmap);
                if (valueOf != null) {
                    float floatValue = valueOf.floatValue();
                    float f6 = fontMetrics.descent;
                    float f7 = fontMetrics.ascent;
                    f = ((floatValue - (f6 - f7)) / 2.0f) - f7;
                } else {
                    f = -fontMetrics.ascent;
                }
                canvas.drawText(str2, 0.0f, f, paint);
                ReactApplicationContext f8 = gn0Var.b().b.f();
                if (f8 == null) {
                    throw new bs(16);
                }
                File file = new File(f8.getCacheDir(), UUID.randomUUID() + ".png");
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        createBitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                        fileOutputStream.close();
                        h02Var3.g(tj1.n0(new Pair("uri", Uri.fromFile(file).toString()), new Pair("width", Float.valueOf(createBitmap.getWidth() / f5)), new Pair("height", Float.valueOf(createBitmap.getHeight() / f5)), new Pair("scale", Float.valueOf(f5))));
                    } finally {
                    }
                } catch (IOException e) {
                    String absolutePath = file.getAbsolutePath();
                    absolutePath.getClass();
                    h02Var3.f(new tl2("Could not save image to '" + absolutePath + "'", e));
                }
                return Unit.INSTANCE;
            case 3:
                Object[] objArr2 = (Object[]) obj;
                h02 h02Var4 = (h02) obj2;
                objArr2.getClass();
                h02Var4.getClass();
                Object obj4 = objArr2[0];
                Object obj5 = objArr2[1];
                ReadableArray readableArray = (ReadableArray) objArr2[2];
                String str3 = (String) obj5;
                String str4 = (String) obj4;
                i02 i02Var = new i02(h02Var4 instanceof PromiseImpl ? new dl(1, ((PromiseImpl) h02Var4).getCallback(), JavaCallback.class, "invoke", "invoke(Ljava/lang/Object;)V", 0, 7) : new dl(1, h02Var4, h02.class, "resolve", "resolve(Ljava/lang/Object;)V", 0, 8), h02Var4);
                WeakReference weakReference = ((dq1) qn1Var).b().k;
                if (weakReference == null || (nativeModulesProxy = (NativeModulesProxy) weakReference.get()) == null) {
                    throw new UnexpectedException("The legacy modules proxy holder has been lost", null);
                }
                nativeModulesProxy.callMethod(str4, str3, readableArray, i02Var);
                return Unit.INSTANCE;
            default:
                h02 h02Var5 = (h02) obj2;
                ((Object[]) obj).getClass();
                h02Var5.getClass();
                Integer num = (Integer) h02Var5;
                yz2 yz2Var = (yz2) qn1Var;
                yz2.d(yz2Var).edit().putInt("expoRootBackgroundColor", num.intValue()).apply();
                yz2.e(yz2Var, num.intValue());
                return Unit.INSTANCE;
        }
    }
}
