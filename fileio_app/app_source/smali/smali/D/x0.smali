.class public final LD/x0;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic e:LS/q;

.field public final synthetic f:LZ/O;

.field public final synthetic g:J

.field public final synthetic h:F

.field public final synthetic i:F

.field public final synthetic j:LO/o;


# direct methods
.method public constructor <init>(LS/q;LZ/O;JFFLO/o;)V
    .locals 0

    .line 1
    iput-object p1, p0, LD/x0;->e:LS/q;

    .line 2
    .line 3
    iput-object p2, p0, LD/x0;->f:LZ/O;

    .line 4
    .line 5
    iput-wide p3, p0, LD/x0;->g:J

    .line 6
    .line 7
    iput p5, p0, LD/x0;->h:F

    .line 8
    .line 9
    iput p6, p0, LD/x0;->i:F

    .line 10
    .line 11
    iput-object p7, p0, LD/x0;->j:LO/o;

    .line 12
    .line 13
    const/4 p1, 0x2

    .line 14
    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    check-cast p1, LG/p;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    and-int/lit8 p2, p2, 0x3

    .line 10
    .line 11
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 12
    .line 13
    const/4 v1, 0x2

    .line 14
    if-ne p2, v1, :cond_1

    .line 15
    .line 16
    invoke-virtual {p1}, LG/p;->B()Z

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    if-nez p2, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {p1}, LG/p;->P()V

    .line 24
    .line 25
    .line 26
    goto/16 :goto_2

    .line 27
    .line 28
    :cond_1
    :goto_0
    iget-wide v2, p0, LD/x0;->g:J

    .line 29
    .line 30
    iget p2, p0, LD/x0;->h:F

    .line 31
    .line 32
    invoke-static {v2, v3, p2, p1}, LD/z0;->c(JFLG/p;)J

    .line 33
    .line 34
    .line 35
    move-result-wide v2

    .line 36
    sget-object p2, Lr0/m0;->f:LG/T0;

    .line 37
    .line 38
    invoke-virtual {p1, p2}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    iget v4, p0, LD/x0;->i:F

    .line 43
    .line 44
    check-cast p2, LL0/b;

    .line 45
    .line 46
    invoke-interface {p2, v4}, LL0/b;->H(F)F

    .line 47
    .line 48
    .line 49
    move-result p2

    .line 50
    iget-object v4, p0, LD/x0;->f:LZ/O;

    .line 51
    .line 52
    iget-object v5, p0, LD/x0;->e:LS/q;

    .line 53
    .line 54
    invoke-static {v5, v4, v2, v3, p2}, LD/z0;->b(LS/q;LZ/O;JF)LS/q;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    sget-object v2, LD/y;->h:LD/y;

    .line 59
    .line 60
    sget-object v3, Lx0/j;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 61
    .line 62
    new-instance v3, Landroidx/compose/ui/semantics/AppendedSemanticsElement;

    .line 63
    .line 64
    const/4 v4, 0x0

    .line 65
    invoke-direct {v3, v2, v4}, Landroidx/compose/ui/semantics/AppendedSemanticsElement;-><init>(Lkotlin/jvm/functions/Function1;Z)V

    .line 66
    .line 67
    .line 68
    invoke-interface {p2, v3}, LS/q;->i(LS/q;)LS/q;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    new-instance v2, LD/w0;

    .line 73
    .line 74
    const/4 v3, 0x0

    .line 75
    invoke-direct {v2, v1, v3}, Lx1/i;-><init>(ILv1/d;)V

    .line 76
    .line 77
    .line 78
    invoke-static {p2, v0, v2}, Lk0/w;->a(LS/q;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)LS/q;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    sget-object v1, LS/b;->d:LS/i;

    .line 83
    .line 84
    const/4 v2, 0x1

    .line 85
    invoke-static {v1, v2}, Lr/n;->e(LS/i;Z)Lo0/E;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    iget v3, p1, LG/p;->P:I

    .line 90
    .line 91
    invoke-virtual {p1}, LG/p;->m()LG/n0;

    .line 92
    .line 93
    .line 94
    move-result-object v5

    .line 95
    invoke-static {p1, p2}, LS/a;->d(LG/p;LS/q;)LS/q;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    sget-object v6, Lq0/j;->c:Lq0/i;

    .line 100
    .line 101
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 102
    .line 103
    .line 104
    sget-object v6, Lq0/i;->b:Lq0/n;

    .line 105
    .line 106
    invoke-virtual {p1}, LG/p;->Y()V

    .line 107
    .line 108
    .line 109
    iget-boolean v7, p1, LG/p;->O:Z

    .line 110
    .line 111
    if-eqz v7, :cond_2

    .line 112
    .line 113
    invoke-virtual {p1, v6}, LG/p;->l(Lq0/n;)V

    .line 114
    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_2
    invoke-virtual {p1}, LG/p;->h0()V

    .line 118
    .line 119
    .line 120
    :goto_1
    sget-object v6, Lq0/i;->e:Lq0/h;

    .line 121
    .line 122
    invoke-static {p1, v1, v6}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 123
    .line 124
    .line 125
    sget-object v1, Lq0/i;->d:Lq0/h;

    .line 126
    .line 127
    invoke-static {p1, v5, v1}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 128
    .line 129
    .line 130
    sget-object v1, Lq0/i;->f:Lq0/h;

    .line 131
    .line 132
    iget-boolean v5, p1, LG/p;->O:Z

    .line 133
    .line 134
    if-nez v5, :cond_3

    .line 135
    .line 136
    invoke-virtual {p1}, LG/p;->K()Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v5

    .line 140
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 141
    .line 142
    .line 143
    move-result-object v6

    .line 144
    invoke-static {v5, v6}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result v5

    .line 148
    if-nez v5, :cond_4

    .line 149
    .line 150
    :cond_3
    invoke-static {v3, p1, v3, v1}, LA/m;->k(ILG/p;ILq0/h;)V

    .line 151
    .line 152
    .line 153
    :cond_4
    sget-object v1, Lq0/i;->c:Lq0/h;

    .line 154
    .line 155
    invoke-static {p1, p2, v1}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 156
    .line 157
    .line 158
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 159
    .line 160
    .line 161
    move-result-object p2

    .line 162
    iget-object v1, p0, LD/x0;->j:LO/o;

    .line 163
    .line 164
    invoke-virtual {v1, p1, p2}, LO/o;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    invoke-virtual {p1, v2}, LG/p;->p(Z)V

    .line 168
    .line 169
    .line 170
    :goto_2
    return-object v0
.end method
