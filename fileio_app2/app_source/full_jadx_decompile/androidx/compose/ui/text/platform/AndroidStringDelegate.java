package androidx.compose.ui.text.platform;
/* compiled from: AndroidStringDelegate.android.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\u0006\u001a\u00060\u0007j\u0002`\bH\u0016J\u001c\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\u0006\u001a\u00060\u0007j\u0002`\bH\u0016J\u001c\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\u0006\u001a\u00060\u0007j\u0002`\bH\u0016J\u001c\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\u0006\u001a\u00060\u0007j\u0002`\bH\u0016¨\u0006\f"}, d2 = {"Landroidx/compose/ui/text/platform/AndroidStringDelegate;", "Landroidx/compose/ui/text/PlatformStringDelegate;", "()V", "capitalize", "", "string", "locale", "Ljava/util/Locale;", "Landroidx/compose/ui/text/intl/PlatformLocale;", "decapitalize", "toLowerCase", "toUpperCase", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidStringDelegate implements androidx.compose.ui.text.PlatformStringDelegate {
    public static final int $stable = 0;

    static {
            return
    }

    public AndroidStringDelegate() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.compose.ui.text.PlatformStringDelegate
    public java.lang.String capitalize(java.lang.String r4, java.util.Locale r5) {
            r3 = this;
            r0 = r4
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L39
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 0
            char r1 = r4.charAt(r1)
            boolean r2 = java.lang.Character.isLowerCase(r1)
            if (r2 == 0) goto L1e
            java.lang.String r5 = kotlin.text.CharsKt.titlecase(r1, r5)
            goto L22
        L1e:
            java.lang.String r5 = java.lang.String.valueOf(r1)
        L22:
            java.lang.StringBuilder r5 = r0.append(r5)
            r0 = 1
            java.lang.String r4 = r4.substring(r0)
            java.lang.String r0 = "this as java.lang.String).substring(startIndex)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            java.lang.StringBuilder r4 = r5.append(r4)
            java.lang.String r4 = r4.toString()
        L39:
            return r4
    }

    @Override // androidx.compose.ui.text.PlatformStringDelegate
    public java.lang.String decapitalize(java.lang.String r3, java.util.Locale r4) {
            r2 = this;
            r0 = r3
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L2e
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 0
            char r1 = r3.charAt(r1)
            java.lang.String r4 = kotlin.text.CharsKt.lowercase(r1, r4)
            java.lang.StringBuilder r4 = r0.append(r4)
            r0 = 1
            java.lang.String r3 = r3.substring(r0)
            java.lang.String r0 = "this as java.lang.String).substring(startIndex)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            java.lang.StringBuilder r3 = r4.append(r3)
            java.lang.String r3 = r3.toString()
        L2e:
            return r3
    }

    @Override // androidx.compose.ui.text.PlatformStringDelegate
    public java.lang.String toLowerCase(java.lang.String r1, java.util.Locale r2) {
            r0 = this;
            java.lang.String r1 = r1.toLowerCase(r2)
            java.lang.String r2 = "this as java.lang.String).toLowerCase(locale)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            return r1
    }

    @Override // androidx.compose.ui.text.PlatformStringDelegate
    public java.lang.String toUpperCase(java.lang.String r1, java.util.Locale r2) {
            r0 = this;
            java.lang.String r1 = r1.toUpperCase(r2)
            java.lang.String r2 = "this as java.lang.String).toUpperCase(locale)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            return r1
    }
}
