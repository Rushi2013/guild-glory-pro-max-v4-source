package androidx.compose.material3;
/* compiled from: ExposedDropdownMenu.android.kt */
@kotlin.Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B\u0007\b\u0004¢\u0006\u0002\u0010\u0002JU\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u001c\u0010\u0011\u001a\u0018\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\b0\u0012¢\u0006\u0002\b\u0014¢\u0006\u0002\b\u0015H\u0007¢\u0006\u0002\u0010\u0016J\u0098\u0001\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0017\u001a\u00020\n2\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\u001c\u0010\u0011\u001a\u0018\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\b0\u0012¢\u0006\u0002\b\u0014¢\u0006\u0002\b\u0015H\u0007ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J¢\u0001\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010#\u001a\u00020\n2\b\b\u0002\u0010\u0017\u001a\u00020\n2\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\u001c\u0010\u0011\u001a\u0018\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\b0\u0012¢\u0006\u0002\b\u0014¢\u0006\u0002\b\u0015H\u0007ø\u0001\u0000¢\u0006\u0004\b$\u0010%J\u0016\u0010&\u001a\u00020\u000e*\u00020\u000e2\b\b\u0002\u0010\u0017\u001a\u00020\nH&J\f\u0010'\u001a\u00020\u000e*\u00020\u000eH\u0007J(\u0010'\u001a\u00020\u000e*\u00020\u000e2\u0006\u0010(\u001a\u00020\u00042\b\b\u0002\u0010)\u001a\u00020\nH&ø\u0001\u0000¢\u0006\u0004\b*\u0010+R\u0018\u0010\u0003\u001a\u00020\u0004X \u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0001,\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006-"}, d2 = {"Landroidx/compose/material3/ExposedDropdownMenuBoxScope;", "", "()V", "anchorType", "Landroidx/compose/material3/MenuAnchorType;", "getAnchorType-Mg6Rgbw$material3_release", "()Ljava/lang/String;", "ExposedDropdownMenu", "", "expanded", "", "onDismissRequest", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "scrollState", "Landroidx/compose/foundation/ScrollState;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/ScrollState;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "matchTextFieldWidth", "shape", "Landroidx/compose/ui/graphics/Shape;", "containerColor", "Landroidx/compose/ui/graphics/Color;", "tonalElevation", "Landroidx/compose/ui/unit/Dp;", "shadowElevation", "border", "Landroidx/compose/foundation/BorderStroke;", "ExposedDropdownMenu-vNxi1II", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/ScrollState;ZLandroidx/compose/ui/graphics/Shape;JFFLandroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "focusable", "ExposedDropdownMenu-kbRbctU", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/ScrollState;ZZLandroidx/compose/ui/graphics/Shape;JFFLandroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "exposedDropdownSize", "menuAnchor", "type", "enabled", "menuAnchor-fsE2BvY", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Z)Landroidx/compose/ui/Modifier;", "Landroidx/compose/material3/ExposedDropdownMenuBoxScopeImpl;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class ExposedDropdownMenuBoxScope {
    public static final int $stable = 0;

    static {
            return
    }

    private ExposedDropdownMenuBoxScope() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ ExposedDropdownMenuBoxScope(kotlin.jvm.internal.DefaultConstructorMarker r1) {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ androidx.compose.ui.Modifier exposedDropdownSize$default(androidx.compose.material3.ExposedDropdownMenuBoxScope r0, androidx.compose.ui.Modifier r1, boolean r2, int r3, java.lang.Object r4) {
            if (r4 != 0) goto Lc
            r4 = 1
            r3 = r3 & r4
            if (r3 == 0) goto L7
            r2 = r4
        L7:
            androidx.compose.ui.Modifier r0 = r0.exposedDropdownSize(r1, r2)
            return r0
        Lc:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: exposedDropdownSize"
            r0.<init>(r1)
            throw r0
    }

    /* renamed from: menuAnchor-fsE2BvY$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.Modifier m1759menuAnchorfsE2BvY$default(androidx.compose.material3.ExposedDropdownMenuBoxScope r0, androidx.compose.ui.Modifier r1, java.lang.String r2, boolean r3, int r4, java.lang.Object r5) {
            if (r5 != 0) goto Lc
            r4 = r4 & 2
            if (r4 == 0) goto L7
            r3 = 1
        L7:
            androidx.compose.ui.Modifier r0 = r0.mo1763menuAnchorfsE2BvY(r1, r2, r3)
            return r0
        Lc:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: menuAnchor-fsE2BvY"
            r0.<init>(r1)
            throw r0
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use overload with customization options parameters.")
    public final /* synthetic */ void ExposedDropdownMenu(boolean r26, kotlin.jvm.functions.Function0 r27, androidx.compose.ui.Modifier r28, androidx.compose.foundation.ScrollState r29, kotlin.jvm.functions.Function3 r30, androidx.compose.runtime.Composer r31, int r32, int r33) {
            r25 = this;
            r7 = r32
            r0 = 1729549851(0x6716d61b, float:7.123045E23)
            r1 = r31
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(ExposedDropdownMenu)P(1,3,2,4)449@20337L21,458@20677L5,459@20726L14,452@20429L498:ExposedDropdownMenu.android.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r33 & 1
            if (r2 == 0) goto L1a
            r2 = r7 | 6
            r3 = r2
            r2 = r26
            goto L2e
        L1a:
            r2 = r7 & 6
            if (r2 != 0) goto L2b
            r2 = r26
            boolean r3 = r1.changed(r2)
            if (r3 == 0) goto L28
            r3 = 4
            goto L29
        L28:
            r3 = 2
        L29:
            r3 = r3 | r7
            goto L2e
        L2b:
            r2 = r26
            r3 = r7
        L2e:
            r4 = r33 & 2
            if (r4 == 0) goto L35
            r3 = r3 | 48
            goto L48
        L35:
            r4 = r7 & 48
            if (r4 != 0) goto L48
            r4 = r27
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
            r4 = r27
        L4a:
            r5 = r33 & 4
            if (r5 == 0) goto L51
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L64
        L51:
            r6 = r7 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L64
            r6 = r28
            boolean r8 = r1.changed(r6)
            if (r8 == 0) goto L60
            r8 = 256(0x100, float:3.59E-43)
            goto L62
        L60:
            r8 = 128(0x80, float:1.8E-43)
        L62:
            r3 = r3 | r8
            goto L66
        L64:
            r6 = r28
        L66:
            r8 = r7 & 3072(0xc00, float:4.305E-42)
            if (r8 != 0) goto L7f
            r8 = r33 & 8
            if (r8 != 0) goto L79
            r8 = r29
            boolean r9 = r1.changed(r8)
            if (r9 == 0) goto L7b
            r9 = 2048(0x800, float:2.87E-42)
            goto L7d
        L79:
            r8 = r29
        L7b:
            r9 = 1024(0x400, float:1.435E-42)
        L7d:
            r3 = r3 | r9
            goto L81
        L7f:
            r8 = r29
        L81:
            r9 = r33 & 16
            if (r9 == 0) goto L8a
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            r12 = r30
            goto L9c
        L8a:
            r9 = r7 & 24576(0x6000, float:3.4438E-41)
            r12 = r30
            if (r9 != 0) goto L9c
            boolean r9 = r1.changedInstance(r12)
            if (r9 == 0) goto L99
            r9 = 16384(0x4000, float:2.2959E-41)
            goto L9b
        L99:
            r9 = 8192(0x2000, float:1.148E-41)
        L9b:
            r3 = r3 | r9
        L9c:
            r9 = r33 & 32
            r10 = 196608(0x30000, float:2.75506E-40)
            if (r9 == 0) goto La6
            r3 = r3 | r10
            r11 = r25
            goto Lb8
        La6:
            r9 = r7 & r10
            r11 = r25
            if (r9 != 0) goto Lb8
            boolean r9 = r1.changed(r11)
            if (r9 == 0) goto Lb5
            r9 = 131072(0x20000, float:1.83671E-40)
            goto Lb7
        Lb5:
            r9 = 65536(0x10000, float:9.1835E-41)
        Lb7:
            r3 = r3 | r9
        Lb8:
            r9 = 74899(0x12493, float:1.04956E-40)
            r9 = r9 & r3
            r10 = 74898(0x12492, float:1.04954E-40)
            if (r9 != r10) goto Lce
            boolean r9 = r1.getSkipping()
            if (r9 != 0) goto Lc8
            goto Lce
        Lc8:
            r1.skipToGroupEnd()
            r5 = r6
            goto L157
        Lce:
            r1.startDefaults()
            r9 = r7 & 1
            if (r9 == 0) goto Le7
            boolean r9 = r1.getDefaultsInvalid()
            if (r9 == 0) goto Ldc
            goto Le7
        Ldc:
            r1.skipToGroupEnd()
            r5 = r33 & 8
            if (r5 == 0) goto Le5
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
        Le5:
            r5 = r6
            goto Lfc
        Le7:
            if (r5 == 0) goto Lee
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r5 = (androidx.compose.ui.Modifier) r5
            goto Lef
        Lee:
            r5 = r6
        Lef:
            r6 = r33 & 8
            if (r6 == 0) goto Lfc
            r6 = 0
            r8 = 1
            androidx.compose.foundation.ScrollState r6 = androidx.compose.foundation.ScrollKt.rememberScrollState(r6, r1, r6, r8)
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
            goto Lfd
        Lfc:
            r6 = r8
        Lfd:
            r1.endDefaults()
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L10c
            r8 = -1
            java.lang.String r9 = "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:452)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r3, r8, r9)
        L10c:
            androidx.compose.material3.MenuDefaults r0 = androidx.compose.material3.MenuDefaults.INSTANCE
            r8 = 6
            androidx.compose.ui.graphics.Shape r14 = r0.getShape(r1, r8)
            androidx.compose.material3.MenuDefaults r0 = androidx.compose.material3.MenuDefaults.INSTANCE
            long r15 = r0.getContainerColor(r1, r8)
            androidx.compose.material3.MenuDefaults r0 = androidx.compose.material3.MenuDefaults.INSTANCE
            float r17 = r0.m1908getTonalElevationD9Ej5fM()
            androidx.compose.material3.MenuDefaults r0 = androidx.compose.material3.MenuDefaults.INSTANCE
            float r18 = r0.m1907getShadowElevationD9Ej5fM()
            r0 = r3 & 14
            r8 = 918577152(0x36c06000, float:5.7332218E-6)
            r0 = r0 | r8
            r8 = r3 & 112(0x70, float:1.57E-43)
            r0 = r0 | r8
            r8 = r3 & 896(0x380, float:1.256E-42)
            r0 = r0 | r8
            r8 = r3 & 7168(0x1c00, float:1.0045E-41)
            r22 = r0 | r8
            int r0 = r3 >> 12
            r23 = r0 & 126(0x7e, float:1.77E-43)
            r24 = 0
            r13 = 1
            r19 = 0
            r8 = r25
            r9 = r26
            r10 = r27
            r11 = r5
            r12 = r6
            r20 = r30
            r21 = r1
            r8.m1761ExposedDropdownMenuvNxi1II(r9, r10, r11, r12, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L156
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L156:
            r8 = r6
        L157:
            androidx.compose.runtime.ScopeUpdateScope r9 = r1.endRestartGroup()
            if (r9 == 0) goto L176
            androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$5 r10 = new androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$5
            r0 = r10
            r1 = r25
            r2 = r26
            r3 = r27
            r4 = r5
            r5 = r8
            r6 = r30
            r7 = r32
            r8 = r33
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            r9.updateScope(r10)
        L176:
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "The `focusable` parameter is unused. Pass the proper MenuAnchorType to Modifier.menuAnchor instead, which will handle focusability automatically.")
    /* renamed from: ExposedDropdownMenu-kbRbctU  reason: not valid java name */
    public final void m1760ExposedDropdownMenukbRbctU(boolean r35, kotlin.jvm.functions.Function0<kotlin.Unit> r36, androidx.compose.ui.Modifier r37, androidx.compose.foundation.ScrollState r38, boolean r39, boolean r40, androidx.compose.ui.graphics.Shape r41, long r42, float r44, float r45, androidx.compose.foundation.BorderStroke r46, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r47, androidx.compose.runtime.Composer r48, int r49, int r50, int r51) {
            r34 = this;
            r15 = r49
            r14 = r50
            r13 = r51
            r0 = 366140493(0x15d2dc4d, float:8.51659E-26)
            r1 = r48
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(ExposedDropdownMenu)P(3,7,6,8,4,5,10,1:c#ui.graphics.Color,11:c#ui.unit.Dp,9:c#ui.unit.Dp)414@19050L21,417@19189L5,418@19241L14,424@19482L463:ExposedDropdownMenu.android.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r13 & 1
            if (r2 == 0) goto L1e
            r2 = r15 | 6
            r5 = r2
            r2 = r35
            goto L32
        L1e:
            r2 = r15 & 6
            if (r2 != 0) goto L2f
            r2 = r35
            boolean r5 = r1.changed(r2)
            if (r5 == 0) goto L2c
            r5 = 4
            goto L2d
        L2c:
            r5 = 2
        L2d:
            r5 = r5 | r15
            goto L32
        L2f:
            r2 = r35
            r5 = r15
        L32:
            r6 = r13 & 2
            if (r6 == 0) goto L39
            r5 = r5 | 48
            goto L4c
        L39:
            r6 = r15 & 48
            if (r6 != 0) goto L4c
            r6 = r36
            boolean r9 = r1.changedInstance(r6)
            if (r9 == 0) goto L48
            r9 = 32
            goto L4a
        L48:
            r9 = 16
        L4a:
            r5 = r5 | r9
            goto L4e
        L4c:
            r6 = r36
        L4e:
            r9 = r13 & 4
            if (r9 == 0) goto L55
            r5 = r5 | 384(0x180, float:5.38E-43)
            goto L69
        L55:
            r12 = r15 & 384(0x180, float:5.38E-43)
            if (r12 != 0) goto L69
            r12 = r37
            boolean r16 = r1.changed(r12)
            if (r16 == 0) goto L64
            r16 = 256(0x100, float:3.59E-43)
            goto L66
        L64:
            r16 = 128(0x80, float:1.8E-43)
        L66:
            r5 = r5 | r16
            goto L6b
        L69:
            r12 = r37
        L6b:
            r3 = r15 & 3072(0xc00, float:4.305E-42)
            if (r3 != 0) goto L85
            r3 = r13 & 8
            if (r3 != 0) goto L7e
            r3 = r38
            boolean r16 = r1.changed(r3)
            if (r16 == 0) goto L80
            r16 = 2048(0x800, float:2.87E-42)
            goto L82
        L7e:
            r3 = r38
        L80:
            r16 = 1024(0x400, float:1.435E-42)
        L82:
            r5 = r5 | r16
            goto L87
        L85:
            r3 = r38
        L87:
            r16 = r13 & 32
            r17 = 196608(0x30000, float:2.75506E-40)
            if (r16 == 0) goto L92
            r5 = r5 | r17
            r4 = r40
            goto La5
        L92:
            r17 = r15 & r17
            r4 = r40
            if (r17 != 0) goto La5
            boolean r18 = r1.changed(r4)
            if (r18 == 0) goto La1
            r18 = 131072(0x20000, float:1.83671E-40)
            goto La3
        La1:
            r18 = 65536(0x10000, float:9.1835E-41)
        La3:
            r5 = r5 | r18
        La5:
            r18 = 1572864(0x180000, float:2.204052E-39)
            r18 = r15 & r18
            if (r18 != 0) goto Lbf
            r18 = r13 & 64
            r7 = r41
            if (r18 != 0) goto Lba
            boolean r19 = r1.changed(r7)
            if (r19 == 0) goto Lba
            r19 = 1048576(0x100000, float:1.469368E-39)
            goto Lbc
        Lba:
            r19 = 524288(0x80000, float:7.34684E-40)
        Lbc:
            r5 = r5 | r19
            goto Lc1
        Lbf:
            r7 = r41
        Lc1:
            r19 = 12582912(0xc00000, float:1.7632415E-38)
            r19 = r15 & r19
            if (r19 != 0) goto Ldb
            r8 = r13 & 128(0x80, float:1.8E-43)
            r10 = r42
            if (r8 != 0) goto Ld6
            boolean r21 = r1.changed(r10)
            if (r21 == 0) goto Ld6
            r21 = 8388608(0x800000, float:1.1754944E-38)
            goto Ld8
        Ld6:
            r21 = 4194304(0x400000, float:5.877472E-39)
        Ld8:
            r5 = r5 | r21
            goto Ldd
        Ldb:
            r10 = r42
        Ldd:
            r8 = r13 & 256(0x100, float:3.59E-43)
            r22 = 100663296(0x6000000, float:2.4074124E-35)
            if (r8 == 0) goto Le8
            r5 = r5 | r22
            r0 = r44
            goto Lfb
        Le8:
            r22 = r15 & r22
            r0 = r44
            if (r22 != 0) goto Lfb
            boolean r23 = r1.changed(r0)
            if (r23 == 0) goto Lf7
            r23 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lf9
        Lf7:
            r23 = 33554432(0x2000000, float:9.403955E-38)
        Lf9:
            r5 = r5 | r23
        Lfb:
            r0 = r13 & 512(0x200, float:7.17E-43)
            r23 = 805306368(0x30000000, float:4.656613E-10)
            if (r0 == 0) goto L106
            r5 = r5 | r23
            r2 = r45
            goto L119
        L106:
            r23 = r15 & r23
            r2 = r45
            if (r23 != 0) goto L119
            boolean r23 = r1.changed(r2)
            if (r23 == 0) goto L115
            r23 = 536870912(0x20000000, float:1.0842022E-19)
            goto L117
        L115:
            r23 = 268435456(0x10000000, float:2.524355E-29)
        L117:
            r5 = r5 | r23
        L119:
            r2 = r13 & 1024(0x400, float:1.435E-42)
            if (r2 == 0) goto L122
            r17 = r14 | 6
            r3 = r46
            goto L138
        L122:
            r23 = r14 & 6
            r3 = r46
            if (r23 != 0) goto L136
            boolean r23 = r1.changed(r3)
            if (r23 == 0) goto L131
            r17 = 4
            goto L133
        L131:
            r17 = 2
        L133:
            r17 = r14 | r17
            goto L138
        L136:
            r17 = r14
        L138:
            r3 = r13 & 2048(0x800, float:2.87E-42)
            if (r3 == 0) goto L13f
            r17 = r17 | 48
            goto L155
        L13f:
            r3 = r14 & 48
            if (r3 != 0) goto L153
            r3 = r47
            boolean r23 = r1.changedInstance(r3)
            if (r23 == 0) goto L14e
            r18 = 32
            goto L150
        L14e:
            r18 = 16
        L150:
            r17 = r17 | r18
            goto L155
        L153:
            r3 = r47
        L155:
            r3 = r17
            r4 = r13 & 4096(0x1000, float:5.74E-42)
            if (r4 == 0) goto L15e
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L172
        L15e:
            r4 = r14 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L172
            r4 = r34
            boolean r17 = r1.changed(r4)
            if (r17 == 0) goto L16d
            r20 = 256(0x100, float:3.59E-43)
            goto L16f
        L16d:
            r20 = 128(0x80, float:1.8E-43)
        L16f:
            r3 = r3 | r20
            goto L174
        L172:
            r4 = r34
        L174:
            r17 = 306775187(0x12490493, float:6.3430055E-28)
            r4 = r5 & r17
            r6 = 306775186(0x12490492, float:6.343005E-28)
            if (r4 != r6) goto L19f
            r4 = r3 & 147(0x93, float:2.06E-43)
            r6 = 146(0x92, float:2.05E-43)
            if (r4 != r6) goto L19f
            boolean r4 = r1.getSkipping()
            if (r4 != 0) goto L18b
            goto L19f
        L18b:
            r1.skipToGroupEnd()
            r5 = r38
            r6 = r39
            r13 = r46
            r8 = r7
            r9 = r10
            r4 = r12
            r7 = r40
            r11 = r44
            r12 = r45
            goto L2a4
        L19f:
            r1.startDefaults()
            r4 = r15 & 1
            r6 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r17 = -3670017(0xffffffffffc7ffff, float:NaN)
            if (r4 == 0) goto L1d7
            boolean r4 = r1.getDefaultsInvalid()
            if (r4 == 0) goto L1b3
            goto L1d7
        L1b3:
            r1.skipToGroupEnd()
            r0 = r13 & 8
            if (r0 == 0) goto L1bc
            r5 = r5 & (-7169(0xffffffffffffe3ff, float:NaN))
        L1bc:
            r0 = r13 & 64
            if (r0 == 0) goto L1c2
            r5 = r5 & r17
        L1c2:
            r0 = r13 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L1c7
            r5 = r5 & r6
        L1c7:
            r9 = r38
            r0 = r39
            r6 = r44
            r2 = r45
            r8 = r5
            r4 = r12
            r12 = r40
        L1d3:
            r5 = r46
            goto L23c
        L1d7:
            if (r9 == 0) goto L1de
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            goto L1df
        L1de:
            r4 = r12
        L1df:
            r9 = r13 & 8
            r12 = 1
            if (r9 == 0) goto L1ec
            r9 = 0
            androidx.compose.foundation.ScrollState r9 = androidx.compose.foundation.ScrollKt.rememberScrollState(r9, r1, r9, r12)
            r5 = r5 & (-7169(0xffffffffffffe3ff, float:NaN))
            goto L1ee
        L1ec:
            r9 = r38
        L1ee:
            r18 = r13 & 16
            if (r18 == 0) goto L1f5
            r18 = r12
            goto L1f7
        L1f5:
            r18 = r39
        L1f7:
            if (r16 == 0) goto L1fa
            goto L1fc
        L1fa:
            r12 = r40
        L1fc:
            r16 = r13 & 64
            r6 = 6
            if (r16 == 0) goto L209
            androidx.compose.material3.MenuDefaults r7 = androidx.compose.material3.MenuDefaults.INSTANCE
            androidx.compose.ui.graphics.Shape r7 = r7.getShape(r1, r6)
            r5 = r5 & r17
        L209:
            r6 = r13 & 128(0x80, float:1.8E-43)
            if (r6 == 0) goto L218
            androidx.compose.material3.MenuDefaults r6 = androidx.compose.material3.MenuDefaults.INSTANCE
            r10 = 6
            long r10 = r6.getContainerColor(r1, r10)
            r6 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r5 = r5 & r6
        L218:
            if (r8 == 0) goto L221
            androidx.compose.material3.MenuDefaults r6 = androidx.compose.material3.MenuDefaults.INSTANCE
            float r6 = r6.m1908getTonalElevationD9Ej5fM()
            goto L223
        L221:
            r6 = r44
        L223:
            if (r0 == 0) goto L22c
            androidx.compose.material3.MenuDefaults r0 = androidx.compose.material3.MenuDefaults.INSTANCE
            float r0 = r0.m1907getShadowElevationD9Ej5fM()
            goto L22e
        L22c:
            r0 = r45
        L22e:
            if (r2 == 0) goto L237
            r2 = 0
            r8 = r5
            r5 = r2
            r2 = r0
            r0 = r18
            goto L23c
        L237:
            r2 = r0
            r8 = r5
            r0 = r18
            goto L1d3
        L23c:
            r1.endDefaults()
            boolean r16 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            r37 = r0
            if (r16 == 0) goto L24f
            java.lang.String r0 = "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:424)"
            r13 = 366140493(0x15d2dc4d, float:8.51659E-26)
            androidx.compose.runtime.ComposerKt.traceEventStart(r13, r8, r3, r0)
        L24f:
            r0 = r8 & 8190(0x1ffe, float:1.1477E-41)
            int r8 = r8 >> 3
            r13 = 57344(0xe000, float:8.0356E-41)
            r13 = r13 & r8
            r0 = r0 | r13
            r13 = 458752(0x70000, float:6.42848E-40)
            r13 = r13 & r8
            r0 = r0 | r13
            r13 = 3670016(0x380000, float:5.142788E-39)
            r13 = r13 & r8
            r0 = r0 | r13
            r13 = 29360128(0x1c00000, float:7.052966E-38)
            r13 = r13 & r8
            r0 = r0 | r13
            r13 = 234881024(0xe000000, float:1.5777218E-30)
            r8 = r8 & r13
            r0 = r0 | r8
            int r8 = r3 << 27
            r13 = 1879048192(0x70000000, float:1.5845633E29)
            r8 = r8 & r13
            r30 = r0 | r8
            int r0 = r3 >> 3
            r31 = r0 & 126(0x7e, float:1.77E-43)
            r32 = 0
            r16 = r34
            r17 = r35
            r18 = r36
            r19 = r4
            r20 = r9
            r21 = r12
            r22 = r7
            r23 = r10
            r25 = r6
            r26 = r2
            r27 = r5
            r28 = r47
            r29 = r1
            r16.m1761ExposedDropdownMenuvNxi1II(r17, r18, r19, r20, r21, r22, r23, r25, r26, r27, r28, r29, r30, r31, r32)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L29b
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L29b:
            r13 = r5
            r8 = r7
            r5 = r9
            r9 = r10
            r7 = r12
            r12 = r2
            r11 = r6
            r6 = r37
        L2a4:
            androidx.compose.runtime.ScopeUpdateScope r3 = r1.endRestartGroup()
            if (r3 == 0) goto L2ca
            androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$4 r18 = new androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$4
            r0 = r18
            r1 = r34
            r2 = r35
            r33 = r3
            r3 = r36
            r14 = r47
            r15 = r49
            r16 = r50
            r17 = r51
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r11, r12, r13, r14, r15, r16, r17)
            r0 = r18
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r33
            r1.updateScope(r0)
        L2ca:
            return
    }

    /* renamed from: ExposedDropdownMenu-vNxi1II  reason: not valid java name */
    public final void m1761ExposedDropdownMenuvNxi1II(boolean r39, kotlin.jvm.functions.Function0<kotlin.Unit> r40, androidx.compose.ui.Modifier r41, androidx.compose.foundation.ScrollState r42, boolean r43, androidx.compose.ui.graphics.Shape r44, long r45, float r47, float r48, androidx.compose.foundation.BorderStroke r49, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r50, androidx.compose.runtime.Composer r51, int r52, int r53, int r54) {
            r38 = this;
            r2 = r39
            r14 = r52
            r15 = r54
            r0 = 720925481(0x2af87329, float:4.4133558E-13)
            r1 = r51
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r3 = "C(ExposedDropdownMenu)P(3,6,5,7,4,9,1:c#ui.graphics.Color,10:c#ui.unit.Dp,8:c#ui.unit.Dp)336@15550L21,338@15654L5,339@15706L14,347@16155L53,348@16238L7,349@16281L7,350@16332L10,357@16596L42,361@16795L51,363@16903L486,377@17583L27,378@17626L587,374@17403L810:ExposedDropdownMenu.android.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r3)
            r3 = r15 & 1
            if (r3 == 0) goto L1b
            r3 = r14 | 6
            goto L2b
        L1b:
            r3 = r14 & 6
            if (r3 != 0) goto L2a
            boolean r3 = r1.changed(r2)
            if (r3 == 0) goto L27
            r3 = 4
            goto L28
        L27:
            r3 = 2
        L28:
            r3 = r3 | r14
            goto L2b
        L2a:
            r3 = r14
        L2b:
            r6 = r15 & 2
            if (r6 == 0) goto L32
            r3 = r3 | 48
            goto L45
        L32:
            r6 = r14 & 48
            if (r6 != 0) goto L45
            r6 = r40
            boolean r9 = r1.changedInstance(r6)
            if (r9 == 0) goto L41
            r9 = 32
            goto L43
        L41:
            r9 = 16
        L43:
            r3 = r3 | r9
            goto L47
        L45:
            r6 = r40
        L47:
            r9 = r15 & 4
            if (r9 == 0) goto L4e
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L61
        L4e:
            r10 = r14 & 384(0x180, float:5.38E-43)
            if (r10 != 0) goto L61
            r10 = r41
            boolean r11 = r1.changed(r10)
            if (r11 == 0) goto L5d
            r11 = 256(0x100, float:3.59E-43)
            goto L5f
        L5d:
            r11 = 128(0x80, float:1.8E-43)
        L5f:
            r3 = r3 | r11
            goto L63
        L61:
            r10 = r41
        L63:
            r11 = r14 & 3072(0xc00, float:4.305E-42)
            if (r11 != 0) goto L7c
            r11 = r15 & 8
            if (r11 != 0) goto L76
            r11 = r42
            boolean r12 = r1.changed(r11)
            if (r12 == 0) goto L78
            r12 = 2048(0x800, float:2.87E-42)
            goto L7a
        L76:
            r11 = r42
        L78:
            r12 = 1024(0x400, float:1.435E-42)
        L7a:
            r3 = r3 | r12
            goto L7e
        L7c:
            r11 = r42
        L7e:
            r12 = r15 & 16
            if (r12 == 0) goto L85
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L99
        L85:
            r13 = r14 & 24576(0x6000, float:3.4438E-41)
            if (r13 != 0) goto L99
            r13 = r43
            boolean r16 = r1.changed(r13)
            if (r16 == 0) goto L94
            r16 = 16384(0x4000, float:2.2959E-41)
            goto L96
        L94:
            r16 = 8192(0x2000, float:1.148E-41)
        L96:
            r3 = r3 | r16
            goto L9b
        L99:
            r13 = r43
        L9b:
            r16 = 196608(0x30000, float:2.75506E-40)
            r16 = r14 & r16
            if (r16 != 0) goto Lb5
            r16 = r15 & 32
            r4 = r44
            if (r16 != 0) goto Lb0
            boolean r16 = r1.changed(r4)
            if (r16 == 0) goto Lb0
            r16 = 131072(0x20000, float:1.83671E-40)
            goto Lb2
        Lb0:
            r16 = 65536(0x10000, float:9.1835E-41)
        Lb2:
            r3 = r3 | r16
            goto Lb7
        Lb5:
            r4 = r44
        Lb7:
            r16 = 1572864(0x180000, float:2.204052E-39)
            r16 = r14 & r16
            if (r16 != 0) goto Ld1
            r16 = r15 & 64
            r7 = r45
            if (r16 != 0) goto Lcc
            boolean r18 = r1.changed(r7)
            if (r18 == 0) goto Lcc
            r18 = 1048576(0x100000, float:1.469368E-39)
            goto Lce
        Lcc:
            r18 = 524288(0x80000, float:7.34684E-40)
        Lce:
            r3 = r3 | r18
            goto Ld3
        Ld1:
            r7 = r45
        Ld3:
            r5 = r15 & 128(0x80, float:1.8E-43)
            r19 = 12582912(0xc00000, float:1.7632415E-38)
            if (r5 == 0) goto Lde
            r3 = r3 | r19
            r0 = r47
            goto Lf1
        Lde:
            r19 = r14 & r19
            r0 = r47
            if (r19 != 0) goto Lf1
            boolean r20 = r1.changed(r0)
            if (r20 == 0) goto Led
            r20 = 8388608(0x800000, float:1.1754944E-38)
            goto Lef
        Led:
            r20 = 4194304(0x400000, float:5.877472E-39)
        Lef:
            r3 = r3 | r20
        Lf1:
            r0 = r15 & 256(0x100, float:3.59E-43)
            r20 = 100663296(0x6000000, float:2.4074124E-35)
            if (r0 == 0) goto Lfc
            r3 = r3 | r20
            r4 = r48
            goto L10f
        Lfc:
            r20 = r14 & r20
            r4 = r48
            if (r20 != 0) goto L10f
            boolean r20 = r1.changed(r4)
            if (r20 == 0) goto L10b
            r20 = 67108864(0x4000000, float:1.5046328E-36)
            goto L10d
        L10b:
            r20 = 33554432(0x2000000, float:9.403955E-38)
        L10d:
            r3 = r3 | r20
        L10f:
            r4 = r15 & 512(0x200, float:7.17E-43)
            r20 = 805306368(0x30000000, float:4.656613E-10)
            if (r4 == 0) goto L11a
            r3 = r3 | r20
            r6 = r49
            goto L12d
        L11a:
            r20 = r14 & r20
            r6 = r49
            if (r20 != 0) goto L12d
            boolean r20 = r1.changed(r6)
            if (r20 == 0) goto L129
            r20 = 536870912(0x20000000, float:1.0842022E-19)
            goto L12b
        L129:
            r20 = 268435456(0x10000000, float:2.524355E-29)
        L12b:
            r3 = r3 | r20
        L12d:
            r6 = r15 & 1024(0x400, float:1.435E-42)
            if (r6 == 0) goto L138
            r6 = r53 | 6
            r20 = r6
            r6 = r50
            goto L150
        L138:
            r6 = r53 & 6
            if (r6 != 0) goto L14c
            r6 = r50
            boolean r20 = r1.changedInstance(r6)
            if (r20 == 0) goto L147
            r20 = 4
            goto L149
        L147:
            r20 = 2
        L149:
            r20 = r53 | r20
            goto L150
        L14c:
            r6 = r50
            r20 = r53
        L150:
            r6 = r15 & 2048(0x800, float:2.87E-42)
            if (r6 == 0) goto L157
            r20 = r20 | 48
            goto L16d
        L157:
            r6 = r53 & 48
            if (r6 != 0) goto L16b
            r6 = r38
            boolean r21 = r1.changed(r6)
            if (r21 == 0) goto L166
            r16 = 32
            goto L168
        L166:
            r16 = 16
        L168:
            r20 = r20 | r16
            goto L16d
        L16b:
            r6 = r38
        L16d:
            r6 = r20
            r16 = 306783379(0x12492493, float:6.34695E-28)
            r7 = r3 & r16
            r8 = 306783378(0x12492492, float:6.3469493E-28)
            if (r7 != r8) goto L198
            r7 = r6 & 19
            r8 = 18
            if (r7 != r8) goto L198
            boolean r7 = r1.getSkipping()
            if (r7 != 0) goto L186
            goto L198
        L186:
            r1.skipToGroupEnd()
            r7 = r44
            r8 = r45
            r12 = r49
            r4 = r10
            r5 = r11
            r6 = r13
            r10 = r47
            r11 = r48
            goto L3f9
        L198:
            r1.startDefaults()
            r7 = r14 & 1
            r8 = 1
            if (r7 == 0) goto L1cf
            boolean r7 = r1.getDefaultsInvalid()
            if (r7 == 0) goto L1a7
            goto L1cf
        L1a7:
            r1.skipToGroupEnd()
            r0 = r15 & 8
            if (r0 == 0) goto L1b0
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
        L1b0:
            r0 = r15 & 32
            if (r0 == 0) goto L1b8
            r0 = -458753(0xfffffffffff8ffff, float:NaN)
            r3 = r3 & r0
        L1b8:
            r0 = r15 & 64
            if (r0 == 0) goto L1c0
            r0 = -3670017(0xffffffffffc7ffff, float:NaN)
            r3 = r3 & r0
        L1c0:
            r9 = r44
            r5 = r47
            r0 = r48
            r12 = r3
            r7 = r10
            r10 = r11
            r3 = r45
            r11 = r49
            goto L22d
        L1cf:
            if (r9 == 0) goto L1d6
            androidx.compose.ui.Modifier$Companion r7 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r7 = (androidx.compose.ui.Modifier) r7
            goto L1d7
        L1d6:
            r7 = r10
        L1d7:
            r9 = r15 & 8
            if (r9 == 0) goto L1e3
            r9 = 0
            androidx.compose.foundation.ScrollState r10 = androidx.compose.foundation.ScrollKt.rememberScrollState(r9, r1, r9, r8)
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
            goto L1e4
        L1e3:
            r10 = r11
        L1e4:
            if (r12 == 0) goto L1e7
            r13 = r8
        L1e7:
            r9 = r15 & 32
            if (r9 == 0) goto L1f7
            androidx.compose.material3.MenuDefaults r9 = androidx.compose.material3.MenuDefaults.INSTANCE
            r11 = 6
            androidx.compose.ui.graphics.Shape r9 = r9.getShape(r1, r11)
            r12 = -458753(0xfffffffffff8ffff, float:NaN)
            r3 = r3 & r12
            goto L1fa
        L1f7:
            r11 = 6
            r9 = r44
        L1fa:
            r12 = r15 & 64
            if (r12 == 0) goto L209
            androidx.compose.material3.MenuDefaults r12 = androidx.compose.material3.MenuDefaults.INSTANCE
            long r20 = r12.getContainerColor(r1, r11)
            r11 = -3670017(0xffffffffffc7ffff, float:NaN)
            r3 = r3 & r11
            goto L20b
        L209:
            r20 = r45
        L20b:
            if (r5 == 0) goto L214
            androidx.compose.material3.MenuDefaults r5 = androidx.compose.material3.MenuDefaults.INSTANCE
            float r5 = r5.m1908getTonalElevationD9Ej5fM()
            goto L216
        L214:
            r5 = r47
        L216:
            if (r0 == 0) goto L21f
            androidx.compose.material3.MenuDefaults r0 = androidx.compose.material3.MenuDefaults.INSTANCE
            float r0 = r0.m1907getShadowElevationD9Ej5fM()
            goto L221
        L21f:
            r0 = r48
        L221:
            if (r4 == 0) goto L228
            r12 = r3
            r3 = r20
            r11 = 0
            goto L22d
        L228:
            r11 = r49
            r12 = r3
            r3 = r20
        L22d:
            r1.endDefaults()
            boolean r20 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r20 == 0) goto L23e
            java.lang.String r8 = "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:344)"
            r14 = 720925481(0x2af87329, float:4.4133558E-13)
            androidx.compose.runtime.ComposerKt.traceEventStart(r14, r12, r6, r8)
        L23e:
            r6 = 321492941(0x132997cd, float:2.1405642E-27)
            java.lang.String r8 = "CC(remember):ExposedDropdownMenu.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r6, r8)
            java.lang.Object r6 = r1.rememberedValue()
            androidx.compose.runtime.Composer$Companion r14 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r14 = r14.getEmpty()
            if (r6 != r14) goto L25f
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            androidx.compose.runtime.SnapshotMutationPolicy r14 = androidx.compose.runtime.SnapshotStateKt.neverEqualPolicy()
            androidx.compose.runtime.MutableState r6 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf(r6, r14)
            r1.updateRememberedValue(r6)
        L25f:
            androidx.compose.runtime.MutableState r6 = (androidx.compose.runtime.MutableState) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.runtime.ProvidableCompositionLocal r14 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalView()
            androidx.compose.runtime.CompositionLocal r14 = (androidx.compose.runtime.CompositionLocal) r14
            r15 = 2023513938(0x789c5f52, float:2.5372864E34)
            r19 = r12
            java.lang.String r12 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r15, r12)
            java.lang.Object r12 = r1.consume(r14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            android.view.View r12 = (android.view.View) r12
            androidx.compose.runtime.ProvidableCompositionLocal r14 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            androidx.compose.runtime.CompositionLocal r14 = (androidx.compose.runtime.CompositionLocal) r14
            r48 = r11
            java.lang.String r11 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r15, r11)
            java.lang.Object r11 = r1.consume(r14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.ui.unit.Density r11 = (androidx.compose.ui.unit.Density) r11
            androidx.compose.foundation.layout.WindowInsets$Companion r14 = androidx.compose.foundation.layout.WindowInsets.Companion
            r15 = 6
            androidx.compose.foundation.layout.WindowInsets r14 = androidx.compose.foundation.layout.WindowInsets_androidKt.getStatusBars(r14, r1, r15)
            int r14 = r14.getTop(r11)
            r15 = 321499814(0x1329b2a6, float:2.141888E-27)
            r1.startReplaceGroup(r15)
            java.lang.String r15 = "353@16432L36,353@16396L72"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r15)
            if (r2 == 0) goto L2d2
            r15 = 321501788(0x1329ba5c, float:2.1422681E-27)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r15, r8)
            java.lang.Object r15 = r1.rememberedValue()
            androidx.compose.runtime.Composer$Companion r17 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r17.getEmpty()
            if (r15 != r2) goto L2c8
            androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$1$1 r2 = new androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$1$1
            r2.<init>(r6)
            r15 = r2
            kotlin.jvm.functions.Function0 r15 = (kotlin.jvm.functions.Function0) r15
            r1.updateRememberedValue(r15)
        L2c8:
            kotlin.jvm.functions.Function0 r15 = (kotlin.jvm.functions.Function0) r15
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r2 = 384(0x180, float:5.38E-43)
            androidx.compose.material3.ExposedDropdownMenu_androidKt.access$SoftKeyboardListener(r12, r11, r15, r1, r2)
        L2d2:
            r1.endReplaceGroup()
            r2 = 321507042(0x1329cee2, float:2.14328E-27)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r2, r8)
            java.lang.Object r2 = r1.rememberedValue()
            androidx.compose.runtime.Composer$Companion r12 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r12 = r12.getEmpty()
            if (r2 != r12) goto L2f4
            androidx.compose.animation.core.MutableTransitionState r2 = new androidx.compose.animation.core.MutableTransitionState
            r12 = 0
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r12)
            r2.<init>(r12)
            r1.updateRememberedValue(r2)
        L2f4:
            androidx.compose.animation.core.MutableTransitionState r2 = (androidx.compose.animation.core.MutableTransitionState) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r39)
            r2.setTargetState(r12)
            java.lang.Object r12 = r2.getCurrentState()
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 != 0) goto L31d
            java.lang.Object r12 = r2.getTargetState()
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto L319
            goto L31d
        L319:
            r49 = r0
            goto L3e0
        L31d:
            r12 = 321513419(0x1329e7cb, float:2.1445082E-27)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r12, r8)
            java.lang.Object r12 = r1.rememberedValue()
            androidx.compose.runtime.Composer$Companion r15 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r15 = r15.getEmpty()
            if (r12 != r15) goto L345
            androidx.compose.ui.graphics.TransformOrigin$Companion r12 = androidx.compose.ui.graphics.TransformOrigin.Companion
            long r15 = r12.m4231getCenterSzJe1aQ()
            androidx.compose.ui.graphics.TransformOrigin r12 = androidx.compose.ui.graphics.TransformOrigin.m4218boximpl(r15)
            r49 = r0
            r0 = 2
            r15 = 0
            androidx.compose.runtime.MutableState r12 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r12, r15, r0, r15)
            r1.updateRememberedValue(r12)
            goto L347
        L345:
            r49 = r0
        L347:
            r0 = r12
            androidx.compose.runtime.MutableState r0 = (androidx.compose.runtime.MutableState) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r12 = 321517310(0x1329f6fe, float:2.1452575E-27)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r12, r8)
            boolean r8 = r1.changed(r11)
            boolean r12 = r1.changed(r14)
            r8 = r8 | r12
            java.lang.Object r12 = r1.rememberedValue()
            if (r8 != 0) goto L36a
            androidx.compose.runtime.Composer$Companion r8 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r8 = r8.getEmpty()
            if (r12 != r8) goto L38b
        L36a:
            androidx.compose.material3.ExposedDropdownMenuPositionProvider r12 = new androidx.compose.material3.ExposedDropdownMenuPositionProvider
            r23 = r6
            androidx.compose.runtime.State r23 = (androidx.compose.runtime.State) r23
            androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1 r6 = new androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
            r6.<init>(r0)
            r25 = r6
            kotlin.jvm.functions.Function2 r25 = (kotlin.jvm.functions.Function2) r25
            r26 = 8
            r27 = 0
            r24 = 0
            r20 = r12
            r21 = r11
            r22 = r14
            r20.<init>(r21, r22, r23, r24, r25, r26, r27)
            r1.updateRememberedValue(r12)
        L38b:
            androidx.compose.material3.ExposedDropdownMenuPositionProvider r12 = (androidx.compose.material3.ExposedDropdownMenuPositionProvider) r12
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.material3.ExposedDropdownMenuDefaults r6 = androidx.compose.material3.ExposedDropdownMenuDefaults.INSTANCE
            java.lang.String r8 = r38.mo1762getAnchorTypeMg6Rgbw$material3_release()
            r11 = 48
            androidx.compose.ui.window.PopupProperties r6 = r6.m1767popupPropertiespR6Bxps$material3_release(r8, r1, r11)
            r8 = r12
            androidx.compose.ui.window.PopupPositionProvider r8 = (androidx.compose.ui.window.PopupPositionProvider) r8
            androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$2 r11 = new androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$2
            r20 = r11
            r21 = r38
            r22 = r7
            r23 = r13
            r24 = r2
            r25 = r0
            r26 = r10
            r27 = r9
            r28 = r3
            r30 = r5
            r31 = r49
            r32 = r48
            r33 = r50
            r20.<init>(r21, r22, r23, r24, r25, r26, r27, r28, r30, r31, r32, r33)
            r0 = 54
            r2 = -1082380263(0xffffffffbf7c3019, float:-0.9851089)
            r12 = 1
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r2, r12, r11, r1, r0)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r2 = r19 & 112(0x70, float:1.57E-43)
            r2 = r2 | 3072(0xc00, float:4.305E-42)
            r11 = 0
            r41 = r8
            r42 = r40
            r43 = r6
            r44 = r0
            r45 = r1
            r46 = r2
            r47 = r11
            androidx.compose.ui.window.AndroidPopup_androidKt.Popup(r41, r42, r43, r44, r45, r46, r47)
        L3e0:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L3e9
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L3e9:
            r12 = r48
            r11 = r49
            r6 = r13
            r35 = r10
            r10 = r5
            r5 = r35
            r36 = r3
            r4 = r7
            r7 = r9
            r8 = r36
        L3f9:
            androidx.compose.runtime.ScopeUpdateScope r15 = r1.endRestartGroup()
            if (r15 == 0) goto L41f
            androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$3 r17 = new androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$3
            r0 = r17
            r1 = r38
            r2 = r39
            r3 = r40
            r13 = r50
            r14 = r52
            r34 = r15
            r15 = r53
            r16 = r54
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r10, r11, r12, r13, r14, r15, r16)
            r0 = r17
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r34
            r1.updateScope(r0)
        L41f:
            return
    }

    public abstract androidx.compose.ui.Modifier exposedDropdownSize(androidx.compose.ui.Modifier r1, boolean r2);

    /* renamed from: getAnchorType-Mg6Rgbw$material3_release  reason: not valid java name */
    public abstract java.lang.String mo1762getAnchorTypeMg6Rgbw$material3_release();

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Use overload that takes MenuAnchorType and enabled parameters", replaceWith = @kotlin.ReplaceWith(expression = "menuAnchor(type, enabled)", imports = {}))
    public final androidx.compose.ui.Modifier menuAnchor(androidx.compose.ui.Modifier r8) {
            r7 = this;
            androidx.compose.material3.MenuAnchorType$Companion r0 = androidx.compose.material3.MenuAnchorType.Companion
            java.lang.String r3 = r0.m1905getPrimaryNotEditableMg6Rgbw()
            r5 = 2
            r6 = 0
            r4 = 0
            r1 = r7
            r2 = r8
            androidx.compose.ui.Modifier r8 = m1759menuAnchorfsE2BvY$default(r1, r2, r3, r4, r5, r6)
            return r8
    }

    /* renamed from: menuAnchor-fsE2BvY  reason: not valid java name */
    public abstract androidx.compose.ui.Modifier mo1763menuAnchorfsE2BvY(androidx.compose.ui.Modifier r1, java.lang.String r2, boolean r3);
}
