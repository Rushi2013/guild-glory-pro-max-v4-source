.class public final Lf0/A;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:LZ/l;

.field public b:F

.field public c:LL0/k;

.field public final d:LG/j0;

.field public final e:LG/j0;

.field public final f:Lf0/w;

.field public final g:LG/g0;

.field public h:F

.field public i:LZ/l;

.field public j:I


# direct methods
.method public constructor <init>(Lf0/b;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/high16 v0, 0x3f800000    # 1.0f

    .line 5
    .line 6
    iput v0, p0, Lf0/A;->b:F

    .line 7
    .line 8
    sget-object v1, LL0/k;->d:LL0/k;

    .line 9
    .line 10
    iput-object v1, p0, Lf0/A;->c:LL0/k;

    .line 11
    .line 12
    new-instance v1, LY/i;

    .line 13
    .line 14
    const-wide/16 v2, 0x0

    .line 15
    .line 16
    invoke-direct {v1, v2, v3}, LY/i;-><init>(J)V

    .line 17
    .line 18
    .line 19
    sget-object v2, LG/W;->i:LG/W;

    .line 20
    .line 21
    invoke-static {v1, v2}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    iput-object v1, p0, Lf0/A;->d:LG/j0;

    .line 26
    .line 27
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 28
    .line 29
    invoke-static {v1, v2}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    iput-object v1, p0, Lf0/A;->e:LG/j0;

    .line 34
    .line 35
    new-instance v1, Lf0/w;

    .line 36
    .line 37
    invoke-direct {v1, p1}, Lf0/w;-><init>(Lf0/b;)V

    .line 38
    .line 39
    .line 40
    new-instance p1, LA/K;

    .line 41
    .line 42
    const/16 v2, 0xe

    .line 43
    .line 44
    invoke-direct {p1, v2, p0}, LA/K;-><init>(ILjava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    iput-object p1, v1, Lf0/w;->f:LD1/j;

    .line 48
    .line 49
    iput-object v1, p0, Lf0/A;->f:Lf0/w;

    .line 50
    .line 51
    const/4 p1, 0x0

    .line 52
    invoke-static {p1}, LG/d;->I(I)LG/g0;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    iput-object p1, p0, Lf0/A;->g:LG/g0;

    .line 57
    .line 58
    iput v0, p0, Lf0/A;->h:F

    .line 59
    .line 60
    const/4 p1, -0x1

    .line 61
    iput p1, p0, Lf0/A;->j:I

    .line 62
    .line 63
    return-void
.end method


# virtual methods
.method public final a(Lq0/F;JFLZ/l;)V
    .locals 4

    .line 1
    iget v0, p0, Lf0/A;->b:F

    .line 2
    .line 3
    cmpg-float v0, v0, p4

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iput p4, p0, Lf0/A;->h:F

    .line 9
    .line 10
    iput p4, p0, Lf0/A;->b:F

    .line 11
    .line 12
    :goto_0
    iget-object v0, p0, Lf0/A;->a:LZ/l;

    .line 13
    .line 14
    invoke-static {v0, p5}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    iput-object p5, p0, Lf0/A;->i:LZ/l;

    .line 21
    .line 22
    iput-object p5, p0, Lf0/A;->a:LZ/l;

    .line 23
    .line 24
    :cond_1
    invoke-virtual {p1}, Lq0/F;->getLayoutDirection()LL0/k;

    .line 25
    .line 26
    .line 27
    move-result-object p5

    .line 28
    iget-object v0, p0, Lf0/A;->c:LL0/k;

    .line 29
    .line 30
    if-eq v0, p5, :cond_2

    .line 31
    .line 32
    iput-object p5, p0, Lf0/A;->c:LL0/k;

    .line 33
    .line 34
    :cond_2
    iget-object p5, p1, Lq0/F;->d:Lb0/b;

    .line 35
    .line 36
    invoke-interface {p5}, Lb0/d;->g()J

    .line 37
    .line 38
    .line 39
    move-result-wide v0

    .line 40
    invoke-static {v0, v1}, LY/i;->d(J)F

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    invoke-static {p2, p3}, LY/i;->d(J)F

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    sub-float/2addr v0, v1

    .line 49
    invoke-interface {p5}, Lb0/d;->g()J

    .line 50
    .line 51
    .line 52
    move-result-wide v1

    .line 53
    invoke-static {v1, v2}, LY/i;->b(J)F

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    invoke-static {p2, p3}, LY/i;->b(J)F

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    sub-float/2addr v1, v2

    .line 62
    iget-object v2, p5, Lb0/b;->e:LF0/n;

    .line 63
    .line 64
    iget-object v2, v2, LF0/n;->b:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v2, LA/Z;

    .line 67
    .line 68
    const/4 v3, 0x0

    .line 69
    invoke-virtual {v2, v3, v3, v0, v1}, LA/Z;->t(FFFF)V

    .line 70
    .line 71
    .line 72
    cmpl-float p4, p4, v3

    .line 73
    .line 74
    const/high16 v2, -0x80000000

    .line 75
    .line 76
    if-lez p4, :cond_3

    .line 77
    .line 78
    :try_start_0
    invoke-static {p2, p3}, LY/i;->d(J)F

    .line 79
    .line 80
    .line 81
    move-result p4

    .line 82
    cmpl-float p4, p4, v3

    .line 83
    .line 84
    if-lez p4, :cond_3

    .line 85
    .line 86
    invoke-static {p2, p3}, LY/i;->b(J)F

    .line 87
    .line 88
    .line 89
    move-result p2

    .line 90
    cmpl-float p2, p2, v3

    .line 91
    .line 92
    if-lez p2, :cond_3

    .line 93
    .line 94
    invoke-virtual {p0, p1}, Lf0/A;->c(Lq0/F;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 95
    .line 96
    .line 97
    goto :goto_1

    .line 98
    :catchall_0
    move-exception p1

    .line 99
    iget-object p2, p5, Lb0/b;->e:LF0/n;

    .line 100
    .line 101
    iget-object p2, p2, LF0/n;->b:Ljava/lang/Object;

    .line 102
    .line 103
    check-cast p2, LA/Z;

    .line 104
    .line 105
    neg-float p3, v0

    .line 106
    neg-float p4, v1

    .line 107
    invoke-virtual {p2, v2, v2, p3, p4}, LA/Z;->t(FFFF)V

    .line 108
    .line 109
    .line 110
    throw p1

    .line 111
    :cond_3
    :goto_1
    iget-object p1, p5, Lb0/b;->e:LF0/n;

    .line 112
    .line 113
    iget-object p1, p1, LF0/n;->b:Ljava/lang/Object;

    .line 114
    .line 115
    check-cast p1, LA/Z;

    .line 116
    .line 117
    neg-float p2, v0

    .line 118
    neg-float p3, v1

    .line 119
    invoke-virtual {p1, v2, v2, p2, p3}, LA/Z;->t(FFFF)V

    .line 120
    .line 121
    .line 122
    return-void
.end method

.method public final b()J
    .locals 2

    .line 1
    iget-object v0, p0, Lf0/A;->d:LG/j0;

    .line 2
    .line 3
    invoke-virtual {v0}, LG/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LY/i;

    .line 8
    .line 9
    iget-wide v0, v0, LY/i;->a:J

    .line 10
    .line 11
    return-wide v0
.end method

.method public final c(Lq0/F;)V
    .locals 10

    .line 1
    iget-object v0, p0, Lf0/A;->i:LZ/l;

    .line 2
    .line 3
    iget-object v1, p0, Lf0/A;->f:Lf0/w;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, v1, Lf0/w;->g:LG/j0;

    .line 8
    .line 9
    invoke-virtual {v0}, LG/j0;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, LZ/l;

    .line 14
    .line 15
    :cond_0
    iget-object v2, p0, Lf0/A;->e:LG/j0;

    .line 16
    .line 17
    invoke-virtual {v2}, LG/j0;->getValue()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Ljava/lang/Boolean;

    .line 22
    .line 23
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_1

    .line 28
    .line 29
    invoke-virtual {p1}, Lq0/F;->getLayoutDirection()LL0/k;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    sget-object v3, LL0/k;->e:LL0/k;

    .line 34
    .line 35
    if-ne v2, v3, :cond_1

    .line 36
    .line 37
    iget-object v2, p1, Lq0/F;->d:Lb0/b;

    .line 38
    .line 39
    invoke-interface {v2}, Lb0/d;->v()J

    .line 40
    .line 41
    .line 42
    move-result-wide v3

    .line 43
    iget-object v2, v2, Lb0/b;->e:LF0/n;

    .line 44
    .line 45
    invoke-virtual {v2}, LF0/n;->p()J

    .line 46
    .line 47
    .line 48
    move-result-wide v5

    .line 49
    invoke-virtual {v2}, LF0/n;->h()LZ/p;

    .line 50
    .line 51
    .line 52
    move-result-object v7

    .line 53
    invoke-interface {v7}, LZ/p;->h()V

    .line 54
    .line 55
    .line 56
    :try_start_0
    iget-object v7, v2, LF0/n;->b:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v7, LA/Z;

    .line 59
    .line 60
    const/high16 v8, -0x40800000    # -1.0f

    .line 61
    .line 62
    const/high16 v9, 0x3f800000    # 1.0f

    .line 63
    .line 64
    invoke-virtual {v7, v8, v9, v3, v4}, LA/Z;->z(FFJ)V

    .line 65
    .line 66
    .line 67
    iget v3, p0, Lf0/A;->h:F

    .line 68
    .line 69
    invoke-virtual {v1, p1, v3, v0}, Lf0/w;->e(Lb0/d;FLZ/l;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 70
    .line 71
    .line 72
    invoke-virtual {v2}, LF0/n;->h()LZ/p;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-interface {p1}, LZ/p;->b()V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v2, v5, v6}, LF0/n;->A(J)V

    .line 80
    .line 81
    .line 82
    goto :goto_0

    .line 83
    :catchall_0
    move-exception p1

    .line 84
    invoke-virtual {v2}, LF0/n;->h()LZ/p;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-interface {v0}, LZ/p;->b()V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v2, v5, v6}, LF0/n;->A(J)V

    .line 92
    .line 93
    .line 94
    throw p1

    .line 95
    :cond_1
    iget v2, p0, Lf0/A;->h:F

    .line 96
    .line 97
    invoke-virtual {v1, p1, v2, v0}, Lf0/w;->e(Lb0/d;FLZ/l;)V

    .line 98
    .line 99
    .line 100
    :goto_0
    iget-object p1, p0, Lf0/A;->g:LG/g0;

    .line 101
    .line 102
    invoke-virtual {p1}, LG/g0;->g()I

    .line 103
    .line 104
    .line 105
    move-result p1

    .line 106
    iput p1, p0, Lf0/A;->j:I

    .line 107
    .line 108
    return-void
.end method
