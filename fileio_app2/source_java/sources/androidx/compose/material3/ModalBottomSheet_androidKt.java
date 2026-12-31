package androidx.compose.material3;
/* compiled from: ModalBottomSheet.android.kt */
@kotlin.Metadata(d1 = {"\u0000r\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a¹\u0001\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\r2\u0015\b\u0002\u0010\u0011\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\u0002\b\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\u001c\u0010\u0017\u001a\u0018\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00010\u0018¢\u0006\u0002\b\u0012¢\u0006\u0002\b\u001aH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001aJ\u0010\u001d\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0006\u0010\u0015\u001a\u00020\u00162\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020!0\u001f2\u0011\u0010\u0017\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u0012H\u0001¢\u0006\u0002\u0010\"\u001a\f\u0010#\u001a\u00020$*\u00020%H\u0000\u001a\u0014\u0010&\u001a\u00020$*\u00020'2\u0006\u0010(\u001a\u00020$H\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006)²\u0006\u0015\u0010*\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u0012X\u008a\u0084\u0002"}, d2 = {"ModalBottomSheet", "", "onDismissRequest", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "sheetState", "Landroidx/compose/material3/SheetState;", "sheetMaxWidth", "Landroidx/compose/ui/unit/Dp;", "shape", "Landroidx/compose/ui/graphics/Shape;", "containerColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "tonalElevation", "scrimColor", "dragHandle", "Landroidx/compose/runtime/Composable;", "windowInsets", "Landroidx/compose/foundation/layout/WindowInsets;", "properties", "Landroidx/compose/material3/ModalBottomSheetProperties;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Lkotlin/ExtensionFunctionType;", "ModalBottomSheet-dYc4hso", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/SheetState;FLandroidx/compose/ui/graphics/Shape;JJFJLkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/ModalBottomSheetProperties;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "ModalBottomSheetDialog", "predictiveBackProgress", "Landroidx/compose/animation/core/Animatable;", "", "Landroidx/compose/animation/core/AnimationVector1D;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/ModalBottomSheetProperties;Landroidx/compose/animation/core/Animatable;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "isFlagSecureEnabled", "", "Landroid/view/View;", "shouldApplySecureFlag", "Landroidx/compose/ui/window/SecureFlagPolicy;", "isSecureFlagSetOnParent", "material3_release", "currentContent"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ModalBottomSheet_androidKt {

    /* compiled from: ModalBottomSheet.android.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.ui.window.SecureFlagPolicy[] r0 = androidx.compose.ui.window.SecureFlagPolicy.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.ui.window.SecureFlagPolicy r1 = androidx.compose.ui.window.SecureFlagPolicy.SecureOff     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.ui.window.SecureFlagPolicy r1 = androidx.compose.ui.window.SecureFlagPolicy.SecureOn     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.ui.window.SecureFlagPolicy r1 = androidx.compose.ui.window.SecureFlagPolicy.Inherit     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.compose.material3.ModalBottomSheet_androidKt.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Use constructor with contentWindowInsets parameter.", replaceWith = @kotlin.ReplaceWith(expression = "ModalBottomSheet(onDismissRequest,modifier,sheetState,sheetMaxWidth,shape,containerColor,contentColor,tonalElevation,scrimColor,dragHandle,{ windowInsets },properties,content,)", imports = {}))
    /* renamed from: ModalBottomSheet-dYc4hso  reason: not valid java name */
    public static final /* synthetic */ void m1928ModalBottomSheetdYc4hso(kotlin.jvm.functions.Function0 r40, androidx.compose.ui.Modifier r41, androidx.compose.material3.SheetState r42, float r43, androidx.compose.ui.graphics.Shape r44, long r45, long r47, float r49, long r50, kotlin.jvm.functions.Function2 r52, androidx.compose.foundation.layout.WindowInsets r53, androidx.compose.material3.ModalBottomSheetProperties r54, kotlin.jvm.functions.Function3 r55, androidx.compose.runtime.Composer r56, int r57, int r58, int r59) {
            r15 = r57
            r14 = r58
            r13 = r59
            r0 = 944867294(0x385187de, float:4.995602E-5)
            r1 = r56
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(ModalBottomSheet)P(5,4,10,9:c#ui.unit.Dp,8,0:c#ui.graphics.Color,2:c#ui.graphics.Color,11:c#ui.unit.Dp,7:c#ui.graphics.Color,3,12,6)235@10240L31,237@10371L13,238@10434L14,239@10476L31,241@10584L10,243@10731L12,247@10884L485:ModalBottomSheet.android.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r13 & 1
            if (r2 == 0) goto L1e
            r2 = r15 | 6
            r5 = r2
            r2 = r40
            goto L32
        L1e:
            r2 = r15 & 6
            if (r2 != 0) goto L2f
            r2 = r40
            boolean r5 = r1.changedInstance(r2)
            if (r5 == 0) goto L2c
            r5 = 4
            goto L2d
        L2c:
            r5 = 2
        L2d:
            r5 = r5 | r15
            goto L32
        L2f:
            r2 = r40
            r5 = r15
        L32:
            r6 = r13 & 2
            if (r6 == 0) goto L39
            r5 = r5 | 48
            goto L4c
        L39:
            r9 = r15 & 48
            if (r9 != 0) goto L4c
            r9 = r41
            boolean r10 = r1.changed(r9)
            if (r10 == 0) goto L48
            r10 = 32
            goto L4a
        L48:
            r10 = 16
        L4a:
            r5 = r5 | r10
            goto L4e
        L4c:
            r9 = r41
        L4e:
            r10 = r15 & 384(0x180, float:5.38E-43)
            if (r10 != 0) goto L68
            r10 = r13 & 4
            if (r10 != 0) goto L61
            r10 = r42
            boolean r16 = r1.changed(r10)
            if (r16 == 0) goto L63
            r16 = 256(0x100, float:3.59E-43)
            goto L65
        L61:
            r10 = r42
        L63:
            r16 = 128(0x80, float:1.8E-43)
        L65:
            r5 = r5 | r16
            goto L6a
        L68:
            r10 = r42
        L6a:
            r16 = r13 & 8
            if (r16 == 0) goto L71
            r5 = r5 | 3072(0xc00, float:4.305E-42)
            goto L85
        L71:
            r3 = r15 & 3072(0xc00, float:4.305E-42)
            if (r3 != 0) goto L85
            r3 = r43
            boolean r17 = r1.changed(r3)
            if (r17 == 0) goto L80
            r17 = 2048(0x800, float:2.87E-42)
            goto L82
        L80:
            r17 = 1024(0x400, float:1.435E-42)
        L82:
            r5 = r5 | r17
            goto L87
        L85:
            r3 = r43
        L87:
            r4 = r15 & 24576(0x6000, float:3.4438E-41)
            if (r4 != 0) goto La1
            r4 = r13 & 16
            if (r4 != 0) goto L9a
            r4 = r44
            boolean r18 = r1.changed(r4)
            if (r18 == 0) goto L9c
            r18 = 16384(0x4000, float:2.2959E-41)
            goto L9e
        L9a:
            r4 = r44
        L9c:
            r18 = 8192(0x2000, float:1.148E-41)
        L9e:
            r5 = r5 | r18
            goto La3
        La1:
            r4 = r44
        La3:
            r18 = 196608(0x30000, float:2.75506E-40)
            r18 = r15 & r18
            if (r18 != 0) goto Lbd
            r18 = r13 & 32
            r7 = r45
            if (r18 != 0) goto Lb8
            boolean r20 = r1.changed(r7)
            if (r20 == 0) goto Lb8
            r20 = 131072(0x20000, float:1.83671E-40)
            goto Lba
        Lb8:
            r20 = 65536(0x10000, float:9.1835E-41)
        Lba:
            r5 = r5 | r20
            goto Lbf
        Lbd:
            r7 = r45
        Lbf:
            r20 = 1572864(0x180000, float:2.204052E-39)
            r20 = r15 & r20
            if (r20 != 0) goto Ld9
            r20 = r13 & 64
            r11 = r47
            if (r20 != 0) goto Ld4
            boolean r22 = r1.changed(r11)
            if (r22 == 0) goto Ld4
            r22 = 1048576(0x100000, float:1.469368E-39)
            goto Ld6
        Ld4:
            r22 = 524288(0x80000, float:7.34684E-40)
        Ld6:
            r5 = r5 | r22
            goto Ldb
        Ld9:
            r11 = r47
        Ldb:
            r0 = r13 & 128(0x80, float:1.8E-43)
            r23 = 12582912(0xc00000, float:1.7632415E-38)
            if (r0 == 0) goto Le6
            r5 = r5 | r23
            r2 = r49
            goto Lf9
        Le6:
            r23 = r15 & r23
            r2 = r49
            if (r23 != 0) goto Lf9
            boolean r23 = r1.changed(r2)
            if (r23 == 0) goto Lf5
            r23 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf7
        Lf5:
            r23 = 4194304(0x400000, float:5.877472E-39)
        Lf7:
            r5 = r5 | r23
        Lf9:
            r23 = 100663296(0x6000000, float:2.4074124E-35)
            r23 = r15 & r23
            if (r23 != 0) goto L115
            r2 = r13 & 256(0x100, float:3.59E-43)
            if (r2 != 0) goto L10e
            r2 = r50
            boolean r23 = r1.changed(r2)
            if (r23 == 0) goto L110
            r23 = 67108864(0x4000000, float:1.5046328E-36)
            goto L112
        L10e:
            r2 = r50
        L110:
            r23 = 33554432(0x2000000, float:9.403955E-38)
        L112:
            r5 = r5 | r23
            goto L117
        L115:
            r2 = r50
        L117:
            r2 = r13 & 512(0x200, float:7.17E-43)
            r3 = 805306368(0x30000000, float:4.656613E-10)
            if (r2 == 0) goto L11f
            r5 = r5 | r3
            goto L132
        L11f:
            r3 = r3 & r15
            if (r3 != 0) goto L132
            r3 = r52
            boolean r23 = r1.changedInstance(r3)
            if (r23 == 0) goto L12d
            r23 = 536870912(0x20000000, float:1.0842022E-19)
            goto L12f
        L12d:
            r23 = 268435456(0x10000000, float:2.524355E-29)
        L12f:
            r5 = r5 | r23
            goto L134
        L132:
            r3 = r52
        L134:
            r23 = r14 & 6
            if (r23 != 0) goto L14e
            r3 = r13 & 1024(0x400, float:1.435E-42)
            if (r3 != 0) goto L147
            r3 = r53
            boolean r23 = r1.changed(r3)
            if (r23 == 0) goto L149
            r17 = 4
            goto L14b
        L147:
            r3 = r53
        L149:
            r17 = 2
        L14b:
            r17 = r14 | r17
            goto L152
        L14e:
            r3 = r53
            r17 = r14
        L152:
            r3 = r13 & 2048(0x800, float:2.87E-42)
            if (r3 == 0) goto L159
            r17 = r17 | 48
            goto L16c
        L159:
            r23 = r14 & 48
            r4 = r54
            if (r23 != 0) goto L16c
            boolean r23 = r1.changed(r4)
            if (r23 == 0) goto L168
            r18 = 32
            goto L16a
        L168:
            r18 = 16
        L16a:
            r17 = r17 | r18
        L16c:
            r4 = r17
            r7 = r13 & 4096(0x1000, float:5.74E-42)
            if (r7 == 0) goto L177
            r4 = r4 | 384(0x180, float:5.38E-43)
            r8 = r55
            goto L18a
        L177:
            r7 = r14 & 384(0x180, float:5.38E-43)
            r8 = r55
            if (r7 != 0) goto L18a
            boolean r7 = r1.changedInstance(r8)
            if (r7 == 0) goto L186
            r20 = 256(0x100, float:3.59E-43)
            goto L188
        L186:
            r20 = 128(0x80, float:1.8E-43)
        L188:
            r4 = r4 | r20
        L18a:
            r7 = 306783379(0x12492493, float:6.34695E-28)
            r7 = r7 & r5
            r8 = 306783378(0x12492492, float:6.3469493E-28)
            if (r7 != r8) goto L1ba
            r7 = r4 & 147(0x93, float:2.06E-43)
            r8 = 146(0x92, float:2.05E-43)
            if (r7 != r8) goto L1ba
            boolean r7 = r1.getSkipping()
            if (r7 != 0) goto L1a0
            goto L1ba
        L1a0:
            r1.skipToGroupEnd()
            r4 = r43
            r5 = r44
            r6 = r45
            r13 = r52
            r14 = r53
            r15 = r54
            r56 = r1
            r2 = r9
            r3 = r10
            r8 = r11
            r10 = r49
            r11 = r50
            goto L32a
        L1ba:
            r1.startDefaults()
            r7 = r15 & 1
            r8 = -3670017(0xffffffffffc7ffff, float:NaN)
            r17 = -458753(0xfffffffffff8ffff, float:NaN)
            r18 = -57345(0xffffffffffff1fff, float:NaN)
            if (r7 == 0) goto L20e
            boolean r7 = r1.getDefaultsInvalid()
            if (r7 == 0) goto L1d1
            goto L20e
        L1d1:
            r1.skipToGroupEnd()
            r0 = r13 & 4
            if (r0 == 0) goto L1da
            r5 = r5 & (-897(0xfffffffffffffc7f, float:NaN))
        L1da:
            r0 = r13 & 16
            if (r0 == 0) goto L1e0
            r5 = r5 & r18
        L1e0:
            r0 = r13 & 32
            if (r0 == 0) goto L1e6
            r5 = r5 & r17
        L1e6:
            r0 = r13 & 64
            if (r0 == 0) goto L1eb
            r5 = r5 & r8
        L1eb:
            r0 = r13 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L1f3
            r0 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r5 = r5 & r0
        L1f3:
            r0 = r13 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L1f9
            r4 = r4 & (-15)
        L1f9:
            r8 = r44
            r0 = r49
            r2 = r50
            r13 = r53
            r36 = r54
            r14 = r4
            r15 = r5
            r7 = r10
            r10 = r43
            r5 = r45
            r4 = r52
            goto L2c8
        L20e:
            if (r6 == 0) goto L215
            androidx.compose.ui.Modifier$Companion r6 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r6 = (androidx.compose.ui.Modifier) r6
            goto L216
        L215:
            r6 = r9
        L216:
            r7 = r13 & 4
            r9 = 0
            if (r7 == 0) goto L224
            r7 = 0
            r10 = 3
            androidx.compose.material3.SheetState r7 = androidx.compose.material3.ModalBottomSheetKt.rememberModalBottomSheetState(r9, r7, r1, r9, r10)
            r5 = r5 & (-897(0xfffffffffffffc7f, float:NaN))
            goto L225
        L224:
            r7 = r10
        L225:
            if (r16 == 0) goto L22e
            androidx.compose.material3.BottomSheetDefaults r10 = androidx.compose.material3.BottomSheetDefaults.INSTANCE
            float r10 = r10.m1472getSheetMaxWidthD9Ej5fM()
            goto L230
        L22e:
            r10 = r43
        L230:
            r16 = r13 & 16
            r9 = 6
            if (r16 == 0) goto L23e
            androidx.compose.material3.BottomSheetDefaults r8 = androidx.compose.material3.BottomSheetDefaults.INSTANCE
            androidx.compose.ui.graphics.Shape r8 = r8.getExpandedShape(r1, r9)
            r5 = r5 & r18
            goto L240
        L23e:
            r8 = r44
        L240:
            r16 = r13 & 32
            if (r16 == 0) goto L253
            r16 = r6
            androidx.compose.material3.BottomSheetDefaults r6 = androidx.compose.material3.BottomSheetDefaults.INSTANCE
            long r18 = r6.getContainerColor(r1, r9)
            r5 = r5 & r17
            r17 = r5
            r5 = r18
            goto L259
        L253:
            r16 = r6
            r17 = r5
            r5 = r45
        L259:
            r18 = r13 & 64
            if (r18 == 0) goto L26a
            int r11 = r17 >> 15
            r11 = r11 & 14
            long r11 = androidx.compose.material3.ColorSchemeKt.m1609contentColorForek8zF_U(r5, r1, r11)
            r18 = -3670017(0xffffffffffc7ffff, float:NaN)
            r17 = r17 & r18
        L26a:
            if (r0 == 0) goto L273
            r0 = 0
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            goto L275
        L273:
            r0 = r49
        L275:
            r9 = r13 & 256(0x100, float:3.59E-43)
            if (r9 == 0) goto L288
            androidx.compose.material3.BottomSheetDefaults r9 = androidx.compose.material3.BottomSheetDefaults.INSTANCE
            r42 = r0
            r0 = 6
            long r18 = r9.getScrimColor(r1, r0)
            r0 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r0 = r17 & r0
            goto L28e
        L288:
            r42 = r0
            r18 = r50
            r0 = r17
        L28e:
            if (r2 == 0) goto L297
            androidx.compose.material3.ComposableSingletons$ModalBottomSheet_androidKt r2 = androidx.compose.material3.ComposableSingletons$ModalBottomSheet_androidKt.INSTANCE
            kotlin.jvm.functions.Function2 r2 = r2.m1651getLambda1$material3_release()
            goto L299
        L297:
            r2 = r52
        L299:
            r9 = r13 & 1024(0x400, float:1.435E-42)
            if (r9 == 0) goto L2a9
            androidx.compose.material3.BottomSheetDefaults r9 = androidx.compose.material3.BottomSheetDefaults.INSTANCE
            r43 = r0
            r0 = 6
            androidx.compose.foundation.layout.WindowInsets r0 = r9.getWindowInsets(r1, r0)
            r4 = r4 & (-15)
            goto L2ad
        L2a9:
            r43 = r0
            r0 = r53
        L2ad:
            if (r3 == 0) goto L2bb
            androidx.compose.material3.ModalBottomSheetDefaults r3 = androidx.compose.material3.ModalBottomSheetDefaults.INSTANCE
            androidx.compose.material3.ModalBottomSheetProperties r3 = r3.getProperties()
            r15 = r43
            r13 = r0
            r36 = r3
            goto L2c0
        L2bb:
            r15 = r43
            r36 = r54
            r13 = r0
        L2c0:
            r14 = r4
            r9 = r16
            r0 = r42
            r4 = r2
            r2 = r18
        L2c8:
            r1.endDefaults()
            boolean r16 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            r56 = r1
            if (r16 == 0) goto L2de
            java.lang.String r1 = "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.android.kt:247)"
            r41 = r4
            r4 = 944867294(0x385187de, float:4.995602E-5)
            androidx.compose.runtime.ComposerKt.traceEventStart(r4, r15, r14, r1)
            goto L2e0
        L2de:
            r41 = r4
        L2e0:
            androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$1 r1 = new androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$1
            r1.<init>(r13)
            r29 = r1
            kotlin.jvm.functions.Function2 r29 = (kotlin.jvm.functions.Function2) r29
            r1 = 2147483646(0x7ffffffe, float:NaN)
            r33 = r15 & r1
            r1 = r14 & 1008(0x3f0, float:1.413E-42)
            r34 = r1
            r35 = 0
            r16 = r40
            r17 = r9
            r18 = r7
            r19 = r10
            r20 = r8
            r21 = r5
            r23 = r11
            r25 = r0
            r26 = r2
            r28 = r41
            r30 = r36
            r31 = r55
            r32 = r56
            androidx.compose.material3.ModalBottomSheetKt.m1922ModalBottomSheetdYc4hso(r16, r17, r18, r19, r20, r21, r23, r25, r26, r28, r29, r30, r31, r32, r33, r34, r35)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L31a
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L31a:
            r4 = r10
            r14 = r13
            r15 = r36
            r13 = r41
            r10 = r0
            r38 = r2
            r3 = r7
            r6 = r5
            r5 = r8
            r2 = r9
            r8 = r11
            r11 = r38
        L32a:
            androidx.compose.runtime.ScopeUpdateScope r1 = r56.endRestartGroup()
            if (r1 == 0) goto L34c
            androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2 r20 = new androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2
            r0 = r20
            r37 = r1
            r1 = r40
            r16 = r55
            r17 = r57
            r18 = r58
            r19 = r59
            r0.<init>(r1, r2, r3, r4, r5, r6, r8, r10, r11, r13, r14, r15, r16, r17, r18, r19)
            r0 = r20
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r37
            r1.updateScope(r0)
        L34c:
            return
    }

    public static final void ModalBottomSheetDialog(kotlin.jvm.functions.Function0<kotlin.Unit> r24, androidx.compose.material3.ModalBottomSheetProperties r25, androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r26, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r27, androidx.compose.runtime.Composer r28, int r29) {
            r10 = r24
            r11 = r25
            r12 = r26
            r13 = r27
            r14 = r29
            r0 = 1254951810(0x4acd0b82, float:6718913.0)
            r1 = r28
            androidx.compose.runtime.Composer r15 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(ModalBottomSheetDialog)P(1,3,2)273@11822L7,274@11861L7,275@11916L7,276@11946L28,277@12001L29,278@12050L38,279@12105L24,280@12157L21,282@12204L697,305@12932L129,305@12907L154,314@13078L182,314@13067L193:ModalBottomSheet.android.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r15, r1)
            r1 = r14 & 6
            r9 = 4
            if (r1 != 0) goto L28
            boolean r1 = r15.changedInstance(r10)
            if (r1 == 0) goto L25
            r1 = r9
            goto L26
        L25:
            r1 = 2
        L26:
            r1 = r1 | r14
            goto L29
        L28:
            r1 = r14
        L29:
            r2 = r14 & 48
            if (r2 != 0) goto L39
            boolean r2 = r15.changed(r11)
            if (r2 == 0) goto L36
            r2 = 32
            goto L38
        L36:
            r2 = 16
        L38:
            r1 = r1 | r2
        L39:
            r2 = r14 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L52
            r2 = r14 & 512(0x200, float:7.17E-43)
            if (r2 != 0) goto L46
            boolean r2 = r15.changed(r12)
            goto L4a
        L46:
            boolean r2 = r15.changedInstance(r12)
        L4a:
            if (r2 == 0) goto L4f
            r2 = 256(0x100, float:3.59E-43)
            goto L51
        L4f:
            r2 = 128(0x80, float:1.8E-43)
        L51:
            r1 = r1 | r2
        L52:
            r2 = r14 & 3072(0xc00, float:4.305E-42)
            if (r2 != 0) goto L62
            boolean r2 = r15.changedInstance(r13)
            if (r2 == 0) goto L5f
            r2 = 2048(0x800, float:2.87E-42)
            goto L61
        L5f:
            r2 = 1024(0x400, float:1.435E-42)
        L61:
            r1 = r1 | r2
        L62:
            r7 = r1
            r1 = r7 & 1171(0x493, float:1.641E-42)
            r2 = 1170(0x492, float:1.64E-42)
            if (r1 != r2) goto L75
            boolean r1 = r15.getSkipping()
            if (r1 != 0) goto L70
            goto L75
        L70:
            r15.skipToGroupEnd()
            goto L20d
        L75:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L81
            r1 = -1
            java.lang.String r2 = "androidx.compose.material3.ModalBottomSheetDialog (ModalBottomSheet.android.kt:272)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r7, r1, r2)
        L81:
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalView()
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            r1 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r2 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r1, r2)
            java.lang.Object r0 = r15.consume(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            android.view.View r0 = (android.view.View) r0
            androidx.compose.runtime.ProvidableCompositionLocal r3 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            androidx.compose.runtime.CompositionLocal r3 = (androidx.compose.runtime.CompositionLocal) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r1, r2)
            java.lang.Object r3 = r15.consume(r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            r6 = r3
            androidx.compose.ui.unit.Density r6 = (androidx.compose.ui.unit.Density) r6
            androidx.compose.runtime.ProvidableCompositionLocal r3 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()
            androidx.compose.runtime.CompositionLocal r3 = (androidx.compose.runtime.CompositionLocal) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r1, r2)
            java.lang.Object r1 = r15.consume(r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            r5 = r1
            androidx.compose.ui.unit.LayoutDirection r5 = (androidx.compose.ui.unit.LayoutDirection) r5
            r4 = 0
            androidx.compose.runtime.CompositionContext r3 = androidx.compose.runtime.ComposablesKt.rememberCompositionContext(r15, r4)
            int r1 = r7 >> 9
            r1 = r1 & 14
            androidx.compose.runtime.State r2 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(r13, r15, r1)
            java.lang.Object[] r1 = new java.lang.Object[r4]
            androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheetDialog$dialogId$1 r16 = androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheetDialog$dialogId$1.INSTANCE
            kotlin.jvm.functions.Function0 r16 = (kotlin.jvm.functions.Function0) r16
            r17 = 3072(0xc00, float:4.305E-42)
            r18 = 6
            r19 = 0
            r20 = 0
            r21 = r2
            r2 = r19
            r22 = r3
            r3 = r20
            r4 = r16
            r28 = r5
            r5 = r15
            r8 = r6
            r6 = r17
            r17 = r7
            r7 = r18
            java.lang.Object r1 = androidx.compose.runtime.saveable.RememberSaveableKt.m3426rememberSaveable(r1, r2, r3, r4, r5, r6, r7)
            r6 = r1
            java.util.UUID r6 = (java.util.UUID) r6
            r1 = 773894976(0x2e20b340, float:3.6538994E-11)
            java.lang.String r2 = "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r1, r2)
            r1 = -954363344(0xffffffffc71d9230, float:-40338.188)
            java.lang.String r2 = "CC(remember):Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r1, r2)
            java.lang.Object r1 = r15.rememberedValue()
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r1 != r2) goto L121
            kotlin.coroutines.EmptyCoroutineContext r1 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlin.coroutines.CoroutineContext r1 = (kotlin.coroutines.CoroutineContext) r1
            kotlinx.coroutines.CoroutineScope r1 = androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(r1, r15)
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r2 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller
            r2.<init>(r1)
            r15.updateRememberedValue(r2)
            r1 = r2
        L121:
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r1 = (androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            kotlinx.coroutines.CoroutineScope r18 = r1.getCoroutineScope()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            r7 = 0
            boolean r19 = androidx.compose.foundation.DarkThemeKt.isSystemInDarkTheme(r15, r7)
            r1 = -1981517173(0xffffffff89e4728b, float:-5.499672E-33)
            java.lang.String r5 = "CC(remember):ModalBottomSheet.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r1, r5)
            boolean r1 = r15.changed(r0)
            boolean r2 = r15.changed(r8)
            r1 = r1 | r2
            java.lang.Object r2 = r15.rememberedValue()
            r4 = 1
            if (r1 != 0) goto L157
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto L153
            goto L157
        L153:
            r13 = r4
            r23 = r5
            goto L18c
        L157:
            androidx.compose.material3.ModalBottomSheetDialogWrapper r3 = new androidx.compose.material3.ModalBottomSheetDialogWrapper
            r20 = r0
            r0 = r3
            r1 = r24
            r2 = r25
            r12 = r3
            r3 = r20
            r13 = r4
            r4 = r28
            r23 = r5
            r5 = r8
            r8 = r7
            r7 = r26
            r8 = r18
            r9 = r19
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheetDialog$dialog$1$1$1 r0 = new androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheetDialog$dialog$1$1$1
            r1 = r21
            r0.<init>(r1)
            r1 = -1560960657(0xffffffffa2f5a16f, float:-6.6578308E-18)
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r1, r13, r0)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r22
            r12.setContent(r1, r0)
            r15.updateRememberedValue(r12)
            r2 = r12
        L18c:
            androidx.compose.material3.ModalBottomSheetDialogWrapper r2 = (androidx.compose.material3.ModalBottomSheetDialogWrapper) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            r0 = -1981494445(0xffffffff89e4cb53, float:-5.508021E-33)
            r1 = r23
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r0, r1)
            boolean r0 = r15.changedInstance(r2)
            java.lang.Object r3 = r15.rememberedValue()
            if (r0 != 0) goto L1ab
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r3 != r0) goto L1b6
        L1ab:
            androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheetDialog$1$1 r0 = new androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheetDialog$1$1
            r0.<init>(r2)
            r3 = r0
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r15.updateRememberedValue(r3)
        L1b6:
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            r0 = 0
            androidx.compose.runtime.EffectsKt.DisposableEffect(r2, r3, r15, r0)
            r3 = -1981489720(0xffffffff89e4ddc8, float:-5.5097566E-33)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r3, r1)
            boolean r1 = r15.changedInstance(r2)
            r3 = r17 & 14
            r4 = 4
            if (r3 != r4) goto L1d0
            r4 = r13
            goto L1d1
        L1d0:
            r4 = r0
        L1d1:
            r1 = r1 | r4
            r3 = r17 & 112(0x70, float:1.57E-43)
            r4 = 32
            if (r3 != r4) goto L1da
            r4 = r13
            goto L1db
        L1da:
            r4 = r0
        L1db:
            r1 = r1 | r4
            r3 = r28
            boolean r4 = r15.changed(r3)
            r1 = r1 | r4
            java.lang.Object r4 = r15.rememberedValue()
            if (r1 != 0) goto L1f1
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r4 != r1) goto L1fc
        L1f1:
            androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheetDialog$2$1 r1 = new androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheetDialog$2$1
            r1.<init>(r2, r10, r11, r3)
            r4 = r1
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            r15.updateRememberedValue(r4)
        L1fc:
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            androidx.compose.runtime.EffectsKt.SideEffect(r4, r15, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L20d
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L20d:
            androidx.compose.runtime.ScopeUpdateScope r6 = r15.endRestartGroup()
            if (r6 == 0) goto L228
            androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheetDialog$3 r7 = new androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheetDialog$3
            r0 = r7
            r1 = r24
            r2 = r25
            r3 = r26
            r4 = r27
            r5 = r29
            r0.<init>(r1, r2, r3, r4, r5)
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            r6.updateScope(r7)
        L228:
            return
    }

    private static final kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> ModalBottomSheetDialog$lambda$0(androidx.compose.runtime.State<? extends kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>> r0) {
            java.lang.Object r0 = r0.getValue()
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            return r0
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function2 access$ModalBottomSheetDialog$lambda$0(androidx.compose.runtime.State r0) {
            kotlin.jvm.functions.Function2 r0 = ModalBottomSheetDialog$lambda$0(r0)
            return r0
    }

    public static final /* synthetic */ boolean access$shouldApplySecureFlag(androidx.compose.ui.window.SecureFlagPolicy r0, boolean r1) {
            boolean r0 = shouldApplySecureFlag(r0, r1)
            return r0
    }

    public static final boolean isFlagSecureEnabled(android.view.View r1) {
            android.view.View r1 = r1.getRootView()
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            boolean r0 = r1 instanceof android.view.WindowManager.LayoutParams
            if (r0 == 0) goto Lf
            android.view.WindowManager$LayoutParams r1 = (android.view.WindowManager.LayoutParams) r1
            goto L10
        Lf:
            r1 = 0
        L10:
            r0 = 0
            if (r1 == 0) goto L1a
            int r1 = r1.flags
            r1 = r1 & 8192(0x2000, float:1.148E-41)
            if (r1 == 0) goto L1a
            r0 = 1
        L1a:
            return r0
    }

    private static final boolean shouldApplySecureFlag(androidx.compose.ui.window.SecureFlagPolicy r2, boolean r3) {
            int[] r0 = androidx.compose.material3.ModalBottomSheet_androidKt.WhenMappings.$EnumSwitchMapping$0
            int r2 = r2.ordinal()
            r2 = r0[r2]
            r0 = 1
            if (r2 == r0) goto L1a
            r1 = 2
            if (r2 == r1) goto L18
            r0 = 3
            if (r2 != r0) goto L12
            goto L1b
        L12:
            kotlin.NoWhenBranchMatchedException r2 = new kotlin.NoWhenBranchMatchedException
            r2.<init>()
            throw r2
        L18:
            r3 = r0
            goto L1b
        L1a:
            r3 = 0
        L1b:
            return r3
    }
}
