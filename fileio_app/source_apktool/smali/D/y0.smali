.class public final LD/y0;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic e:LS/q;

.field public final synthetic f:LZ/O;

.field public final synthetic g:J

.field public final synthetic h:F

.field public final synthetic i:Lq/i;

.field public final synthetic j:Z

.field public final synthetic k:Lkotlin/jvm/functions/Function0;

.field public final synthetic l:F

.field public final synthetic m:LO/o;


# direct methods
.method public constructor <init>(LS/q;LZ/O;JFLq/i;ZLkotlin/jvm/functions/Function0;FLO/o;)V
    .locals 0

    .line 1
    iput-object p1, p0, LD/y0;->e:LS/q;

    .line 2
    .line 3
    iput-object p2, p0, LD/y0;->f:LZ/O;

    .line 4
    .line 5
    iput-wide p3, p0, LD/y0;->g:J

    .line 6
    .line 7
    iput p5, p0, LD/y0;->h:F

    .line 8
    .line 9
    iput-object p6, p0, LD/y0;->i:Lq/i;

    .line 10
    .line 11
    iput-boolean p7, p0, LD/y0;->j:Z

    .line 12
    .line 13
    iput-object p8, p0, LD/y0;->k:Lkotlin/jvm/functions/Function0;

    .line 14
    .line 15
    iput p9, p0, LD/y0;->l:F

    .line 16
    .line 17
    iput-object p10, p0, LD/y0;->m:LO/o;

    .line 18
    .line 19
    const/4 p1, 0x2

    .line 20
    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    .line 21
    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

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
    const/4 v0, 0x2

    .line 12
    if-ne p2, v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p1}, LG/p;->B()Z

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    if-nez p2, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {p1}, LG/p;->P()V

    .line 22
    .line 23
    .line 24
    goto/16 :goto_2

    .line 25
    .line 26
    :cond_1
    :goto_0
    sget-object p2, LD/Q;->a:LG/T0;

    .line 27
    .line 28
    sget-object p2, Landroidx/compose/material3/MinimumInteractiveModifier;->a:Landroidx/compose/material3/MinimumInteractiveModifier;

    .line 29
    .line 30
    iget-object v0, p0, LD/y0;->e:LS/q;

    .line 31
    .line 32
    invoke-interface {v0, p2}, LS/q;->i(LS/q;)LS/q;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    iget-wide v0, p0, LD/y0;->g:J

    .line 37
    .line 38
    iget v2, p0, LD/y0;->h:F

    .line 39
    .line 40
    invoke-static {v0, v1, v2, p1}, LD/z0;->c(JFLG/p;)J

    .line 41
    .line 42
    .line 43
    move-result-wide v0

    .line 44
    sget-object v2, Lr0/m0;->f:LG/T0;

    .line 45
    .line 46
    invoke-virtual {p1, v2}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    iget v3, p0, LD/y0;->l:F

    .line 51
    .line 52
    check-cast v2, LL0/b;

    .line 53
    .line 54
    invoke-interface {v2, v3}, LL0/b;->H(F)F

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    iget-object v3, p0, LD/y0;->f:LZ/O;

    .line 59
    .line 60
    invoke-static {p2, v3, v0, v1, v2}, LD/z0;->b(LS/q;LZ/O;JF)LS/q;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    const/4 p2, 0x7

    .line 65
    const/4 v0, 0x0

    .line 66
    invoke-static {v0, p2, p1, v0}, LD/l0;->a(IILG/p;Z)Ln/J;

    .line 67
    .line 68
    .line 69
    move-result-object v6

    .line 70
    const/4 v8, 0x0

    .line 71
    const/4 v9, 0x0

    .line 72
    iget-object v5, p0, LD/y0;->i:Lq/i;

    .line 73
    .line 74
    iget-boolean v7, p0, LD/y0;->j:Z

    .line 75
    .line 76
    iget-object v10, p0, LD/y0;->k:Lkotlin/jvm/functions/Function0;

    .line 77
    .line 78
    invoke-static/range {v4 .. v10}, Landroidx/compose/foundation/a;->d(LS/q;Lq/i;Ln/J;ZLjava/lang/String;Lx0/f;Lkotlin/jvm/functions/Function0;)LS/q;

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
    move-result-object v4

    .line 95
    invoke-static {p1, p2}, LS/a;->d(LG/p;LS/q;)LS/q;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    sget-object v5, Lq0/j;->c:Lq0/i;

    .line 100
    .line 101
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 102
    .line 103
    .line 104
    sget-object v5, Lq0/i;->b:Lq0/n;

    .line 105
    .line 106
    invoke-virtual {p1}, LG/p;->Y()V

    .line 107
    .line 108
    .line 109
    iget-boolean v6, p1, LG/p;->O:Z

    .line 110
    .line 111
    if-eqz v6, :cond_2

    .line 112
    .line 113
    invoke-virtual {p1, v5}, LG/p;->l(Lq0/n;)V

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
    sget-object v5, Lq0/i;->e:Lq0/h;

    .line 121
    .line 122
    invoke-static {p1, v1, v5}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 123
    .line 124
    .line 125
    sget-object v1, Lq0/i;->d:Lq0/h;

    .line 126
    .line 127
    invoke-static {p1, v4, v1}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 128
    .line 129
    .line 130
    sget-object v1, Lq0/i;->f:Lq0/h;

    .line 131
    .line 132
    iget-boolean v4, p1, LG/p;->O:Z

    .line 133
    .line 134
    if-nez v4, :cond_3

    .line 135
    .line 136
    invoke-virtual {p1}, LG/p;->K()Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v4

    .line 140
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 141
    .line 142
    .line 143
    move-result-object v5

    .line 144
    invoke-static {v4, v5}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result v4

    .line 148
    if-nez v4, :cond_4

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
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 159
    .line 160
    .line 161
    move-result-object p2

    .line 162
    iget-object v0, p0, LD/y0;->m:LO/o;

    .line 163
    .line 164
    invoke-virtual {v0, p1, p2}, LO/o;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    invoke-virtual {p1, v2}, LG/p;->p(Z)V

    .line 168
    .line 169
    .line 170
    :goto_2
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 171
    .line 172
    return-object p1
.end method
