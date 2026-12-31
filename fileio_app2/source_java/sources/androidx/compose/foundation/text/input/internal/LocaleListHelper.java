package androidx.compose.foundation.text.input.internal;
/* compiled from: EditorInfo.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\t"}, d2 = {"Landroidx/compose/foundation/text/input/internal/LocaleListHelper;", "", "()V", "setHintLocales", "", "editorInfo", "Landroid/view/inputmethod/EditorInfo;", "localeList", "Landroidx/compose/ui/text/intl/LocaleList;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LocaleListHelper {
    public static final int $stable = 0;
    public static final androidx.compose.foundation.text.input.internal.LocaleListHelper INSTANCE = null;

    static {
            androidx.compose.foundation.text.input.internal.LocaleListHelper r0 = new androidx.compose.foundation.text.input.internal.LocaleListHelper
            r0.<init>()
            androidx.compose.foundation.text.input.internal.LocaleListHelper.INSTANCE = r0
            return
    }

    private LocaleListHelper() {
            r0 = this;
            r0.<init>()
            return
    }

    public final void setHintLocales(android.view.inputmethod.EditorInfo r3, androidx.compose.ui.text.intl.LocaleList r4) {
            r2 = this;
            androidx.compose.ui.text.intl.LocaleList$Companion r0 = androidx.compose.ui.text.intl.LocaleList.Companion
            androidx.compose.ui.text.intl.LocaleList r0 = r0.getEmpty()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L10
            r4 = 0
            r3.hintLocales = r4
            goto L52
        L10:
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r4, r1)
            r0.<init>(r1)
            java.util.Collection r0 = (java.util.Collection) r0
            java.util.Iterator r4 = r4.iterator()
        L23:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L37
            java.lang.Object r1 = r4.next()
            androidx.compose.ui.text.intl.Locale r1 = (androidx.compose.ui.text.intl.Locale) r1
            java.util.Locale r1 = r1.getPlatformLocale()
            r0.add(r1)
            goto L23
        L37:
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
            r3.hintLocales = r0
        L52:
            return
    }
}
