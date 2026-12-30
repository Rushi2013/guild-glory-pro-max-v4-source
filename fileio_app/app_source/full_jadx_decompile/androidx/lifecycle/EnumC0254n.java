package androidx.lifecycle;
/* renamed from: androidx.lifecycle.n  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public enum EnumC0254n extends java.lang.Enum {
    private static final /* synthetic */ androidx.lifecycle.EnumC0254n[] $VALUES = null;
    public static final androidx.lifecycle.C0252l Companion = null;
    public static final androidx.lifecycle.EnumC0254n ON_ANY = null;
    public static final androidx.lifecycle.EnumC0254n ON_CREATE = null;
    public static final androidx.lifecycle.EnumC0254n ON_DESTROY = null;
    public static final androidx.lifecycle.EnumC0254n ON_PAUSE = null;
    public static final androidx.lifecycle.EnumC0254n ON_RESUME = null;
    public static final androidx.lifecycle.EnumC0254n ON_START = null;
    public static final androidx.lifecycle.EnumC0254n ON_STOP = null;

    static {
            androidx.lifecycle.n r0 = new androidx.lifecycle.n
            java.lang.String r1 = "ON_CREATE"
            r2 = 0
            r0.<init>(r1, r2)
            androidx.lifecycle.EnumC0254n.ON_CREATE = r0
            androidx.lifecycle.n r1 = new androidx.lifecycle.n
            java.lang.String r2 = "ON_START"
            r3 = 1
            r1.<init>(r2, r3)
            androidx.lifecycle.EnumC0254n.ON_START = r1
            androidx.lifecycle.n r2 = new androidx.lifecycle.n
            java.lang.String r3 = "ON_RESUME"
            r4 = 2
            r2.<init>(r3, r4)
            androidx.lifecycle.EnumC0254n.ON_RESUME = r2
            androidx.lifecycle.n r3 = new androidx.lifecycle.n
            java.lang.String r4 = "ON_PAUSE"
            r5 = 3
            r3.<init>(r4, r5)
            androidx.lifecycle.EnumC0254n.ON_PAUSE = r3
            androidx.lifecycle.n r4 = new androidx.lifecycle.n
            java.lang.String r5 = "ON_STOP"
            r6 = 4
            r4.<init>(r5, r6)
            androidx.lifecycle.EnumC0254n.ON_STOP = r4
            androidx.lifecycle.n r5 = new androidx.lifecycle.n
            java.lang.String r6 = "ON_DESTROY"
            r7 = 5
            r5.<init>(r6, r7)
            androidx.lifecycle.EnumC0254n.ON_DESTROY = r5
            androidx.lifecycle.n r6 = new androidx.lifecycle.n
            java.lang.String r7 = "ON_ANY"
            r8 = 6
            r6.<init>(r7, r8)
            androidx.lifecycle.EnumC0254n.ON_ANY = r6
            androidx.lifecycle.n[] r0 = new androidx.lifecycle.EnumC0254n[]{r0, r1, r2, r3, r4, r5, r6}
            androidx.lifecycle.EnumC0254n.$VALUES = r0
            androidx.lifecycle.l r0 = new androidx.lifecycle.l
            r0.<init>()
            androidx.lifecycle.EnumC0254n.Companion = r0
            return
    }

    public static androidx.lifecycle.EnumC0254n valueOf(java.lang.String r1) {
            java.lang.Class<androidx.lifecycle.n> r0 = androidx.lifecycle.EnumC0254n.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.lifecycle.n r1 = (androidx.lifecycle.EnumC0254n) r1
            return r1
    }

    public static androidx.lifecycle.EnumC0254n[] values() {
            androidx.lifecycle.n[] r0 = androidx.lifecycle.EnumC0254n.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.lifecycle.n[] r0 = (androidx.lifecycle.EnumC0254n[]) r0
            return r0
    }

    public final androidx.lifecycle.EnumC0255o a() {
            r3 = this;
            int[] r0 = androidx.lifecycle.AbstractC0253m.f3666a
            int r1 = r3.ordinal()
            r0 = r0[r1]
            switch(r0) {
                case 1: goto L2b;
                case 2: goto L2b;
                case 3: goto L28;
                case 4: goto L28;
                case 5: goto L25;
                case 6: goto L22;
                default: goto Lb;
            }
        Lb:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r3)
            java.lang.String r2 = " has no target state"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L22:
            androidx.lifecycle.o r0 = androidx.lifecycle.EnumC0255o.f3667d
            return r0
        L25:
            androidx.lifecycle.o r0 = androidx.lifecycle.EnumC0255o.f3671h
            return r0
        L28:
            androidx.lifecycle.o r0 = androidx.lifecycle.EnumC0255o.f3670g
            return r0
        L2b:
            androidx.lifecycle.o r0 = androidx.lifecycle.EnumC0255o.f3669f
            return r0
    }
}
