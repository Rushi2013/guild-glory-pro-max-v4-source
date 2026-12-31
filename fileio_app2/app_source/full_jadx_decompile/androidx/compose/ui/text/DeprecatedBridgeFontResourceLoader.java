package androidx.compose.ui.text;
/* compiled from: TextLayoutResult.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Landroidx/compose/ui/text/DeprecatedBridgeFontResourceLoader;", "Landroidx/compose/ui/text/font/Font$ResourceLoader;", "fontFamilyResolver", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "(Landroidx/compose/ui/text/font/FontFamily$Resolver;)V", "load", "", "font", "Landroidx/compose/ui/text/font/Font;", "Companion", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class DeprecatedBridgeFontResourceLoader implements androidx.compose.ui.text.font.Font.ResourceLoader {
    public static final androidx.compose.ui.text.DeprecatedBridgeFontResourceLoader.Companion Companion = null;
    private static java.util.Map<androidx.compose.ui.text.font.FontFamily.Resolver, androidx.compose.ui.text.font.Font.ResourceLoader> cache;
    private static final androidx.compose.ui.text.platform.SynchronizedObject lock = null;
    private final androidx.compose.ui.text.font.FontFamily.Resolver fontFamilyResolver;

    /* compiled from: TextLayoutResult.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0005R&\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/text/DeprecatedBridgeFontResourceLoader$Companion;", "", "()V", "cache", "", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "Landroidx/compose/ui/text/font/Font$ResourceLoader;", "getCache", "()Ljava/util/Map;", "setCache", "(Ljava/util/Map;)V", "lock", "Landroidx/compose/ui/text/platform/SynchronizedObject;", "getLock", "()Landroidx/compose/ui/text/platform/SynchronizedObject;", "from", "fontFamilyResolver", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final androidx.compose.ui.text.font.Font.ResourceLoader from(androidx.compose.ui.text.font.FontFamily.Resolver r4) {
                r3 = this;
                androidx.compose.ui.text.platform.SynchronizedObject r0 = r3.getLock()
                monitor-enter(r0)
                androidx.compose.ui.text.DeprecatedBridgeFontResourceLoader$Companion r1 = androidx.compose.ui.text.DeprecatedBridgeFontResourceLoader.Companion     // Catch: java.lang.Throwable -> L28
                java.util.Map r1 = r1.getCache()     // Catch: java.lang.Throwable -> L28
                java.lang.Object r1 = r1.get(r4)     // Catch: java.lang.Throwable -> L28
                androidx.compose.ui.text.font.Font$ResourceLoader r1 = (androidx.compose.ui.text.font.Font.ResourceLoader) r1     // Catch: java.lang.Throwable -> L28
                if (r1 == 0) goto L15
                monitor-exit(r0)
                return r1
            L15:
                androidx.compose.ui.text.DeprecatedBridgeFontResourceLoader r1 = new androidx.compose.ui.text.DeprecatedBridgeFontResourceLoader     // Catch: java.lang.Throwable -> L28
                r2 = 0
                r1.<init>(r4, r2)     // Catch: java.lang.Throwable -> L28
                androidx.compose.ui.text.DeprecatedBridgeFontResourceLoader$Companion r2 = androidx.compose.ui.text.DeprecatedBridgeFontResourceLoader.Companion     // Catch: java.lang.Throwable -> L28
                java.util.Map r2 = r2.getCache()     // Catch: java.lang.Throwable -> L28
                r2.put(r4, r1)     // Catch: java.lang.Throwable -> L28
                androidx.compose.ui.text.font.Font$ResourceLoader r1 = (androidx.compose.ui.text.font.Font.ResourceLoader) r1     // Catch: java.lang.Throwable -> L28
                monitor-exit(r0)
                return r1
            L28:
                r4 = move-exception
                monitor-exit(r0)
                throw r4
        }

        public final java.util.Map<androidx.compose.ui.text.font.FontFamily.Resolver, androidx.compose.ui.text.font.Font.ResourceLoader> getCache() {
                r1 = this;
                java.util.Map r0 = androidx.compose.ui.text.DeprecatedBridgeFontResourceLoader.access$getCache$cp()
                return r0
        }

        public final androidx.compose.ui.text.platform.SynchronizedObject getLock() {
                r1 = this;
                androidx.compose.ui.text.platform.SynchronizedObject r0 = androidx.compose.ui.text.DeprecatedBridgeFontResourceLoader.access$getLock$cp()
                return r0
        }

        public final void setCache(java.util.Map<androidx.compose.ui.text.font.FontFamily.Resolver, androidx.compose.ui.text.font.Font.ResourceLoader> r1) {
                r0 = this;
                androidx.compose.ui.text.DeprecatedBridgeFontResourceLoader.access$setCache$cp(r1)
                return
        }
    }

    static {
            androidx.compose.ui.text.DeprecatedBridgeFontResourceLoader$Companion r0 = new androidx.compose.ui.text.DeprecatedBridgeFontResourceLoader$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.text.DeprecatedBridgeFontResourceLoader.Companion = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.Map r0 = (java.util.Map) r0
            androidx.compose.ui.text.DeprecatedBridgeFontResourceLoader.cache = r0
            androidx.compose.ui.text.platform.SynchronizedObject r0 = androidx.compose.ui.text.platform.Synchronization_jvmKt.createSynchronizedObject()
            androidx.compose.ui.text.DeprecatedBridgeFontResourceLoader.lock = r0
            return
    }

    private DeprecatedBridgeFontResourceLoader(androidx.compose.ui.text.font.FontFamily.Resolver r1) {
            r0 = this;
            r0.<init>()
            r0.fontFamilyResolver = r1
            return
    }

    public /* synthetic */ DeprecatedBridgeFontResourceLoader(androidx.compose.ui.text.font.FontFamily.Resolver r1, kotlin.jvm.internal.DefaultConstructorMarker r2) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public static final /* synthetic */ java.util.Map access$getCache$cp() {
            java.util.Map<androidx.compose.ui.text.font.FontFamily$Resolver, androidx.compose.ui.text.font.Font$ResourceLoader> r0 = androidx.compose.ui.text.DeprecatedBridgeFontResourceLoader.cache
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.text.platform.SynchronizedObject access$getLock$cp() {
            androidx.compose.ui.text.platform.SynchronizedObject r0 = androidx.compose.ui.text.DeprecatedBridgeFontResourceLoader.lock
            return r0
    }

    public static final /* synthetic */ void access$setCache$cp(java.util.Map r0) {
            androidx.compose.ui.text.DeprecatedBridgeFontResourceLoader.cache = r0
            return
    }

    @Override // androidx.compose.ui.text.font.Font.ResourceLoader
    @kotlin.Deprecated(message = "Replaced by FontFamily.Resolver, this method should not be called", replaceWith = @kotlin.ReplaceWith(expression = "FontFamily.Resolver.resolve(font, )", imports = {}))
    public java.lang.Object load(androidx.compose.ui.text.font.Font r8) {
            r7 = this;
            androidx.compose.ui.text.font.FontFamily$Resolver r0 = r7.fontFamilyResolver
            androidx.compose.ui.text.font.FontFamily r1 = androidx.compose.ui.text.font.FontKt.toFontFamily(r8)
            androidx.compose.ui.text.font.FontWeight r2 = r8.getWeight()
            int r3 = r8.mo5849getStyle_LCdwA()
            r5 = 8
            r6 = 0
            r4 = 0
            androidx.compose.runtime.State r8 = androidx.compose.ui.text.font.FontFamily.Resolver.m5868resolveDPcqOEQ$default(r0, r1, r2, r3, r4, r5, r6)
            java.lang.Object r8 = r8.getValue()
            return r8
    }
}
