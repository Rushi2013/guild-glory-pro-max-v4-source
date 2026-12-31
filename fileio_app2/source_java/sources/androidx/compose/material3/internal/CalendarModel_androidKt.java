package androidx.compose.material3.internal;
/* compiled from: CalendarModel.android.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u00012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004H\u0000\u001a8\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00062\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0\u000bH\u0000¨\u0006\r"}, d2 = {"createCalendarModel", "Landroidx/compose/material3/internal/CalendarModel;", "locale", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "formatWithSkeleton", "", "utcTimeMillis", "", "skeleton", "cache", "", "", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CalendarModel_androidKt {
    public static final androidx.compose.material3.internal.CalendarModel createCalendarModel(java.util.Locale r2) {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 26
            if (r0 < r1) goto Le
            androidx.compose.material3.internal.CalendarModelImpl r0 = new androidx.compose.material3.internal.CalendarModelImpl
            r0.<init>(r2)
            androidx.compose.material3.internal.CalendarModel r0 = (androidx.compose.material3.internal.CalendarModel) r0
            goto L15
        Le:
            androidx.compose.material3.internal.LegacyCalendarModelImpl r0 = new androidx.compose.material3.internal.LegacyCalendarModelImpl
            r0.<init>(r2)
            androidx.compose.material3.internal.CalendarModel r0 = (androidx.compose.material3.internal.CalendarModel) r0
        L15:
            return r0
    }

    public static final java.lang.String formatWithSkeleton(long r8, java.lang.String r10, java.util.Locale r11, java.util.Map<java.lang.String, java.lang.Object> r12) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "S:"
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r10)
            java.lang.String r1 = r11.toLanguageTag()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.Object r1 = r12.get(r0)
            if (r1 != 0) goto L24
            java.lang.String r1 = android.text.format.DateFormat.getBestDateTimePattern(r11, r10)
            r12.put(r0, r1)
        L24:
            java.lang.String r5 = r1.toString()
            int r10 = android.os.Build.VERSION.SDK_INT
            r0 = 26
            if (r10 < r0) goto L38
            androidx.compose.material3.internal.CalendarModelImpl$Companion r2 = androidx.compose.material3.internal.CalendarModelImpl.Companion
            r3 = r8
            r6 = r11
            r7 = r12
            java.lang.String r8 = r2.formatWithPattern(r3, r5, r6, r7)
            goto L41
        L38:
            androidx.compose.material3.internal.LegacyCalendarModelImpl$Companion r2 = androidx.compose.material3.internal.LegacyCalendarModelImpl.Companion
            r3 = r8
            r6 = r11
            r7 = r12
            java.lang.String r8 = r2.formatWithPattern(r3, r5, r6, r7)
        L41:
            return r8
    }
}
