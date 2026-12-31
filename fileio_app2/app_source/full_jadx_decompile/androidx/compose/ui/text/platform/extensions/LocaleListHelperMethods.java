package androidx.compose.ui.text.platform.extensions;
/* compiled from: LocaleExtensions.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\u0007J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\n"}, d2 = {"Landroidx/compose/ui/text/platform/extensions/LocaleListHelperMethods;", "", "()V", "localeSpan", "localeList", "Landroidx/compose/ui/text/intl/LocaleList;", "setTextLocales", "", "textPaint", "Landroidx/compose/ui/text/platform/AndroidTextPaint;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LocaleListHelperMethods {
    public static final int $stable = 0;
    public static final androidx.compose.ui.text.platform.extensions.LocaleListHelperMethods INSTANCE = null;

    static {
            androidx.compose.ui.text.platform.extensions.LocaleListHelperMethods r0 = new androidx.compose.ui.text.platform.extensions.LocaleListHelperMethods
            r0.<init>()
            androidx.compose.ui.text.platform.extensions.LocaleListHelperMethods.INSTANCE = r0
            return
    }

    private LocaleListHelperMethods() {
            r0 = this;
            r0.<init>()
            return
    }

    public final java.lang.Object localeSpan(androidx.compose.ui.text.intl.LocaleList r3) {
            r2 = this;
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r3, r1)
            r0.<init>(r1)
            java.util.Collection r0 = (java.util.Collection) r0
            java.util.Iterator r3 = r3.iterator()
        L13:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L27
            java.lang.Object r1 = r3.next()
            androidx.compose.ui.text.intl.Locale r1 = (androidx.compose.ui.text.intl.Locale) r1
            java.util.Locale r1 = r1.getPlatformLocale()
            r0.add(r1)
            goto L13
        L27:
            java.util.List r0 = (java.util.List) r0
            java.util.Collection r0 = (java.util.Collection) r0
            r3 = 0
            java.util.Locale[] r3 = new java.util.Locale[r3]
            java.lang.Object[] r3 = r0.toArray(r3)
            java.util.Locale[] r3 = (java.util.Locale[]) r3
            int r0 = r3.length
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r0)
            java.util.Locale[] r3 = (java.util.Locale[]) r3
            android.os.LocaleList r0 = new android.os.LocaleList
            r0.<init>(r3)
            android.text.style.LocaleSpan r3 = new android.text.style.LocaleSpan
            r3.<init>(r0)
            return r3
    }

    public final void setTextLocales(androidx.compose.ui.text.platform.AndroidTextPaint r3, androidx.compose.ui.text.intl.LocaleList r4) {
            r2 = this;
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r4, r1)
            r0.<init>(r1)
            java.util.Collection r0 = (java.util.Collection) r0
            java.util.Iterator r4 = r4.iterator()
        L13:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L27
            java.lang.Object r1 = r4.next()
            androidx.compose.ui.text.intl.Locale r1 = (androidx.compose.ui.text.intl.Locale) r1
            java.util.Locale r1 = r1.getPlatformLocale()
            r0.add(r1)
            goto L13
        L27:
            java.util.List r0 = (java.util.List) r0
            java.util.Collection r0 = (java.util.Collection) r0
            r4 = 0
            java.util.Locale[] r4 = new java.util.Locale[r4]
            java.lang.Object[] r4 = r0.toArray(r4)
            java.util.Locale[] r4 = (java.util.Locale[]) r4
            int r0 = r4.length
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r4, r0)
            java.util.Locale[] r4 = (java.util.Locale[]) r4
            android.os.LocaleList r0 = new android.os.LocaleList
            r0.<init>(r4)
            r3.setTextLocales(r0)
            return
    }
}
