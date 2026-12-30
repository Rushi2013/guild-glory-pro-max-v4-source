.class public abstract Lr/n;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/util/HashMap;

.field public static final b:Ljava/util/HashMap;

.field public static final c:Lr/m;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {v0}, Lr/n;->c(Z)Ljava/util/HashMap;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    sput-object v0, Lr/n;->a:Ljava/util/HashMap;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-static {v0}, Lr/n;->c(Z)Ljava/util/HashMap;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sput-object v0, Lr/n;->b:Ljava/util/HashMap;

    .line 14
    .line 15
    sget-object v0, Lr/m;->b:Lr/m;

    .line 16
    .line 17
    sput-object v0, Lr/n;->c:Lr/m;

    .line 18
    .line 19
    return-void
.end method

.method public static final a(LS/q;LG/p;I)V
    .locals 5

    .line 1
    const v0, -0xc96ce69

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, LG/p;->W(I)LG/p;

    .line 5
    .line 6
    .line 7
    and-int/lit8 v0, p2, 0x6

    .line 8
    .line 9
    const/4 v1, 0x2

    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p1, p0}, LG/p;->f(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    const/4 v0, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move v0, v1

    .line 21
    :goto_0
    or-int/2addr v0, p2

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move v0, p2

    .line 24
    :goto_1
    and-int/lit8 v0, v0, 0x3

    .line 25
    .line 26
    if-ne v0, v1, :cond_3

    .line 27
    .line 28
    invoke-virtual {p1}, LG/p;->B()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_2

    .line 33
    .line 34
    goto :goto_2

    .line 35
    :cond_2
    invoke-virtual {p1}, LG/p;->P()V

    .line 36
    .line 37
    .line 38
    goto :goto_4

    .line 39
    :cond_3
    :goto_2
    iget v0, p1, LG/p;->P:I

    .line 40
    .line 41
    invoke-static {p1, p0}, LS/a;->d(LG/p;LS/q;)LS/q;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {p1}, LG/p;->m()LG/n0;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    sget-object v3, Lq0/j;->c:Lq0/i;

    .line 50
    .line 51
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    sget-object v3, Lq0/i;->b:Lq0/n;

    .line 55
    .line 56
    invoke-virtual {p1}, LG/p;->Y()V

    .line 57
    .line 58
    .line 59
    iget-boolean v4, p1, LG/p;->O:Z

    .line 60
    .line 61
    if-eqz v4, :cond_4

    .line 62
    .line 63
    invoke-virtual {p1, v3}, LG/p;->l(Lq0/n;)V

    .line 64
    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_4
    invoke-virtual {p1}, LG/p;->h0()V

    .line 68
    .line 69
    .line 70
    :goto_3
    sget-object v3, Lq0/i;->e:Lq0/h;

    .line 71
    .line 72
    sget-object v4, Lr/n;->c:Lr/m;

    .line 73
    .line 74
    invoke-static {p1, v4, v3}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 75
    .line 76
    .line 77
    sget-object v3, Lq0/i;->d:Lq0/h;

    .line 78
    .line 79
    invoke-static {p1, v2, v3}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 80
    .line 81
    .line 82
    sget-object v2, Lq0/i;->c:Lq0/h;

    .line 83
    .line 84
    invoke-static {p1, v1, v2}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 85
    .line 86
    .line 87
    sget-object v1, Lq0/i;->f:Lq0/h;

    .line 88
    .line 89
    iget-boolean v2, p1, LG/p;->O:Z

    .line 90
    .line 91
    if-nez v2, :cond_5

    .line 92
    .line 93
    invoke-virtual {p1}, LG/p;->K()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    invoke-static {v2, v3}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    if-nez v2, :cond_6

    .line 106
    .line 107
    :cond_5
    invoke-static {v0, p1, v0, v1}, LA/m;->k(ILG/p;ILq0/h;)V

    .line 108
    .line 109
    .line 110
    :cond_6
    const/4 v0, 0x1

    .line 111
    invoke-virtual {p1, v0}, LG/p;->p(Z)V

    .line 112
    .line 113
    .line 114
    :goto_4
    invoke-virtual {p1}, LG/p;->t()LG/s0;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    if-eqz p1, :cond_7

    .line 119
    .line 120
    new-instance v0, LO0/u;

    .line 121
    .line 122
    const/4 v1, 0x3

    .line 123
    invoke-direct {v0, p2, v1, p0}, LO0/u;-><init>(IILjava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    iput-object v0, p1, LG/s0;->d:Lkotlin/jvm/functions/Function2;

    .line 127
    .line 128
    :cond_7
    return-void
.end method

.method public static final b(Lo0/L;Lo0/M;Lo0/D;LL0/k;IILS/i;)V
    .locals 6

    .line 1
    invoke-interface {p2}, Lo0/D;->t()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    instance-of v0, p2, Lr/k;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast p2, Lr/k;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p2, 0x0

    .line 13
    :goto_0
    if-eqz p2, :cond_2

    .line 14
    .line 15
    iget-object p2, p2, Lr/k;->q:LS/i;

    .line 16
    .line 17
    if-nez p2, :cond_1

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_1
    move-object v0, p2

    .line 21
    goto :goto_2

    .line 22
    :cond_2
    :goto_1
    move-object v0, p6

    .line 23
    :goto_2
    iget p2, p1, Lo0/M;->d:I

    .line 24
    .line 25
    iget p6, p1, Lo0/M;->e:I

    .line 26
    .line 27
    invoke-static {p2, p6}, Li0/c;->c(II)J

    .line 28
    .line 29
    .line 30
    move-result-wide v1

    .line 31
    invoke-static {p4, p5}, Li0/c;->c(II)J

    .line 32
    .line 33
    .line 34
    move-result-wide v3

    .line 35
    move-object v5, p3

    .line 36
    invoke-virtual/range {v0 .. v5}, LS/i;->a(JJLL0/k;)J

    .line 37
    .line 38
    .line 39
    move-result-wide p2

    .line 40
    invoke-static {p0, p1, p2, p3}, Lo0/L;->e(Lo0/L;Lo0/M;J)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public static final c(Z)Ljava/util/HashMap;
    .locals 2

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    const/16 v1, 0x9

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sget-object v1, LS/b;->d:LS/i;

    .line 9
    .line 10
    invoke-static {v0, p0, v1}, Lr/n;->d(Ljava/util/HashMap;ZLS/i;)V

    .line 11
    .line 12
    .line 13
    sget-object v1, LS/b;->e:LS/i;

    .line 14
    .line 15
    invoke-static {v0, p0, v1}, Lr/n;->d(Ljava/util/HashMap;ZLS/i;)V

    .line 16
    .line 17
    .line 18
    sget-object v1, LS/b;->f:LS/i;

    .line 19
    .line 20
    invoke-static {v0, p0, v1}, Lr/n;->d(Ljava/util/HashMap;ZLS/i;)V

    .line 21
    .line 22
    .line 23
    sget-object v1, LS/b;->g:LS/i;

    .line 24
    .line 25
    invoke-static {v0, p0, v1}, Lr/n;->d(Ljava/util/HashMap;ZLS/i;)V

    .line 26
    .line 27
    .line 28
    sget-object v1, LS/b;->h:LS/i;

    .line 29
    .line 30
    invoke-static {v0, p0, v1}, Lr/n;->d(Ljava/util/HashMap;ZLS/i;)V

    .line 31
    .line 32
    .line 33
    sget-object v1, LS/b;->i:LS/i;

    .line 34
    .line 35
    invoke-static {v0, p0, v1}, Lr/n;->d(Ljava/util/HashMap;ZLS/i;)V

    .line 36
    .line 37
    .line 38
    sget-object v1, LS/b;->j:LS/i;

    .line 39
    .line 40
    invoke-static {v0, p0, v1}, Lr/n;->d(Ljava/util/HashMap;ZLS/i;)V

    .line 41
    .line 42
    .line 43
    sget-object v1, LS/b;->k:LS/i;

    .line 44
    .line 45
    invoke-static {v0, p0, v1}, Lr/n;->d(Ljava/util/HashMap;ZLS/i;)V

    .line 46
    .line 47
    .line 48
    sget-object v1, LS/b;->l:LS/i;

    .line 49
    .line 50
    invoke-static {v0, p0, v1}, Lr/n;->d(Ljava/util/HashMap;ZLS/i;)V

    .line 51
    .line 52
    .line 53
    return-object v0
.end method

.method public static final d(Ljava/util/HashMap;ZLS/i;)V
    .locals 1

    .line 1
    new-instance v0, Lr/q;

    .line 2
    .line 3
    invoke-direct {v0, p2, p1}, Lr/q;-><init>(LS/i;Z)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static final e(LS/i;Z)Lo0/E;
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    sget-object v0, Lr/n;->a:Ljava/util/HashMap;

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    sget-object v0, Lr/n;->b:Ljava/util/HashMap;

    .line 7
    .line 8
    :goto_0
    invoke-virtual {v0, p0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lo0/E;

    .line 13
    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    new-instance v0, Lr/q;

    .line 17
    .line 18
    invoke-direct {v0, p0, p1}, Lr/q;-><init>(LS/i;Z)V

    .line 19
    .line 20
    .line 21
    :cond_1
    return-object v0
.end method
