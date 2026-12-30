.class public final Lw/Q;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Lw/Y;

.field public final b:LG/s0;

.field public final c:Lr0/S0;

.field public final d:Ly/s;

.field public e:LF0/E;

.field public final f:LG/j0;

.field public final g:LG/j0;

.field public h:Lo0/p;

.field public final i:LG/j0;

.field public j:Lz0/f;

.field public final k:LG/j0;

.field public final l:LG/j0;

.field public final m:LG/j0;

.field public final n:LG/j0;

.field public final o:LG/j0;

.field public p:Z

.field public final q:LG/j0;

.field public final r:LF0/n;

.field public s:Lkotlin/jvm/functions/Function1;

.field public final t:Lw/r;

.field public final u:Lw/r;

.field public final v:LZ/g;

.field public w:J

.field public final x:LG/j0;

.field public final y:LG/j0;


# direct methods
.method public constructor <init>(Lw/Y;LG/s0;Lr0/S0;)V
    .locals 7

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw/Q;->a:Lw/Y;

    .line 5
    .line 6
    iput-object p2, p0, Lw/Q;->b:LG/s0;

    .line 7
    .line 8
    iput-object p3, p0, Lw/Q;->c:Lr0/S0;

    .line 9
    .line 10
    new-instance p1, Ly/s;

    .line 11
    .line 12
    const/4 p2, 0x4

    .line 13
    invoke-direct {p1, p2}, Ly/s;-><init>(I)V

    .line 14
    .line 15
    .line 16
    new-instance p2, LF0/y;

    .line 17
    .line 18
    sget-object v0, Lz0/g;->a:Lz0/f;

    .line 19
    .line 20
    sget-wide v1, Lz0/F;->b:J

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    invoke-direct {p2, v0, v1, v2, v3}, LF0/y;-><init>(Lz0/f;JLz0/F;)V

    .line 24
    .line 25
    .line 26
    iput-object p2, p1, Ly/s;->e:Ljava/lang/Object;

    .line 27
    .line 28
    new-instance v4, LF0/j;

    .line 29
    .line 30
    iget-wide v5, p2, LF0/y;->b:J

    .line 31
    .line 32
    invoke-direct {v4, v0, v5, v6}, LF0/j;-><init>(Lz0/f;J)V

    .line 33
    .line 34
    .line 35
    iput-object v4, p1, Ly/s;->f:Ljava/lang/Object;

    .line 36
    .line 37
    iput-object p1, p0, Lw/Q;->d:Ly/s;

    .line 38
    .line 39
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 40
    .line 41
    sget-object p2, LG/W;->i:LG/W;

    .line 42
    .line 43
    invoke-static {p1, p2}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lw/Q;->f:LG/j0;

    .line 48
    .line 49
    const/4 v0, 0x0

    .line 50
    int-to-float v0, v0

    .line 51
    new-instance v4, LL0/e;

    .line 52
    .line 53
    invoke-direct {v4, v0}, LL0/e;-><init>(F)V

    .line 54
    .line 55
    .line 56
    invoke-static {v4, p2}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    iput-object v0, p0, Lw/Q;->g:LG/j0;

    .line 61
    .line 62
    invoke-static {v3, p2}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    iput-object v0, p0, Lw/Q;->i:LG/j0;

    .line 67
    .line 68
    sget-object v0, Lw/G;->d:Lw/G;

    .line 69
    .line 70
    invoke-static {v0, p2}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    iput-object v0, p0, Lw/Q;->k:LG/j0;

    .line 75
    .line 76
    invoke-static {p1, p2}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    iput-object v0, p0, Lw/Q;->l:LG/j0;

    .line 81
    .line 82
    invoke-static {p1, p2}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    iput-object v0, p0, Lw/Q;->m:LG/j0;

    .line 87
    .line 88
    invoke-static {p1, p2}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    iput-object v0, p0, Lw/Q;->n:LG/j0;

    .line 93
    .line 94
    invoke-static {p1, p2}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    iput-object p1, p0, Lw/Q;->o:LG/j0;

    .line 99
    .line 100
    const/4 p1, 0x1

    .line 101
    iput-boolean p1, p0, Lw/Q;->p:Z

    .line 102
    .line 103
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 104
    .line 105
    invoke-static {p1, p2}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    iput-object p1, p0, Lw/Q;->q:LG/j0;

    .line 110
    .line 111
    new-instance p1, LF0/n;

    .line 112
    .line 113
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 114
    .line 115
    .line 116
    iput-object p3, p1, LF0/n;->b:Ljava/lang/Object;

    .line 117
    .line 118
    iput-object p1, p0, Lw/Q;->r:LF0/n;

    .line 119
    .line 120
    sget-object p1, Lw/e;->i:Lw/e;

    .line 121
    .line 122
    iput-object p1, p0, Lw/Q;->s:Lkotlin/jvm/functions/Function1;

    .line 123
    .line 124
    new-instance p1, Lw/r;

    .line 125
    .line 126
    const/4 p3, 0x5

    .line 127
    invoke-direct {p1, p0, p3}, Lw/r;-><init>(Lw/Q;I)V

    .line 128
    .line 129
    .line 130
    iput-object p1, p0, Lw/Q;->t:Lw/r;

    .line 131
    .line 132
    new-instance p1, Lw/r;

    .line 133
    .line 134
    const/4 p3, 0x4

    .line 135
    invoke-direct {p1, p0, p3}, Lw/r;-><init>(Lw/Q;I)V

    .line 136
    .line 137
    .line 138
    iput-object p1, p0, Lw/Q;->u:Lw/r;

    .line 139
    .line 140
    invoke-static {}, LZ/J;->g()LZ/g;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    iput-object p1, p0, Lw/Q;->v:LZ/g;

    .line 145
    .line 146
    sget-wide v3, LZ/t;->g:J

    .line 147
    .line 148
    iput-wide v3, p0, Lw/Q;->w:J

    .line 149
    .line 150
    new-instance p1, Lz0/F;

    .line 151
    .line 152
    invoke-direct {p1, v1, v2}, Lz0/F;-><init>(J)V

    .line 153
    .line 154
    .line 155
    invoke-static {p1, p2}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    iput-object p1, p0, Lw/Q;->x:LG/j0;

    .line 160
    .line 161
    new-instance p1, Lz0/F;

    .line 162
    .line 163
    invoke-direct {p1, v1, v2}, Lz0/F;-><init>(J)V

    .line 164
    .line 165
    .line 166
    invoke-static {p1, p2}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    iput-object p1, p0, Lw/Q;->y:LG/j0;

    .line 171
    .line 172
    return-void
.end method


# virtual methods
.method public final a()Lw/G;
    .locals 1

    .line 1
    iget-object v0, p0, Lw/Q;->k:LG/j0;

    .line 2
    .line 3
    invoke-virtual {v0}, LG/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lw/G;

    .line 8
    .line 9
    return-object v0
.end method

.method public final b()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lw/Q;->f:LG/j0;

    .line 2
    .line 3
    invoke-virtual {v0}, LG/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final c()Lo0/p;
    .locals 3

    .line 1
    iget-object v0, p0, Lw/Q;->h:Lo0/p;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-interface {v0}, Lo0/p;->r()Z

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v0, v1

    .line 14
    :goto_0
    return-object v0
.end method

.method public final d()Lw/p0;
    .locals 1

    .line 1
    iget-object v0, p0, Lw/Q;->i:LG/j0;

    .line 2
    .line 3
    invoke-virtual {v0}, LG/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lw/p0;

    .line 8
    .line 9
    return-object v0
.end method

.method public final e(J)V
    .locals 1

    .line 1
    new-instance v0, Lz0/F;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Lz0/F;-><init>(J)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lw/Q;->y:LG/j0;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final f(J)V
    .locals 1

    .line 1
    new-instance v0, Lz0/F;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Lz0/F;-><init>(J)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lw/Q;->x:LG/j0;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
