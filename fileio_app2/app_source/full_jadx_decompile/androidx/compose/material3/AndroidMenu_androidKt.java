package androidx.compose.material3;
/* compiled from: AndroidMenu.android.kt */
@kotlin.Metadata(d1 = {"\u0000t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001an\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00012\u001c\u0010\u0011\u001a\u0018\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050\u0012¢\u0006\u0002\b\u0014¢\u0006\u0002\b\u0015H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a¢\u0001\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00012\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\u001c\u0010\u0011\u001a\u0018\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050\u0012¢\u0006\u0002\b\u0014¢\u0006\u0002\b\u0015H\u0007ø\u0001\u0000¢\u0006\u0004\b!\u0010\"\u001ad\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u00012\u001c\u0010\u0011\u001a\u0018\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050\u0012¢\u0006\u0002\b\u0014¢\u0006\u0002\b\u0015H\u0007ø\u0001\u0000¢\u0006\u0004\b#\u0010$\u001a\u0090\u0001\u0010%\u001a\u00020\u00052\u0011\u0010&\u001a\r\u0012\u0004\u0012\u00020\u00050\t¢\u0006\u0002\b\u00142\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0015\b\u0002\u0010(\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t¢\u0006\u0002\b\u00142\u0015\b\u0002\u0010)\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t¢\u0006\u0002\b\u00142\b\b\u0002\u0010*\u001a\u00020\u00072\b\b\u0002\u0010+\u001a\u00020,2\b\b\u0002\u0010-\u001a\u00020.2\n\b\u0002\u0010/\u001a\u0004\u0018\u000100H\u0007¢\u0006\u0002\u00101\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00062"}, d2 = {"DefaultMenuProperties", "Landroidx/compose/ui/window/PopupProperties;", "getDefaultMenuProperties", "()Landroidx/compose/ui/window/PopupProperties;", "DropdownMenu", "", "expanded", "", "onDismissRequest", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "offset", "Landroidx/compose/ui/unit/DpOffset;", "scrollState", "Landroidx/compose/foundation/ScrollState;", "properties", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "DropdownMenu-4kj-_NE", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/ScrollState;Landroidx/compose/ui/window/PopupProperties;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "shape", "Landroidx/compose/ui/graphics/Shape;", "containerColor", "Landroidx/compose/ui/graphics/Color;", "tonalElevation", "Landroidx/compose/ui/unit/Dp;", "shadowElevation", "border", "Landroidx/compose/foundation/BorderStroke;", "DropdownMenu-IlH_yew", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/ScrollState;Landroidx/compose/ui/window/PopupProperties;Landroidx/compose/ui/graphics/Shape;JFFLandroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "DropdownMenu-ILWXrKs", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/window/PopupProperties;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "DropdownMenuItem", "text", "onClick", "leadingIcon", "trailingIcon", "enabled", "colors", "Landroidx/compose/material3/MenuItemColors;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/MenuItemColors;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidMenu_androidKt {
    private static final androidx.compose.ui.window.PopupProperties DefaultMenuProperties = null;

    static {
            androidx.compose.ui.window.PopupProperties r7 = new androidx.compose.ui.window.PopupProperties
            r5 = 14
            r6 = 0
            r1 = 1
            r2 = 0
            r3 = 0
            r4 = 0
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            androidx.compose.material3.AndroidMenu_androidKt.DefaultMenuProperties = r7
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use overload with parameters for shape, color, elevation, and border.", replaceWith = @kotlin.ReplaceWith(expression = "DropdownMenu(\n    expanded = expanded,\n    onDismissRequest = onDismissRequest,\n    modifier = modifier,\n    offset = offset,\n    scrollState = scrollState,\n    properties = properties,\n    shape = MenuDefaults.shape,\n    containerColor = MenuDefaults.containerColor,\n    tonalElevation = MenuDefaults.TonalElevation,\n    shadowElevation = MenuDefaults.ShadowElevation,\n    border = null,\n    content = content,\n)", imports = {}))
    /* renamed from: DropdownMenu-4kj-_NE  reason: not valid java name */
    public static final /* synthetic */ void m1441DropdownMenu4kj_NE(boolean r28, kotlin.jvm.functions.Function0 r29, androidx.compose.ui.Modifier r30, long r31, androidx.compose.foundation.ScrollState r33, androidx.compose.ui.window.PopupProperties r34, kotlin.jvm.functions.Function3 r35, androidx.compose.runtime.Composer r36, int r37, int r38) {
            r9 = r37
            r0 = -1137929566(0xffffffffbc2c92a2, float:-0.010533007)
            r1 = r36
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(DropdownMenu)P(1,4,2,3:c#ui.unit.DpOffset,6,5)119@4573L21,130@4960L5,131@5005L14,123@4721L465:AndroidMenu.android.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r38 & 1
            if (r2 == 0) goto L1a
            r2 = r9 | 6
            r3 = r2
            r2 = r28
            goto L2e
        L1a:
            r2 = r9 & 6
            if (r2 != 0) goto L2b
            r2 = r28
            boolean r3 = r1.changed(r2)
            if (r3 == 0) goto L28
            r3 = 4
            goto L29
        L28:
            r3 = 2
        L29:
            r3 = r3 | r9
            goto L2e
        L2b:
            r2 = r28
            r3 = r9
        L2e:
            r4 = r38 & 2
            if (r4 == 0) goto L35
            r3 = r3 | 48
            goto L48
        L35:
            r4 = r9 & 48
            if (r4 != 0) goto L48
            r4 = r29
            boolean r5 = r1.changedInstance(r4)
            if (r5 == 0) goto L44
            r5 = 32
            goto L46
        L44:
            r5 = 16
        L46:
            r3 = r3 | r5
            goto L4a
        L48:
            r4 = r29
        L4a:
            r5 = r38 & 4
            if (r5 == 0) goto L51
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L64
        L51:
            r6 = r9 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L64
            r6 = r30
            boolean r7 = r1.changed(r6)
            if (r7 == 0) goto L60
            r7 = 256(0x100, float:3.59E-43)
            goto L62
        L60:
            r7 = 128(0x80, float:1.8E-43)
        L62:
            r3 = r3 | r7
            goto L66
        L64:
            r6 = r30
        L66:
            r7 = r38 & 8
            if (r7 == 0) goto L6f
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            r10 = r31
            goto L81
        L6f:
            r8 = r9 & 3072(0xc00, float:4.305E-42)
            r10 = r31
            if (r8 != 0) goto L81
            boolean r8 = r1.changed(r10)
            if (r8 == 0) goto L7e
            r8 = 2048(0x800, float:2.87E-42)
            goto L80
        L7e:
            r8 = 1024(0x400, float:1.435E-42)
        L80:
            r3 = r3 | r8
        L81:
            r8 = r9 & 24576(0x6000, float:3.4438E-41)
            if (r8 != 0) goto L9a
            r8 = r38 & 16
            if (r8 != 0) goto L94
            r8 = r33
            boolean r12 = r1.changed(r8)
            if (r12 == 0) goto L96
            r12 = 16384(0x4000, float:2.2959E-41)
            goto L98
        L94:
            r8 = r33
        L96:
            r12 = 8192(0x2000, float:1.148E-41)
        L98:
            r3 = r3 | r12
            goto L9c
        L9a:
            r8 = r33
        L9c:
            r12 = r38 & 32
            r13 = 196608(0x30000, float:2.75506E-40)
            if (r12 == 0) goto La4
            r3 = r3 | r13
            goto Lb6
        La4:
            r13 = r13 & r9
            if (r13 != 0) goto Lb6
            r13 = r34
            boolean r14 = r1.changed(r13)
            if (r14 == 0) goto Lb2
            r14 = 131072(0x20000, float:1.83671E-40)
            goto Lb4
        Lb2:
            r14 = 65536(0x10000, float:9.1835E-41)
        Lb4:
            r3 = r3 | r14
            goto Lb8
        Lb6:
            r13 = r34
        Lb8:
            r14 = r38 & 64
            r15 = 1572864(0x180000, float:2.204052E-39)
            if (r14 == 0) goto Lc2
            r3 = r3 | r15
            r15 = r35
            goto Ld4
        Lc2:
            r14 = r9 & r15
            r15 = r35
            if (r14 != 0) goto Ld4
            boolean r14 = r1.changedInstance(r15)
            if (r14 == 0) goto Ld1
            r14 = 1048576(0x100000, float:1.469368E-39)
            goto Ld3
        Ld1:
            r14 = 524288(0x80000, float:7.34684E-40)
        Ld3:
            r3 = r3 | r14
        Ld4:
            r14 = 599187(0x92493, float:8.3964E-40)
            r14 = r14 & r3
            r0 = 599186(0x92492, float:8.39638E-40)
            if (r14 != r0) goto Lec
            boolean r0 = r1.getSkipping()
            if (r0 != 0) goto Le4
            goto Lec
        Le4:
            r1.skipToGroupEnd()
            r3 = r6
            r6 = r8
            r7 = r10
            goto L1ae
        Lec:
            r1.startDefaults()
            r0 = r9 & 1
            r14 = -57345(0xffffffffffff1fff, float:NaN)
            if (r0 == 0) goto L10a
            boolean r0 = r1.getDefaultsInvalid()
            if (r0 == 0) goto Lfd
            goto L10a
        Lfd:
            r1.skipToGroupEnd()
            r0 = r38 & 16
            if (r0 == 0) goto L105
            r3 = r3 & r14
        L105:
            r5 = r3
            r0 = r8
            r7 = r10
            r3 = r13
            goto L145
        L10a:
            if (r5 == 0) goto L111
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r6 = r0
        L111:
            r0 = 0
            if (r7 == 0) goto L121
            float r5 = (float) r0
            float r7 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r5)
            float r5 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r5)
            long r10 = androidx.compose.ui.unit.DpKt.m6320DpOffsetYgX7TsA(r7, r5)
        L121:
            r5 = r38 & 16
            if (r5 == 0) goto L12c
            r5 = 1
            androidx.compose.foundation.ScrollState r0 = androidx.compose.foundation.ScrollKt.rememberScrollState(r0, r1, r0, r5)
            r3 = r3 & r14
            r8 = r0
        L12c:
            if (r12 == 0) goto L105
            androidx.compose.ui.window.PopupProperties r0 = new androidx.compose.ui.window.PopupProperties
            r22 = 14
            r23 = 0
            r18 = 1
            r19 = 0
            r20 = 0
            r21 = 0
            r17 = r0
            r17.<init>(r18, r19, r20, r21, r22, r23)
            r5 = r3
            r3 = r0
            r0 = r8
            r7 = r10
        L145:
            r1.endDefaults()
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L157
            r10 = -1
            java.lang.String r11 = "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:123)"
            r12 = -1137929566(0xffffffffbc2c92a2, float:-0.010533007)
            androidx.compose.runtime.ComposerKt.traceEventStart(r12, r5, r10, r11)
        L157:
            androidx.compose.material3.MenuDefaults r10 = androidx.compose.material3.MenuDefaults.INSTANCE
            r11 = 6
            androidx.compose.ui.graphics.Shape r17 = r10.getShape(r1, r11)
            androidx.compose.material3.MenuDefaults r10 = androidx.compose.material3.MenuDefaults.INSTANCE
            long r18 = r10.getContainerColor(r1, r11)
            androidx.compose.material3.MenuDefaults r10 = androidx.compose.material3.MenuDefaults.INSTANCE
            float r20 = r10.m1908getTonalElevationD9Ej5fM()
            androidx.compose.material3.MenuDefaults r10 = androidx.compose.material3.MenuDefaults.INSTANCE
            float r21 = r10.m1907getShadowElevationD9Ej5fM()
            r10 = r5 & 14
            r12 = 905969664(0x36000000, float:1.9073486E-6)
            r10 = r10 | r12
            r12 = r5 & 112(0x70, float:1.57E-43)
            r10 = r10 | r12
            r12 = r5 & 896(0x380, float:1.256E-42)
            r10 = r10 | r12
            r12 = r5 & 7168(0x1c00, float:1.0045E-41)
            r10 = r10 | r12
            r12 = 57344(0xe000, float:8.0356E-41)
            r12 = r12 & r5
            r10 = r10 | r12
            r12 = 458752(0x70000, float:6.42848E-40)
            r12 = r12 & r5
            r25 = r10 | r12
            int r5 = r5 >> 15
            r5 = r5 & 112(0x70, float:1.57E-43)
            r26 = r5 | 6
            r27 = 0
            r22 = 0
            r10 = r28
            r11 = r29
            r12 = r6
            r13 = r7
            r15 = r0
            r16 = r3
            r23 = r35
            r24 = r1
            m1443DropdownMenuIlH_yew(r10, r11, r12, r13, r15, r16, r17, r18, r20, r21, r22, r23, r24, r25, r26, r27)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L1ab
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1ab:
            r13 = r3
            r3 = r6
            r6 = r0
        L1ae:
            androidx.compose.runtime.ScopeUpdateScope r11 = r1.endRestartGroup()
            if (r11 == 0) goto L1cb
            androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$3 r12 = new androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$3
            r0 = r12
            r1 = r28
            r2 = r29
            r4 = r7
            r7 = r13
            r8 = r35
            r9 = r37
            r10 = r38
            r0.<init>(r1, r2, r3, r4, r6, r7, r8, r9, r10)
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
            r11.updateScope(r12)
        L1cb:
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Replaced by a DropdownMenu function with a ScrollState parameter", replaceWith = @kotlin.ReplaceWith(expression = "DropdownMenu(expanded,onDismissRequest, modifier, offset, rememberScrollState(), properties, content)", imports = {"androidx.compose.foundation.rememberScrollState"}))
    /* renamed from: DropdownMenu-ILWXrKs  reason: not valid java name */
    public static final /* synthetic */ void m1442DropdownMenuILWXrKs(boolean r29, kotlin.jvm.functions.Function0 r30, androidx.compose.ui.Modifier r31, long r32, androidx.compose.ui.window.PopupProperties r34, kotlin.jvm.functions.Function3 r35, androidx.compose.runtime.Composer r36, int r37, int r38) {
            r8 = r37
            r0 = 354826666(0x152639aa, float:3.3568922E-26)
            r1 = r36
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(DropdownMenu)P(1,4,2,3:c#ui.unit.DpOffset,5)163@6060L21,158@5896L251:AndroidMenu.android.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r38 & 1
            if (r2 == 0) goto L1a
            r2 = r8 | 6
            r3 = r2
            r2 = r29
            goto L2e
        L1a:
            r2 = r8 & 6
            if (r2 != 0) goto L2b
            r2 = r29
            boolean r3 = r1.changed(r2)
            if (r3 == 0) goto L28
            r3 = 4
            goto L29
        L28:
            r3 = 2
        L29:
            r3 = r3 | r8
            goto L2e
        L2b:
            r2 = r29
            r3 = r8
        L2e:
            r4 = r38 & 2
            if (r4 == 0) goto L35
            r3 = r3 | 48
            goto L48
        L35:
            r4 = r8 & 48
            if (r4 != 0) goto L48
            r4 = r30
            boolean r5 = r1.changedInstance(r4)
            if (r5 == 0) goto L44
            r5 = 32
            goto L46
        L44:
            r5 = 16
        L46:
            r3 = r3 | r5
            goto L4a
        L48:
            r4 = r30
        L4a:
            r5 = r38 & 4
            if (r5 == 0) goto L51
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L64
        L51:
            r6 = r8 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L64
            r6 = r31
            boolean r7 = r1.changed(r6)
            if (r7 == 0) goto L60
            r7 = 256(0x100, float:3.59E-43)
            goto L62
        L60:
            r7 = 128(0x80, float:1.8E-43)
        L62:
            r3 = r3 | r7
            goto L66
        L64:
            r6 = r31
        L66:
            r7 = r38 & 8
            if (r7 == 0) goto L6d
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L80
        L6d:
            r9 = r8 & 3072(0xc00, float:4.305E-42)
            if (r9 != 0) goto L80
            r9 = r32
            boolean r11 = r1.changed(r9)
            if (r11 == 0) goto L7c
            r11 = 2048(0x800, float:2.87E-42)
            goto L7e
        L7c:
            r11 = 1024(0x400, float:1.435E-42)
        L7e:
            r3 = r3 | r11
            goto L82
        L80:
            r9 = r32
        L82:
            r11 = r38 & 16
            if (r11 == 0) goto L89
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L9c
        L89:
            r12 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r12 != 0) goto L9c
            r12 = r34
            boolean r13 = r1.changed(r12)
            if (r13 == 0) goto L98
            r13 = 16384(0x4000, float:2.2959E-41)
            goto L9a
        L98:
            r13 = 8192(0x2000, float:1.148E-41)
        L9a:
            r3 = r3 | r13
            goto L9e
        L9c:
            r12 = r34
        L9e:
            r13 = r38 & 32
            r14 = 196608(0x30000, float:2.75506E-40)
            if (r13 == 0) goto La8
            r3 = r3 | r14
            r15 = r35
            goto Lba
        La8:
            r13 = r8 & r14
            r15 = r35
            if (r13 != 0) goto Lba
            boolean r13 = r1.changedInstance(r15)
            if (r13 == 0) goto Lb7
            r13 = 131072(0x20000, float:1.83671E-40)
            goto Lb9
        Lb7:
            r13 = 65536(0x10000, float:9.1835E-41)
        Lb9:
            r3 = r3 | r13
        Lba:
            r13 = 74899(0x12493, float:1.04956E-40)
            r13 = r13 & r3
            r14 = 74898(0x12492, float:1.04954E-40)
            if (r13 != r14) goto Ld1
            boolean r13 = r1.getSkipping()
            if (r13 != 0) goto Lca
            goto Ld1
        Lca:
            r1.skipToGroupEnd()
            r3 = r6
            r6 = r12
            goto L147
        Ld1:
            if (r5 == 0) goto Ld8
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r5 = (androidx.compose.ui.Modifier) r5
            r6 = r5
        Ld8:
            r5 = 0
            if (r7 == 0) goto Le8
            float r7 = (float) r5
            float r9 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r7)
            float r7 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r7)
            long r9 = androidx.compose.ui.unit.DpKt.m6320DpOffsetYgX7TsA(r9, r7)
        Le8:
            r27 = r9
            if (r11 == 0) goto L100
            androidx.compose.ui.window.PopupProperties r7 = new androidx.compose.ui.window.PopupProperties
            r21 = 14
            r22 = 0
            r17 = 1
            r18 = 0
            r19 = 0
            r20 = 0
            r16 = r7
            r16.<init>(r17, r18, r19, r20, r21, r22)
            goto L101
        L100:
            r7 = r12
        L101:
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L10d
            r9 = -1
            java.lang.String r10 = "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:158)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r3, r9, r10)
        L10d:
            r0 = 1
            androidx.compose.foundation.ScrollState r14 = androidx.compose.foundation.ScrollKt.rememberScrollState(r5, r1, r5, r0)
            r0 = r3 & 8190(0x1ffe, float:1.1477E-41)
            int r5 = r3 << 3
            r9 = 458752(0x70000, float:6.42848E-40)
            r5 = r5 & r9
            r24 = r0 | r5
            int r0 = r3 >> 12
            r25 = r0 & 112(0x70, float:1.57E-43)
            r26 = 1984(0x7c0, float:2.78E-42)
            r16 = 0
            r17 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r9 = r29
            r10 = r30
            r11 = r6
            r12 = r27
            r15 = r7
            r22 = r35
            r23 = r1
            m1443DropdownMenuIlH_yew(r9, r10, r11, r12, r14, r15, r16, r17, r19, r20, r21, r22, r23, r24, r25, r26)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L143
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L143:
            r3 = r6
            r6 = r7
            r9 = r27
        L147:
            androidx.compose.runtime.ScopeUpdateScope r11 = r1.endRestartGroup()
            if (r11 == 0) goto L163
            androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$4 r12 = new androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$4
            r0 = r12
            r1 = r29
            r2 = r30
            r4 = r9
            r7 = r35
            r8 = r37
            r9 = r38
            r0.<init>(r1, r2, r3, r4, r6, r7, r8, r9)
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
            r11.updateScope(r12)
        L163:
            return
    }

    /* renamed from: DropdownMenu-IlH_yew  reason: not valid java name */
    public static final void m1443DropdownMenuIlH_yew(boolean r39, kotlin.jvm.functions.Function0<kotlin.Unit> r40, androidx.compose.ui.Modifier r41, long r42, androidx.compose.foundation.ScrollState r44, androidx.compose.ui.window.PopupProperties r45, androidx.compose.ui.graphics.Shape r46, long r47, float r49, float r50, androidx.compose.foundation.BorderStroke r51, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r52, androidx.compose.runtime.Composer r53, int r54, int r55, int r56) {
            r15 = r54
            r14 = r56
            r0 = 1431928300(0x55597dec, float:1.4945928E13)
            r1 = r53
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(DropdownMenu)P(3,6,4,5:c#ui.unit.DpOffset,8,7,10,1:c#ui.graphics.Color,11:c#ui.unit.Dp,9:c#ui.unit.Dp)182@6555L21,185@6667L5,187@6715L14,55@2073L42,59@2260L51,60@2347L7,62@2403L251,72@2825L494,68@2664L655:AndroidMenu.android.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r14 & 1
            if (r2 == 0) goto L1c
            r2 = r15 | 6
            r5 = r2
            r2 = r39
            goto L30
        L1c:
            r2 = r15 & 6
            if (r2 != 0) goto L2d
            r2 = r39
            boolean r5 = r1.changed(r2)
            if (r5 == 0) goto L2a
            r5 = 4
            goto L2b
        L2a:
            r5 = 2
        L2b:
            r5 = r5 | r15
            goto L30
        L2d:
            r2 = r39
            r5 = r15
        L30:
            r6 = r14 & 2
            if (r6 == 0) goto L37
            r5 = r5 | 48
            goto L4a
        L37:
            r6 = r15 & 48
            if (r6 != 0) goto L4a
            r6 = r40
            boolean r9 = r1.changedInstance(r6)
            if (r9 == 0) goto L46
            r9 = 32
            goto L48
        L46:
            r9 = 16
        L48:
            r5 = r5 | r9
            goto L4c
        L4a:
            r6 = r40
        L4c:
            r9 = r14 & 4
            if (r9 == 0) goto L53
            r5 = r5 | 384(0x180, float:5.38E-43)
            goto L66
        L53:
            r10 = r15 & 384(0x180, float:5.38E-43)
            if (r10 != 0) goto L66
            r10 = r41
            boolean r11 = r1.changed(r10)
            if (r11 == 0) goto L62
            r11 = 256(0x100, float:3.59E-43)
            goto L64
        L62:
            r11 = 128(0x80, float:1.8E-43)
        L64:
            r5 = r5 | r11
            goto L68
        L66:
            r10 = r41
        L68:
            r11 = r14 & 8
            if (r11 == 0) goto L71
            r5 = r5 | 3072(0xc00, float:4.305E-42)
            r7 = r42
            goto L84
        L71:
            r13 = r15 & 3072(0xc00, float:4.305E-42)
            r7 = r42
            if (r13 != 0) goto L84
            boolean r16 = r1.changed(r7)
            if (r16 == 0) goto L80
            r16 = 2048(0x800, float:2.87E-42)
            goto L82
        L80:
            r16 = 1024(0x400, float:1.435E-42)
        L82:
            r5 = r5 | r16
        L84:
            r3 = r15 & 24576(0x6000, float:3.4438E-41)
            if (r3 != 0) goto L9e
            r3 = r14 & 16
            if (r3 != 0) goto L97
            r3 = r44
            boolean r17 = r1.changed(r3)
            if (r17 == 0) goto L99
            r17 = 16384(0x4000, float:2.2959E-41)
            goto L9b
        L97:
            r3 = r44
        L99:
            r17 = 8192(0x2000, float:1.148E-41)
        L9b:
            r5 = r5 | r17
            goto La0
        L9e:
            r3 = r44
        La0:
            r17 = r14 & 32
            r18 = 196608(0x30000, float:2.75506E-40)
            if (r17 == 0) goto Lab
            r5 = r5 | r18
            r13 = r45
            goto Lbe
        Lab:
            r18 = r15 & r18
            r13 = r45
            if (r18 != 0) goto Lbe
            boolean r19 = r1.changed(r13)
            if (r19 == 0) goto Lba
            r19 = 131072(0x20000, float:1.83671E-40)
            goto Lbc
        Lba:
            r19 = 65536(0x10000, float:9.1835E-41)
        Lbc:
            r5 = r5 | r19
        Lbe:
            r19 = 1572864(0x180000, float:2.204052E-39)
            r19 = r15 & r19
            if (r19 != 0) goto Ld8
            r19 = r14 & 64
            r12 = r46
            if (r19 != 0) goto Ld3
            boolean r20 = r1.changed(r12)
            if (r20 == 0) goto Ld3
            r20 = 1048576(0x100000, float:1.469368E-39)
            goto Ld5
        Ld3:
            r20 = 524288(0x80000, float:7.34684E-40)
        Ld5:
            r5 = r5 | r20
            goto Lda
        Ld8:
            r12 = r46
        Lda:
            r20 = 12582912(0xc00000, float:1.7632415E-38)
            r20 = r15 & r20
            if (r20 != 0) goto Lf3
            r4 = r14 & 128(0x80, float:1.8E-43)
            r2 = r47
            if (r4 != 0) goto Lef
            boolean r4 = r1.changed(r2)
            if (r4 == 0) goto Lef
            r4 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf1
        Lef:
            r4 = 4194304(0x400000, float:5.877472E-39)
        Lf1:
            r5 = r5 | r4
            goto Lf5
        Lf3:
            r2 = r47
        Lf5:
            r4 = r14 & 256(0x100, float:3.59E-43)
            r21 = 100663296(0x6000000, float:2.4074124E-35)
            if (r4 == 0) goto L100
            r5 = r5 | r21
            r0 = r49
            goto L113
        L100:
            r21 = r15 & r21
            r0 = r49
            if (r21 != 0) goto L113
            boolean r22 = r1.changed(r0)
            if (r22 == 0) goto L10f
            r22 = 67108864(0x4000000, float:1.5046328E-36)
            goto L111
        L10f:
            r22 = 33554432(0x2000000, float:9.403955E-38)
        L111:
            r5 = r5 | r22
        L113:
            r0 = r14 & 512(0x200, float:7.17E-43)
            r22 = 805306368(0x30000000, float:4.656613E-10)
            if (r0 == 0) goto L11e
            r5 = r5 | r22
            r2 = r50
            goto L130
        L11e:
            r22 = r15 & r22
            r2 = r50
            if (r22 != 0) goto L130
            boolean r3 = r1.changed(r2)
            if (r3 == 0) goto L12d
            r3 = 536870912(0x20000000, float:1.0842022E-19)
            goto L12f
        L12d:
            r3 = 268435456(0x10000000, float:2.524355E-29)
        L12f:
            r5 = r5 | r3
        L130:
            r3 = r14 & 1024(0x400, float:1.435E-42)
            if (r3 == 0) goto L139
            r16 = r55 | 6
            r2 = r51
            goto L14f
        L139:
            r22 = r55 & 6
            r2 = r51
            if (r22 != 0) goto L14d
            boolean r22 = r1.changed(r2)
            if (r22 == 0) goto L148
            r16 = 4
            goto L14a
        L148:
            r16 = 2
        L14a:
            r16 = r55 | r16
            goto L14f
        L14d:
            r16 = r55
        L14f:
            r2 = r14 & 2048(0x800, float:2.87E-42)
            if (r2 == 0) goto L156
            r16 = r16 | 48
            goto L16c
        L156:
            r2 = r55 & 48
            if (r2 != 0) goto L16a
            r2 = r52
            boolean r22 = r1.changedInstance(r2)
            if (r22 == 0) goto L165
            r18 = 32
            goto L167
        L165:
            r18 = 16
        L167:
            r16 = r16 | r18
            goto L16c
        L16a:
            r2 = r52
        L16c:
            r2 = r16
            r16 = 306783379(0x12492493, float:6.34695E-28)
            r6 = r5 & r16
            r7 = 306783378(0x12492492, float:6.3469493E-28)
            if (r6 != r7) goto L199
            r6 = r2 & 19
            r7 = 18
            if (r6 != r7) goto L199
            boolean r6 = r1.getSkipping()
            if (r6 != 0) goto L185
            goto L199
        L185:
            r1.skipToGroupEnd()
            r4 = r42
            r6 = r44
            r11 = r49
            r3 = r10
            r8 = r12
            r7 = r13
            r9 = r47
            r12 = r50
            r13 = r51
            goto L391
        L199:
            r1.startDefaults()
            r6 = r15 & 1
            r7 = -57345(0xffffffffffff1fff, float:NaN)
            r8 = 1
            if (r6 == 0) goto L1d4
            boolean r6 = r1.getDefaultsInvalid()
            if (r6 == 0) goto L1ab
            goto L1d4
        L1ab:
            r1.skipToGroupEnd()
            r0 = r14 & 16
            if (r0 == 0) goto L1b3
            r5 = r5 & r7
        L1b3:
            r0 = r14 & 64
            if (r0 == 0) goto L1bb
            r0 = -3670017(0xffffffffffc7ffff, float:NaN)
            r5 = r5 & r0
        L1bb:
            r0 = r14 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L1c3
            r0 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r5 = r5 & r0
        L1c3:
            r18 = r44
            r4 = r49
            r0 = r50
            r3 = r51
            r6 = r10
            r9 = r12
            r7 = r13
            r10 = r42
            r12 = r47
            goto L240
        L1d4:
            if (r9 == 0) goto L1db
            androidx.compose.ui.Modifier$Companion r6 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r6 = (androidx.compose.ui.Modifier) r6
            goto L1dc
        L1db:
            r6 = r10
        L1dc:
            r9 = 0
            if (r11 == 0) goto L1ed
            float r10 = (float) r9
            float r11 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r10)
            float r10 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r10)
            long r10 = androidx.compose.ui.unit.DpKt.m6320DpOffsetYgX7TsA(r11, r10)
            goto L1ef
        L1ed:
            r10 = r42
        L1ef:
            r16 = r14 & 16
            if (r16 == 0) goto L1f9
            androidx.compose.foundation.ScrollState r18 = androidx.compose.foundation.ScrollKt.rememberScrollState(r9, r1, r9, r8)
            r5 = r5 & r7
            goto L1fb
        L1f9:
            r18 = r44
        L1fb:
            if (r17 == 0) goto L200
            androidx.compose.ui.window.PopupProperties r7 = androidx.compose.material3.AndroidMenu_androidKt.DefaultMenuProperties
            goto L201
        L200:
            r7 = r13
        L201:
            r9 = r14 & 64
            r13 = 6
            if (r9 == 0) goto L211
            androidx.compose.material3.MenuDefaults r9 = androidx.compose.material3.MenuDefaults.INSTANCE
            androidx.compose.ui.graphics.Shape r9 = r9.getShape(r1, r13)
            r12 = -3670017(0xffffffffffc7ffff, float:NaN)
            r5 = r5 & r12
            goto L212
        L211:
            r9 = r12
        L212:
            r12 = r14 & 128(0x80, float:1.8E-43)
            if (r12 == 0) goto L222
            androidx.compose.material3.MenuDefaults r12 = androidx.compose.material3.MenuDefaults.INSTANCE
            long r12 = r12.getContainerColor(r1, r13)
            r17 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r5 = r5 & r17
            goto L224
        L222:
            r12 = r47
        L224:
            if (r4 == 0) goto L22d
            androidx.compose.material3.MenuDefaults r4 = androidx.compose.material3.MenuDefaults.INSTANCE
            float r4 = r4.m1908getTonalElevationD9Ej5fM()
            goto L22f
        L22d:
            r4 = r49
        L22f:
            if (r0 == 0) goto L238
            androidx.compose.material3.MenuDefaults r0 = androidx.compose.material3.MenuDefaults.INSTANCE
            float r0 = r0.m1907getShadowElevationD9Ej5fM()
            goto L23a
        L238:
            r0 = r50
        L23a:
            if (r3 == 0) goto L23e
            r3 = 0
            goto L240
        L23e:
            r3 = r51
        L240:
            r1.endDefaults()
            boolean r17 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r17 == 0) goto L251
            java.lang.String r8 = "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:54)"
            r14 = 1431928300(0x55597dec, float:1.4945928E13)
            androidx.compose.runtime.ComposerKt.traceEventStart(r14, r5, r2, r8)
        L251:
            r2 = 1468213501(0x578328fd, float:2.8842413E14)
            java.lang.String r8 = "CC(remember):AndroidMenu.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r2, r8)
            java.lang.Object r2 = r1.rememberedValue()
            androidx.compose.runtime.Composer$Companion r14 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r14 = r14.getEmpty()
            if (r2 != r14) goto L273
            androidx.compose.animation.core.MutableTransitionState r2 = new androidx.compose.animation.core.MutableTransitionState
            r14 = 0
            java.lang.Boolean r15 = java.lang.Boolean.valueOf(r14)
            r2.<init>(r15)
            r1.updateRememberedValue(r2)
            goto L274
        L273:
            r14 = 0
        L274:
            androidx.compose.animation.core.MutableTransitionState r2 = (androidx.compose.animation.core.MutableTransitionState) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            java.lang.Boolean r15 = java.lang.Boolean.valueOf(r39)
            r2.setTargetState(r15)
            java.lang.Object r15 = r2.getCurrentState()
            java.lang.Boolean r15 = (java.lang.Boolean) r15
            boolean r15 = r15.booleanValue()
            if (r15 != 0) goto L29f
            java.lang.Object r15 = r2.getTargetState()
            java.lang.Boolean r15 = (java.lang.Boolean) r15
            boolean r15 = r15.booleanValue()
            if (r15 == 0) goto L299
            goto L29f
        L299:
            r50 = r3
            r49 = r7
            goto L376
        L29f:
            r15 = 1468219494(0x57834066, float:2.8862522E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r15, r8)
            java.lang.Object r15 = r1.rememberedValue()
            androidx.compose.runtime.Composer$Companion r16 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r14 = r16.getEmpty()
            if (r15 != r14) goto L2c7
            androidx.compose.ui.graphics.TransformOrigin$Companion r14 = androidx.compose.ui.graphics.TransformOrigin.Companion
            long r14 = r14.m4231getCenterSzJe1aQ()
            androidx.compose.ui.graphics.TransformOrigin r14 = androidx.compose.ui.graphics.TransformOrigin.m4218boximpl(r14)
            r49 = r7
            r7 = 2
            r15 = 0
            androidx.compose.runtime.MutableState r15 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r14, r15, r7, r15)
            r1.updateRememberedValue(r15)
            goto L2c9
        L2c7:
            r49 = r7
        L2c9:
            r7 = r15
            androidx.compose.runtime.MutableState r7 = (androidx.compose.runtime.MutableState) r7
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.runtime.ProvidableCompositionLocal r14 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            androidx.compose.runtime.CompositionLocal r14 = (androidx.compose.runtime.CompositionLocal) r14
            r15 = 2023513938(0x789c5f52, float:2.5372864E34)
            r50 = r3
            java.lang.String r3 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r15, r3)
            java.lang.Object r3 = r1.consume(r14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.ui.unit.Density r3 = (androidx.compose.ui.unit.Density) r3
            r14 = 1468224270(0x5783530e, float:2.8878548E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r14, r8)
            r8 = r5 & 7168(0x1c00, float:1.0045E-41)
            r14 = 2048(0x800, float:2.87E-42)
            if (r8 != r14) goto L2f6
            r8 = 1
            goto L2f7
        L2f6:
            r8 = 0
        L2f7:
            boolean r14 = r1.changed(r3)
            r8 = r8 | r14
            java.lang.Object r14 = r1.rememberedValue()
            if (r8 != 0) goto L30a
            androidx.compose.runtime.Composer$Companion r8 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r8 = r8.getEmpty()
            if (r14 != r8) goto L32c
        L30a:
            androidx.compose.material3.internal.DropdownMenuPositionProvider r14 = new androidx.compose.material3.internal.DropdownMenuPositionProvider
            androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1 r8 = new androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
            r8.<init>(r7)
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            r15 = 4
            r16 = 0
            r19 = 0
            r41 = r14
            r42 = r10
            r44 = r3
            r45 = r19
            r46 = r8
            r47 = r15
            r48 = r16
            r41.<init>(r42, r44, r45, r46, r47, r48)
            r1.updateRememberedValue(r14)
        L32c:
            androidx.compose.material3.internal.DropdownMenuPositionProvider r14 = (androidx.compose.material3.internal.DropdownMenuPositionProvider) r14
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r3 = r14
            androidx.compose.ui.window.PopupPositionProvider r3 = (androidx.compose.ui.window.PopupPositionProvider) r3
            androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$1 r8 = new androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$1
            r22 = r8
            r23 = r6
            r24 = r2
            r25 = r7
            r26 = r18
            r27 = r9
            r28 = r12
            r30 = r4
            r31 = r0
            r32 = r50
            r33 = r52
            r22.<init>(r23, r24, r25, r26, r27, r28, r30, r31, r32, r33)
            r2 = 54
            r7 = 2126968933(0x7ec6f865, float:1.3223844E38)
            r14 = 1
            androidx.compose.runtime.internal.ComposableLambda r2 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r7, r14, r8, r1, r2)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r7 = r5 & 112(0x70, float:1.57E-43)
            r7 = r7 | 3072(0xc00, float:4.305E-42)
            int r5 = r5 >> 9
            r5 = r5 & 896(0x380, float:1.256E-42)
            r5 = r5 | r7
            r7 = 0
            r41 = r3
            r42 = r40
            r43 = r49
            r44 = r2
            r45 = r1
            r46 = r5
            r47 = r7
            androidx.compose.ui.window.AndroidPopup_androidKt.Popup(r41, r42, r43, r44, r45, r46, r47)
        L376:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L37f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L37f:
            r7 = r49
            r3 = r6
            r8 = r9
            r6 = r18
            r35 = r12
            r13 = r50
            r12 = r0
            r37 = r10
            r11 = r4
            r4 = r37
            r9 = r35
        L391:
            androidx.compose.runtime.ScopeUpdateScope r15 = r1.endRestartGroup()
            if (r15 == 0) goto L3b5
            androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$2 r18 = new androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$2
            r0 = r18
            r1 = r39
            r2 = r40
            r14 = r52
            r34 = r15
            r15 = r54
            r16 = r55
            r17 = r56
            r0.<init>(r1, r2, r3, r4, r6, r7, r8, r9, r11, r12, r13, r14, r15, r16, r17)
            r0 = r18
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r34
            r1.updateScope(r0)
        L3b5:
            return
    }

    public static final void DropdownMenuItem(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r23, kotlin.jvm.functions.Function0<kotlin.Unit> r24, androidx.compose.ui.Modifier r25, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r26, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r27, boolean r28, androidx.compose.material3.MenuItemColors r29, androidx.compose.foundation.layout.PaddingValues r30, androidx.compose.foundation.interaction.MutableInteractionSource r31, androidx.compose.runtime.Composer r32, int r33, int r34) {
            r10 = r33
            r11 = r34
            r0 = 1826340448(0x6cdbbe60, float:2.1252302E27)
            r1 = r32
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(DropdownMenuItem)P(7,6,5,4,8,2)194@8925L12,180@6505L319:AndroidMenu.android.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r11 & 1
            if (r2 == 0) goto L1c
            r2 = r10 | 6
            r3 = r2
            r2 = r23
            goto L30
        L1c:
            r2 = r10 & 6
            if (r2 != 0) goto L2d
            r2 = r23
            boolean r3 = r1.changedInstance(r2)
            if (r3 == 0) goto L2a
            r3 = 4
            goto L2b
        L2a:
            r3 = 2
        L2b:
            r3 = r3 | r10
            goto L30
        L2d:
            r2 = r23
            r3 = r10
        L30:
            r4 = r11 & 2
            if (r4 == 0) goto L37
            r3 = r3 | 48
            goto L4a
        L37:
            r4 = r10 & 48
            if (r4 != 0) goto L4a
            r4 = r24
            boolean r5 = r1.changedInstance(r4)
            if (r5 == 0) goto L46
            r5 = 32
            goto L48
        L46:
            r5 = 16
        L48:
            r3 = r3 | r5
            goto L4c
        L4a:
            r4 = r24
        L4c:
            r5 = r11 & 4
            if (r5 == 0) goto L53
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L66
        L53:
            r6 = r10 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L66
            r6 = r25
            boolean r7 = r1.changed(r6)
            if (r7 == 0) goto L62
            r7 = 256(0x100, float:3.59E-43)
            goto L64
        L62:
            r7 = 128(0x80, float:1.8E-43)
        L64:
            r3 = r3 | r7
            goto L68
        L66:
            r6 = r25
        L68:
            r7 = r11 & 8
            if (r7 == 0) goto L6f
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L82
        L6f:
            r8 = r10 & 3072(0xc00, float:4.305E-42)
            if (r8 != 0) goto L82
            r8 = r26
            boolean r9 = r1.changedInstance(r8)
            if (r9 == 0) goto L7e
            r9 = 2048(0x800, float:2.87E-42)
            goto L80
        L7e:
            r9 = 1024(0x400, float:1.435E-42)
        L80:
            r3 = r3 | r9
            goto L84
        L82:
            r8 = r26
        L84:
            r9 = r11 & 16
            if (r9 == 0) goto L8b
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L9e
        L8b:
            r12 = r10 & 24576(0x6000, float:3.4438E-41)
            if (r12 != 0) goto L9e
            r12 = r27
            boolean r13 = r1.changedInstance(r12)
            if (r13 == 0) goto L9a
            r13 = 16384(0x4000, float:2.2959E-41)
            goto L9c
        L9a:
            r13 = 8192(0x2000, float:1.148E-41)
        L9c:
            r3 = r3 | r13
            goto La0
        L9e:
            r12 = r27
        La0:
            r13 = r11 & 32
            r14 = 196608(0x30000, float:2.75506E-40)
            if (r13 == 0) goto La8
            r3 = r3 | r14
            goto Lba
        La8:
            r14 = r14 & r10
            if (r14 != 0) goto Lba
            r14 = r28
            boolean r15 = r1.changed(r14)
            if (r15 == 0) goto Lb6
            r15 = 131072(0x20000, float:1.83671E-40)
            goto Lb8
        Lb6:
            r15 = 65536(0x10000, float:9.1835E-41)
        Lb8:
            r3 = r3 | r15
            goto Lbc
        Lba:
            r14 = r28
        Lbc:
            r15 = 1572864(0x180000, float:2.204052E-39)
            r15 = r15 & r10
            if (r15 != 0) goto Ld7
            r15 = r11 & 64
            if (r15 != 0) goto Ld0
            r15 = r29
            boolean r16 = r1.changed(r15)
            if (r16 == 0) goto Ld2
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto Ld4
        Ld0:
            r15 = r29
        Ld2:
            r16 = 524288(0x80000, float:7.34684E-40)
        Ld4:
            r3 = r3 | r16
            goto Ld9
        Ld7:
            r15 = r29
        Ld9:
            r0 = r11 & 128(0x80, float:1.8E-43)
            r17 = 12582912(0xc00000, float:1.7632415E-38)
            if (r0 == 0) goto Le4
            r3 = r3 | r17
            r2 = r30
            goto Lf7
        Le4:
            r17 = r10 & r17
            r2 = r30
            if (r17 != 0) goto Lf7
            boolean r17 = r1.changed(r2)
            if (r17 == 0) goto Lf3
            r17 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf5
        Lf3:
            r17 = 4194304(0x400000, float:5.877472E-39)
        Lf5:
            r3 = r3 | r17
        Lf7:
            r2 = r11 & 256(0x100, float:3.59E-43)
            r17 = 100663296(0x6000000, float:2.4074124E-35)
            if (r2 == 0) goto L102
            r3 = r3 | r17
            r4 = r31
            goto L115
        L102:
            r17 = r10 & r17
            r4 = r31
            if (r17 != 0) goto L115
            boolean r17 = r1.changed(r4)
            if (r17 == 0) goto L111
            r17 = 67108864(0x4000000, float:1.5046328E-36)
            goto L113
        L111:
            r17 = 33554432(0x2000000, float:9.403955E-38)
        L113:
            r3 = r3 | r17
        L115:
            r17 = 38347923(0x2492493, float:1.4777644E-37)
            r4 = r3 & r17
            r6 = 38347922(0x2492492, float:1.4777643E-37)
            if (r4 != r6) goto L135
            boolean r4 = r1.getSkipping()
            if (r4 != 0) goto L126
            goto L135
        L126:
            r1.skipToGroupEnd()
            r3 = r25
            r9 = r31
            r4 = r8
            r5 = r12
            r6 = r14
            r7 = r15
            r8 = r30
            goto L1c9
        L135:
            r1.startDefaults()
            r4 = r10 & 1
            r6 = -3670017(0xffffffffffc7ffff, float:NaN)
            if (r4 == 0) goto L158
            boolean r4 = r1.getDefaultsInvalid()
            if (r4 == 0) goto L146
            goto L158
        L146:
            r1.skipToGroupEnd()
            r0 = r11 & 64
            if (r0 == 0) goto L14e
            r3 = r3 & r6
        L14e:
            r4 = r25
            r2 = r30
            r5 = r31
            r0 = r12
            r7 = r14
            r9 = r15
            goto L18d
        L158:
            if (r5 == 0) goto L15f
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            goto L161
        L15f:
            r4 = r25
        L161:
            r5 = 0
            if (r7 == 0) goto L165
            r8 = r5
        L165:
            if (r9 == 0) goto L168
            r12 = r5
        L168:
            if (r13 == 0) goto L16c
            r7 = 1
            goto L16d
        L16c:
            r7 = r14
        L16d:
            r9 = r11 & 64
            if (r9 == 0) goto L17a
            androidx.compose.material3.MenuDefaults r9 = androidx.compose.material3.MenuDefaults.INSTANCE
            r13 = 6
            androidx.compose.material3.MenuItemColors r9 = r9.itemColors(r1, r13)
            r3 = r3 & r6
            goto L17b
        L17a:
            r9 = r15
        L17b:
            if (r0 == 0) goto L184
            androidx.compose.material3.MenuDefaults r0 = androidx.compose.material3.MenuDefaults.INSTANCE
            androidx.compose.foundation.layout.PaddingValues r0 = r0.getDropdownMenuItemContentPadding()
            goto L186
        L184:
            r0 = r30
        L186:
            if (r2 == 0) goto L189
            goto L18b
        L189:
            r5 = r31
        L18b:
            r2 = r0
            r0 = r12
        L18d:
            r1.endDefaults()
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L19f
            r6 = -1
            java.lang.String r12 = "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)"
            r13 = 1826340448(0x6cdbbe60, float:2.1252302E27)
            androidx.compose.runtime.ComposerKt.traceEventStart(r13, r3, r6, r12)
        L19f:
            r6 = 268435454(0xffffffe, float:2.5243546E-29)
            r22 = r3 & r6
            r12 = r23
            r13 = r24
            r14 = r4
            r15 = r8
            r16 = r0
            r17 = r7
            r18 = r9
            r19 = r2
            r20 = r5
            r21 = r1
            androidx.compose.material3.MenuKt.DropdownMenuItemContent(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L1c2
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1c2:
            r3 = r4
            r6 = r7
            r4 = r8
            r7 = r9
            r8 = r2
            r9 = r5
            r5 = r0
        L1c9:
            androidx.compose.runtime.ScopeUpdateScope r12 = r1.endRestartGroup()
            if (r12 == 0) goto L1e2
            androidx.compose.material3.AndroidMenu_androidKt$DropdownMenuItem$1 r13 = new androidx.compose.material3.AndroidMenu_androidKt$DropdownMenuItem$1
            r0 = r13
            r1 = r23
            r2 = r24
            r10 = r33
            r11 = r34
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            r12.updateScope(r13)
        L1e2:
            return
    }

    public static final androidx.compose.ui.window.PopupProperties getDefaultMenuProperties() {
            androidx.compose.ui.window.PopupProperties r0 = androidx.compose.material3.AndroidMenu_androidKt.DefaultMenuProperties
            return r0
    }
}
