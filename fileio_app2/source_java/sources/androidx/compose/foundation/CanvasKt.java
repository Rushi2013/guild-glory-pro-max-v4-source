package androidx.compose.foundation;
/* compiled from: Canvas.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a.\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0007H\u0007¢\u0006\u0002\u0010\b\u001a6\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0007H\u0007¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Canvas", "", "modifier", "Landroidx/compose/ui/Modifier;", "onDraw", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "contentDescription", "", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CanvasKt {
    public static final void Canvas(androidx.compose.ui.Modifier r5, java.lang.String r6, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> r7, androidx.compose.runtime.Composer r8, int r9) {
            r0 = -1162737955(0xffffffffbab206dd, float:-0.0013582368)
            androidx.compose.runtime.Composer r8 = r8.startRestartGroup(r0)
            java.lang.String r1 = "C(Canvas)P(1)63@3176L48,63@3131L94:Canvas.kt#71ulvw"
            androidx.compose.runtime.ComposerKt.sourceInformation(r8, r1)
            r1 = r9 & 6
            if (r1 != 0) goto L1b
            boolean r1 = r8.changed(r5)
            if (r1 == 0) goto L18
            r1 = 4
            goto L19
        L18:
            r1 = 2
        L19:
            r1 = r1 | r9
            goto L1c
        L1b:
            r1 = r9
        L1c:
            r2 = r9 & 48
            r3 = 32
            if (r2 != 0) goto L2d
            boolean r2 = r8.changed(r6)
            if (r2 == 0) goto L2a
            r2 = r3
            goto L2c
        L2a:
            r2 = 16
        L2c:
            r1 = r1 | r2
        L2d:
            r2 = r9 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L3d
            boolean r2 = r8.changedInstance(r7)
            if (r2 == 0) goto L3a
            r2 = 256(0x100, float:3.59E-43)
            goto L3c
        L3a:
            r2 = 128(0x80, float:1.8E-43)
        L3c:
            r1 = r1 | r2
        L3d:
            r2 = r1 & 147(0x93, float:2.06E-43)
            r4 = 146(0x92, float:2.05E-43)
            if (r2 != r4) goto L4e
            boolean r2 = r8.getSkipping()
            if (r2 != 0) goto L4a
            goto L4e
        L4a:
            r8.skipToGroupEnd()
            goto L9e
        L4e:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L5a
            r2 = -1
            java.lang.String r4 = "androidx.compose.foundation.Canvas (Canvas.kt:63)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r4)
        L5a:
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.draw.DrawModifierKt.drawBehind(r5, r7)
            r2 = 1782764706(0x6a42d4a2, float:5.8883935E25)
            java.lang.String r4 = "CC(remember):Canvas.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r2, r4)
            r1 = r1 & 112(0x70, float:1.57E-43)
            r2 = 1
            r4 = 0
            if (r1 != r3) goto L6e
            r1 = r2
            goto L6f
        L6e:
            r1 = r4
        L6f:
            java.lang.Object r3 = r8.rememberedValue()
            if (r1 != 0) goto L7d
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r3 != r1) goto L88
        L7d:
            androidx.compose.foundation.CanvasKt$Canvas$2$1 r1 = new androidx.compose.foundation.CanvasKt$Canvas$2$1
            r1.<init>(r6)
            r3 = r1
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r8.updateRememberedValue(r3)
        L88:
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            r1 = 0
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(r0, r4, r3, r2, r1)
            androidx.compose.foundation.layout.SpacerKt.Spacer(r0, r8, r4)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L9e
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L9e:
            androidx.compose.runtime.ScopeUpdateScope r8 = r8.endRestartGroup()
            if (r8 == 0) goto Lae
            androidx.compose.foundation.CanvasKt$Canvas$3 r0 = new androidx.compose.foundation.CanvasKt$Canvas$3
            r0.<init>(r5, r6, r7, r9)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r8.updateScope(r0)
        Lae:
            return
    }

    public static final void Canvas(androidx.compose.ui.Modifier r4, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> r5, androidx.compose.runtime.Composer r6, int r7) {
            r0 = -932836462(0xffffffffc8660b92, float:-235566.28)
            androidx.compose.runtime.Composer r6 = r6.startRestartGroup(r0)
            java.lang.String r1 = "C(Canvas)42@1876L35:Canvas.kt#71ulvw"
            androidx.compose.runtime.ComposerKt.sourceInformation(r6, r1)
            r1 = r7 & 6
            if (r1 != 0) goto L1b
            boolean r1 = r6.changed(r4)
            if (r1 == 0) goto L18
            r1 = 4
            goto L19
        L18:
            r1 = 2
        L19:
            r1 = r1 | r7
            goto L1c
        L1b:
            r1 = r7
        L1c:
            r2 = r7 & 48
            if (r2 != 0) goto L2c
            boolean r2 = r6.changedInstance(r5)
            if (r2 == 0) goto L29
            r2 = 32
            goto L2b
        L29:
            r2 = 16
        L2b:
            r1 = r1 | r2
        L2c:
            r2 = r1 & 19
            r3 = 18
            if (r2 != r3) goto L3d
            boolean r2 = r6.getSkipping()
            if (r2 != 0) goto L39
            goto L3d
        L39:
            r6.skipToGroupEnd()
            goto L5a
        L3d:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L49
            r2 = -1
            java.lang.String r3 = "androidx.compose.foundation.Canvas (Canvas.kt:42)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L49:
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.draw.DrawModifierKt.drawBehind(r4, r5)
            r1 = 0
            androidx.compose.foundation.layout.SpacerKt.Spacer(r0, r6, r1)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L5a
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L5a:
            androidx.compose.runtime.ScopeUpdateScope r6 = r6.endRestartGroup()
            if (r6 == 0) goto L6a
            androidx.compose.foundation.CanvasKt$Canvas$1 r0 = new androidx.compose.foundation.CanvasKt$Canvas$1
            r0.<init>(r4, r5, r7)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r6.updateScope(r0)
        L6a:
            return
    }
}
