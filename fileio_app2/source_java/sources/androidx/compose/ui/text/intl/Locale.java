package androidx.compose.ui.text.intl;
/* compiled from: Locale.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0013\b\u0000\u0012\n\u0010\u0005\u001a\u00060\u0006j\u0002`\u0007¢\u0006\u0002\u0010\bJ\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u0006\u0010\u0017\u001a\u00020\u0003J\b\u0010\u0018\u001a\u00020\u0003H\u0016R\u0011\u0010\t\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0005\u001a\u00060\u0006j\u0002`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0010\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000b¨\u0006\u001a"}, d2 = {"Landroidx/compose/ui/text/intl/Locale;", "", "languageTag", "", "(Ljava/lang/String;)V", "platformLocale", "Ljava/util/Locale;", "Landroidx/compose/ui/text/intl/PlatformLocale;", "(Ljava/util/Locale;)V", "language", "getLanguage", "()Ljava/lang/String;", "getPlatformLocale", "()Ljava/util/Locale;", "region", "getRegion", "script", "getScript", "equals", "", "other", "hashCode", "", "toLanguageTag", "toString", "Companion", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Locale {
    public static final int $stable = 0;
    public static final androidx.compose.ui.text.intl.Locale.Companion Companion = null;
    private final java.util.Locale platformLocale;

    /* compiled from: Locale.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/text/intl/Locale$Companion;", "", "()V", "current", "Landroidx/compose/ui/text/intl/Locale;", "getCurrent", "()Landroidx/compose/ui/text/intl/Locale;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final androidx.compose.ui.text.intl.Locale getCurrent() {
                r2 = this;
                androidx.compose.ui.text.intl.PlatformLocaleDelegate r0 = androidx.compose.ui.text.intl.PlatformLocaleKt.getPlatformLocaleDelegate()
                androidx.compose.ui.text.intl.LocaleList r0 = r0.getCurrent()
                r1 = 0
                androidx.compose.ui.text.intl.Locale r0 = r0.get(r1)
                return r0
        }
    }

    static {
            androidx.compose.ui.text.intl.Locale$Companion r0 = new androidx.compose.ui.text.intl.Locale$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.text.intl.Locale.Companion = r0
            return
    }

    public Locale(java.lang.String r2) {
            r1 = this;
            androidx.compose.ui.text.intl.PlatformLocaleDelegate r0 = androidx.compose.ui.text.intl.PlatformLocaleKt.getPlatformLocaleDelegate()
            java.util.Locale r2 = r0.parseLanguageTag(r2)
            r1.<init>(r2)
            return
    }

    public Locale(java.util.Locale r1) {
            r0 = this;
            r0.<init>()
            r0.platformLocale = r1
            return
    }

    public boolean equals(java.lang.Object r3) {
            r2 = this;
            r0 = 0
            if (r3 != 0) goto L4
            return r0
        L4:
            boolean r1 = r3 instanceof androidx.compose.ui.text.intl.Locale
            if (r1 != 0) goto L9
            return r0
        L9:
            if (r2 != r3) goto Ld
            r3 = 1
            return r3
        Ld:
            java.lang.String r0 = r2.toLanguageTag()
            androidx.compose.ui.text.intl.Locale r3 = (androidx.compose.ui.text.intl.Locale) r3
            java.lang.String r3 = r3.toLanguageTag()
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            return r3
    }

    public final java.lang.String getLanguage() {
            r1 = this;
            java.util.Locale r0 = r1.platformLocale
            java.lang.String r0 = r0.getLanguage()
            return r0
    }

    public final java.util.Locale getPlatformLocale() {
            r1 = this;
            java.util.Locale r0 = r1.platformLocale
            return r0
    }

    public final java.lang.String getRegion() {
            r1 = this;
            java.util.Locale r0 = r1.platformLocale
            java.lang.String r0 = androidx.compose.ui.text.intl.PlatformLocale_jvmKt.getRegion(r0)
            return r0
    }

    public final java.lang.String getScript() {
            r1 = this;
            java.util.Locale r0 = r1.platformLocale
            java.lang.String r0 = r0.getScript()
            return r0
    }

    public int hashCode() {
            r1 = this;
            java.lang.String r0 = r1.toLanguageTag()
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toLanguageTag() {
            r1 = this;
            java.util.Locale r0 = r1.platformLocale
            java.lang.String r0 = androidx.compose.ui.text.intl.PlatformLocale_jvmKt.getLanguageTag(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            java.lang.String r0 = r1.toLanguageTag()
            return r0
    }
}
