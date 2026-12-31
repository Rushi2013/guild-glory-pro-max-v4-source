package androidx.compose.material3.internal;
/* compiled from: CalendarModel.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0080T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"DaysInWeek", "", "MillisecondsIn24Hours", "", "datePatternAsInputFormat", "Landroidx/compose/material3/internal/DateInputFormat;", "localeFormat", "", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CalendarModelKt {
    public static final int DaysInWeek = 7;
    public static final long MillisecondsIn24Hours = 86400000;

    public static final androidx.compose.material3.internal.DateInputFormat datePatternAsInputFormat(java.lang.String r8) {
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
            kotlin.text.Regex r0 = new kotlin.text.Regex
            java.lang.String r1 = "[^dMy/\\-.]"
            r0.<init>(r1)
            java.lang.String r1 = ""
            java.lang.String r8 = r0.replace(r8, r1)
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
            kotlin.text.Regex r0 = new kotlin.text.Regex
            java.lang.String r1 = "d{1,2}"
            r0.<init>(r1)
            java.lang.String r1 = "dd"
            java.lang.String r8 = r0.replace(r8, r1)
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
            kotlin.text.Regex r0 = new kotlin.text.Regex
            java.lang.String r1 = "M{1,2}"
            r0.<init>(r1)
            java.lang.String r1 = "MM"
            java.lang.String r8 = r0.replace(r8, r1)
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
            kotlin.text.Regex r0 = new kotlin.text.Regex
            java.lang.String r1 = "y{1,4}"
            r0.<init>(r1)
            java.lang.String r1 = "yyyy"
            java.lang.String r2 = r0.replace(r8, r1)
            r6 = 4
            r7 = 0
            java.lang.String r3 = "My"
            java.lang.String r4 = "M/y"
            r5 = 0
            java.lang.String r8 = kotlin.text.StringsKt.replace$default(r2, r3, r4, r5, r6, r7)
            java.lang.String r0 = "."
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            java.lang.String r8 = kotlin.text.StringsKt.removeSuffix(r8, r0)
            kotlin.text.Regex r0 = new kotlin.text.Regex
            java.lang.String r1 = "[/\\-.]"
            r0.<init>(r1)
            r1 = r8
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r2 = 2
            r3 = 0
            r4 = 0
            kotlin.text.MatchResult r0 = kotlin.text.Regex.find$default(r0, r1, r4, r2, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            kotlin.text.MatchGroupCollection r0 = r0.getGroups()
            kotlin.text.MatchGroup r0 = r0.get(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            kotlin.ranges.IntRange r0 = r0.getRange()
            int r0 = r0.getFirst()
            int r1 = r0 + 1
            java.lang.String r0 = r8.substring(r0, r1)
            java.lang.String r1 = "this as java.lang.String…ing(startIndex, endIndex)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            androidx.compose.material3.internal.DateInputFormat r1 = new androidx.compose.material3.internal.DateInputFormat
            char r0 = r0.charAt(r4)
            r1.<init>(r8, r0)
            return r1
    }
}
