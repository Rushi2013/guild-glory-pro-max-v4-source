package androidx.compose.ui.text;
/* compiled from: TextMeasurer.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\bJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\u000bR\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/text/TextLayoutCache;", "", "capacity", "", "(I)V", "lruCache", "Landroidx/compose/ui/text/caches/LruCache;", "Landroidx/compose/ui/text/CacheTextLayoutInput;", "Landroidx/compose/ui/text/TextLayoutResult;", "get", "key", "Landroidx/compose/ui/text/TextLayoutInput;", "put", "value", "remove", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextLayoutCache {
    public static final int $stable = 8;
    private final androidx.compose.ui.text.caches.LruCache<androidx.compose.ui.text.CacheTextLayoutInput, androidx.compose.ui.text.TextLayoutResult> lruCache;

    static {
            return
    }

    public TextLayoutCache() {
            r3 = this;
            r0 = 1
            r1 = 0
            r2 = 0
            r3.<init>(r2, r0, r1)
            return
    }

    public TextLayoutCache(int r2) {
            r1 = this;
            r1.<init>()
            androidx.compose.ui.text.caches.LruCache r0 = new androidx.compose.ui.text.caches.LruCache
            r0.<init>(r2)
            r1.lruCache = r0
            return
    }

    public /* synthetic */ TextLayoutCache(int r1, int r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L8
            int r1 = androidx.compose.ui.text.TextMeasurerKt.access$getDefaultCacheSize$p()
        L8:
            r0.<init>(r1)
            return
    }

    public final androidx.compose.ui.text.TextLayoutResult get(androidx.compose.ui.text.TextLayoutInput r3) {
            r2 = this;
            androidx.compose.ui.text.caches.LruCache<androidx.compose.ui.text.CacheTextLayoutInput, androidx.compose.ui.text.TextLayoutResult> r0 = r2.lruCache
            androidx.compose.ui.text.CacheTextLayoutInput r1 = new androidx.compose.ui.text.CacheTextLayoutInput
            r1.<init>(r3)
            java.lang.Object r3 = r0.get(r1)
            androidx.compose.ui.text.TextLayoutResult r3 = (androidx.compose.ui.text.TextLayoutResult) r3
            r0 = 0
            if (r3 != 0) goto L11
            return r0
        L11:
            androidx.compose.ui.text.MultiParagraph r1 = r3.getMultiParagraph()
            androidx.compose.ui.text.MultiParagraphIntrinsics r1 = r1.getIntrinsics()
            boolean r1 = r1.getHasStaleResolvedFonts()
            if (r1 == 0) goto L20
            return r0
        L20:
            return r3
    }

    public final androidx.compose.ui.text.TextLayoutResult put(androidx.compose.ui.text.TextLayoutInput r3, androidx.compose.ui.text.TextLayoutResult r4) {
            r2 = this;
            androidx.compose.ui.text.caches.LruCache<androidx.compose.ui.text.CacheTextLayoutInput, androidx.compose.ui.text.TextLayoutResult> r0 = r2.lruCache
            androidx.compose.ui.text.CacheTextLayoutInput r1 = new androidx.compose.ui.text.CacheTextLayoutInput
            r1.<init>(r3)
            java.lang.Object r3 = r0.put(r1, r4)
            androidx.compose.ui.text.TextLayoutResult r3 = (androidx.compose.ui.text.TextLayoutResult) r3
            return r3
    }

    public final androidx.compose.ui.text.TextLayoutResult remove(androidx.compose.ui.text.TextLayoutInput r3) {
            r2 = this;
            androidx.compose.ui.text.caches.LruCache<androidx.compose.ui.text.CacheTextLayoutInput, androidx.compose.ui.text.TextLayoutResult> r0 = r2.lruCache
            androidx.compose.ui.text.CacheTextLayoutInput r1 = new androidx.compose.ui.text.CacheTextLayoutInput
            r1.<init>(r3)
            java.lang.Object r3 = r0.remove(r1)
            androidx.compose.ui.text.TextLayoutResult r3 = (androidx.compose.ui.text.TextLayoutResult) r3
            return r3
    }
}
