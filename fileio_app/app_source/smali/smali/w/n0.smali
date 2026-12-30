.class public final Lw/n0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final f:Ly/s;


# instance fields
.field public final a:LG/f0;

.field public final b:LG/f0;

.field public c:LY/e;

.field public d:J

.field public final e:LG/j0;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    sget-object v0, Lw/m0;->e:Lw/m0;

    .line 2
    .line 3
    sget-object v1, Lw/e;->q:Lw/e;

    .line 4
    .line 5
    new-instance v2, LD/z;

    .line 6
    .line 7
    invoke-direct {v2, v0}, LD/z;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    invoke-static {v0, v1}, LD1/w;->d(ILjava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    sget-object v0, LP/o;->a:Ly/s;

    .line 15
    .line 16
    new-instance v0, Ly/s;

    .line 17
    .line 18
    const/4 v3, 0x5

    .line 19
    invoke-direct {v0, v2, v3, v1}, Ly/s;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    sput-object v0, Lw/n0;->f:Ly/s;

    .line 23
    .line 24
    return-void
.end method

.method public constructor <init>(Lp/N;F)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p2}, LG/d;->H(F)LG/f0;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    iput-object p2, p0, Lw/n0;->a:LG/f0;

    .line 9
    .line 10
    const/4 p2, 0x0

    .line 11
    invoke-static {p2}, LG/d;->H(F)LG/f0;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    iput-object p2, p0, Lw/n0;->b:LG/f0;

    .line 16
    .line 17
    sget-object p2, LY/e;->e:LY/e;

    .line 18
    .line 19
    iput-object p2, p0, Lw/n0;->c:LY/e;

    .line 20
    .line 21
    sget-wide v0, Lz0/F;->b:J

    .line 22
    .line 23
    iput-wide v0, p0, Lw/n0;->d:J

    .line 24
    .line 25
    sget-object p2, LG/W;->i:LG/W;

    .line 26
    .line 27
    invoke-static {p1, p2}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iput-object p1, p0, Lw/n0;->e:LG/j0;

    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public final a(Lp/N;LY/e;II)V
    .locals 7

    .line 1
    sub-int/2addr p4, p3

    .line 2
    int-to-float p4, p4

    .line 3
    iget-object v0, p0, Lw/n0;->b:LG/f0;

    .line 4
    .line 5
    invoke-virtual {v0, p4}, LG/f0;->h(F)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lw/n0;->c:LY/e;

    .line 9
    .line 10
    iget v1, v0, LY/e;->a:F

    .line 11
    .line 12
    iget v2, p2, LY/e;->a:F

    .line 13
    .line 14
    cmpg-float v1, v2, v1

    .line 15
    .line 16
    iget-object v3, p0, Lw/n0;->a:LG/f0;

    .line 17
    .line 18
    const/4 v4, 0x0

    .line 19
    iget v5, p2, LY/e;->b:F

    .line 20
    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    iget v0, v0, LY/e;->b:F

    .line 24
    .line 25
    cmpg-float v0, v5, v0

    .line 26
    .line 27
    if-nez v0, :cond_0

    .line 28
    .line 29
    goto :goto_4

    .line 30
    :cond_0
    sget-object v0, Lp/N;->d:Lp/N;

    .line 31
    .line 32
    if-ne p1, v0, :cond_1

    .line 33
    .line 34
    const/4 p1, 0x1

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 p1, 0x0

    .line 37
    :goto_0
    if-eqz p1, :cond_2

    .line 38
    .line 39
    move v2, v5

    .line 40
    :cond_2
    if-eqz p1, :cond_3

    .line 41
    .line 42
    iget p1, p2, LY/e;->d:F

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_3
    iget p1, p2, LY/e;->c:F

    .line 46
    .line 47
    :goto_1
    invoke-virtual {v3}, LG/f0;->g()F

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    int-to-float p3, p3

    .line 52
    add-float v1, v0, p3

    .line 53
    .line 54
    cmpl-float v5, p1, v1

    .line 55
    .line 56
    if-lez v5, :cond_4

    .line 57
    .line 58
    :goto_2
    sub-float/2addr p1, v1

    .line 59
    goto :goto_3

    .line 60
    :cond_4
    cmpg-float v5, v2, v0

    .line 61
    .line 62
    if-gez v5, :cond_5

    .line 63
    .line 64
    sub-float v6, p1, v2

    .line 65
    .line 66
    cmpl-float v6, v6, p3

    .line 67
    .line 68
    if-lez v6, :cond_5

    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_5
    if-gez v5, :cond_6

    .line 72
    .line 73
    sub-float/2addr p1, v2

    .line 74
    cmpg-float p1, p1, p3

    .line 75
    .line 76
    if-gtz p1, :cond_6

    .line 77
    .line 78
    sub-float p1, v2, v0

    .line 79
    .line 80
    goto :goto_3

    .line 81
    :cond_6
    move p1, v4

    .line 82
    :goto_3
    invoke-virtual {v3}, LG/f0;->g()F

    .line 83
    .line 84
    .line 85
    move-result p3

    .line 86
    add-float/2addr p3, p1

    .line 87
    invoke-virtual {v3, p3}, LG/f0;->h(F)V

    .line 88
    .line 89
    .line 90
    iput-object p2, p0, Lw/n0;->c:LY/e;

    .line 91
    .line 92
    :goto_4
    invoke-virtual {v3}, LG/f0;->g()F

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    invoke-static {p1, v4, p4}, La/a;->t(FFF)F

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    invoke-virtual {v3, p1}, LG/f0;->h(F)V

    .line 101
    .line 102
    .line 103
    return-void
.end method
