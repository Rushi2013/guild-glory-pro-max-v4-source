package androidx.compose.ui.text.platform;
/* compiled from: URLSpanCache.android.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\r\u001a\u0004\u0018\u00010\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\u0014\u0010\u0010\u001a\u00020\n2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u0005J\u000e\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\tR \u0010\u0003\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00070\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u0005\u0012\u0004\u0012\u00020\n0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/text/platform/URLSpanCache;", "", "()V", "linkSpansWithListenerByAnnotation", "Ljava/util/WeakHashMap;", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/LinkAnnotation;", "Landroidx/compose/ui/text/platform/ComposeClickableSpan;", "spansByAnnotation", "Landroidx/compose/ui/text/UrlAnnotation;", "Landroid/text/style/URLSpan;", "urlSpansByAnnotation", "Landroidx/compose/ui/text/LinkAnnotation$Url;", "toClickableSpan", "Landroid/text/style/ClickableSpan;", "linkRange", "toURLSpan", "urlRange", "urlAnnotation", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class URLSpanCache {
    public static final int $stable = 8;
    private final java.util.WeakHashMap<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.LinkAnnotation>, androidx.compose.ui.text.platform.ComposeClickableSpan> linkSpansWithListenerByAnnotation;
    private final java.util.WeakHashMap<androidx.compose.ui.text.UrlAnnotation, android.text.style.URLSpan> spansByAnnotation;
    private final java.util.WeakHashMap<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.LinkAnnotation.Url>, android.text.style.URLSpan> urlSpansByAnnotation;

    static {
            return
    }

    public URLSpanCache() {
            r1 = this;
            r1.<init>()
            java.util.WeakHashMap r0 = new java.util.WeakHashMap
            r0.<init>()
            r1.spansByAnnotation = r0
            java.util.WeakHashMap r0 = new java.util.WeakHashMap
            r0.<init>()
            r1.urlSpansByAnnotation = r0
            java.util.WeakHashMap r0 = new java.util.WeakHashMap
            r0.<init>()
            r1.linkSpansWithListenerByAnnotation = r0
            return
    }

    public final android.text.style.ClickableSpan toClickableSpan(androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.LinkAnnotation> r4) {
            r3 = this;
            java.util.WeakHashMap<androidx.compose.ui.text.AnnotatedString$Range<androidx.compose.ui.text.LinkAnnotation>, androidx.compose.ui.text.platform.ComposeClickableSpan> r0 = r3.linkSpansWithListenerByAnnotation
            java.util.Map r0 = (java.util.Map) r0
            java.lang.Object r1 = r0.get(r4)
            if (r1 != 0) goto L18
            androidx.compose.ui.text.platform.ComposeClickableSpan r1 = new androidx.compose.ui.text.platform.ComposeClickableSpan
            java.lang.Object r2 = r4.getItem()
            androidx.compose.ui.text.LinkAnnotation r2 = (androidx.compose.ui.text.LinkAnnotation) r2
            r1.<init>(r2)
            r0.put(r4, r1)
        L18:
            android.text.style.ClickableSpan r1 = (android.text.style.ClickableSpan) r1
            return r1
    }

    public final android.text.style.URLSpan toURLSpan(androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.LinkAnnotation.Url> r4) {
            r3 = this;
            java.util.WeakHashMap<androidx.compose.ui.text.AnnotatedString$Range<androidx.compose.ui.text.LinkAnnotation$Url>, android.text.style.URLSpan> r0 = r3.urlSpansByAnnotation
            java.util.Map r0 = (java.util.Map) r0
            java.lang.Object r1 = r0.get(r4)
            if (r1 != 0) goto L1c
            android.text.style.URLSpan r1 = new android.text.style.URLSpan
            java.lang.Object r2 = r4.getItem()
            androidx.compose.ui.text.LinkAnnotation$Url r2 = (androidx.compose.ui.text.LinkAnnotation.Url) r2
            java.lang.String r2 = r2.getUrl()
            r1.<init>(r2)
            r0.put(r4, r1)
        L1c:
            android.text.style.URLSpan r1 = (android.text.style.URLSpan) r1
            return r1
    }

    public final android.text.style.URLSpan toURLSpan(androidx.compose.ui.text.UrlAnnotation r4) {
            r3 = this;
            java.util.WeakHashMap<androidx.compose.ui.text.UrlAnnotation, android.text.style.URLSpan> r0 = r3.spansByAnnotation
            java.util.Map r0 = (java.util.Map) r0
            java.lang.Object r1 = r0.get(r4)
            if (r1 != 0) goto L16
            android.text.style.URLSpan r1 = new android.text.style.URLSpan
            java.lang.String r2 = r4.getUrl()
            r1.<init>(r2)
            r0.put(r4, r1)
        L16:
            android.text.style.URLSpan r1 = (android.text.style.URLSpan) r1
            return r1
    }
}
