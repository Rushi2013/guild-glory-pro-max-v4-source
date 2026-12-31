package androidx.compose.ui.text.platform;
/* compiled from: AndroidFontListTypeface.android.kt */
@kotlin.Deprecated(message = "Duplicate cache")
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Landroidx/compose/ui/text/platform/AndroidTypefaceCache;", "", "()V", "cache", "Landroidx/collection/LruCache;", "", "Landroid/graphics/Typeface;", "getKey", "context", "Landroid/content/Context;", "font", "Landroidx/compose/ui/text/font/Font;", "getOrCreate", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidTypefaceCache {
    public static final int $stable = 0;
    public static final androidx.compose.ui.text.platform.AndroidTypefaceCache INSTANCE = null;
    private static final androidx.collection.LruCache<java.lang.String, android.graphics.Typeface> cache = null;

    static {
            androidx.compose.ui.text.platform.AndroidTypefaceCache r0 = new androidx.compose.ui.text.platform.AndroidTypefaceCache
            r0.<init>()
            androidx.compose.ui.text.platform.AndroidTypefaceCache.INSTANCE = r0
            androidx.collection.LruCache r0 = new androidx.collection.LruCache
            r1 = 16
            r0.<init>(r1)
            androidx.compose.ui.text.platform.AndroidTypefaceCache.cache = r0
            r0 = 8
            androidx.compose.ui.text.platform.AndroidTypefaceCache.$stable = r0
            return
    }

    private AndroidTypefaceCache() {
            r0 = this;
            r0.<init>()
            return
    }

    public final java.lang.String getKey(android.content.Context r3, androidx.compose.ui.text.font.Font r4) {
            r2 = this;
            boolean r0 = r4 instanceof androidx.compose.ui.text.font.ResourceFont
            if (r0 == 0) goto L34
            android.util.TypedValue r0 = new android.util.TypedValue
            r0.<init>()
            android.content.res.Resources r3 = r3.getResources()
            androidx.compose.ui.text.font.ResourceFont r4 = (androidx.compose.ui.text.font.ResourceFont) r4
            int r4 = r4.getResId()
            r1 = 1
            r3.getValue(r4, r0, r1)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "res:"
            r3.<init>(r4)
            java.lang.CharSequence r4 = r0.string
            if (r4 == 0) goto L27
            java.lang.String r4 = r4.toString()
            goto L28
        L27:
            r4 = 0
        L28:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            goto L3e
        L34:
            boolean r3 = r4 instanceof androidx.compose.ui.text.font.AndroidPreloadedFont
            if (r3 == 0) goto L3f
            androidx.compose.ui.text.font.AndroidPreloadedFont r4 = (androidx.compose.ui.text.font.AndroidPreloadedFont) r4
            java.lang.String r3 = r4.getCacheKey()
        L3e:
            return r3
        L3f:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unknown font type: "
            r0.<init>(r1)
            java.lang.StringBuilder r4 = r0.append(r4)
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
    }

    public final android.graphics.Typeface getOrCreate(android.content.Context r4, androidx.compose.ui.text.font.Font r5) {
            r3 = this;
            java.lang.String r0 = r3.getKey(r4, r5)
            if (r0 == 0) goto L11
            androidx.collection.LruCache<java.lang.String, android.graphics.Typeface> r1 = androidx.compose.ui.text.platform.AndroidTypefaceCache.cache
            java.lang.Object r1 = r1.get(r0)
            android.graphics.Typeface r1 = (android.graphics.Typeface) r1
            if (r1 == 0) goto L11
            return r1
        L11:
            boolean r1 = r5 instanceof androidx.compose.ui.text.font.ResourceFont
            if (r1 == 0) goto L38
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 26
            if (r1 < r2) goto L29
            androidx.compose.ui.text.platform.AndroidResourceFontLoaderHelper r1 = androidx.compose.ui.text.platform.AndroidResourceFontLoaderHelper.INSTANCE
            r2 = r5
            androidx.compose.ui.text.font.ResourceFont r2 = (androidx.compose.ui.text.font.ResourceFont) r2
            int r2 = r2.getResId()
            android.graphics.Typeface r4 = r1.create(r4, r2)
            goto L47
        L29:
            r1 = r5
            androidx.compose.ui.text.font.ResourceFont r1 = (androidx.compose.ui.text.font.ResourceFont) r1
            int r1 = r1.getResId()
            android.graphics.Typeface r4 = androidx.core.content.res.ResourcesCompat.getFont(r4, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            goto L47
        L38:
            boolean r1 = r5 instanceof androidx.compose.ui.text.font.AndroidFont
            if (r1 == 0) goto L69
            r1 = r5
            androidx.compose.ui.text.font.AndroidFont r1 = (androidx.compose.ui.text.font.AndroidFont) r1
            androidx.compose.ui.text.font.AndroidFont$TypefaceLoader r2 = r1.getTypefaceLoader()
            android.graphics.Typeface r4 = r2.loadBlocking(r4, r1)
        L47:
            if (r4 == 0) goto L54
            if (r0 == 0) goto L53
            androidx.collection.LruCache<java.lang.String, android.graphics.Typeface> r5 = androidx.compose.ui.text.platform.AndroidTypefaceCache.cache
            java.lang.Object r5 = r5.put(r0, r4)
            android.graphics.Typeface r5 = (android.graphics.Typeface) r5
        L53:
            return r4
        L54:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unable to load font "
            r0.<init>(r1)
            java.lang.StringBuilder r5 = r0.append(r5)
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        L69:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unknown font type: "
            r0.<init>(r1)
            java.lang.StringBuilder r5 = r0.append(r5)
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
    }
}
