package androidx.compose.ui.res;
/* compiled from: PainterResources.android.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002\u001a1\u0010\n\u001a\u00020\u000b2\n\u0010\f\u001a\u00060\rR\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0003¢\u0006\u0002\u0010\u000f\u001a\u0017\u0010\u0010\u001a\u00020\u00112\b\b\u0001\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0002\u0010\u0012\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"errorMessage", "", "loadImageBitmapResource", "Landroidx/compose/ui/graphics/ImageBitmap;", "path", "", "res", "Landroid/content/res/Resources;", "id", "", "loadVectorResource", "Landroidx/compose/ui/graphics/vector/ImageVector;", "theme", "Landroid/content/res/Resources$Theme;", "changingConfigurations", "(Landroid/content/res/Resources$Theme;Landroid/content/res/Resources;IILandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/vector/ImageVector;", "painterResource", "Landroidx/compose/ui/graphics/painter/Painter;", "(ILandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/painter/Painter;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PainterResources_androidKt {
    private static final java.lang.String errorMessage = "Only VectorDrawables and rasterized asset types are supported ex. PNG, JPG, WEBP";

    private static final androidx.compose.ui.graphics.ImageBitmap loadImageBitmapResource(java.lang.CharSequence r2, android.content.res.Resources r3, int r4) {
            androidx.compose.ui.graphics.ImageBitmap$Companion r0 = androidx.compose.ui.graphics.ImageBitmap.Companion     // Catch: java.lang.Exception -> L7
            androidx.compose.ui.graphics.ImageBitmap r2 = androidx.compose.ui.res.ImageResources_androidKt.imageResource(r0, r3, r4)     // Catch: java.lang.Exception -> L7
            return r2
        L7:
            r3 = move-exception
            androidx.compose.ui.res.ResourceResolutionException r4 = new androidx.compose.ui.res.ResourceResolutionException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Error attempting to load resource: "
            r0.<init>(r1)
            java.lang.StringBuilder r2 = r0.append(r2)
            java.lang.String r2 = r2.toString()
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            r4.<init>(r2, r3)
            throw r4
    }

    private static final androidx.compose.ui.graphics.vector.ImageVector loadVectorResource(android.content.res.Resources.Theme r3, android.content.res.Resources r4, int r5, int r6, androidx.compose.runtime.Composer r7, int r8) {
            java.lang.String r0 = "C(loadVectorResource)P(3,2,1)92@3720L7:PainterResources.android.kt#ccshc7"
            r1 = 21855625(0x14d7d89, float:3.774262E-38)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.ui.res.loadVectorResource (PainterResources.android.kt:91)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r8, r0, r2)
        L14:
            androidx.compose.runtime.ProvidableCompositionLocal r8 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalImageVectorCache()
            androidx.compose.runtime.CompositionLocal r8 = (androidx.compose.runtime.CompositionLocal) r8
            r0 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r1 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r0, r1)
            java.lang.Object r8 = r7.consume(r8)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            androidx.compose.ui.res.ImageVectorCache r8 = (androidx.compose.ui.res.ImageVectorCache) r8
            androidx.compose.ui.res.ImageVectorCache$Key r0 = new androidx.compose.ui.res.ImageVectorCache$Key
            r0.<init>(r3, r5)
            androidx.compose.ui.res.ImageVectorCache$ImageVectorEntry r1 = r8.get(r0)
            if (r1 != 0) goto L5e
            android.content.res.XmlResourceParser r5 = r4.getXml(r5)
            r1 = r5
            org.xmlpull.v1.XmlPullParser r1 = (org.xmlpull.v1.XmlPullParser) r1
            org.xmlpull.v1.XmlPullParser r1 = androidx.compose.ui.graphics.vector.compat.XmlVectorParser_androidKt.seekToStartTag(r1)
            java.lang.String r1 = r1.getName()
            java.lang.String r2 = "vector"
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 == 0) goto L56
            androidx.compose.ui.res.ImageVectorCache$ImageVectorEntry r1 = androidx.compose.ui.res.VectorResources_androidKt.loadVectorResourceInner(r3, r4, r5, r6)
            r8.set(r0, r1)
            goto L5e
        L56:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Only VectorDrawables and rasterized asset types are supported ex. PNG, JPG, WEBP"
            r3.<init>(r4)
            throw r3
        L5e:
            androidx.compose.ui.graphics.vector.ImageVector r3 = r1.getImageVector()
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L6b
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L6b:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            return r3
    }

    public static final androidx.compose.ui.graphics.painter.Painter painterResource(int r11, androidx.compose.runtime.Composer r12, int r13) {
            java.lang.String r0 = "C(painterResource)58@2487L7,61@2609L7,63@2696L7:PainterResources.android.kt#ccshc7"
            r1 = 473971343(0x1c403a8f, float:6.3603156E-22)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.ui.res.painterResource (PainterResources.android.kt:57)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r13, r0, r2)
        L14:
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalContext()
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            r1 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r2 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r1, r2)
            java.lang.Object r0 = r12.consume(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            android.content.Context r0 = (android.content.Context) r0
            androidx.compose.runtime.ProvidableCompositionLocal r3 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalConfiguration()
            androidx.compose.runtime.CompositionLocal r3 = (androidx.compose.runtime.CompositionLocal) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r1, r2)
            r12.consume(r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            android.content.res.Resources r5 = r0.getResources()
            androidx.compose.runtime.ProvidableCompositionLocal r3 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalResourceIdCache()
            androidx.compose.runtime.CompositionLocal r3 = (androidx.compose.runtime.CompositionLocal) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r1, r2)
            java.lang.Object r1 = r12.consume(r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.ui.res.ResourceIdCache r1 = (androidx.compose.ui.res.ResourceIdCache) r1
            android.util.TypedValue r1 = r1.resolveResourcePath(r5, r11)
            java.lang.CharSequence r2 = r1.string
            r3 = 1
            r10 = 0
            if (r2 == 0) goto L8b
            java.lang.String r4 = ".xml"
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r6 = 2
            r7 = 0
            boolean r4 = kotlin.text.StringsKt.endsWith$default(r2, r4, r10, r6, r7)
            if (r4 != r3) goto L8b
            r2 = -803040357(0xffffffffd022939b, float:-1.091033E10)
            r12.startReplaceGroup(r2)
            java.lang.String r2 = "69@2937L72,70@3018L34"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r2)
            android.content.res.Resources$Theme r4 = r0.getTheme()
            int r7 = r1.changingConfigurations
            int r13 = r13 << 6
            r9 = r13 & 896(0x380, float:1.256E-42)
            r6 = r11
            r8 = r12
            androidx.compose.ui.graphics.vector.ImageVector r11 = loadVectorResource(r4, r5, r6, r7, r8, r9)
            androidx.compose.ui.graphics.vector.VectorPainter r11 = androidx.compose.ui.graphics.vector.VectorPainterKt.rememberVectorPainter(r11, r12, r10)
            r12.endReplaceGroup()
            androidx.compose.ui.graphics.painter.Painter r11 = (androidx.compose.ui.graphics.painter.Painter) r11
            goto Lec
        L8b:
            r1 = -802884675(0xffffffffd024f3bd, float:-1.1069748E10)
            r12.startReplaceGroup(r1)
            java.lang.String r1 = "73@3138L96"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r1)
            android.content.res.Resources$Theme r0 = r0.getTheme()
            r1 = -1411370574(0xffffffffabe031b2, float:-1.592995E-12)
            java.lang.String r4 = "CC(remember):PainterResources.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r1, r4)
            boolean r1 = r12.changed(r2)
            r4 = r13 & 14
            r4 = r4 ^ 6
            r6 = 4
            if (r4 <= r6) goto Lb3
            boolean r4 = r12.changed(r11)
            if (r4 != 0) goto Lb9
        Lb3:
            r13 = r13 & 6
            if (r13 != r6) goto Lb8
            goto Lb9
        Lb8:
            r3 = r10
        Lb9:
            r13 = r1 | r3
            boolean r0 = r12.changed(r0)
            r13 = r13 | r0
            java.lang.Object r0 = r12.rememberedValue()
            if (r13 != 0) goto Lce
            androidx.compose.runtime.Composer$Companion r13 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r13 = r13.getEmpty()
            if (r0 != r13) goto Ld5
        Lce:
            androidx.compose.ui.graphics.ImageBitmap r0 = loadImageBitmapResource(r2, r5, r11)
            r12.updateRememberedValue(r0)
        Ld5:
            r2 = r0
            androidx.compose.ui.graphics.ImageBitmap r2 = (androidx.compose.ui.graphics.ImageBitmap) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.ui.graphics.painter.BitmapPainter r11 = new androidx.compose.ui.graphics.painter.BitmapPainter
            r7 = 6
            r8 = 0
            r3 = 0
            r5 = 0
            r1 = r11
            r1.<init>(r2, r3, r5, r7, r8)
            r12.endReplaceGroup()
            androidx.compose.ui.graphics.painter.Painter r11 = (androidx.compose.ui.graphics.painter.Painter) r11
        Lec:
            boolean r13 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r13 == 0) goto Lf5
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lf5:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            return r11
    }
}
