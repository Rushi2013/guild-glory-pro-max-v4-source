package androidx.compose.ui.res;
/* compiled from: ImageResources.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u001a\u001b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0006H\u0007¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"imageResource", "Landroidx/compose/ui/graphics/ImageBitmap;", "Landroidx/compose/ui/graphics/ImageBitmap$Companion;", "res", "Landroid/content/res/Resources;", "id", "", "(Landroidx/compose/ui/graphics/ImageBitmap$Companion;ILandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/ImageBitmap;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ImageResources_androidKt {
    public static final androidx.compose.ui.graphics.ImageBitmap imageResource(androidx.compose.ui.graphics.ImageBitmap.Companion r4, int r5, androidx.compose.runtime.Composer r6, int r7) {
            java.lang.String r0 = "C(imageResource)53@2046L7,54@2070L25,57@2238L54:ImageResources.android.kt#ccshc7"
            r1 = -304919470(0xffffffffedd34c52, float:-8.1742003E27)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.ui.res.imageResource (ImageResources.android.kt:52)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r7, r0, r2)
        L14:
            androidx.compose.runtime.ProvidableCompositionLocal r7 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalContext()
            androidx.compose.runtime.CompositionLocal r7 = (androidx.compose.runtime.CompositionLocal) r7
            r0 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r1 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r0, r1)
            java.lang.Object r7 = r6.consume(r7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            android.content.Context r7 = (android.content.Context) r7
            r0 = 552189435(0x20e9bdfb, float:3.9597454E-19)
            java.lang.String r1 = "CC(remember):ImageResources.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r0, r1)
            java.lang.Object r0 = r6.rememberedValue()
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r0 != r2) goto L47
            android.util.TypedValue r0 = new android.util.TypedValue
            r0.<init>()
            r6.updateRememberedValue(r0)
        L47:
            android.util.TypedValue r0 = (android.util.TypedValue) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            android.content.res.Resources r2 = r7.getResources()
            r3 = 1
            r2.getValue(r5, r0, r3)
            java.lang.CharSequence r0 = r0.string
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r0 = r0.toString()
            r2 = 552194840(0x20e9d318, float:3.9611425E-19)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r2, r1)
            boolean r0 = r6.changed(r0)
            java.lang.Object r1 = r6.rememberedValue()
            if (r0 != 0) goto L75
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto L80
        L75:
            android.content.res.Resources r7 = r7.getResources()
            androidx.compose.ui.graphics.ImageBitmap r1 = imageResource(r4, r7, r5)
            r6.updateRememberedValue(r1)
        L80:
            androidx.compose.ui.graphics.ImageBitmap r1 = (androidx.compose.ui.graphics.ImageBitmap) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L8e
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L8e:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            return r1
    }

    public static final androidx.compose.ui.graphics.ImageBitmap imageResource(androidx.compose.ui.graphics.ImageBitmap.Companion r0, android.content.res.Resources r1, int r2) {
            r0 = 0
            android.graphics.drawable.Drawable r0 = r1.getDrawable(r2, r0)
            java.lang.String r1 = "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            android.graphics.drawable.BitmapDrawable r0 = (android.graphics.drawable.BitmapDrawable) r0
            android.graphics.Bitmap r0 = r0.getBitmap()
            androidx.compose.ui.graphics.ImageBitmap r0 = androidx.compose.ui.graphics.AndroidImageBitmap_androidKt.asImageBitmap(r0)
            return r0
    }
}
