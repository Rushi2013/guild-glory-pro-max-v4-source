package androidx.compose.material3;
/* compiled from: Surface.kt */
@kotlin.Metadata(d1 = {"\u0000X\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a\u0091\u0001\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0011\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\u00060\b¢\u0006\u0002\b\u0019H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001am\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0011\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\u00060\b¢\u0006\u0002\b\u0019H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0099\u0001\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\f2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0011\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\u00060\b¢\u0006\u0002\b\u0019H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 \u001a\u009f\u0001\u0010\u0005\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\f2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060#2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0011\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\u00060\b¢\u0006\u0002\b\u0019H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010$\u001a\"\u0010%\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u0002H\u0003ø\u0001\u0000¢\u0006\u0004\b'\u0010(\u001a8\u0010)\u001a\u00020\n*\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0013\u001a\u00020+H\u0003ø\u0001\u0000¢\u0006\u0004\b,\u0010-\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006."}, d2 = {"LocalAbsoluteTonalElevation", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/ui/unit/Dp;", "getLocalAbsoluteTonalElevation", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "Surface", "", "onClick", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "", "shape", "Landroidx/compose/ui/graphics/Shape;", "color", "Landroidx/compose/ui/graphics/Color;", "contentColor", "tonalElevation", "shadowElevation", "border", "Landroidx/compose/foundation/BorderStroke;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "content", "Landroidx/compose/runtime/Composable;", "Surface-o_FOJdg", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "Surface-T9BRK9s", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "selected", "Surface-d85dljk", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "checked", "onCheckedChange", "Lkotlin/Function1;", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "surfaceColorAtElevation", "elevation", "surfaceColorAtElevation-CLU3JFs", "(JFLandroidx/compose/runtime/Composer;I)J", "surface", "backgroundColor", "", "surface-XO-JAsU", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JLandroidx/compose/foundation/BorderStroke;F)Landroidx/compose/ui/Modifier;", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SurfaceKt {
    private static final androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Dp> LocalAbsoluteTonalElevation = null;

    static {
            androidx.compose.material3.SurfaceKt$LocalAbsoluteTonalElevation$1 r0 = androidx.compose.material3.SurfaceKt$LocalAbsoluteTonalElevation$1.INSTANCE
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r1 = 1
            r2 = 0
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.runtime.CompositionLocalKt.compositionLocalOf$default(r2, r0, r1, r2)
            androidx.compose.material3.SurfaceKt.LocalAbsoluteTonalElevation = r0
            return
    }

    /* renamed from: Surface-T9BRK9s  reason: not valid java name */
    public static final void m2223SurfaceT9BRK9s(androidx.compose.ui.Modifier r15, androidx.compose.ui.graphics.Shape r16, long r17, long r19, float r21, float r22, androidx.compose.foundation.BorderStroke r23, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r24, androidx.compose.runtime.Composer r25, int r26, int r27) {
            r0 = r25
            r1 = r26
            java.lang.String r2 = "C(Surface)P(4,6,1:c#ui.graphics.Color,3:c#ui.graphics.Color,7:c#ui.unit.Dp,5:c#ui.unit.Dp)96@5014L11,97@5061L22,*103@5278L7,107@5451L741,104@5307L885:Surface.kt#uh7d8r"
            r3 = -513881741(0xffffffffe15ec973, float:-2.5685582E20)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r3, r2)
            r2 = r27 & 1
            if (r2 == 0) goto L15
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            goto L16
        L15:
            r2 = r15
        L16:
            r4 = r27 & 2
            if (r4 == 0) goto L1f
            androidx.compose.ui.graphics.Shape r4 = androidx.compose.ui.graphics.RectangleShapeKt.getRectangleShape()
            goto L21
        L1f:
            r4 = r16
        L21:
            r5 = r27 & 4
            if (r5 == 0) goto L31
            androidx.compose.material3.MaterialTheme r5 = androidx.compose.material3.MaterialTheme.INSTANCE
            r6 = 6
            androidx.compose.material3.ColorScheme r5 = r5.getColorScheme(r0, r6)
            long r5 = r5.m1595getSurface0d7_KjU()
            goto L33
        L31:
            r5 = r17
        L33:
            r7 = r27 & 8
            if (r7 == 0) goto L40
            int r7 = r1 >> 6
            r7 = r7 & 14
            long r7 = androidx.compose.material3.ColorSchemeKt.m1609contentColorForek8zF_U(r5, r0, r7)
            goto L42
        L40:
            r7 = r19
        L42:
            r9 = r27 & 16
            r10 = 0
            if (r9 == 0) goto L4d
            float r9 = (float) r10
            float r9 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r9)
            goto L4f
        L4d:
            r9 = r21
        L4f:
            r11 = r27 & 32
            if (r11 == 0) goto L59
            float r11 = (float) r10
            float r11 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r11)
            goto L5b
        L59:
            r11 = r22
        L5b:
            r12 = r27 & 64
            if (r12 == 0) goto L61
            r12 = 0
            goto L63
        L61:
            r12 = r23
        L63:
            boolean r13 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r13 == 0) goto L6f
            r13 = -1
            java.lang.String r14 = "androidx.compose.material3.Surface (Surface.kt:102)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r1, r13, r14)
        L6f:
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Dp> r1 = androidx.compose.material3.SurfaceKt.LocalAbsoluteTonalElevation
            r3 = r1
            androidx.compose.runtime.CompositionLocal r3 = (androidx.compose.runtime.CompositionLocal) r3
            r13 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r14 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r13, r14)
            java.lang.Object r3 = r0.consume(r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r25)
            androidx.compose.ui.unit.Dp r3 = (androidx.compose.ui.unit.Dp) r3
            float r3 = r3.m6313unboximpl()
            float r3 = r3 + r9
            float r3 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r3)
            r9 = 2
            androidx.compose.runtime.ProvidedValue[] r9 = new androidx.compose.runtime.ProvidedValue[r9]
            androidx.compose.runtime.ProvidableCompositionLocal r13 = androidx.compose.material3.ContentColorKt.getLocalContentColor()
            androidx.compose.ui.graphics.Color r7 = androidx.compose.ui.graphics.Color.m3830boximpl(r7)
            androidx.compose.runtime.ProvidedValue r7 = r13.provides(r7)
            r9[r10] = r7
            androidx.compose.ui.unit.Dp r7 = androidx.compose.ui.unit.Dp.m6297boximpl(r3)
            androidx.compose.runtime.ProvidedValue r1 = r1.provides(r7)
            r7 = 1
            r9[r7] = r1
            androidx.compose.material3.SurfaceKt$Surface$1 r1 = new androidx.compose.material3.SurfaceKt$Surface$1
            r15 = r1
            r16 = r2
            r17 = r4
            r18 = r5
            r20 = r3
            r21 = r12
            r22 = r11
            r23 = r24
            r15.<init>(r16, r17, r18, r20, r21, r22, r23)
            r2 = 54
            r3 = -70914509(0xfffffffffbc5ee33, float:-2.0554275E36)
            androidx.compose.runtime.internal.ComposableLambda r1 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r3, r7, r1, r0, r2)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            int r2 = androidx.compose.runtime.ProvidedValue.$stable
            r2 = r2 | 48
            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(r9, r1, r0, r2)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto Ld9
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Ld9:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r25)
            return
    }

    /* renamed from: Surface-d85dljk  reason: not valid java name */
    public static final void m2224Surfaced85dljk(boolean r18, kotlin.jvm.functions.Function0<kotlin.Unit> r19, androidx.compose.ui.Modifier r20, boolean r21, androidx.compose.ui.graphics.Shape r22, long r23, long r25, float r27, float r28, androidx.compose.foundation.BorderStroke r29, androidx.compose.foundation.interaction.MutableInteractionSource r30, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r31, androidx.compose.runtime.Composer r32, int r33, int r34, int r35) {
            r0 = r32
            r1 = r33
            r2 = r35
            java.lang.String r3 = "C(Surface)P(8,7,6,4,10,1:c#ui.graphics.Color,3:c#ui.graphics.Color,11:c#ui.unit.Dp,9:c#ui.unit.Dp!1,5)299@16163L11,300@16210L22,*307@16484L7,311@16657L899,308@16513L1043:Surface.kt#uh7d8r"
            r4 = 540296512(0x20344540, float:1.5269506E-19)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r4, r3)
            r3 = r2 & 4
            if (r3 == 0) goto L18
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r3 = (androidx.compose.ui.Modifier) r3
            r6 = r3
            goto L1a
        L18:
            r6 = r20
        L1a:
            r3 = r2 & 8
            if (r3 == 0) goto L20
            r14 = 1
            goto L22
        L20:
            r14 = r21
        L22:
            r3 = r2 & 16
            if (r3 == 0) goto L2c
            androidx.compose.ui.graphics.Shape r3 = androidx.compose.ui.graphics.RectangleShapeKt.getRectangleShape()
            r7 = r3
            goto L2e
        L2c:
            r7 = r22
        L2e:
            r3 = r2 & 32
            if (r3 == 0) goto L3e
            androidx.compose.material3.MaterialTheme r3 = androidx.compose.material3.MaterialTheme.INSTANCE
            r5 = 6
            androidx.compose.material3.ColorScheme r3 = r3.getColorScheme(r0, r5)
            long r8 = r3.m1595getSurface0d7_KjU()
            goto L40
        L3e:
            r8 = r23
        L40:
            r3 = r2 & 64
            if (r3 == 0) goto L4d
            int r3 = r1 >> 15
            r3 = r3 & 14
            long r10 = androidx.compose.material3.ColorSchemeKt.m1609contentColorForek8zF_U(r8, r0, r3)
            goto L4f
        L4d:
            r10 = r25
        L4f:
            r3 = r2 & 128(0x80, float:1.8E-43)
            r5 = 0
            if (r3 == 0) goto L5a
            float r3 = (float) r5
            float r3 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r3)
            goto L5c
        L5a:
            r3 = r27
        L5c:
            r12 = r2 & 256(0x100, float:3.59E-43)
            if (r12 == 0) goto L68
            float r12 = (float) r5
            float r12 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r12)
            r16 = r12
            goto L6a
        L68:
            r16 = r28
        L6a:
            r12 = r2 & 512(0x200, float:7.17E-43)
            r13 = 0
            if (r12 == 0) goto L71
            r12 = r13
            goto L73
        L71:
            r12 = r29
        L73:
            r2 = r2 & 1024(0x400, float:1.435E-42)
            if (r2 == 0) goto L78
            goto L7a
        L78:
            r13 = r30
        L7a:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L87
            java.lang.String r2 = "androidx.compose.material3.Surface (Surface.kt:306)"
            r15 = r34
            androidx.compose.runtime.ComposerKt.traceEventStart(r4, r1, r15, r2)
        L87:
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Dp> r1 = androidx.compose.material3.SurfaceKt.LocalAbsoluteTonalElevation
            r2 = r1
            androidx.compose.runtime.CompositionLocal r2 = (androidx.compose.runtime.CompositionLocal) r2
            r4 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r15 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r4, r15)
            java.lang.Object r2 = r0.consume(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r32)
            androidx.compose.ui.unit.Dp r2 = (androidx.compose.ui.unit.Dp) r2
            float r2 = r2.m6313unboximpl()
            float r2 = r2 + r3
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            r3 = 2
            androidx.compose.runtime.ProvidedValue[] r3 = new androidx.compose.runtime.ProvidedValue[r3]
            androidx.compose.runtime.ProvidableCompositionLocal r4 = androidx.compose.material3.ContentColorKt.getLocalContentColor()
            androidx.compose.ui.graphics.Color r10 = androidx.compose.ui.graphics.Color.m3830boximpl(r10)
            androidx.compose.runtime.ProvidedValue r4 = r4.provides(r10)
            r3[r5] = r4
            androidx.compose.ui.unit.Dp r4 = androidx.compose.ui.unit.Dp.m6297boximpl(r2)
            androidx.compose.runtime.ProvidedValue r1 = r1.provides(r4)
            r4 = 1
            r3[r4] = r1
            androidx.compose.material3.SurfaceKt$Surface$3 r1 = new androidx.compose.material3.SurfaceKt$Surface$3
            r5 = r1
            r10 = r2
            r11 = r12
            r12 = r18
            r2 = r4
            r15 = r19
            r17 = r31
            r5.<init>(r6, r7, r8, r10, r11, r12, r13, r14, r15, r16, r17)
            r4 = 54
            r5 = -1164547968(0xffffffffba966880, float:-0.0011475235)
            androidx.compose.runtime.internal.ComposableLambda r1 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r5, r2, r1, r0, r4)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            int r2 = androidx.compose.runtime.ProvidedValue.$stable
            r2 = r2 | 48
            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(r3, r1, r0, r2)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto Lec
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lec:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r32)
            return
    }

    /* renamed from: Surface-d85dljk  reason: not valid java name */
    public static final void m2225Surfaced85dljk(boolean r18, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r19, androidx.compose.ui.Modifier r20, boolean r21, androidx.compose.ui.graphics.Shape r22, long r23, long r25, float r27, float r28, androidx.compose.foundation.BorderStroke r29, androidx.compose.foundation.interaction.MutableInteractionSource r30, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r31, androidx.compose.runtime.Composer r32, int r33, int r34, int r35) {
            r0 = r32
            r1 = r33
            r2 = r35
            java.lang.String r3 = "C(Surface)P(1,8,7,5,10,2:c#ui.graphics.Color,4:c#ui.graphics.Color,11:c#ui.unit.Dp,9:c#ui.unit.Dp!1,6)403@21903L11,404@21950L22,*411@22224L7,415@22397L909,412@22253L1053:Surface.kt#uh7d8r"
            r4 = -1877401889(0xffffffff90191edf, float:-3.0197712E-29)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r4, r3)
            r3 = r2 & 4
            if (r3 == 0) goto L18
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r3 = (androidx.compose.ui.Modifier) r3
            r6 = r3
            goto L1a
        L18:
            r6 = r20
        L1a:
            r3 = r2 & 8
            if (r3 == 0) goto L20
            r14 = 1
            goto L22
        L20:
            r14 = r21
        L22:
            r3 = r2 & 16
            if (r3 == 0) goto L2c
            androidx.compose.ui.graphics.Shape r3 = androidx.compose.ui.graphics.RectangleShapeKt.getRectangleShape()
            r7 = r3
            goto L2e
        L2c:
            r7 = r22
        L2e:
            r3 = r2 & 32
            if (r3 == 0) goto L3e
            androidx.compose.material3.MaterialTheme r3 = androidx.compose.material3.MaterialTheme.INSTANCE
            r5 = 6
            androidx.compose.material3.ColorScheme r3 = r3.getColorScheme(r0, r5)
            long r8 = r3.m1595getSurface0d7_KjU()
            goto L40
        L3e:
            r8 = r23
        L40:
            r3 = r2 & 64
            if (r3 == 0) goto L4d
            int r3 = r1 >> 15
            r3 = r3 & 14
            long r10 = androidx.compose.material3.ColorSchemeKt.m1609contentColorForek8zF_U(r8, r0, r3)
            goto L4f
        L4d:
            r10 = r25
        L4f:
            r3 = r2 & 128(0x80, float:1.8E-43)
            r5 = 0
            if (r3 == 0) goto L5a
            float r3 = (float) r5
            float r3 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r3)
            goto L5c
        L5a:
            r3 = r27
        L5c:
            r12 = r2 & 256(0x100, float:3.59E-43)
            if (r12 == 0) goto L68
            float r12 = (float) r5
            float r12 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r12)
            r16 = r12
            goto L6a
        L68:
            r16 = r28
        L6a:
            r12 = r2 & 512(0x200, float:7.17E-43)
            r13 = 0
            if (r12 == 0) goto L71
            r12 = r13
            goto L73
        L71:
            r12 = r29
        L73:
            r2 = r2 & 1024(0x400, float:1.435E-42)
            if (r2 == 0) goto L78
            goto L7a
        L78:
            r13 = r30
        L7a:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L87
            java.lang.String r2 = "androidx.compose.material3.Surface (Surface.kt:410)"
            r15 = r34
            androidx.compose.runtime.ComposerKt.traceEventStart(r4, r1, r15, r2)
        L87:
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Dp> r1 = androidx.compose.material3.SurfaceKt.LocalAbsoluteTonalElevation
            r2 = r1
            androidx.compose.runtime.CompositionLocal r2 = (androidx.compose.runtime.CompositionLocal) r2
            r4 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r15 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r4, r15)
            java.lang.Object r2 = r0.consume(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r32)
            androidx.compose.ui.unit.Dp r2 = (androidx.compose.ui.unit.Dp) r2
            float r2 = r2.m6313unboximpl()
            float r2 = r2 + r3
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            r3 = 2
            androidx.compose.runtime.ProvidedValue[] r3 = new androidx.compose.runtime.ProvidedValue[r3]
            androidx.compose.runtime.ProvidableCompositionLocal r4 = androidx.compose.material3.ContentColorKt.getLocalContentColor()
            androidx.compose.ui.graphics.Color r10 = androidx.compose.ui.graphics.Color.m3830boximpl(r10)
            androidx.compose.runtime.ProvidedValue r4 = r4.provides(r10)
            r3[r5] = r4
            androidx.compose.ui.unit.Dp r4 = androidx.compose.ui.unit.Dp.m6297boximpl(r2)
            androidx.compose.runtime.ProvidedValue r1 = r1.provides(r4)
            r4 = 1
            r3[r4] = r1
            androidx.compose.material3.SurfaceKt$Surface$4 r1 = new androidx.compose.material3.SurfaceKt$Surface$4
            r5 = r1
            r10 = r2
            r11 = r12
            r12 = r18
            r2 = r4
            r15 = r19
            r17 = r31
            r5.<init>(r6, r7, r8, r10, r11, r12, r13, r14, r15, r16, r17)
            r4 = 54
            r5 = 712720927(0x2a7b421f, float:2.2316219E-13)
            androidx.compose.runtime.internal.ComposableLambda r1 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r5, r2, r1, r0, r4)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            int r2 = androidx.compose.runtime.ProvidedValue.$stable
            r2 = r2 | 48
            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(r3, r1, r0, r2)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto Lec
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lec:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r32)
            return
    }

    /* renamed from: Surface-o_FOJdg  reason: not valid java name */
    public static final void m2226Surfaceo_FOJdg(kotlin.jvm.functions.Function0<kotlin.Unit> r17, androidx.compose.ui.Modifier r18, boolean r19, androidx.compose.ui.graphics.Shape r20, long r21, long r23, float r25, float r26, androidx.compose.foundation.BorderStroke r27, androidx.compose.foundation.interaction.MutableInteractionSource r28, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r29, androidx.compose.runtime.Composer r30, int r31, int r32, int r33) {
            r0 = r30
            r1 = r31
            r2 = r33
            java.lang.String r3 = "C(Surface)P(7,6,4,9,1:c#ui.graphics.Color,3:c#ui.graphics.Color,10:c#ui.unit.Dp,8:c#ui.unit.Dp!1,5)196@10536L11,197@10583L22,*204@10857L7,208@11030L853,205@10886L997:Surface.kt#uh7d8r"
            r4 = -789752804(0xffffffffd0ed541c, float:-3.18537E10)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r4, r3)
            r3 = r2 & 2
            if (r3 == 0) goto L18
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r3 = (androidx.compose.ui.Modifier) r3
            r6 = r3
            goto L1a
        L18:
            r6 = r18
        L1a:
            r3 = r2 & 4
            if (r3 == 0) goto L20
            r13 = 1
            goto L22
        L20:
            r13 = r19
        L22:
            r3 = r2 & 8
            if (r3 == 0) goto L2c
            androidx.compose.ui.graphics.Shape r3 = androidx.compose.ui.graphics.RectangleShapeKt.getRectangleShape()
            r7 = r3
            goto L2e
        L2c:
            r7 = r20
        L2e:
            r3 = r2 & 16
            if (r3 == 0) goto L3e
            androidx.compose.material3.MaterialTheme r3 = androidx.compose.material3.MaterialTheme.INSTANCE
            r5 = 6
            androidx.compose.material3.ColorScheme r3 = r3.getColorScheme(r0, r5)
            long r8 = r3.m1595getSurface0d7_KjU()
            goto L40
        L3e:
            r8 = r21
        L40:
            r3 = r2 & 32
            if (r3 == 0) goto L4d
            int r3 = r1 >> 12
            r3 = r3 & 14
            long r10 = androidx.compose.material3.ColorSchemeKt.m1609contentColorForek8zF_U(r8, r0, r3)
            goto L4f
        L4d:
            r10 = r23
        L4f:
            r3 = r2 & 64
            r5 = 0
            if (r3 == 0) goto L5a
            float r3 = (float) r5
            float r3 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r3)
            goto L5c
        L5a:
            r3 = r25
        L5c:
            r12 = r2 & 128(0x80, float:1.8E-43)
            if (r12 == 0) goto L68
            float r12 = (float) r5
            float r12 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r12)
            r16 = r12
            goto L6a
        L68:
            r16 = r26
        L6a:
            r12 = r2 & 256(0x100, float:3.59E-43)
            r14 = 0
            if (r12 == 0) goto L71
            r12 = r14
            goto L73
        L71:
            r12 = r27
        L73:
            r2 = r2 & 512(0x200, float:7.17E-43)
            if (r2 == 0) goto L78
            goto L7a
        L78:
            r14 = r28
        L7a:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L87
            java.lang.String r2 = "androidx.compose.material3.Surface (Surface.kt:203)"
            r15 = r32
            androidx.compose.runtime.ComposerKt.traceEventStart(r4, r1, r15, r2)
        L87:
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Dp> r1 = androidx.compose.material3.SurfaceKt.LocalAbsoluteTonalElevation
            r2 = r1
            androidx.compose.runtime.CompositionLocal r2 = (androidx.compose.runtime.CompositionLocal) r2
            r4 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r15 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r4, r15)
            java.lang.Object r2 = r0.consume(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r30)
            androidx.compose.ui.unit.Dp r2 = (androidx.compose.ui.unit.Dp) r2
            float r2 = r2.m6313unboximpl()
            float r2 = r2 + r3
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            r3 = 2
            androidx.compose.runtime.ProvidedValue[] r3 = new androidx.compose.runtime.ProvidedValue[r3]
            androidx.compose.runtime.ProvidableCompositionLocal r4 = androidx.compose.material3.ContentColorKt.getLocalContentColor()
            androidx.compose.ui.graphics.Color r10 = androidx.compose.ui.graphics.Color.m3830boximpl(r10)
            androidx.compose.runtime.ProvidedValue r4 = r4.provides(r10)
            r3[r5] = r4
            androidx.compose.ui.unit.Dp r4 = androidx.compose.ui.unit.Dp.m6297boximpl(r2)
            androidx.compose.runtime.ProvidedValue r1 = r1.provides(r4)
            r4 = 1
            r3[r4] = r1
            androidx.compose.material3.SurfaceKt$Surface$2 r1 = new androidx.compose.material3.SurfaceKt$Surface$2
            r5 = r1
            r10 = r2
            r11 = r12
            r12 = r14
            r14 = r17
            r2 = r4
            r15 = r16
            r16 = r29
            r5.<init>(r6, r7, r8, r10, r11, r12, r13, r14, r15, r16)
            r4 = 54
            r5 = 1279702876(0x4c46b75c, float:5.209227E7)
            androidx.compose.runtime.internal.ComposableLambda r1 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r5, r2, r1, r0, r4)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            int r2 = androidx.compose.runtime.ProvidedValue.$stable
            r2 = r2 | 48
            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(r3, r1, r0, r2)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto Led
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Led:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r30)
            return
    }

    /* renamed from: access$surface-XO-JAsU  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.Modifier m2227access$surfaceXOJAsU(androidx.compose.ui.Modifier r0, androidx.compose.ui.graphics.Shape r1, long r2, androidx.compose.foundation.BorderStroke r4, float r5) {
            androidx.compose.ui.Modifier r0 = m2229surfaceXOJAsU(r0, r1, r2, r4, r5)
            return r0
    }

    /* renamed from: access$surfaceColorAtElevation-CLU3JFs  reason: not valid java name */
    public static final /* synthetic */ long m2228access$surfaceColorAtElevationCLU3JFs(long r0, float r2, androidx.compose.runtime.Composer r3, int r4) {
            long r0 = m2230surfaceColorAtElevationCLU3JFs(r0, r2, r3, r4)
            return r0
    }

    public static final androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Dp> getLocalAbsoluteTonalElevation() {
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Dp> r0 = androidx.compose.material3.SurfaceKt.LocalAbsoluteTonalElevation
            return r0
    }

    /* renamed from: surface-XO-JAsU  reason: not valid java name */
    private static final androidx.compose.ui.Modifier m2229surfaceXOJAsU(androidx.compose.ui.Modifier r23, androidx.compose.ui.graphics.Shape r24, long r25, androidx.compose.foundation.BorderStroke r27, float r28) {
            r13 = r24
            r6 = r27
            r0 = 0
            int r0 = (r28 > r0 ? 1 : (r28 == r0 ? 0 : -1))
            if (r0 <= 0) goto L2e
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r21 = 124895(0x1e7df, float:1.75015E-40)
            r22 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r18 = 0
            r20 = 0
            r6 = r28
            r13 = r24
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.graphics.GraphicsLayerModifierKt.m4001graphicsLayerAp8cVGQ$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r13, r14, r15, r16, r18, r20, r21, r22)
            goto L32
        L2e:
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
        L32:
            r1 = r23
            androidx.compose.ui.Modifier r0 = r1.then(r0)
            r1 = r27
            if (r1 == 0) goto L47
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            r3 = r24
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.BorderKt.border(r2, r1, r3)
            goto L4d
        L47:
            r3 = r24
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
        L4d:
            androidx.compose.ui.Modifier r0 = r0.then(r1)
            r1 = r25
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.BackgroundKt.m235backgroundbw27NRU(r0, r1, r3)
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.draw.ClipKt.clip(r0, r3)
            return r0
    }

    /* renamed from: surfaceColorAtElevation-CLU3JFs  reason: not valid java name */
    private static final long m2230surfaceColorAtElevationCLU3JFs(long r8, float r10, androidx.compose.runtime.Composer r11, int r12) {
            java.lang.String r0 = "C(surfaceColorAtElevation)P(0:c#ui.graphics.Color,1:c#ui.unit.Dp)465@24025L11,465@24037L37:Surface.kt#uh7d8r"
            r1 = -2079918090(0xffffffff8406f7f6, float:-1.5865482E-36)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.surfaceColorAtElevation (Surface.kt:465)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r12, r0, r2)
        L14:
            androidx.compose.material3.MaterialTheme r0 = androidx.compose.material3.MaterialTheme.INSTANCE
            r1 = 6
            androidx.compose.material3.ColorScheme r2 = r0.getColorScheme(r11, r1)
            int r12 = r12 << 3
            r7 = r12 & 1008(0x3f0, float:1.413E-42)
            r3 = r8
            r5 = r10
            r6 = r11
            long r8 = androidx.compose.material3.ColorSchemeKt.m1607applyTonalElevationRFCenO8(r2, r3, r5, r6, r7)
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L2f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2f:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            return r8
    }
}
