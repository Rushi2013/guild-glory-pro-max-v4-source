package A0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class E {

    /* renamed from: a  reason: collision with root package name */
    public final java.lang.CharSequence f217a;

    /* renamed from: b  reason: collision with root package name */
    public final int f218b;

    /* renamed from: c  reason: collision with root package name */
    public final int f219c;

    /* renamed from: d  reason: collision with root package name */
    public final android.text.TextPaint f220d;

    /* renamed from: e  reason: collision with root package name */
    public final int f221e;

    /* renamed from: f  reason: collision with root package name */
    public final android.text.TextDirectionHeuristic f222f;

    /* renamed from: g  reason: collision with root package name */
    public final android.text.Layout.Alignment f223g;

    /* renamed from: h  reason: collision with root package name */
    public final int f224h;

    /* renamed from: i  reason: collision with root package name */
    public final android.text.TextUtils.TruncateAt f225i;

    /* renamed from: j  reason: collision with root package name */
    public final int f226j;

    /* renamed from: k  reason: collision with root package name */
    public final float f227k;

    /* renamed from: l  reason: collision with root package name */
    public final float f228l;

    /* renamed from: m  reason: collision with root package name */
    public final int f229m;

    /* renamed from: n  reason: collision with root package name */
    public final boolean f230n;

    /* renamed from: o  reason: collision with root package name */
    public final boolean f231o;

    /* renamed from: p  reason: collision with root package name */
    public final int f232p;

    /* renamed from: q  reason: collision with root package name */
    public final int f233q;

    /* renamed from: r  reason: collision with root package name */
    public final int f234r;

    /* renamed from: s  reason: collision with root package name */
    public final int f235s;

    /* renamed from: t  reason: collision with root package name */
    public final int[] f236t;

    /* renamed from: u  reason: collision with root package name */
    public final int[] f237u;

    public E(java.lang.CharSequence r10, int r11, int r12, android.text.TextPaint r13, int r14, android.text.TextDirectionHeuristic r15, android.text.Layout.Alignment r16, int r17, android.text.TextUtils.TruncateAt r18, int r19, float r20, float r21, int r22, boolean r23, boolean r24, int r25, int r26, int r27, int r28, int[] r29, int[] r30) {
            r9 = this;
            r0 = r9
            r1 = r11
            r2 = r12
            r3 = r14
            r4 = r17
            r5 = r19
            r6 = r20
            r9.<init>()
            r7 = r10
            r0.f217a = r7
            r0.f218b = r1
            r0.f219c = r2
            r8 = r13
            r0.f220d = r8
            r0.f221e = r3
            r8 = r15
            r0.f222f = r8
            r8 = r16
            r0.f223g = r8
            r0.f224h = r4
            r8 = r18
            r0.f225i = r8
            r0.f226j = r5
            r0.f227k = r6
            r8 = r21
            r0.f228l = r8
            r8 = r22
            r0.f229m = r8
            r8 = r23
            r0.f230n = r8
            r8 = r24
            r0.f231o = r8
            r8 = r25
            r0.f232p = r8
            r8 = r26
            r0.f233q = r8
            r8 = r27
            r0.f234r = r8
            r8 = r28
            r0.f235s = r8
            r8 = r29
            r0.f236t = r8
            r8 = r30
            r0.f237u = r8
            if (r1 < 0) goto L92
            if (r1 > r2) goto L92
            int r1 = r10.length()
            if (r2 < 0) goto L8a
            if (r2 > r1) goto L8a
            if (r4 < 0) goto L82
            if (r3 < 0) goto L7a
            if (r5 < 0) goto L72
            r1 = 0
            int r1 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r1 < 0) goto L6a
            return
        L6a:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "invalid lineSpacingMultiplier value"
            r1.<init>(r2)
            throw r1
        L72:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "invalid ellipsizedWidth value"
            r1.<init>(r2)
            throw r1
        L7a:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "invalid width value"
            r1.<init>(r2)
            throw r1
        L82:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "invalid maxLines value"
            r1.<init>(r2)
            throw r1
        L8a:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "invalid end value"
            r1.<init>(r2)
            throw r1
        L92:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "invalid start value"
            r1.<init>(r2)
            throw r1
    }
}
