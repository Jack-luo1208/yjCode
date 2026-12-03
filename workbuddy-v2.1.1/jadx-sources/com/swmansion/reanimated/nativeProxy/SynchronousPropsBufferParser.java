package com.swmansion.reanimated.nativeProxy;

import com.facebook.react.bridge.JavaOnlyArray;
import com.facebook.react.bridge.JavaOnlyMap;
import defpackage.jv1;
import defpackage.ka1;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b:\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\bJ7\u0010\u0013\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0016R\u0014\u0010\u001c\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0016R\u0014\u0010\u001d\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0016R\u0014\u0010\u001e\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0016R\u0014\u0010\u001f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010\u0016R\u0014\u0010 \u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u0016R\u0014\u0010!\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\u0016R\u0014\u0010\"\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010\u0016R\u0014\u0010#\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010\u0016R\u0014\u0010$\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010\u0016R\u0014\u0010%\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010\u0016R\u0014\u0010&\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010\u0016R\u0014\u0010'\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b'\u0010\u0016R\u0014\u0010(\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010\u0016R\u0014\u0010)\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010\u0016R\u0014\u0010*\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010\u0016R\u0014\u0010+\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b+\u0010\u0016R\u0014\u0010,\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b,\u0010\u0016R\u0014\u0010-\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b-\u0010\u0016R\u0014\u0010.\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b.\u0010\u0016R\u0014\u0010/\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b/\u0010\u0016R\u0014\u00100\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b0\u0010\u0016R\u0014\u00101\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b1\u0010\u0016R\u0014\u00102\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b2\u0010\u0016R\u0014\u00103\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b3\u0010\u0016R\u0014\u00104\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b4\u0010\u0016R\u0014\u00105\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b5\u0010\u0016R\u0014\u00106\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b6\u0010\u0016R\u0014\u00107\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b7\u0010\u0016R\u0014\u00108\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b8\u0010\u0016R\u0014\u00109\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b9\u0010\u0016R\u0014\u0010:\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b:\u0010\u0016R\u0014\u0010;\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b;\u0010\u0016R\u0014\u0010<\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b<\u0010\u0016R\u0014\u0010=\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b=\u0010\u0016R\u0014\u0010>\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b>\u0010\u0016R\u0014\u0010?\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b?\u0010\u0016R\u0014\u0010@\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b@\u0010\u0016R\u0014\u0010A\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\bA\u0010\u0016R\u0014\u0010B\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\bB\u0010\u0016R\u0014\u0010C\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\bC\u0010\u0016R\u0014\u0010D\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\bD\u0010\u0016R\u0014\u0010E\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\bE\u0010\u0016R\u0014\u0010F\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\bF\u0010\u0016R\u0014\u0010G\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\bG\u0010\u0016R\u0014\u0010H\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\bH\u0010\u0016R\u0014\u0010I\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\bI\u0010\u0016R\u0014\u0010J\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\bJ\u0010\u0016¨\u0006K"}, d2 = {"Lcom/swmansion/reanimated/nativeProxy/SynchronousPropsBufferParser;", "", "<init>", "()V", "", "command", "", "commandToString", "(I)Ljava/lang/String;", "transformCommand", "transformCommandToString", "", "intBuffer", "", "doubleBuffer", "Lkotlin/Function2;", "Lcom/facebook/react/bridge/JavaOnlyMap;", "", "applyProps", "parse", "([I[DLkotlin/jvm/functions/Function2;)V", "CMD_START_OF_VIEW", "I", "CMD_START_OF_TRANSFORM", "CMD_END_OF_TRANSFORM", "CMD_END_OF_VIEW", "CMD_OPACITY", "CMD_ELEVATION", "CMD_SHADOW_COLOR", "CMD_BACKGROUND_COLOR", "CMD_TINT_COLOR", "CMD_PLACEHOLDER_TEXT_COLOR", "CMD_BORDER_RADIUS", "CMD_BORDER_TOP_LEFT_RADIUS", "CMD_BORDER_TOP_RIGHT_RADIUS", "CMD_BORDER_TOP_START_RADIUS", "CMD_BORDER_TOP_END_RADIUS", "CMD_BORDER_BOTTOM_LEFT_RADIUS", "CMD_BORDER_BOTTOM_RIGHT_RADIUS", "CMD_BORDER_BOTTOM_START_RADIUS", "CMD_BORDER_BOTTOM_END_RADIUS", "CMD_BORDER_START_START_RADIUS", "CMD_BORDER_START_END_RADIUS", "CMD_BORDER_END_START_RADIUS", "CMD_BORDER_END_END_RADIUS", "CMD_BORDER_COLOR", "CMD_BORDER_TOP_COLOR", "CMD_BORDER_BOTTOM_COLOR", "CMD_BORDER_LEFT_COLOR", "CMD_BORDER_RIGHT_COLOR", "CMD_BORDER_START_COLOR", "CMD_BORDER_END_COLOR", "CMD_BORDER_BLOCK_COLOR", "CMD_BORDER_BLOCK_START_COLOR", "CMD_BORDER_BLOCK_END_COLOR", "CMD_OUTLINE_COLOR", "CMD_OUTLINE_OFFSET", "CMD_OUTLINE_WIDTH", "CMD_TRANSFORM_TRANSLATE_X", "CMD_TRANSFORM_TRANSLATE_Y", "CMD_TRANSFORM_SCALE", "CMD_TRANSFORM_SCALE_X", "CMD_TRANSFORM_SCALE_Y", "CMD_TRANSFORM_ROTATE", "CMD_TRANSFORM_ROTATE_X", "CMD_TRANSFORM_ROTATE_Y", "CMD_TRANSFORM_ROTATE_Z", "CMD_TRANSFORM_SKEW_X", "CMD_TRANSFORM_SKEW_Y", "CMD_TRANSFORM_MATRIX", "CMD_TRANSFORM_PERSPECTIVE", "CMD_UNIT_DEG", "CMD_UNIT_RAD", "CMD_UNIT_PX", "CMD_UNIT_PERCENT", "react-native-reanimated_release"}, k = 1, mv = {2, 2, 0}, xi = SynchronousPropsBufferParser.CMD_BORDER_BLOCK_START_COLOR)
/* loaded from: classes.dex */
public final class SynchronousPropsBufferParser {
    private static final int CMD_BACKGROUND_COLOR = 15;
    private static final int CMD_BORDER_BLOCK_COLOR = 47;
    private static final int CMD_BORDER_BLOCK_END_COLOR = 49;
    private static final int CMD_BORDER_BLOCK_START_COLOR = 48;
    private static final int CMD_BORDER_BOTTOM_COLOR = 42;
    private static final int CMD_BORDER_BOTTOM_END_RADIUS = 28;
    private static final int CMD_BORDER_BOTTOM_LEFT_RADIUS = 25;
    private static final int CMD_BORDER_BOTTOM_RIGHT_RADIUS = 26;
    private static final int CMD_BORDER_BOTTOM_START_RADIUS = 27;
    private static final int CMD_BORDER_COLOR = 40;
    private static final int CMD_BORDER_END_COLOR = 46;
    private static final int CMD_BORDER_END_END_RADIUS = 32;
    private static final int CMD_BORDER_END_START_RADIUS = 31;
    private static final int CMD_BORDER_LEFT_COLOR = 43;
    private static final int CMD_BORDER_RADIUS = 20;
    private static final int CMD_BORDER_RIGHT_COLOR = 44;
    private static final int CMD_BORDER_START_COLOR = 45;
    private static final int CMD_BORDER_START_END_RADIUS = 30;
    private static final int CMD_BORDER_START_START_RADIUS = 29;
    private static final int CMD_BORDER_TOP_COLOR = 41;
    private static final int CMD_BORDER_TOP_END_RADIUS = 24;
    private static final int CMD_BORDER_TOP_LEFT_RADIUS = 21;
    private static final int CMD_BORDER_TOP_RIGHT_RADIUS = 22;
    private static final int CMD_BORDER_TOP_START_RADIUS = 23;
    private static final int CMD_ELEVATION = 11;
    private static final int CMD_END_OF_TRANSFORM = 3;
    private static final int CMD_END_OF_VIEW = 4;
    private static final int CMD_OPACITY = 10;
    private static final int CMD_OUTLINE_COLOR = 50;
    private static final int CMD_OUTLINE_OFFSET = 51;
    private static final int CMD_OUTLINE_WIDTH = 52;
    private static final int CMD_PLACEHOLDER_TEXT_COLOR = 18;
    private static final int CMD_SHADOW_COLOR = 19;
    private static final int CMD_START_OF_TRANSFORM = 2;
    private static final int CMD_START_OF_VIEW = 1;
    private static final int CMD_TINT_COLOR = 17;
    private static final int CMD_TRANSFORM_MATRIX = 111;
    private static final int CMD_TRANSFORM_PERSPECTIVE = 112;
    private static final int CMD_TRANSFORM_ROTATE = 105;
    private static final int CMD_TRANSFORM_ROTATE_X = 106;
    private static final int CMD_TRANSFORM_ROTATE_Y = 107;
    private static final int CMD_TRANSFORM_ROTATE_Z = 108;
    private static final int CMD_TRANSFORM_SCALE = 102;
    private static final int CMD_TRANSFORM_SCALE_X = 103;
    private static final int CMD_TRANSFORM_SCALE_Y = 104;
    private static final int CMD_TRANSFORM_SKEW_X = 109;
    private static final int CMD_TRANSFORM_SKEW_Y = 110;
    private static final int CMD_TRANSFORM_TRANSLATE_X = 100;
    private static final int CMD_TRANSFORM_TRANSLATE_Y = 101;
    private static final int CMD_UNIT_DEG = 200;
    private static final int CMD_UNIT_PERCENT = 203;
    private static final int CMD_UNIT_PX = 202;
    private static final int CMD_UNIT_RAD = 201;
    public static final SynchronousPropsBufferParser INSTANCE = new SynchronousPropsBufferParser();

    private SynchronousPropsBufferParser() {
    }

    private final String commandToString(int command) {
        if (command == 10) {
            return "opacity";
        }
        if (command == CMD_ELEVATION) {
            return "elevation";
        }
        if (command == 15) {
            return "backgroundColor";
        }
        switch (command) {
            case CMD_TINT_COLOR /* 17 */:
                return "tintColor";
            case CMD_PLACEHOLDER_TEXT_COLOR /* 18 */:
                return "placeholderTextColor";
            case CMD_SHADOW_COLOR /* 19 */:
                return "shadowColor";
            case CMD_BORDER_RADIUS /* 20 */:
                return "borderRadius";
            case CMD_BORDER_TOP_LEFT_RADIUS /* 21 */:
                return "borderTopLeftRadius";
            case CMD_BORDER_TOP_RIGHT_RADIUS /* 22 */:
                return "borderTopRightRadius";
            case CMD_BORDER_TOP_START_RADIUS /* 23 */:
                return "borderTopStartRadius";
            case CMD_BORDER_TOP_END_RADIUS /* 24 */:
                return "borderTopEndRadius";
            case CMD_BORDER_BOTTOM_LEFT_RADIUS /* 25 */:
                return "borderBottomLeftRadius";
            case CMD_BORDER_BOTTOM_RIGHT_RADIUS /* 26 */:
                return "borderBottomRightRadius";
            case CMD_BORDER_BOTTOM_START_RADIUS /* 27 */:
                return "borderBottomStartRadius";
            case CMD_BORDER_BOTTOM_END_RADIUS /* 28 */:
                return "borderBottomEndRadius";
            case CMD_BORDER_START_START_RADIUS /* 29 */:
                return "borderStartStartRadius";
            case CMD_BORDER_START_END_RADIUS /* 30 */:
                return "borderStartEndRadius";
            case CMD_BORDER_END_START_RADIUS /* 31 */:
                return "borderEndStartRadius";
            case 32:
                return "borderEndEndRadius";
            default:
                switch (command) {
                    case CMD_BORDER_COLOR /* 40 */:
                        return "borderColor";
                    case CMD_BORDER_TOP_COLOR /* 41 */:
                        return "borderTopColor";
                    case CMD_BORDER_BOTTOM_COLOR /* 42 */:
                        return "borderBottomColor";
                    case CMD_BORDER_LEFT_COLOR /* 43 */:
                        return "borderLeftColor";
                    case CMD_BORDER_RIGHT_COLOR /* 44 */:
                        return "borderRightColor";
                    case CMD_BORDER_START_COLOR /* 45 */:
                        return "borderStartColor";
                    case CMD_BORDER_END_COLOR /* 46 */:
                        return "borderEndColor";
                    case CMD_BORDER_BLOCK_COLOR /* 47 */:
                        return "borderBlockColor";
                    case CMD_BORDER_BLOCK_START_COLOR /* 48 */:
                        return "borderBlockStartColor";
                    case CMD_BORDER_BLOCK_END_COLOR /* 49 */:
                        return "borderBlockEndColor";
                    case CMD_OUTLINE_COLOR /* 50 */:
                        return "outlineColor";
                    case CMD_OUTLINE_OFFSET /* 51 */:
                        return "outlineOffset";
                    case CMD_OUTLINE_WIDTH /* 52 */:
                        return "outlineWidth";
                    default:
                        ka1.d(jv1.d(command, "Unknown command: "));
                        return null;
                }
        }
    }

    private final String transformCommandToString(int transformCommand) {
        switch (transformCommand) {
            case CMD_TRANSFORM_TRANSLATE_X /* 100 */:
                return "translateX";
            case 101:
                return "translateY";
            case CMD_TRANSFORM_SCALE /* 102 */:
                return "scale";
            case CMD_TRANSFORM_SCALE_X /* 103 */:
                return "scaleX";
            case CMD_TRANSFORM_SCALE_Y /* 104 */:
                return "scaleY";
            case CMD_TRANSFORM_ROTATE /* 105 */:
                return "rotate";
            case CMD_TRANSFORM_ROTATE_X /* 106 */:
                return "rotateX";
            case CMD_TRANSFORM_ROTATE_Y /* 107 */:
                return "rotateY";
            case CMD_TRANSFORM_ROTATE_Z /* 108 */:
                return "rotateZ";
            case CMD_TRANSFORM_SKEW_X /* 109 */:
                return "skewX";
            case CMD_TRANSFORM_SKEW_Y /* 110 */:
                return "skewY";
            case CMD_TRANSFORM_MATRIX /* 111 */:
                return "matrix";
            case 112:
                return "perspective";
            default:
                ka1.d(jv1.d(transformCommand, "Unknown transform command: "));
                return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.Iterator, java.util.PrimitiveIterator$OfInt] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.PrimitiveIterator$OfDouble] */
    public final void parse(int[] intBuffer, double[] doubleBuffer, Function2 applyProps) {
        String str;
        char c;
        intBuffer.getClass();
        doubleBuffer.getClass();
        applyProps.getClass();
        ?? it = Arrays.stream(intBuffer).iterator();
        ?? it2 = Arrays.stream(doubleBuffer).iterator();
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        int i = -1;
        while (it.hasNext()) {
            int nextInt = it.nextInt();
            if (nextInt == 1) {
                i = it.nextInt();
                javaOnlyMap = new JavaOnlyMap();
            } else if (nextInt == 2) {
                JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
                while (true) {
                    int nextInt2 = it.nextInt();
                    if (nextInt2 != 3) {
                        String transformCommandToString = transformCommandToString(nextInt2);
                        switch (nextInt2) {
                            case CMD_TRANSFORM_TRANSLATE_X /* 100 */:
                            case 101:
                                double nextDouble = it2.nextDouble();
                                int nextInt3 = it.nextInt();
                                if (nextInt3 != CMD_UNIT_PX) {
                                    c = 203;
                                    if (nextInt3 != CMD_UNIT_PERCENT) {
                                        ka1.d("Unknown unit command");
                                        break;
                                    } else {
                                        javaOnlyArray.pushMap(JavaOnlyMap.INSTANCE.of(transformCommandToString, nextDouble + "%"));
                                    }
                                } else {
                                    c = 203;
                                    javaOnlyArray.pushMap(JavaOnlyMap.INSTANCE.of(transformCommandToString, Double.valueOf(nextDouble)));
                                }
                            case CMD_TRANSFORM_SCALE /* 102 */:
                            case CMD_TRANSFORM_SCALE_X /* 103 */:
                            case CMD_TRANSFORM_SCALE_Y /* 104 */:
                            case 112:
                                javaOnlyArray.pushMap(JavaOnlyMap.INSTANCE.of(transformCommandToString, Double.valueOf(it2.nextDouble())));
                            case CMD_TRANSFORM_ROTATE /* 105 */:
                            case CMD_TRANSFORM_ROTATE_X /* 106 */:
                            case CMD_TRANSFORM_ROTATE_Y /* 107 */:
                            case CMD_TRANSFORM_ROTATE_Z /* 108 */:
                            case CMD_TRANSFORM_SKEW_X /* 109 */:
                            case CMD_TRANSFORM_SKEW_Y /* 110 */:
                                double nextDouble2 = it2.nextDouble();
                                int nextInt4 = it.nextInt();
                                if (nextInt4 == 200) {
                                    str = "deg";
                                } else if (nextInt4 != CMD_UNIT_RAD) {
                                    ka1.d("Unknown unit command");
                                    break;
                                } else {
                                    str = "rad";
                                }
                                javaOnlyArray.pushMap(JavaOnlyMap.INSTANCE.of(transformCommandToString, nextDouble2 + str));
                            case CMD_TRANSFORM_MATRIX /* 111 */:
                                int nextInt5 = it.nextInt();
                                JavaOnlyArray javaOnlyArray2 = new JavaOnlyArray();
                                for (int i2 = 0; i2 < nextInt5; i2++) {
                                    javaOnlyArray2.pushDouble(it2.nextDouble());
                                }
                                javaOnlyArray.pushMap(JavaOnlyMap.INSTANCE.of(transformCommandToString, javaOnlyArray2));
                            default:
                                ka1.d(jv1.d(nextInt2, "Unknown transform type: "));
                                break;
                        }
                        return;
                    }
                    javaOnlyMap.putArray("transform", javaOnlyArray);
                }
            } else if (nextInt != 4) {
                if (nextInt != 15) {
                    if (nextInt != 10 && nextInt != CMD_ELEVATION) {
                        switch (nextInt) {
                            case CMD_TINT_COLOR /* 17 */:
                            case CMD_PLACEHOLDER_TEXT_COLOR /* 18 */:
                            case CMD_SHADOW_COLOR /* 19 */:
                                break;
                            case CMD_BORDER_RADIUS /* 20 */:
                            case CMD_BORDER_TOP_LEFT_RADIUS /* 21 */:
                            case CMD_BORDER_TOP_RIGHT_RADIUS /* 22 */:
                            case CMD_BORDER_TOP_START_RADIUS /* 23 */:
                            case CMD_BORDER_TOP_END_RADIUS /* 24 */:
                            case CMD_BORDER_BOTTOM_LEFT_RADIUS /* 25 */:
                            case CMD_BORDER_BOTTOM_RIGHT_RADIUS /* 26 */:
                            case CMD_BORDER_BOTTOM_START_RADIUS /* 27 */:
                            case CMD_BORDER_BOTTOM_END_RADIUS /* 28 */:
                            case CMD_BORDER_START_START_RADIUS /* 29 */:
                            case CMD_BORDER_START_END_RADIUS /* 30 */:
                            case CMD_BORDER_END_START_RADIUS /* 31 */:
                            case 32:
                                String commandToString = commandToString(nextInt);
                                double nextDouble3 = it2.nextDouble();
                                int nextInt6 = it.nextInt();
                                if (nextInt6 == CMD_UNIT_PX) {
                                    javaOnlyMap.putDouble(commandToString, nextDouble3);
                                } else if (nextInt6 != CMD_UNIT_PERCENT) {
                                    ka1.d("Unknown unit command");
                                    break;
                                } else {
                                    javaOnlyMap.putString(commandToString, nextDouble3 + "%");
                                }
                                break;
                            default:
                                switch (nextInt) {
                                    case CMD_BORDER_COLOR /* 40 */:
                                    case CMD_BORDER_TOP_COLOR /* 41 */:
                                    case CMD_BORDER_BOTTOM_COLOR /* 42 */:
                                    case CMD_BORDER_LEFT_COLOR /* 43 */:
                                    case CMD_BORDER_RIGHT_COLOR /* 44 */:
                                    case CMD_BORDER_START_COLOR /* 45 */:
                                    case CMD_BORDER_END_COLOR /* 46 */:
                                    case CMD_BORDER_BLOCK_COLOR /* 47 */:
                                    case CMD_BORDER_BLOCK_START_COLOR /* 48 */:
                                    case CMD_BORDER_BLOCK_END_COLOR /* 49 */:
                                    case CMD_OUTLINE_COLOR /* 50 */:
                                        break;
                                    case CMD_OUTLINE_OFFSET /* 51 */:
                                    case CMD_OUTLINE_WIDTH /* 52 */:
                                        break;
                                    default:
                                        ka1.d(jv1.d(nextInt, "Unexpected command: "));
                                        break;
                                }
                                break;
                        }
                        return;
                    }
                    javaOnlyMap.putDouble(commandToString(nextInt), it2.nextDouble());
                }
                javaOnlyMap.putInt(commandToString(nextInt), it.nextInt());
            } else {
                applyProps.invoke(Integer.valueOf(i), javaOnlyMap);
            }
        }
    }
}
