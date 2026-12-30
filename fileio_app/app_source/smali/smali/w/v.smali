.class public final Lw/v;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic e:Lw/Q;

.field public final synthetic f:LX/p;

.field public final synthetic g:Z

.field public final synthetic h:Z

.field public final synthetic i:LA/b0;

.field public final synthetic j:LD/N;


# direct methods
.method public constructor <init>(Lw/Q;LX/p;ZZLA/b0;LD/N;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw/v;->e:Lw/Q;

    .line 2
    .line 3
    iput-object p2, p0, Lw/v;->f:LX/p;

    .line 4
    .line 5
    iput-boolean p3, p0, Lw/v;->g:Z

    .line 6
    .line 7
    iput-boolean p4, p0, Lw/v;->h:Z

    .line 8
    .line 9
    iput-object p5, p0, Lw/v;->i:LA/b0;

    .line 10
    .line 11
    iput-object p6, p0, Lw/v;->j:LD/N;

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    check-cast p1, LY/c;

    .line 2
    .line 3
    iget-wide v0, p1, LY/c;->a:J

    .line 4
    .line 5
    iget-object p1, p0, Lw/v;->e:Lw/Q;

    .line 6
    .line 7
    invoke-virtual {p1}, Lw/Q;->b()Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    sget-object v2, LX/i;->i:LX/i;

    .line 14
    .line 15
    iget-object v3, p0, Lw/v;->f:LX/p;

    .line 16
    .line 17
    invoke-virtual {v3, v2}, LX/p;->a(Lkotlin/jvm/functions/Function1;)Z

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-boolean v2, p0, Lw/v;->g:Z

    .line 22
    .line 23
    if-nez v2, :cond_1

    .line 24
    .line 25
    iget-object v2, p1, Lw/Q;->c:Lr0/S0;

    .line 26
    .line 27
    if-eqz v2, :cond_1

    .line 28
    .line 29
    check-cast v2, Lr0/n0;

    .line 30
    .line 31
    invoke-virtual {v2}, Lr0/n0;->b()V

    .line 32
    .line 33
    .line 34
    :cond_1
    :goto_0
    invoke-virtual {p1}, Lw/Q;->b()Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-eqz v2, :cond_3

    .line 39
    .line 40
    iget-boolean v2, p0, Lw/v;->h:Z

    .line 41
    .line 42
    if-eqz v2, :cond_3

    .line 43
    .line 44
    invoke-virtual {p1}, Lw/Q;->a()Lw/G;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    sget-object v3, Lw/G;->e:Lw/G;

    .line 49
    .line 50
    if-eq v2, v3, :cond_2

    .line 51
    .line 52
    invoke-virtual {p1}, Lw/Q;->d()Lw/p0;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    if-eqz v2, :cond_3

    .line 57
    .line 58
    const/4 v3, 0x1

    .line 59
    invoke-virtual {v2, v0, v1, v3}, Lw/p0;->b(JZ)I

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    iget-object v1, p0, Lw/v;->j:LD/N;

    .line 64
    .line 65
    invoke-virtual {v1, v0}, LD/N;->b(I)I

    .line 66
    .line 67
    .line 68
    iget-object v1, p1, Lw/Q;->d:Ly/s;

    .line 69
    .line 70
    iget-object v1, v1, Ly/s;->e:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast v1, LF0/y;

    .line 73
    .line 74
    invoke-static {v0, v0}, LY/f;->e(II)J

    .line 75
    .line 76
    .line 77
    move-result-wide v2

    .line 78
    const/4 v0, 0x5

    .line 79
    const/4 v4, 0x0

    .line 80
    invoke-static {v1, v4, v2, v3, v0}, LF0/y;->a(LF0/y;Lz0/f;JI)LF0/y;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    iget-object v1, p1, Lw/Q;->t:Lw/r;

    .line 85
    .line 86
    invoke-virtual {v1, v0}, Lw/r;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    iget-object v0, p1, Lw/Q;->a:Lw/Y;

    .line 90
    .line 91
    iget-object v0, v0, Lw/Y;->a:Lz0/f;

    .line 92
    .line 93
    iget-object v0, v0, Lz0/f;->a:Ljava/lang/String;

    .line 94
    .line 95
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    if-lez v0, :cond_3

    .line 100
    .line 101
    sget-object v0, Lw/G;->f:Lw/G;

    .line 102
    .line 103
    iget-object p1, p1, Lw/Q;->k:LG/j0;

    .line 104
    .line 105
    invoke-virtual {p1, v0}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_2
    new-instance p1, LY/c;

    .line 110
    .line 111
    invoke-direct {p1, v0, v1}, LY/c;-><init>(J)V

    .line 112
    .line 113
    .line 114
    iget-object v0, p0, Lw/v;->i:LA/b0;

    .line 115
    .line 116
    invoke-virtual {v0, p1}, LA/b0;->e(LY/c;)V

    .line 117
    .line 118
    .line 119
    :cond_3
    :goto_1
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 120
    .line 121
    return-object p1
.end method
