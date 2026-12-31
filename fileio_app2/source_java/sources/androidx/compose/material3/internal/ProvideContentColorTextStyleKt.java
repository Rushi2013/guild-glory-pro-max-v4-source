package androidx.compose.material3.internal;
/* compiled from: ProvideContentColorTextStyle.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a5\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\bH\u0001ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000b"}, d2 = {"ProvideContentColorTextStyle", "", "contentColor", "Landroidx/compose/ui/graphics/Color;", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "ProvideContentColorTextStyle-3J-VO9M", "(JLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ProvideContentColorTextStyleKt {
    /* renamed from: ProvideContentColorTextStyle-3J-VO9M  reason: not valid java name */
    public static final void m2583ProvideContentColorTextStyle3JVO9M(long r7, androidx.compose.ui.text.TextStyle r9, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r10, androidx.compose.runtime.Composer r11, int r12) {
            r0 = -716124955(0xffffffffd550cce5, float:-1.4348652E13)
            androidx.compose.runtime.Composer r11 = r11.startRestartGroup(r0)
            java.lang.String r1 = "C(ProvideContentColorTextStyle)P(1:c#ui.graphics.Color,2)39@1423L7,40@1452L151:ProvideContentColorTextStyle.kt#mqatfk"
            androidx.compose.runtime.ComposerKt.sourceInformation(r11, r1)
            r1 = r12 & 6
            r2 = 2
            if (r1 != 0) goto L1c
            boolean r1 = r11.changed(r7)
            if (r1 == 0) goto L19
            r1 = 4
            goto L1a
        L19:
            r1 = r2
        L1a:
            r1 = r1 | r12
            goto L1d
        L1c:
            r1 = r12
        L1d:
            r3 = r12 & 48
            if (r3 != 0) goto L2d
            boolean r3 = r11.changed(r9)
            if (r3 == 0) goto L2a
            r3 = 32
            goto L2c
        L2a:
            r3 = 16
        L2c:
            r1 = r1 | r3
        L2d:
            r3 = r12 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L3d
            boolean r3 = r11.changedInstance(r10)
            if (r3 == 0) goto L3a
            r3 = 256(0x100, float:3.59E-43)
            goto L3c
        L3a:
            r3 = 128(0x80, float:1.8E-43)
        L3c:
            r1 = r1 | r3
        L3d:
            r3 = r1 & 147(0x93, float:2.06E-43)
            r4 = 146(0x92, float:2.05E-43)
            if (r3 != r4) goto L4e
            boolean r3 = r11.getSkipping()
            if (r3 != 0) goto L4a
            goto L4e
        L4a:
            r11.skipToGroupEnd()
            goto La4
        L4e:
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L5a
            r3 = -1
            java.lang.String r4 = "androidx.compose.material3.internal.ProvideContentColorTextStyle (ProvideContentColorTextStyle.kt:38)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r3, r4)
        L5a:
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.material3.TextKt.getLocalTextStyle()
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            r3 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r4 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r3, r4)
            java.lang.Object r0 = r11.consume(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.ui.text.TextStyle r0 = (androidx.compose.ui.text.TextStyle) r0
            androidx.compose.ui.text.TextStyle r0 = r0.merge(r9)
            androidx.compose.runtime.ProvidedValue[] r2 = new androidx.compose.runtime.ProvidedValue[r2]
            androidx.compose.runtime.ProvidableCompositionLocal r3 = androidx.compose.material3.ContentColorKt.getLocalContentColor()
            androidx.compose.ui.graphics.Color r4 = androidx.compose.ui.graphics.Color.m3830boximpl(r7)
            androidx.compose.runtime.ProvidedValue r3 = r3.provides(r4)
            r4 = 0
            r2[r4] = r3
            androidx.compose.runtime.ProvidableCompositionLocal r3 = androidx.compose.material3.TextKt.getLocalTextStyle()
            androidx.compose.runtime.ProvidedValue r0 = r3.provides(r0)
            r3 = 1
            r2[r3] = r0
            int r0 = androidx.compose.runtime.ProvidedValue.$stable
            int r1 = r1 >> 3
            r1 = r1 & 112(0x70, float:1.57E-43)
            r0 = r0 | r1
            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(r2, r10, r11, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto La4
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        La4:
            androidx.compose.runtime.ScopeUpdateScope r11 = r11.endRestartGroup()
            if (r11 == 0) goto Lb9
            androidx.compose.material3.internal.ProvideContentColorTextStyleKt$ProvideContentColorTextStyle$1 r6 = new androidx.compose.material3.internal.ProvideContentColorTextStyleKt$ProvideContentColorTextStyle$1
            r0 = r6
            r1 = r7
            r3 = r9
            r4 = r10
            r5 = r12
            r0.<init>(r1, r3, r4, r5)
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r11.updateScope(r6)
        Lb9:
            return
    }
}
