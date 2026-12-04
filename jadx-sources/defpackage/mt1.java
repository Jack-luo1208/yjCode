package defpackage;

import com.facebook.react.bridge.JavaOnlyArray;
import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import io.github.expo.kolibri.binary.BinaryTag;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class mt1 extends l5 {
    public final yp1 e;
    public final JavaOnlyMap f;

    public mt1(ReadableMap readableMap, yp1 yp1Var) {
        this.e = yp1Var;
        this.f = JavaOnlyMap.INSTANCE.deepClone(readableMap);
    }

    @Override // defpackage.l5
    public final String c() {
        return "ObjectAnimatedNode[" + this.d + "]: mConfig: " + this.f;
    }

    public final void e(String str, JavaOnlyMap javaOnlyMap) {
        str.getClass();
        javaOnlyMap.getClass();
        JavaOnlyMap javaOnlyMap2 = this.f;
        ReadableType type = javaOnlyMap2.getType("value");
        if (type == ReadableType.Map) {
            javaOnlyMap.putMap(str, g(javaOnlyMap2.getMap("value")));
        } else if (type == ReadableType.Array) {
            javaOnlyMap.putArray(str, f(javaOnlyMap2.getArray("value")));
        } else {
            ya.i("Invalid value type for ObjectAnimatedNode");
        }
    }

    public final JavaOnlyArray f(ReadableArray readableArray) {
        if (readableArray == null) {
            return null;
        }
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        int size = readableArray.size();
        for (int i = 0; i < size; i++) {
            switch (lt1.a[readableArray.getType(i).ordinal()]) {
                case 1:
                    javaOnlyArray.pushNull();
                    break;
                case 2:
                    javaOnlyArray.pushBoolean(readableArray.getBoolean(i));
                    break;
                case 3:
                    javaOnlyArray.pushDouble(readableArray.getDouble(i));
                    break;
                case 4:
                    javaOnlyArray.pushString(readableArray.getString(i));
                    break;
                case BinaryTag.DOUBLE /* 5 */:
                    ReadableMap map = readableArray.getMap(i);
                    if (map == null || !map.hasKey("nodeTag") || map.getType("nodeTag") != ReadableType.Number) {
                        javaOnlyArray.pushMap(g(readableArray.getMap(i)));
                        break;
                    } else {
                        l5 i2 = this.e.i(map.getInt("nodeTag"));
                        if (i2 == null) {
                            ya.i("Mapped value node does not exist");
                            return null;
                        }
                        if (i2 instanceof sa3) {
                            sa3 sa3Var = (sa3) i2;
                            Object e = sa3Var.e();
                            if (e instanceof Integer) {
                                javaOnlyArray.pushInt(((Number) e).intValue());
                                break;
                            } else if (e instanceof String) {
                                javaOnlyArray.pushString((String) e);
                                break;
                            } else {
                                javaOnlyArray.pushDouble(sa3Var.f());
                                break;
                            }
                        } else if (i2 instanceof ct) {
                            javaOnlyArray.pushInt(((ct) i2).e());
                            break;
                        } else {
                            break;
                        }
                    }
                    break;
                case BinaryTag.LIST /* 6 */:
                    javaOnlyArray.pushArray(f(readableArray.getArray(i)));
                    break;
                default:
                    ka1.a();
                    return null;
            }
        }
        return javaOnlyArray;
    }

    public final JavaOnlyMap g(ReadableMap readableMap) {
        if (readableMap == null) {
            return null;
        }
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        ReadableMapKeySetIterator keySetIterator = readableMap.keySetIterator();
        while (keySetIterator.hasNextKey()) {
            String nextKey = keySetIterator.nextKey();
            switch (lt1.a[readableMap.getType(nextKey).ordinal()]) {
                case 1:
                    javaOnlyMap.putNull(nextKey);
                    break;
                case 2:
                    javaOnlyMap.putBoolean(nextKey, readableMap.getBoolean(nextKey));
                    break;
                case 3:
                    javaOnlyMap.putDouble(nextKey, readableMap.getDouble(nextKey));
                    break;
                case 4:
                    javaOnlyMap.putString(nextKey, readableMap.getString(nextKey));
                    break;
                case BinaryTag.DOUBLE /* 5 */:
                    ReadableMap map = readableMap.getMap(nextKey);
                    if (map == null || !map.hasKey("nodeTag") || map.getType("nodeTag") != ReadableType.Number) {
                        javaOnlyMap.putMap(nextKey, g(map));
                        break;
                    } else {
                        l5 i = this.e.i(map.getInt("nodeTag"));
                        if (i == null) {
                            ya.i("Mapped value node does not exist");
                            return null;
                        }
                        if (!(i instanceof sa3)) {
                            if (!(i instanceof ct)) {
                                break;
                            } else {
                                javaOnlyMap.putInt(nextKey, ((ct) i).e());
                                break;
                            }
                        } else {
                            sa3 sa3Var = (sa3) i;
                            Object e = sa3Var.e();
                            if (!(e instanceof Integer)) {
                                if (!(e instanceof String)) {
                                    javaOnlyMap.putDouble(nextKey, sa3Var.f());
                                    break;
                                } else {
                                    javaOnlyMap.putString(nextKey, (String) e);
                                    break;
                                }
                            } else {
                                javaOnlyMap.putInt(nextKey, ((Number) e).intValue());
                                break;
                            }
                        }
                    }
                case BinaryTag.LIST /* 6 */:
                    javaOnlyMap.putArray(nextKey, f(readableMap.getArray(nextKey)));
                    break;
                default:
                    ka1.a();
                    return null;
            }
        }
        return javaOnlyMap;
    }
}
