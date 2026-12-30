.class public abstract LD/l0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LG/T0;

.field public static final b:LG/z;

.field public static final c:LD/m0;

.field public static final d:LD/m0;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    sget-object v0, LD/D;->m:LD/D;

    .line 2
    .line 3
    new-instance v1, LG/T0;

    .line 4
    .line 5
    invoke-direct {v1, v0}, LG/p0;-><init>(Lkotlin/jvm/functions/Function0;)V

    .line 6
    .line 7
    .line 8
    sput-object v1, LD/l0;->a:LG/T0;

    .line 9
    .line 10
    sget-object v0, LD/D;->l:LD/D;

    .line 11
    .line 12
    sget-object v1, LG/W;->i:LG/W;

    .line 13
    .line 14
    new-instance v2, LG/z;

    .line 15
    .line 16
    invoke-direct {v2, v1, v0}, LG/z;-><init>(LG/M0;Lkotlin/jvm/functions/Function0;)V

    .line 17
    .line 18
    .line 19
    sput-object v2, LD/l0;->b:LG/z;

    .line 20
    .line 21
    new-instance v0, LD/m0;

    .line 22
    .line 23
    sget-wide v1, LZ/t;->g:J

    .line 24
    .line 25
    const/4 v3, 0x1

    .line 26
    const/high16 v4, 0x7fc00000    # Float.NaN

    .line 27
    .line 28
    invoke-direct {v0, v3, v4, v1, v2}, LD/m0;-><init>(ZFJ)V

    .line 29
    .line 30
    .line 31
    sput-object v0, LD/l0;->c:LD/m0;

    .line 32
    .line 33
    new-instance v0, LD/m0;

    .line 34
    .line 35
    const/4 v3, 0x0

    .line 36
    invoke-direct {v0, v3, v4, v1, v2}, LD/m0;-><init>(ZFJ)V

    .line 37
    .line 38
    .line 39
    sput-object v0, LD/l0;->d:LD/m0;

    .line 40
    .line 41
    return-void
.end method

.method public static final a(IILG/p;Z)Ln/J;
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    and-int/2addr p1, v0

    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    move p3, v0

    .line 6
    :cond_0
    sget-wide v1, LZ/t;->g:J

    .line 7
    .line 8
    const p1, -0x4c54e819

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2, p1}, LG/p;->U(I)V

    .line 12
    .line 13
    .line 14
    sget-object p1, LD/l0;->a:LG/T0;

    .line 15
    .line 16
    invoke-virtual {p2, p1}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Ljava/lang/Boolean;

    .line 21
    .line 22
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    const/high16 v3, 0x7fc00000    # Float.NaN

    .line 27
    .line 28
    const/4 v4, 0x0

    .line 29
    if-eqz p1, :cond_6

    .line 30
    .line 31
    sget-object p1, LC/w;->a:Lm/m0;

    .line 32
    .line 33
    new-instance p1, LZ/t;

    .line 34
    .line 35
    invoke-direct {p1, v1, v2}, LZ/t;-><init>(J)V

    .line 36
    .line 37
    .line 38
    invoke-static {p1, p2}, LG/d;->M(Ljava/lang/Object;LG/p;)LG/c0;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    and-int/lit8 v1, p0, 0xe

    .line 43
    .line 44
    xor-int/lit8 v1, v1, 0x6

    .line 45
    .line 46
    const/4 v2, 0x4

    .line 47
    if-le v1, v2, :cond_1

    .line 48
    .line 49
    invoke-virtual {p2, p3}, LG/p;->g(Z)Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-nez v1, :cond_3

    .line 54
    .line 55
    :cond_1
    and-int/lit8 p0, p0, 0x6

    .line 56
    .line 57
    if-ne p0, v2, :cond_2

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_2
    move v0, v4

    .line 61
    :cond_3
    :goto_0
    invoke-virtual {p2, v3}, LG/p;->c(F)Z

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    or-int/2addr p0, v0

    .line 66
    invoke-virtual {p2}, LG/p;->K()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    if-nez p0, :cond_4

    .line 71
    .line 72
    sget-object p0, LG/l;->a:LG/W;

    .line 73
    .line 74
    if-ne v0, p0, :cond_5

    .line 75
    .line 76
    :cond_4
    new-instance v0, LC/f;

    .line 77
    .line 78
    invoke-direct {v0, p3, v3, p1}, LC/f;-><init>(ZFLG/c0;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p2, v0}, LG/p;->e0(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    :cond_5
    check-cast v0, LC/f;

    .line 85
    .line 86
    goto :goto_2

    .line 87
    :cond_6
    invoke-static {v3, v3}, LL0/e;->a(FF)Z

    .line 88
    .line 89
    .line 90
    move-result p0

    .line 91
    if-eqz p0, :cond_8

    .line 92
    .line 93
    invoke-static {v1, v2, v1, v2}, LZ/t;->c(JJ)Z

    .line 94
    .line 95
    .line 96
    move-result p0

    .line 97
    if-eqz p0, :cond_8

    .line 98
    .line 99
    if-eqz p3, :cond_7

    .line 100
    .line 101
    sget-object p0, LD/l0;->c:LD/m0;

    .line 102
    .line 103
    :goto_1
    move-object v0, p0

    .line 104
    goto :goto_2

    .line 105
    :cond_7
    sget-object p0, LD/l0;->d:LD/m0;

    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_8
    new-instance p0, LD/m0;

    .line 109
    .line 110
    invoke-direct {p0, p3, v3, v1, v2}, LD/m0;-><init>(ZFJ)V

    .line 111
    .line 112
    .line 113
    goto :goto_1

    .line 114
    :goto_2
    invoke-virtual {p2, v4}, LG/p;->p(Z)V

    .line 115
    .line 116
    .line 117
    return-object v0
.end method
