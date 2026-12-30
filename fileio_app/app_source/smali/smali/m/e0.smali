.class public final Lm/e0;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic e:Lm/h0;

.field public final synthetic f:F


# direct methods
.method public constructor <init>(Lm/h0;F)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm/e0;->e:Lm/h0;

    .line 2
    .line 3
    iput p2, p0, Lm/e0;->f:F

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, Ljava/lang/Number;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    iget-object p1, p0, Lm/e0;->e:Lm/h0;

    .line 8
    .line 9
    invoke-virtual {p1}, Lm/h0;->g()Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-nez v2, :cond_5

    .line 14
    .line 15
    iget-object v2, p1, Lm/h0;->g:LG/h0;

    .line 16
    .line 17
    iget-object v3, v2, LG/h0;->e:LG/K0;

    .line 18
    .line 19
    invoke-static {v3, v2}, LQ/p;->t(LQ/z;LQ/x;)LQ/z;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    check-cast v3, LG/K0;

    .line 24
    .line 25
    iget-wide v3, v3, LG/K0;->c:J

    .line 26
    .line 27
    const-wide/high16 v5, -0x8000000000000000L

    .line 28
    .line 29
    cmp-long v3, v3, v5

    .line 30
    .line 31
    if-nez v3, :cond_0

    .line 32
    .line 33
    invoke-virtual {v2, v0, v1}, LG/h0;->g(J)V

    .line 34
    .line 35
    .line 36
    iget-object v3, p1, Lm/h0;->a:Lm/L;

    .line 37
    .line 38
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 39
    .line 40
    iget-object v3, v3, Lm/L;->a:LG/j0;

    .line 41
    .line 42
    invoke-virtual {v3, v4}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    :cond_0
    iget-object v3, v2, LG/h0;->e:LG/K0;

    .line 46
    .line 47
    invoke-static {v3, v2}, LQ/p;->t(LQ/z;LQ/x;)LQ/z;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    check-cast v2, LG/K0;

    .line 52
    .line 53
    iget-wide v2, v2, LG/K0;->c:J

    .line 54
    .line 55
    sub-long/2addr v0, v2

    .line 56
    const/4 v2, 0x0

    .line 57
    iget v3, p0, Lm/e0;->f:F

    .line 58
    .line 59
    cmpg-float v2, v3, v2

    .line 60
    .line 61
    if-nez v2, :cond_1

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_1
    long-to-double v0, v0

    .line 65
    float-to-double v3, v3

    .line 66
    div-double/2addr v0, v3

    .line 67
    invoke-static {v0, v1}, Ljava/lang/Double;->isNaN(D)Z

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    if-nez v3, :cond_4

    .line 72
    .line 73
    invoke-static {v0, v1}, Ljava/lang/Math;->round(D)J

    .line 74
    .line 75
    .line 76
    move-result-wide v0

    .line 77
    :goto_0
    iget-object v3, p1, Lm/h0;->b:Lm/h0;

    .line 78
    .line 79
    if-nez v3, :cond_2

    .line 80
    .line 81
    iget-object v3, p1, Lm/h0;->f:LG/h0;

    .line 82
    .line 83
    invoke-virtual {v3, v0, v1}, LG/h0;->g(J)V

    .line 84
    .line 85
    .line 86
    :cond_2
    if-nez v2, :cond_3

    .line 87
    .line 88
    const/4 v2, 0x1

    .line 89
    goto :goto_1

    .line 90
    :cond_3
    const/4 v2, 0x0

    .line 91
    :goto_1
    invoke-virtual {p1, v0, v1, v2}, Lm/h0;->h(JZ)V

    .line 92
    .line 93
    .line 94
    goto :goto_2

    .line 95
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 96
    .line 97
    const-string v0, "Cannot round NaN value."

    .line 98
    .line 99
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    throw p1

    .line 103
    :cond_5
    :goto_2
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 104
    .line 105
    return-object p1
.end method
