package p1;
/* renamed from: p1.o  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class AbstractC0715o {

    /* renamed from: a  reason: collision with root package name */
    public static final L1.e f6006a = null;

    /* renamed from: b  reason: collision with root package name */
    public static final L1.e f6007b = null;

    /* renamed from: c  reason: collision with root package name */
    public static final L1.e f6008c = null;

    /* renamed from: d  reason: collision with root package name */
    public static final L1.e f6009d = null;

    /* renamed from: e  reason: collision with root package name */
    public static final L1.e f6010e = null;

    /* renamed from: f  reason: collision with root package name */
    public static final L1.e f6011f = null;

    /* renamed from: g  reason: collision with root package name */
    public static final L1.e f6012g = null;

    /* renamed from: h  reason: collision with root package name */
    public static final L1.e f6013h = null;

    /* renamed from: i  reason: collision with root package name */
    public static final L1.e f6014i = null;

    /* renamed from: j  reason: collision with root package name */
    public static final L1.e f6015j = null;

    /* renamed from: k  reason: collision with root package name */
    public static final L1.e f6016k = null;

    /* renamed from: l  reason: collision with root package name */
    public static final L1.e f6017l = null;

    /* renamed from: m  reason: collision with root package name */
    public static final L1.e f6018m = null;

    /* renamed from: n  reason: collision with root package name */
    public static final L1.e f6019n = null;

    /* renamed from: o  reason: collision with root package name */
    public static final L1.e f6020o = null;

    /* renamed from: p  reason: collision with root package name */
    public static final L1.e f6021p = null;

    /* renamed from: q  reason: collision with root package name */
    public static final L1.e f6022q = null;

    static {
            L1.e r0 = new L1.e
            java.lang.String r1 = "^\\[(\\d{2}:\\d{2}):\\d{2}]\\s*(.*)$"
            r0.<init>(r1)
            p1.AbstractC0715o.f6006a = r0
            L1.e r0 = new L1.e
            java.lang.String r1 = "^\\[[^]]*?(\\d{2}:\\d{2}):\\d{2}[^]]*]\\s*(?:INFO|SUCCESS|WARN|ERROR|DEBUG)?\\s*(.*)$"
            r0.<init>(r1)
            p1.AbstractC0715o.f6007b = r0
            L1.e r0 = new L1.e
            java.lang.String r1 = "^(?:INFO|SUCCESS|WARN|WARNING|ERROR|DEBUG)\\s+(?:\\[[^]]*]\\s*)?(.*)$"
            r0.<init>(r1)
            p1.AbstractC0715o.f6008c = r0
            L1.e r0 = new L1.e
            java.lang.String r1 = "^.*?\\(\\d+\\):\\s*Honor\\s+(\\d+)/100\\s*\\|\\s*RP\\s+(\\d+).*$"
            r0.<init>(r1)
            p1.AbstractC0715o.f6009d = r0
            L1.e r0 = new L1.e
            java.lang.String r1 = "^\\[Squad\\s+(\\d+)]\\s*Player\\s*\\[\\d+/\\d+]:\\s*(.+?)\\s+logged in.*$"
            r2 = 0
            r0.<init>(r1, r2)
            p1.AbstractC0715o.f6010e = r0
            L1.e r0 = new L1.e
            java.lang.String r1 = "^Starting\\s+(BR[\\s_]+RANK|BR[\\s_]+CLASSIC|CS[\\s_]+RANK)\\s*\\((\\d+)\\s*squad\\(s\\)\\)\\s*-\\s*Unlimited.*$"
            r0.<init>(r1, r2)
            p1.AbstractC0715o.f6011f = r0
            L1.e r0 = new L1.e
            java.lang.String r1 = "^Checking Honor Score for (\\d+) account\\(s\\).*$"
            r0.<init>(r1, r2)
            p1.AbstractC0715o.f6012g = r0
            L1.e r0 = new L1.e
            java.lang.String r1 = "^\\[Squad\\s+(\\d+)]\\s*(?:Match\\s*#(\\d+)/Unlimited.*(?:found|Bots in game)|.*Entering arena).*$"
            r0.<init>(r1, r2)
            p1.AbstractC0715o.f6013h = r0
            L1.e r0 = new L1.e
            java.lang.String r1 = "^\\[Squad\\s+(\\d+)]\\s*Match\\s*#(\\d+)/Unlimited:\\s*Bots in game.*$"
            r0.<init>(r1, r2)
            p1.AbstractC0715o.f6014i = r0
            L1.e r0 = new L1.e
            java.lang.String r1 = "^\\[Squad\\s+(\\d+)]\\s*Match\\s*#(\\d+):\\s*Landed on map.*$"
            r0.<init>(r1, r2)
            p1.AbstractC0715o.f6015j = r0
            L1.e r0 = new L1.e
            java.lang.String r1 = "^\\[Squad\\s+(\\d+)]\\s*Finished\\.?$"
            r0.<init>(r1, r2)
            p1.AbstractC0715o.f6016k = r0
            L1.e r0 = new L1.e
            java.lang.String r1 = "^\\[Squad\\s+(\\d+)]\\s*Player\\s+.*sign-in failed.*$"
            r0.<init>(r1, r2)
            p1.AbstractC0715o.f6017l = r0
            L1.e r0 = new L1.e
            java.lang.String r1 = "^\\[Squad\\s+(\\d+)]\\s*Login incomplete.*$"
            r0.<init>(r1, r2)
            p1.AbstractC0715o.f6018m = r0
            L1.e r0 = new L1.e
            java.lang.String r1 = "^(?:.*?)\\s*\\([^)]*\\):\\s*sign-in network error.*$|^Honor unavailable$"
            r0.<init>(r1, r2)
            p1.AbstractC0715o.f6019n = r0
            L1.e r0 = new L1.e
            java.lang.String r1 = "rate limited\\s*\\(HTTP\\s*429\\)|too many requests"
            r0.<init>(r1, r2)
            p1.AbstractC0715o.f6020o = r0
            L1.e r0 = new L1.e
            java.lang.String r1 = "^All\\s+(\\d+)\\s+accounts\\s+ready(?:\\s+across\\s+(\\d+)\\s+squads?)?[!.]*$"
            r0.<init>(r1, r2)
            p1.AbstractC0715o.f6021p = r0
            L1.e r0 = new L1.e
            java.lang.String r1 = "^\\s*\\[?(?:INFO|SUCCESS|WARN|WARNING|ERROR|DEBUG)\\]?[\\s:|\\-–]+"
            r0.<init>(r1, r2)
            p1.AbstractC0715o.f6022q = r0
            return
    }

    public static final void a(D1.t r3, java.util.HashSet r4, java.util.HashSet r5, java.util.ArrayList r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r8)
            java.lang.String r1 = "|"
            r0.append(r1)
            r0.append(r9)
            java.lang.String r0 = r0.toString()
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = r0.toLowerCase(r1)
            java.lang.String r1 = "toLowerCase(...)"
            D1.i.d(r0, r1)
            java.lang.String r1 = "\\s+"
            java.util.regex.Pattern r1 = java.util.regex.Pattern.compile(r1)
            java.lang.String r2 = "compile(...)"
            D1.i.d(r1, r2)
            java.util.regex.Matcher r0 = r1.matcher(r0)
            java.lang.String r1 = " "
            java.lang.String r0 = r0.replaceAll(r1)
            java.lang.String r1 = "replaceAll(...)"
            D1.i.d(r0, r1)
            java.lang.Object r1 = r3.f943d
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L42
            return
        L42:
            if (r10 == 0) goto L4b
            boolean r4 = r4.add(r10)
            if (r4 != 0) goto L4b
            return
        L4b:
            boolean r4 = r5.add(r0)
            if (r4 != 0) goto L52
            return
        L52:
            r3.f943d = r0
            r3 = 0
            if (r7 == 0) goto L6c
            int r4 = r7.length()
            r5 = 5
            if (r4 < r5) goto L5f
            goto L60
        L5f:
            r7 = 0
        L60:
            if (r7 == 0) goto L6c
            java.lang.String r4 = r7.substring(r3, r5)
            java.lang.String r5 = "substring(...)"
            D1.i.d(r4, r5)
            goto L6e
        L6c:
            java.lang.String r4 = "--:--"
        L6e:
            int r5 = r8.length()
            r7 = 7
            if (r7 > r5) goto L7e
            int r5 = r8.length()
            java.lang.CharSequence r3 = r8.subSequence(r3, r5)
            goto L98
        L7e:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r7)
            r3.append(r8)
            int r5 = r8.length()
            int r7 = r7 - r5
            r5 = 1
            if (r5 > r7) goto L98
        L8e:
            r8 = 32
            r3.append(r8)
            if (r5 == r7) goto L98
            int r5 = r5 + 1
            goto L8e
        L98:
            java.lang.String r3 = r3.toString()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r7 = "["
            r5.<init>(r7)
            r5.append(r4)
            java.lang.String r4 = "]  "
            r5.append(r4)
            r5.append(r3)
            r5.append(r9)
            java.lang.String r3 = r5.toString()
            r6.add(r3)
            return
    }
}
