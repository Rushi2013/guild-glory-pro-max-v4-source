package androidx.compose.ui.text;
/* compiled from: TextMeasurerHelper.kt */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0005\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"DefaultCacheSize", "", "rememberTextMeasurer", "Landroidx/compose/ui/text/TextMeasurer;", "cacheSize", "(ILandroidx/compose/runtime/Composer;II)Landroidx/compose/ui/text/TextMeasurer;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextMeasurerHelperKt {
    private static final int DefaultCacheSize = 8;

    static {
            return
    }

    public static final androidx.compose.ui.text.TextMeasurer rememberTextMeasurer(int r6, androidx.compose.runtime.Composer r7, int r8, int r9) {
            java.lang.String r0 = "C(rememberTextMeasurer)46@1995L7,47@2034L7,48@2089L7,50@2109L151:TextMeasurerHelper.kt#ruzxt2"
            r1 = 1538166871(0x5bae9057, float:9.82707E16)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r1, r0)
            r0 = 1
            r9 = r9 & r0
            if (r9 == 0) goto Le
            int r6 = androidx.compose.ui.text.TextMeasurerHelperKt.DefaultCacheSize
        Le:
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L1a
            r9 = -1
            java.lang.String r2 = "androidx.compose.ui.text.rememberTextMeasurer (TextMeasurerHelper.kt:45)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r8, r9, r2)
        L1a:
            androidx.compose.runtime.ProvidableCompositionLocal r9 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalFontFamilyResolver()
            androidx.compose.runtime.CompositionLocal r9 = (androidx.compose.runtime.CompositionLocal) r9
            r1 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r2 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r1, r2)
            java.lang.Object r9 = r7.consume(r9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            androidx.compose.ui.text.font.FontFamily$Resolver r9 = (androidx.compose.ui.text.font.FontFamily.Resolver) r9
            androidx.compose.runtime.ProvidableCompositionLocal r3 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            androidx.compose.runtime.CompositionLocal r3 = (androidx.compose.runtime.CompositionLocal) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r1, r2)
            java.lang.Object r3 = r7.consume(r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            androidx.compose.ui.unit.Density r3 = (androidx.compose.ui.unit.Density) r3
            androidx.compose.runtime.ProvidableCompositionLocal r4 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()
            androidx.compose.runtime.CompositionLocal r4 = (androidx.compose.runtime.CompositionLocal) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r1, r2)
            java.lang.Object r1 = r7.consume(r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            androidx.compose.ui.unit.LayoutDirection r1 = (androidx.compose.ui.unit.LayoutDirection) r1
            r2 = 119404045(0x71df60d, float:1.1883675E-34)
            java.lang.String r4 = "CC(remember):TextMeasurerHelper.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r2, r4)
            boolean r2 = r7.changed(r9)
            boolean r4 = r7.changed(r3)
            r2 = r2 | r4
            boolean r4 = r7.changed(r1)
            r2 = r2 | r4
            r4 = r8 & 14
            r4 = r4 ^ 6
            r5 = 4
            if (r4 <= r5) goto L78
            boolean r4 = r7.changed(r6)
            if (r4 != 0) goto L7e
        L78:
            r8 = r8 & 6
            if (r8 != r5) goto L7d
            goto L7e
        L7d:
            r0 = 0
        L7e:
            r8 = r2 | r0
            java.lang.Object r0 = r7.rememberedValue()
            if (r8 != 0) goto L8e
            androidx.compose.runtime.Composer$Companion r8 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r8 = r8.getEmpty()
            if (r0 != r8) goto L96
        L8e:
            androidx.compose.ui.text.TextMeasurer r0 = new androidx.compose.ui.text.TextMeasurer
            r0.<init>(r9, r3, r1, r6)
            r7.updateRememberedValue(r0)
        L96:
            androidx.compose.ui.text.TextMeasurer r0 = (androidx.compose.ui.text.TextMeasurer) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto La4
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        La4:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            return r0
    }
}
