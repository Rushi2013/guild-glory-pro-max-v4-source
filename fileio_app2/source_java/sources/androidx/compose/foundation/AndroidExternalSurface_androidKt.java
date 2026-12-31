package androidx.compose.foundation;
/* compiled from: AndroidExternalSurface.android.kt */
@kotlin.Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aU\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000b¢\u0006\u0002\b\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a]\u0010\u0010\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00052\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000b¢\u0006\u0002\b\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\r\u0010\u0016\u001a\u00020\u0017H\u0003¢\u0006\u0002\u0010\u0018\u001a\r\u0010\u0019\u001a\u00020\u001aH\u0003¢\u0006\u0002\u0010\u001b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001c"}, d2 = {"AndroidEmbeddedExternalSurface", "", "modifier", "Landroidx/compose/ui/Modifier;", "isOpaque", "", "surfaceSize", "Landroidx/compose/ui/unit/IntSize;", "transform", "Landroidx/compose/ui/graphics/Matrix;", "onInit", "Lkotlin/Function1;", "Landroidx/compose/foundation/AndroidExternalSurfaceScope;", "Lkotlin/ExtensionFunctionType;", "AndroidEmbeddedExternalSurface-sv6N_fY", "(Landroidx/compose/ui/Modifier;ZJ[FLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "AndroidExternalSurface", "zOrder", "Landroidx/compose/foundation/AndroidExternalSurfaceZOrder;", "isSecure", "AndroidExternalSurface-58FFMhA", "(Landroidx/compose/ui/Modifier;ZJIZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "rememberAndroidEmbeddedExternalSurfaceState", "Landroidx/compose/foundation/AndroidEmbeddedExternalSurfaceState;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/AndroidEmbeddedExternalSurfaceState;", "rememberAndroidExternalSurfaceState", "Landroidx/compose/foundation/AndroidExternalSurfaceState;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/AndroidExternalSurfaceState;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidExternalSurface_androidKt {
    /* renamed from: AndroidEmbeddedExternalSurface-sv6N_fY  reason: not valid java name */
    public static final void m233AndroidEmbeddedExternalSurfacesv6N_fY(androidx.compose.ui.Modifier r23, boolean r24, long r25, float[] r27, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.AndroidExternalSurfaceScope, kotlin.Unit> r28, androidx.compose.runtime.Composer r29, int r30, int r31) {
            r6 = r28
            r7 = r30
            r0 = 217541314(0xcf76ac2, float:3.8120628E-31)
            r1 = r29
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(AndroidEmbeddedExternalSurface)P(1!1,3:c#ui.unit.IntSize,4:c#ui.graphics.Matrix)455@18917L45,458@18999L203,467@19273L485,457@18968L796:AndroidExternalSurface.android.kt#71ulvw"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r31 & 1
            if (r2 == 0) goto L1c
            r3 = r7 | 6
            r4 = r3
            r3 = r23
            goto L30
        L1c:
            r3 = r7 & 6
            if (r3 != 0) goto L2d
            r3 = r23
            boolean r4 = r1.changed(r3)
            if (r4 == 0) goto L2a
            r4 = 4
            goto L2b
        L2a:
            r4 = 2
        L2b:
            r4 = r4 | r7
            goto L30
        L2d:
            r3 = r23
            r4 = r7
        L30:
            r5 = r31 & 2
            if (r5 == 0) goto L37
            r4 = r4 | 48
            goto L4a
        L37:
            r9 = r7 & 48
            if (r9 != 0) goto L4a
            r9 = r24
            boolean r10 = r1.changed(r9)
            if (r10 == 0) goto L46
            r10 = 32
            goto L48
        L46:
            r10 = 16
        L48:
            r4 = r4 | r10
            goto L4c
        L4a:
            r9 = r24
        L4c:
            r10 = r7 & 384(0x180, float:5.38E-43)
            r11 = 256(0x100, float:3.59E-43)
            if (r10 != 0) goto L64
            r10 = r31 & 4
            r12 = r25
            if (r10 != 0) goto L60
            boolean r10 = r1.changed(r12)
            if (r10 == 0) goto L60
            r10 = r11
            goto L62
        L60:
            r10 = 128(0x80, float:1.8E-43)
        L62:
            r4 = r4 | r10
            goto L66
        L64:
            r12 = r25
        L66:
            r10 = r31 & 8
            if (r10 == 0) goto L6d
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            goto L85
        L6d:
            r15 = r7 & 3072(0xc00, float:4.305E-42)
            if (r15 != 0) goto L85
            if (r27 == 0) goto L78
            androidx.compose.ui.graphics.Matrix r15 = androidx.compose.ui.graphics.Matrix.m4069boximpl(r27)
            goto L79
        L78:
            r15 = 0
        L79:
            boolean r15 = r1.changedInstance(r15)
            if (r15 == 0) goto L82
            r15 = 2048(0x800, float:2.87E-42)
            goto L84
        L82:
            r15 = 1024(0x400, float:1.435E-42)
        L84:
            r4 = r4 | r15
        L85:
            r15 = r31 & 16
            r14 = 16384(0x4000, float:2.2959E-41)
            if (r15 == 0) goto L8e
            r4 = r4 | 24576(0x6000, float:3.4438E-41)
            goto L9d
        L8e:
            r15 = r7 & 24576(0x6000, float:3.4438E-41)
            if (r15 != 0) goto L9d
            boolean r15 = r1.changedInstance(r6)
            if (r15 == 0) goto L9a
            r15 = r14
            goto L9c
        L9a:
            r15 = 8192(0x2000, float:1.148E-41)
        L9c:
            r4 = r4 | r15
        L9d:
            r15 = r4 & 9363(0x2493, float:1.312E-41)
            r8 = 9362(0x2492, float:1.3119E-41)
            if (r15 != r8) goto Lb3
            boolean r8 = r1.getSkipping()
            if (r8 != 0) goto Laa
            goto Lb3
        Laa:
            r1.skipToGroupEnd()
            r5 = r27
            r2 = r3
            r3 = r12
            goto L1c9
        Lb3:
            r1.startDefaults()
            r8 = r7 & 1
            r15 = 1
            if (r8 == 0) goto Ld2
            boolean r8 = r1.getDefaultsInvalid()
            if (r8 == 0) goto Lc2
            goto Ld2
        Lc2:
            r1.skipToGroupEnd()
            r2 = r31 & 4
            if (r2 == 0) goto Lcb
            r4 = r4 & (-897(0xfffffffffffffc7f, float:NaN))
        Lcb:
            r22 = r27
            r2 = r3
        Lce:
            r8 = r4
            r3 = r9
            r4 = r12
            goto Lf4
        Ld2:
            if (r2 == 0) goto Ld9
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            goto Lda
        Ld9:
            r2 = r3
        Lda:
            if (r5 == 0) goto Ldd
            r9 = r15
        Ldd:
            r3 = r31 & 4
            if (r3 == 0) goto Le9
            androidx.compose.ui.unit.IntSize$Companion r3 = androidx.compose.ui.unit.IntSize.Companion
            long r12 = r3.m6474getZeroYbymL2g()
            r4 = r4 & (-897(0xfffffffffffffc7f, float:NaN))
        Le9:
            if (r10 == 0) goto Lf1
            r8 = r4
            r3 = r9
            r4 = r12
            r22 = 0
            goto Lf4
        Lf1:
            r22 = r27
            goto Lce
        Lf4:
            r1.endDefaults()
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L103
            r9 = -1
            java.lang.String r10 = "androidx.compose.foundation.AndroidEmbeddedExternalSurface (AndroidExternalSurface.android.kt:454)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r8, r9, r10)
        L103:
            r0 = 0
            androidx.compose.foundation.AndroidEmbeddedExternalSurfaceState r9 = rememberAndroidEmbeddedExternalSurfaceState(r1, r0)
            r10 = 184051342(0xaf8668e, float:2.3920108E-32)
            java.lang.String r12 = "CC(remember):AndroidExternalSurface.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r10, r12)
            boolean r10 = r1.changedInstance(r9)
            r13 = r8 & 896(0x380, float:1.256E-42)
            r13 = r13 ^ 384(0x180, float:5.38E-43)
            if (r13 <= r11) goto L120
            boolean r16 = r1.changed(r4)
            if (r16 != 0) goto L124
        L120:
            r0 = r8 & 384(0x180, float:5.38E-43)
            if (r0 != r11) goto L126
        L124:
            r0 = r15
            goto L127
        L126:
            r0 = 0
        L127:
            r0 = r0 | r10
            r10 = 57344(0xe000, float:8.0356E-41)
            r10 = r10 & r8
            if (r10 != r14) goto L130
            r10 = r15
            goto L131
        L130:
            r10 = 0
        L131:
            r0 = r0 | r10
            java.lang.Object r10 = r1.rememberedValue()
            if (r0 != 0) goto L140
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r10 != r0) goto L14b
        L140:
            androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$1$1 r0 = new androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$1$1
            r0.<init>(r9, r4, r6)
            r10 = r0
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            r1.updateRememberedValue(r10)
        L14b:
            r0 = r10
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$2 r10 = androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$2.INSTANCE
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            r14 = 184060392(0xaf889e8, float:2.3933406E-32)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r14, r12)
            if (r13 <= r11) goto L163
            boolean r12 = r1.changed(r4)
            if (r12 != 0) goto L167
        L163:
            r12 = r8 & 384(0x180, float:5.38E-43)
            if (r12 != r11) goto L169
        L167:
            r11 = r15
            goto L16a
        L169:
            r11 = 0
        L16a:
            boolean r12 = r1.changedInstance(r9)
            r11 = r11 | r12
            r12 = r8 & 112(0x70, float:1.57E-43)
            r13 = 32
            if (r12 != r13) goto L176
            goto L177
        L176:
            r15 = 0
        L177:
            r11 = r11 | r15
            if (r22 == 0) goto L17f
            androidx.compose.ui.graphics.Matrix r14 = androidx.compose.ui.graphics.Matrix.m4069boximpl(r22)
            goto L180
        L17f:
            r14 = 0
        L180:
            boolean r12 = r1.changedInstance(r14)
            r11 = r11 | r12
            java.lang.Object r12 = r1.rememberedValue()
            if (r11 != 0) goto L193
            androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r11 = r11.getEmpty()
            if (r12 != r11) goto L1a8
        L193:
            androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$3$1 r11 = new androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$3$1
            r16 = r11
            r17 = r4
            r19 = r9
            r20 = r3
            r21 = r22
            r16.<init>(r17, r19, r20, r21)
            r12 = r11
            kotlin.jvm.functions.Function1 r12 = (kotlin.jvm.functions.Function1) r12
            r1.updateRememberedValue(r12)
        L1a8:
            kotlin.jvm.functions.Function1 r12 = (kotlin.jvm.functions.Function1) r12
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            int r8 = r8 << 3
            r8 = r8 & 112(0x70, float:1.57E-43)
            r14 = r8 | 384(0x180, float:5.38E-43)
            r15 = 8
            r11 = 0
            r8 = r0
            r9 = r2
            r13 = r1
            androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(r8, r9, r10, r11, r12, r13, r14, r15)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L1c5
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1c5:
            r9 = r3
            r3 = r4
            r5 = r22
        L1c9:
            androidx.compose.runtime.ScopeUpdateScope r10 = r1.endRestartGroup()
            if (r10 == 0) goto L1e2
            androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$4 r11 = new androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$4
            r0 = r11
            r1 = r2
            r2 = r9
            r6 = r28
            r7 = r30
            r8 = r31
            r0.<init>(r1, r2, r3, r5, r6, r7, r8)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateScope(r11)
        L1e2:
            return
    }

    /* renamed from: AndroidExternalSurface-58FFMhA  reason: not valid java name */
    public static final void m234AndroidExternalSurface58FFMhA(androidx.compose.ui.Modifier r21, boolean r22, long r23, int r25, boolean r26, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.AndroidExternalSurfaceScope, kotlin.Unit> r27, androidx.compose.runtime.Composer r28, int r29, int r30) {
            r7 = r27
            r8 = r29
            r0 = 640888974(0x2633308e, float:6.2168904E-16)
            r1 = r28
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(AndroidExternalSurface)P(2!1,4:c#ui.unit.IntSize,5:c#foundation.AndroidExternalSurfaceZOrder)288@12167L37,291@12241L150,299@12462L774,290@12210L1032:AndroidExternalSurface.android.kt#71ulvw"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r30 & 1
            if (r2 == 0) goto L1c
            r3 = r8 | 6
            r4 = r3
            r3 = r21
            goto L30
        L1c:
            r3 = r8 & 6
            if (r3 != 0) goto L2d
            r3 = r21
            boolean r4 = r1.changed(r3)
            if (r4 == 0) goto L2a
            r4 = 4
            goto L2b
        L2a:
            r4 = 2
        L2b:
            r4 = r4 | r8
            goto L30
        L2d:
            r3 = r21
            r4 = r8
        L30:
            r5 = r30 & 2
            if (r5 == 0) goto L37
            r4 = r4 | 48
            goto L4a
        L37:
            r9 = r8 & 48
            if (r9 != 0) goto L4a
            r9 = r22
            boolean r10 = r1.changed(r9)
            if (r10 == 0) goto L46
            r10 = 32
            goto L48
        L46:
            r10 = 16
        L48:
            r4 = r4 | r10
            goto L4c
        L4a:
            r9 = r22
        L4c:
            r10 = r8 & 384(0x180, float:5.38E-43)
            if (r10 != 0) goto L63
            r10 = r30 & 4
            r12 = r23
            if (r10 != 0) goto L5f
            boolean r10 = r1.changed(r12)
            if (r10 == 0) goto L5f
            r10 = 256(0x100, float:3.59E-43)
            goto L61
        L5f:
            r10 = 128(0x80, float:1.8E-43)
        L61:
            r4 = r4 | r10
            goto L65
        L63:
            r12 = r23
        L65:
            r10 = r30 & 8
            if (r10 == 0) goto L6c
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            goto L80
        L6c:
            r15 = r8 & 3072(0xc00, float:4.305E-42)
            if (r15 != 0) goto L80
            r15 = r25
            boolean r16 = r1.changed(r15)
            if (r16 == 0) goto L7b
            r16 = 2048(0x800, float:2.87E-42)
            goto L7d
        L7b:
            r16 = 1024(0x400, float:1.435E-42)
        L7d:
            r4 = r4 | r16
            goto L82
        L80:
            r15 = r25
        L82:
            r16 = r30 & 16
            if (r16 == 0) goto L89
            r4 = r4 | 24576(0x6000, float:3.4438E-41)
            goto L9d
        L89:
            r14 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r14 != 0) goto L9d
            r14 = r26
            boolean r17 = r1.changed(r14)
            if (r17 == 0) goto L98
            r17 = 16384(0x4000, float:2.2959E-41)
            goto L9a
        L98:
            r17 = 8192(0x2000, float:1.148E-41)
        L9a:
            r4 = r4 | r17
            goto L9f
        L9d:
            r14 = r26
        L9f:
            r17 = r30 & 32
            r18 = 196608(0x30000, float:2.75506E-40)
            if (r17 == 0) goto La8
            r4 = r4 | r18
            goto Lb9
        La8:
            r17 = r8 & r18
            if (r17 != 0) goto Lb9
            boolean r17 = r1.changedInstance(r7)
            if (r17 == 0) goto Lb5
            r17 = 131072(0x20000, float:1.83671E-40)
            goto Lb7
        Lb5:
            r17 = 65536(0x10000, float:9.1835E-41)
        Lb7:
            r4 = r4 | r17
        Lb9:
            r17 = 74899(0x12493, float:1.04956E-40)
            r11 = r4 & r17
            r6 = 74898(0x12492, float:1.04954E-40)
            if (r11 != r6) goto Ld3
            boolean r6 = r1.getSkipping()
            if (r6 != 0) goto Lca
            goto Ld3
        Lca:
            r1.skipToGroupEnd()
            r2 = r3
            r3 = r12
            r6 = r14
            r5 = r15
            goto L1f1
        Ld3:
            r1.startDefaults()
            r6 = r8 & 1
            r11 = 0
            r19 = 1
            if (r6 == 0) goto Lf5
            boolean r6 = r1.getDefaultsInvalid()
            if (r6 == 0) goto Le4
            goto Lf5
        Le4:
            r1.skipToGroupEnd()
            r2 = r30 & 4
            if (r2 == 0) goto Led
            r4 = r4 & (-897(0xfffffffffffffc7f, float:NaN))
        Led:
            r2 = r3
            r3 = r9
        Lef:
            r20 = r14
        Lf1:
            r6 = r15
            r9 = r4
            r4 = r12
            goto L11d
        Lf5:
            if (r2 == 0) goto Lfc
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            goto Lfd
        Lfc:
            r2 = r3
        Lfd:
            if (r5 == 0) goto L101
            r9 = r19
        L101:
            r3 = r30 & 4
            if (r3 == 0) goto L10e
            androidx.compose.ui.unit.IntSize$Companion r3 = androidx.compose.ui.unit.IntSize.Companion
            long r5 = r3.m6474getZeroYbymL2g()
            r4 = r4 & (-897(0xfffffffffffffc7f, float:NaN))
            r12 = r5
        L10e:
            if (r10 == 0) goto L117
            androidx.compose.foundation.AndroidExternalSurfaceZOrder$Companion r3 = androidx.compose.foundation.AndroidExternalSurfaceZOrder.Companion
            int r3 = r3.m230getBehindB_4ceCc()
            r15 = r3
        L117:
            r3 = r9
            if (r16 == 0) goto Lef
            r20 = r11
            goto Lf1
        L11d:
            r1.endDefaults()
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L12c
            r10 = -1
            java.lang.String r12 = "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r9, r10, r12)
        L12c:
            androidx.compose.foundation.AndroidExternalSurfaceState r0 = rememberAndroidExternalSurfaceState(r1, r11)
            r10 = -1356109309(0xffffffffaf2b6a03, float:-1.5590022E-10)
            java.lang.String r12 = "CC(remember):AndroidExternalSurface.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r10, r12)
            r10 = 458752(0x70000, float:6.42848E-40)
            r10 = r10 & r9
            r13 = 131072(0x20000, float:1.83671E-40)
            if (r10 != r13) goto L142
            r10 = r19
            goto L143
        L142:
            r10 = r11
        L143:
            boolean r13 = r1.changedInstance(r0)
            r10 = r10 | r13
            java.lang.Object r13 = r1.rememberedValue()
            if (r10 != 0) goto L156
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r13 != r10) goto L161
        L156:
            androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1$1 r10 = new androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1$1
            r10.<init>(r7, r0)
            r13 = r10
            kotlin.jvm.functions.Function1 r13 = (kotlin.jvm.functions.Function1) r13
            r1.updateRememberedValue(r13)
        L161:
            r0 = r13
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2 r10 = androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2.INSTANCE
            r13 = r10
            kotlin.jvm.functions.Function1 r13 = (kotlin.jvm.functions.Function1) r13
            r10 = -1356101613(0xffffffffaf2b8813, float:-1.5600703E-10)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r10, r12)
            r10 = r9 & 896(0x380, float:1.256E-42)
            r10 = r10 ^ 384(0x180, float:5.38E-43)
            r12 = 256(0x100, float:3.59E-43)
            if (r10 <= r12) goto L180
            boolean r10 = r1.changed(r4)
            if (r10 != 0) goto L184
        L180:
            r10 = r9 & 384(0x180, float:5.38E-43)
            if (r10 != r12) goto L187
        L184:
            r10 = r19
            goto L188
        L187:
            r10 = r11
        L188:
            r12 = r9 & 112(0x70, float:1.57E-43)
            r14 = 32
            if (r12 != r14) goto L191
            r12 = r19
            goto L192
        L191:
            r12 = r11
        L192:
            r10 = r10 | r12
            r12 = r9 & 7168(0x1c00, float:1.0045E-41)
            r14 = 2048(0x800, float:2.87E-42)
            if (r12 != r14) goto L19c
            r12 = r19
            goto L19d
        L19c:
            r12 = r11
        L19d:
            r10 = r10 | r12
            r12 = 57344(0xe000, float:8.0356E-41)
            r12 = r12 & r9
            r14 = 16384(0x4000, float:2.2959E-41)
            if (r12 != r14) goto L1a8
            r11 = r19
        L1a8:
            r10 = r10 | r11
            java.lang.Object r11 = r1.rememberedValue()
            if (r10 != 0) goto L1b7
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r11 != r10) goto L1cc
        L1b7:
            androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1 r10 = new androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
            r21 = r10
            r22 = r4
            r24 = r3
            r25 = r6
            r26 = r20
            r21.<init>(r22, r24, r25, r26)
            r11 = r10
            kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11
            r1.updateRememberedValue(r11)
        L1cc:
            r14 = r11
            kotlin.jvm.functions.Function1 r14 = (kotlin.jvm.functions.Function1) r14
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            int r9 = r9 << 3
            r9 = r9 & 112(0x70, float:1.57E-43)
            r15 = r9 | 384(0x180, float:5.38E-43)
            r16 = 8
            r12 = 0
            r9 = r0
            r10 = r2
            r11 = r13
            r13 = r14
            r14 = r1
            androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(r9, r10, r11, r12, r13, r14, r15, r16)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L1ec
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1ec:
            r9 = r3
            r3 = r4
            r5 = r6
            r6 = r20
        L1f1:
            androidx.compose.runtime.ScopeUpdateScope r10 = r1.endRestartGroup()
            if (r10 == 0) goto L20a
            androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$4 r11 = new androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$4
            r0 = r11
            r1 = r2
            r2 = r9
            r7 = r27
            r8 = r29
            r9 = r30
            r0.<init>(r1, r2, r3, r5, r6, r7, r8, r9)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateScope(r11)
        L20a:
            return
    }

    private static final androidx.compose.foundation.AndroidEmbeddedExternalSurfaceState rememberAndroidEmbeddedExternalSurfaceState(androidx.compose.runtime.Composer r3, int r4) {
            java.lang.String r0 = "C(rememberAndroidEmbeddedExternalSurfaceState)384@15036L24,385@15072L55:AndroidExternalSurface.android.kt#71ulvw"
            r1 = -1057437053(0xffffffffc0f8ca83, float:-7.7747207)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.foundation.rememberAndroidEmbeddedExternalSurfaceState (AndroidExternalSurface.android.kt:383)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r4, r0, r2)
        L14:
            r4 = 773894976(0x2e20b340, float:3.6538994E-11)
            java.lang.String r0 = "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r4, r0)
            r4 = -954367824(0xffffffffc71d80b0, float:-40320.688)
            java.lang.String r0 = "CC(remember):Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r4, r0)
            java.lang.Object r4 = r3.rememberedValue()
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r4 != r0) goto L41
            kotlin.coroutines.EmptyCoroutineContext r4 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlin.coroutines.CoroutineContext r4 = (kotlin.coroutines.CoroutineContext) r4
            kotlinx.coroutines.CoroutineScope r4 = androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(r4, r3)
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r0 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller
            r0.<init>(r4)
            r3.updateRememberedValue(r0)
            r4 = r0
        L41:
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r4 = (androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            kotlinx.coroutines.CoroutineScope r4 = r4.getCoroutineScope()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            r0 = 1142294264(0x441606f8, float:600.1089)
            java.lang.String r1 = "CC(remember):AndroidExternalSurface.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r0, r1)
            java.lang.Object r0 = r3.rememberedValue()
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r0 != r1) goto L69
            androidx.compose.foundation.AndroidEmbeddedExternalSurfaceState r0 = new androidx.compose.foundation.AndroidEmbeddedExternalSurfaceState
            r0.<init>(r4)
            r3.updateRememberedValue(r0)
        L69:
            androidx.compose.foundation.AndroidEmbeddedExternalSurfaceState r0 = (androidx.compose.foundation.AndroidEmbeddedExternalSurfaceState) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L77
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L77:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            return r0
    }

    private static final androidx.compose.foundation.AndroidExternalSurfaceState rememberAndroidExternalSurfaceState(androidx.compose.runtime.Composer r3, int r4) {
            java.lang.String r0 = "C(rememberAndroidExternalSurfaceState)190@7150L24,191@7186L47:AndroidExternalSurface.android.kt#71ulvw"
            r1 = -873615933(0xffffffffcbedadc3, float:-3.115303E7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.foundation.rememberAndroidExternalSurfaceState (AndroidExternalSurface.android.kt:189)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r4, r0, r2)
        L14:
            r4 = 773894976(0x2e20b340, float:3.6538994E-11)
            java.lang.String r0 = "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r4, r0)
            r4 = -954367824(0xffffffffc71d80b0, float:-40320.688)
            java.lang.String r0 = "CC(remember):Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r4, r0)
            java.lang.Object r4 = r3.rememberedValue()
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r4 != r0) goto L41
            kotlin.coroutines.EmptyCoroutineContext r4 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlin.coroutines.CoroutineContext r4 = (kotlin.coroutines.CoroutineContext) r4
            kotlinx.coroutines.CoroutineScope r4 = androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(r4, r3)
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r0 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller
            r0.<init>(r4)
            r3.updateRememberedValue(r0)
            r4 = r0
        L41:
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r4 = (androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            kotlinx.coroutines.CoroutineScope r4 = r4.getCoroutineScope()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            r0 = 1983762950(0x763dd206, float:9.625038E32)
            java.lang.String r1 = "CC(remember):AndroidExternalSurface.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r0, r1)
            java.lang.Object r0 = r3.rememberedValue()
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r0 != r1) goto L69
            androidx.compose.foundation.AndroidExternalSurfaceState r0 = new androidx.compose.foundation.AndroidExternalSurfaceState
            r0.<init>(r4)
            r3.updateRememberedValue(r0)
        L69:
            androidx.compose.foundation.AndroidExternalSurfaceState r0 = (androidx.compose.foundation.AndroidExternalSurfaceState) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L77
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L77:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            return r0
    }
}
