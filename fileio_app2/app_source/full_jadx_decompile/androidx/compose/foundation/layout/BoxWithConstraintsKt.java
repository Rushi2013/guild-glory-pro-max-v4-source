package androidx.compose.foundation.layout;
/* compiled from: BoxWithConstraints.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aN\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072!\u0010\b\u001a\u001d\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t¢\u0006\u0002\b\u000b¢\u0006\u0002\b\f¢\u0006\u0002\b\rH\u0007¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, d2 = {"BoxWithConstraints", "", "modifier", "Landroidx/compose/ui/Modifier;", "contentAlignment", "Landroidx/compose/ui/Alignment;", "propagateMinConstraints", "", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/BoxWithConstraintsScope;", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/ui/UiComposable;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Alignment;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "foundation-layout_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BoxWithConstraintsKt {
    public static final void BoxWithConstraints(androidx.compose.ui.Modifier r8, androidx.compose.ui.Alignment r9, boolean r10, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.BoxWithConstraintsScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r11, androidx.compose.runtime.Composer r12, int r13, int r14) {
            r0 = 1781813501(0x6a3450fd, float:5.4497276E25)
            androidx.compose.runtime.Composer r12 = r12.startRestartGroup(r0)
            java.lang.String r1 = "C(BoxWithConstraints)P(2,1,3)66@3288L218,66@3261L245:BoxWithConstraints.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r1)
            r1 = r14 & 1
            if (r1 == 0) goto L13
            r2 = r13 | 6
            goto L23
        L13:
            r2 = r13 & 6
            if (r2 != 0) goto L22
            boolean r2 = r12.changed(r8)
            if (r2 == 0) goto L1f
            r2 = 4
            goto L20
        L1f:
            r2 = 2
        L20:
            r2 = r2 | r13
            goto L23
        L22:
            r2 = r13
        L23:
            r3 = r14 & 2
            if (r3 == 0) goto L2a
            r2 = r2 | 48
            goto L3a
        L2a:
            r4 = r13 & 48
            if (r4 != 0) goto L3a
            boolean r4 = r12.changed(r9)
            if (r4 == 0) goto L37
            r4 = 32
            goto L39
        L37:
            r4 = 16
        L39:
            r2 = r2 | r4
        L3a:
            r4 = r14 & 4
            if (r4 == 0) goto L41
            r2 = r2 | 384(0x180, float:5.38E-43)
            goto L51
        L41:
            r5 = r13 & 384(0x180, float:5.38E-43)
            if (r5 != 0) goto L51
            boolean r5 = r12.changed(r10)
            if (r5 == 0) goto L4e
            r5 = 256(0x100, float:3.59E-43)
            goto L50
        L4e:
            r5 = 128(0x80, float:1.8E-43)
        L50:
            r2 = r2 | r5
        L51:
            r5 = r14 & 8
            r6 = 2048(0x800, float:2.87E-42)
            if (r5 == 0) goto L5a
            r2 = r2 | 3072(0xc00, float:4.305E-42)
            goto L69
        L5a:
            r5 = r13 & 3072(0xc00, float:4.305E-42)
            if (r5 != 0) goto L69
            boolean r5 = r12.changedInstance(r11)
            if (r5 == 0) goto L66
            r5 = r6
            goto L68
        L66:
            r5 = 1024(0x400, float:1.435E-42)
        L68:
            r2 = r2 | r5
        L69:
            r5 = r2 & 1171(0x493, float:1.641E-42)
            r7 = 1170(0x492, float:1.64E-42)
            if (r5 != r7) goto L7d
            boolean r5 = r12.getSkipping()
            if (r5 != 0) goto L76
            goto L7d
        L76:
            r12.skipToGroupEnd()
        L79:
            r2 = r8
            r3 = r9
            r4 = r10
            goto Le0
        L7d:
            if (r1 == 0) goto L83
            androidx.compose.ui.Modifier$Companion r8 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r8 = (androidx.compose.ui.Modifier) r8
        L83:
            if (r3 == 0) goto L8b
            androidx.compose.ui.Alignment$Companion r9 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r9 = r9.getTopStart()
        L8b:
            r1 = 0
            if (r4 == 0) goto L8f
            r10 = r1
        L8f:
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L9b
            r3 = -1
            java.lang.String r4 = "androidx.compose.foundation.layout.BoxWithConstraints (BoxWithConstraints.kt:64)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r2, r3, r4)
        L9b:
            androidx.compose.ui.layout.MeasurePolicy r0 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r9, r10)
            r3 = 2066127113(0x7b269909, float:8.650252E35)
            java.lang.String r4 = "CC(remember):BoxWithConstraints.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r3, r4)
            r3 = r2 & 7168(0x1c00, float:1.0045E-41)
            if (r3 != r6) goto Lad
            r3 = 1
            goto Lae
        Lad:
            r3 = r1
        Lae:
            boolean r4 = r12.changed(r0)
            r3 = r3 | r4
            java.lang.Object r4 = r12.rememberedValue()
            if (r3 != 0) goto Lc1
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r4 != r3) goto Lcc
        Lc1:
            androidx.compose.foundation.layout.BoxWithConstraintsKt$BoxWithConstraints$1$1 r3 = new androidx.compose.foundation.layout.BoxWithConstraintsKt$BoxWithConstraints$1$1
            r3.<init>(r0, r11)
            r4 = r3
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r12.updateRememberedValue(r4)
        Lcc:
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            r0 = r2 & 14
            androidx.compose.ui.layout.SubcomposeLayoutKt.SubcomposeLayout(r8, r4, r12, r0, r1)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L79
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L79
        Le0:
            androidx.compose.runtime.ScopeUpdateScope r8 = r12.endRestartGroup()
            if (r8 == 0) goto Lf4
            androidx.compose.foundation.layout.BoxWithConstraintsKt$BoxWithConstraints$2 r9 = new androidx.compose.foundation.layout.BoxWithConstraintsKt$BoxWithConstraints$2
            r1 = r9
            r5 = r11
            r6 = r13
            r7 = r14
            r1.<init>(r2, r3, r4, r5, r6, r7)
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            r8.updateScope(r9)
        Lf4:
            return
    }
}
