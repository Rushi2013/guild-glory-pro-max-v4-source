package androidx.compose.ui.res;
/* compiled from: VectorResources.android.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a0\u0010\u0000\u001a\u00020\u00012\u000e\b\u0002\u0010\u0002\u001a\b\u0018\u00010\u0003R\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0000\u001a*\u0010\n\u001a\u00020\u000b*\u00020\f2\u000e\b\u0002\u0010\u0002\u001a\b\u0018\u00010\u0003R\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\t\u001a\u001b\u0010\n\u001a\u00020\u000b*\u00020\f2\b\b\u0001\u0010\u000e\u001a\u00020\tH\u0007¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, d2 = {"loadVectorResourceInner", "Landroidx/compose/ui/res/ImageVectorCache$ImageVectorEntry;", "theme", "Landroid/content/res/Resources$Theme;", "Landroid/content/res/Resources;", "res", "parser", "Landroid/content/res/XmlResourceParser;", "changingConfigurations", "", "vectorResource", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Landroidx/compose/ui/graphics/vector/ImageVector$Companion;", "resId", "id", "(Landroidx/compose/ui/graphics/vector/ImageVector$Companion;ILandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/vector/ImageVector;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class VectorResources_androidKt {
    public static final androidx.compose.ui.res.ImageVectorCache.ImageVectorEntry loadVectorResourceInner(android.content.res.Resources.Theme r10, android.content.res.Resources r11, android.content.res.XmlResourceParser r12, int r13) throws org.xmlpull.v1.XmlPullParserException {
            r0 = r12
            org.xmlpull.v1.XmlPullParser r0 = (org.xmlpull.v1.XmlPullParser) r0
            android.util.AttributeSet r7 = android.util.Xml.asAttributeSet(r0)
            androidx.compose.ui.graphics.vector.compat.AndroidVectorParser r8 = new androidx.compose.ui.graphics.vector.compat.AndroidVectorParser
            r1 = 2
            r2 = 0
            r3 = 0
            r8.<init>(r0, r3, r1, r2)
            androidx.compose.ui.graphics.vector.ImageVector$Builder r9 = androidx.compose.ui.graphics.vector.compat.XmlVectorParser_androidKt.createVectorImageBuilder(r8, r11, r10, r7)
            r6 = r3
        L14:
            boolean r1 = androidx.compose.ui.graphics.vector.compat.XmlVectorParser_androidKt.isAtEnd(r0)
            if (r1 != 0) goto L27
            r1 = r8
            r2 = r11
            r3 = r7
            r4 = r10
            r5 = r9
            int r6 = androidx.compose.ui.graphics.vector.compat.XmlVectorParser_androidKt.parseCurrentVectorNode(r1, r2, r3, r4, r5, r6)
            r12.next()
            goto L14
        L27:
            androidx.compose.ui.res.ImageVectorCache$ImageVectorEntry r10 = new androidx.compose.ui.res.ImageVectorCache$ImageVectorEntry
            androidx.compose.ui.graphics.vector.ImageVector r11 = r9.build()
            r10.<init>(r11, r13)
            return r10
    }

    public static /* synthetic */ androidx.compose.ui.res.ImageVectorCache.ImageVectorEntry loadVectorResourceInner$default(android.content.res.Resources.Theme r0, android.content.res.Resources r1, android.content.res.XmlResourceParser r2, int r3, int r4, java.lang.Object r5) throws org.xmlpull.v1.XmlPullParserException {
            r4 = r4 & 1
            if (r4 == 0) goto L5
            r0 = 0
        L5:
            androidx.compose.ui.res.ImageVectorCache$ImageVectorEntry r0 = loadVectorResourceInner(r0, r1, r2, r3)
            return r0
    }

    public static final androidx.compose.ui.graphics.vector.ImageVector vectorResource(androidx.compose.ui.graphics.vector.ImageVector.Companion r6, int r7, androidx.compose.runtime.Composer r8, int r9) {
            java.lang.String r0 = "C(vectorResource)48@1967L7,49@1989L11,52@2043L90:VectorResources.android.kt#ccshc7"
            r1 = 44534090(0x2a7894a, float:2.4617245E-37)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.ui.res.vectorResource (VectorResources.android.kt:47)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r9, r0, r2)
        L14:
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalContext()
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            r1 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r2 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r1, r2)
            java.lang.Object r0 = r8.consume(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            android.content.Context r0 = (android.content.Context) r0
            r1 = 0
            android.content.res.Resources r2 = androidx.compose.ui.res.Resources_androidKt.resources(r8, r1)
            android.content.res.Resources$Theme r0 = r0.getTheme()
            android.content.res.Configuration r3 = r2.getConfiguration()
            r4 = -1769560526(0xffffffff9686a632, float:-2.1753752E-25)
            java.lang.String r5 = "CC(remember):VectorResources.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r4, r5)
            r4 = r9 & 112(0x70, float:1.57E-43)
            r4 = r4 ^ 48
            r5 = 32
            if (r4 <= r5) goto L4e
            boolean r4 = r8.changed(r7)
            if (r4 != 0) goto L52
        L4e:
            r9 = r9 & 48
            if (r9 != r5) goto L53
        L52:
            r1 = 1
        L53:
            boolean r9 = r8.changed(r2)
            r9 = r9 | r1
            boolean r1 = r8.changed(r0)
            r9 = r9 | r1
            boolean r1 = r8.changed(r3)
            r9 = r9 | r1
            java.lang.Object r1 = r8.rememberedValue()
            if (r9 != 0) goto L70
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r1 != r9) goto L77
        L70:
            androidx.compose.ui.graphics.vector.ImageVector r1 = vectorResource(r6, r0, r2, r7)
            r8.updateRememberedValue(r1)
        L77:
            androidx.compose.ui.graphics.vector.ImageVector r1 = (androidx.compose.ui.graphics.vector.ImageVector) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L85
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L85:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            return r1
    }

    public static final androidx.compose.ui.graphics.vector.ImageVector vectorResource(androidx.compose.ui.graphics.vector.ImageVector.Companion r1, android.content.res.Resources.Theme r2, android.content.res.Resources r3, int r4) throws org.xmlpull.v1.XmlPullParserException {
            android.util.TypedValue r1 = new android.util.TypedValue
            r1.<init>()
            r0 = 1
            r3.getValue(r4, r1, r0)
            android.content.res.XmlResourceParser r4 = r3.getXml(r4)
            r0 = r4
            org.xmlpull.v1.XmlPullParser r0 = (org.xmlpull.v1.XmlPullParser) r0
            androidx.compose.ui.graphics.vector.compat.XmlVectorParser_androidKt.seekToStartTag(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            int r1 = r1.changingConfigurations
            androidx.compose.ui.res.ImageVectorCache$ImageVectorEntry r1 = loadVectorResourceInner(r2, r3, r4, r1)
            androidx.compose.ui.graphics.vector.ImageVector r1 = r1.getImageVector()
            return r1
    }

    public static /* synthetic */ androidx.compose.ui.graphics.vector.ImageVector vectorResource$default(androidx.compose.ui.graphics.vector.ImageVector.Companion r0, android.content.res.Resources.Theme r1, android.content.res.Resources r2, int r3, int r4, java.lang.Object r5) throws org.xmlpull.v1.XmlPullParserException {
            r4 = r4 & 1
            if (r4 == 0) goto L5
            r1 = 0
        L5:
            androidx.compose.ui.graphics.vector.ImageVector r0 = vectorResource(r0, r1, r2, r3)
            return r0
    }
}
