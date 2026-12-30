.class public final Lt/F;
.super LS/p;
.source "SourceFile"

# interfaces
.implements Lq0/m0;


# instance fields
.field public q:LJ1/c;

.field public r:Ls/d;

.field public s:Lp/N;

.field public t:Z

.field public u:Z

.field public v:Lx0/g;

.field public final w:Lt/D;

.field public x:Lt/D;


# direct methods
.method public constructor <init>(LJ1/c;Ls/d;Lp/N;ZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, LS/p;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lt/F;->q:LJ1/c;

    .line 5
    .line 6
    iput-object p2, p0, Lt/F;->r:Ls/d;

    .line 7
    .line 8
    iput-object p3, p0, Lt/F;->s:Lp/N;

    .line 9
    .line 10
    iput-boolean p4, p0, Lt/F;->t:Z

    .line 11
    .line 12
    iput-boolean p5, p0, Lt/F;->u:Z

    .line 13
    .line 14
    new-instance p1, Lt/D;

    .line 15
    .line 16
    const/4 p2, 0x0

    .line 17
    invoke-direct {p1, p0, p2}, Lt/D;-><init>(Lt/F;I)V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Lt/F;->w:Lt/D;

    .line 21
    .line 22
    invoke-virtual {p0}, Lt/F;->w0()V

    .line 23
    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final C(Lx0/i;)V
    .locals 7

    .line 1
    sget-object v0, Lx0/r;->a:[LJ1/d;

    .line 2
    .line 3
    sget-object v0, Lx0/p;->l:Lx0/s;

    .line 4
    .line 5
    sget-object v1, Lx0/r;->a:[LJ1/d;

    .line 6
    .line 7
    const/4 v2, 0x6

    .line 8
    aget-object v2, v1, v2

    .line 9
    .line 10
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 11
    .line 12
    invoke-virtual {v0, p1, v2}, Lx0/s;->a(Lx0/i;Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lt/F;->w:Lt/D;

    .line 16
    .line 17
    sget-object v2, Lx0/p;->E:Lx0/s;

    .line 18
    .line 19
    invoke-virtual {p1, v2, v0}, Lx0/i;->c(Lx0/s;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lt/F;->s:Lp/N;

    .line 23
    .line 24
    sget-object v2, Lp/N;->d:Lp/N;

    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    const-string v4, "scrollAxisRange"

    .line 28
    .line 29
    if-ne v0, v2, :cond_1

    .line 30
    .line 31
    iget-object v0, p0, Lt/F;->v:Lx0/g;

    .line 32
    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    sget-object v2, Lx0/p;->p:Lx0/s;

    .line 36
    .line 37
    const/16 v4, 0xb

    .line 38
    .line 39
    aget-object v4, v1, v4

    .line 40
    .line 41
    invoke-virtual {v2, p1, v0}, Lx0/s;->a(Lx0/i;Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    invoke-static {v4}, LD1/i;->h(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw v3

    .line 49
    :cond_1
    iget-object v0, p0, Lt/F;->v:Lx0/g;

    .line 50
    .line 51
    if-eqz v0, :cond_3

    .line 52
    .line 53
    sget-object v2, Lx0/p;->o:Lx0/s;

    .line 54
    .line 55
    const/16 v4, 0xa

    .line 56
    .line 57
    aget-object v4, v1, v4

    .line 58
    .line 59
    invoke-virtual {v2, p1, v0}, Lx0/s;->a(Lx0/i;Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    :goto_0
    iget-object v0, p0, Lt/F;->x:Lt/D;

    .line 63
    .line 64
    if-eqz v0, :cond_2

    .line 65
    .line 66
    sget-object v2, Lx0/h;->f:Lx0/s;

    .line 67
    .line 68
    new-instance v4, Lx0/a;

    .line 69
    .line 70
    invoke-direct {v4, v3, v0}, Lx0/a;-><init>(Ljava/lang/String;Lr1/c;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1, v2, v4}, Lx0/i;->c(Lx0/s;Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    :cond_2
    new-instance v0, Lt/C;

    .line 77
    .line 78
    const/4 v2, 0x0

    .line 79
    invoke-direct {v0, p0, v2}, Lt/C;-><init>(Lt/F;I)V

    .line 80
    .line 81
    .line 82
    sget-object v2, Lx0/h;->A:Lx0/s;

    .line 83
    .line 84
    new-instance v4, Lx0/a;

    .line 85
    .line 86
    new-instance v5, Lr0/x0;

    .line 87
    .line 88
    const/16 v6, 0xc

    .line 89
    .line 90
    invoke-direct {v5, v6, v0}, Lr0/x0;-><init>(ILjava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    invoke-direct {v4, v3, v5}, Lx0/a;-><init>(Ljava/lang/String;Lr1/c;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p1, v2, v4}, Lx0/i;->c(Lx0/s;Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    iget-object v0, p0, Lt/F;->r:Ls/d;

    .line 100
    .line 101
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 102
    .line 103
    .line 104
    new-instance v0, Lx0/b;

    .line 105
    .line 106
    const/4 v2, -0x1

    .line 107
    const/4 v3, 0x1

    .line 108
    invoke-direct {v0, v2, v3}, Lx0/b;-><init>(II)V

    .line 109
    .line 110
    .line 111
    sget-object v2, Lx0/p;->f:Lx0/s;

    .line 112
    .line 113
    const/16 v3, 0x14

    .line 114
    .line 115
    aget-object v1, v1, v3

    .line 116
    .line 117
    invoke-virtual {v2, p1, v0}, Lx0/s;->a(Lx0/i;Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    return-void

    .line 121
    :cond_3
    invoke-static {v4}, LD1/i;->h(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    throw v3
.end method

.method public final l0()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final w0()V
    .locals 4

    .line 1
    new-instance v0, Lx0/g;

    .line 2
    .line 3
    new-instance v1, Lt/C;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-direct {v1, p0, v2}, Lt/C;-><init>(Lt/F;I)V

    .line 7
    .line 8
    .line 9
    new-instance v2, Lt/C;

    .line 10
    .line 11
    const/4 v3, 0x2

    .line 12
    invoke-direct {v2, p0, v3}, Lt/C;-><init>(Lt/F;I)V

    .line 13
    .line 14
    .line 15
    iget-boolean v3, p0, Lt/F;->u:Z

    .line 16
    .line 17
    invoke-direct {v0, v1, v2, v3}, Lx0/g;-><init>(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Z)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lt/F;->v:Lx0/g;

    .line 21
    .line 22
    iget-boolean v0, p0, Lt/F;->t:Z

    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    new-instance v0, Lt/D;

    .line 27
    .line 28
    const/4 v1, 0x1

    .line 29
    invoke-direct {v0, p0, v1}, Lt/D;-><init>(Lt/F;I)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 v0, 0x0

    .line 34
    :goto_0
    iput-object v0, p0, Lt/F;->x:Lt/D;

    .line 35
    .line 36
    return-void
.end method
