package androidx.compose.ui.res;
/* compiled from: FontResources.android.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0002\u0010\b\u001a\u0018\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0004H\u0003\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001c\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"cacheLock", "Ljava/lang/Object;", "syncLoadedTypefaces", "", "Landroidx/compose/ui/text/font/FontFamily;", "Landroidx/compose/ui/text/font/Typeface;", "fontResource", "fontFamily", "(Landroidx/compose/ui/text/font/FontFamily;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/text/font/Typeface;", "fontResourceFromContext", "context", "Landroid/content/Context;", "a", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FontResources_androidKt {
    private static final java.lang.Object cacheLock = null;
    private static final java.util.Map<androidx.compose.ui.text.font.FontFamily, androidx.compose.ui.text.font.Typeface> syncLoadedTypefaces = null;

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            androidx.compose.ui.res.FontResources_androidKt.cacheLock = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.Map r0 = (java.util.Map) r0
            androidx.compose.ui.res.FontResources_androidKt.syncLoadedTypefaces = r0
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Prefer to preload fonts using FontFamily.Resolver.", replaceWith = @kotlin.ReplaceWith(expression = "FontFamily.Resolver.preload(fontFamily, Font.AndroidResourceLoader(context))", imports = {}))
    public static final androidx.compose.ui.text.font.Typeface fontResource(androidx.compose.ui.text.font.FontFamily r3, androidx.compose.runtime.Composer r4, int r5) {
            java.lang.String r0 = "C(fontResource)54@1901L7:FontResources.android.kt#ccshc7"
            r1 = -190831095(0xfffffffff4a02609, float:-1.0150622E32)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.ui.res.fontResource (FontResources.android.kt:53)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.runtime.ProvidableCompositionLocal r5 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalContext()
            androidx.compose.runtime.CompositionLocal r5 = (androidx.compose.runtime.CompositionLocal) r5
            r0 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r1 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r0, r1)
            java.lang.Object r5 = r4.consume(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            android.content.Context r5 = (android.content.Context) r5
            androidx.compose.ui.text.font.Typeface r3 = fontResourceFromContext(r5, r3)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L38
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L38:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r3
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Prefer to preload fonts using FontFamily.Resolver.", replaceWith = @kotlin.ReplaceWith(expression = "FontFamily.Resolver.preload(fontFamily, Font.AndroidResourceLoader(context))", imports = {}))
    private static final androidx.compose.ui.text.font.Typeface fontResourceFromContext(android.content.Context r5, androidx.compose.ui.text.font.FontFamily r6) {
            boolean r0 = r6 instanceof androidx.compose.ui.text.font.SystemFontFamily
            r1 = 4
            r2 = 0
            if (r0 != 0) goto L10
            boolean r0 = r6 instanceof androidx.compose.ui.text.font.LoadedFontFamily
            if (r0 == 0) goto Lb
            goto L10
        Lb:
            androidx.compose.ui.text.font.Typeface r5 = androidx.compose.ui.text.font.AndroidTypeface_androidKt.Typeface$default(r5, r6, r2, r1, r2)
            return r5
        L10:
            java.lang.Object r0 = androidx.compose.ui.res.FontResources_androidKt.cacheLock
            monitor-enter(r0)
            java.util.Map<androidx.compose.ui.text.font.FontFamily, androidx.compose.ui.text.font.Typeface> r3 = androidx.compose.ui.res.FontResources_androidKt.syncLoadedTypefaces     // Catch: java.lang.Throwable -> L26
            java.lang.Object r4 = r3.get(r6)     // Catch: java.lang.Throwable -> L26
            if (r4 != 0) goto L22
            androidx.compose.ui.text.font.Typeface r4 = androidx.compose.ui.text.font.AndroidTypeface_androidKt.Typeface$default(r5, r6, r2, r1, r2)     // Catch: java.lang.Throwable -> L26
            r3.put(r6, r4)     // Catch: java.lang.Throwable -> L26
        L22:
            androidx.compose.ui.text.font.Typeface r4 = (androidx.compose.ui.text.font.Typeface) r4     // Catch: java.lang.Throwable -> L26
            monitor-exit(r0)
            return r4
        L26:
            r5 = move-exception
            monitor-exit(r0)
            throw r5
    }
}
