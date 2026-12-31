package androidx.compose.material3;
/* compiled from: CalendarLocale.jvm.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a \u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0002\u001a*\u0010\n\u001a\u00020\u0002*\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\tH\u0000\"\u001a\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000*\n\u0010\u000b\"\u00020\f2\u00020\f¨\u0006\r"}, d2 = {"cachedFormatters", "Ljava/util/WeakHashMap;", "", "Ljava/text/NumberFormat;", "getCachedDateTimeFormatter", "minDigits", "", "maxDigits", "isGroupingUsed", "", "toLocalString", "CalendarLocale", "Ljava/util/Locale;", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CalendarLocale_jvmKt {
    private static final java.util.WeakHashMap<java.lang.String, java.text.NumberFormat> cachedFormatters = null;

    static {
            java.util.WeakHashMap r0 = new java.util.WeakHashMap
            r0.<init>()
            androidx.compose.material3.CalendarLocale_jvmKt.cachedFormatters = r0
            return
    }

    private static final java.text.NumberFormat getCachedDateTimeFormatter(int r3, int r4, boolean r5) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.StringBuilder r0 = r0.append(r3)
            r1 = 46
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r4)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.lang.String r1 = r1.toLanguageTag()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.util.WeakHashMap<java.lang.String, java.text.NumberFormat> r1 = androidx.compose.material3.CalendarLocale_jvmKt.cachedFormatters
            java.util.Map r1 = (java.util.Map) r1
            java.lang.Object r2 = r1.get(r0)
            if (r2 != 0) goto L49
            java.text.NumberFormat r2 = java.text.NumberFormat.getIntegerInstance()
            r2.setGroupingUsed(r5)
            r2.setMinimumIntegerDigits(r3)
            r2.setMaximumIntegerDigits(r4)
            r1.put(r0, r2)
        L49:
            java.text.NumberFormat r2 = (java.text.NumberFormat) r2
            return r2
    }

    public static final java.lang.String toLocalString(int r0, int r1, int r2, boolean r3) {
            java.text.NumberFormat r1 = getCachedDateTimeFormatter(r1, r2, r3)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = r1.format(r0)
            return r0
    }

    public static /* synthetic */ java.lang.String toLocalString$default(int r0, int r1, int r2, boolean r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L5
            r1 = 1
        L5:
            r5 = r4 & 2
            if (r5 == 0) goto Lb
            r2 = 40
        Lb:
            r4 = r4 & 4
            if (r4 == 0) goto L10
            r3 = 0
        L10:
            java.lang.String r0 = toLocalString(r0, r1, r2, r3)
            return r0
    }
}
