package androidx.compose.ui.text;
/* compiled from: String.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0012\u0010\u0002\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005\u001a\u0012\u0010\u0002\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007\u001a\u0012\u0010\b\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005\u001a\u0012\u0010\b\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007\u001a\u0012\u0010\t\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005\u001a\u0012\u0010\t\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007\u001a\u0012\u0010\n\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005\u001a\u0012\u0010\n\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"stringDelegate", "Landroidx/compose/ui/text/PlatformStringDelegate;", "capitalize", "", "locale", "Landroidx/compose/ui/text/intl/Locale;", "localeList", "Landroidx/compose/ui/text/intl/LocaleList;", "decapitalize", "toLowerCase", "toUpperCase", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class StringKt {
    private static final androidx.compose.ui.text.PlatformStringDelegate stringDelegate = null;

    static {
            androidx.compose.ui.text.PlatformStringDelegate r0 = androidx.compose.ui.text.platform.AndroidStringDelegate_androidKt.ActualStringDelegate()
            androidx.compose.ui.text.StringKt.stringDelegate = r0
            return
    }

    public static final java.lang.String capitalize(java.lang.String r1, androidx.compose.ui.text.intl.Locale r2) {
            androidx.compose.ui.text.PlatformStringDelegate r0 = androidx.compose.ui.text.StringKt.stringDelegate
            java.util.Locale r2 = r2.getPlatformLocale()
            java.lang.String r1 = r0.capitalize(r1, r2)
            return r1
    }

    public static final java.lang.String capitalize(java.lang.String r1, androidx.compose.ui.text.intl.LocaleList r2) {
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto Ld
            androidx.compose.ui.text.intl.Locale$Companion r2 = androidx.compose.ui.text.intl.Locale.Companion
            androidx.compose.ui.text.intl.Locale r2 = r2.getCurrent()
            goto L12
        Ld:
            r0 = 0
            androidx.compose.ui.text.intl.Locale r2 = r2.get(r0)
        L12:
            java.lang.String r1 = capitalize(r1, r2)
            return r1
    }

    public static final java.lang.String decapitalize(java.lang.String r1, androidx.compose.ui.text.intl.Locale r2) {
            androidx.compose.ui.text.PlatformStringDelegate r0 = androidx.compose.ui.text.StringKt.stringDelegate
            java.util.Locale r2 = r2.getPlatformLocale()
            java.lang.String r1 = r0.decapitalize(r1, r2)
            return r1
    }

    public static final java.lang.String decapitalize(java.lang.String r1, androidx.compose.ui.text.intl.LocaleList r2) {
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto Ld
            androidx.compose.ui.text.intl.Locale$Companion r2 = androidx.compose.ui.text.intl.Locale.Companion
            androidx.compose.ui.text.intl.Locale r2 = r2.getCurrent()
            goto L12
        Ld:
            r0 = 0
            androidx.compose.ui.text.intl.Locale r2 = r2.get(r0)
        L12:
            java.lang.String r1 = decapitalize(r1, r2)
            return r1
    }

    public static final java.lang.String toLowerCase(java.lang.String r1, androidx.compose.ui.text.intl.Locale r2) {
            androidx.compose.ui.text.PlatformStringDelegate r0 = androidx.compose.ui.text.StringKt.stringDelegate
            java.util.Locale r2 = r2.getPlatformLocale()
            java.lang.String r1 = r0.toLowerCase(r1, r2)
            return r1
    }

    public static final java.lang.String toLowerCase(java.lang.String r1, androidx.compose.ui.text.intl.LocaleList r2) {
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto Ld
            androidx.compose.ui.text.intl.Locale$Companion r2 = androidx.compose.ui.text.intl.Locale.Companion
            androidx.compose.ui.text.intl.Locale r2 = r2.getCurrent()
            goto L12
        Ld:
            r0 = 0
            androidx.compose.ui.text.intl.Locale r2 = r2.get(r0)
        L12:
            java.lang.String r1 = toLowerCase(r1, r2)
            return r1
    }

    public static final java.lang.String toUpperCase(java.lang.String r1, androidx.compose.ui.text.intl.Locale r2) {
            androidx.compose.ui.text.PlatformStringDelegate r0 = androidx.compose.ui.text.StringKt.stringDelegate
            java.util.Locale r2 = r2.getPlatformLocale()
            java.lang.String r1 = r0.toUpperCase(r1, r2)
            return r1
    }

    public static final java.lang.String toUpperCase(java.lang.String r1, androidx.compose.ui.text.intl.LocaleList r2) {
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto Ld
            androidx.compose.ui.text.intl.Locale$Companion r2 = androidx.compose.ui.text.intl.Locale.Companion
            androidx.compose.ui.text.intl.Locale r2 = r2.getCurrent()
            goto L12
        Ld:
            r0 = 0
            androidx.compose.ui.text.intl.Locale r2 = r2.get(r0)
        L12:
            java.lang.String r1 = toUpperCase(r1, r2)
            return r1
    }
}
