.class public final LA/c;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic e:J

.field public final synthetic f:Z

.field public final synthetic g:LS/q;

.field public final synthetic h:LA/o;


# direct methods
.method public constructor <init>(JZLS/q;LA/o;)V
    .locals 0

    .line 1
    iput-wide p1, p0, LA/c;->e:J

    .line 2
    .line 3
    iput-boolean p3, p0, LA/c;->f:Z

    .line 4
    .line 5
    iput-object p4, p0, LA/c;->g:LS/q;

    .line 6
    .line 7
    iput-object p5, p0, LA/c;->h:LA/o;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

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
    goto/16 :goto_3

    .line 25
    .line 26
    :cond_1
    :goto_0
    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    iget-wide v2, p0, LA/c;->e:J

    .line 32
    .line 33
    cmp-long p2, v2, v0

    .line 34
    .line 35
    sget-object v0, LG/l;->a:LG/W;

    .line 36
    .line 37
    iget-object v1, p0, LA/c;->h:LA/o;

    .line 38
    .line 39
    iget-boolean v4, p0, LA/c;->f:Z

    .line 40
    .line 41
    const/4 v5, 0x0

    .line 42
    if-eqz p2, :cond_8

    .line 43
    .line 44
    const p2, -0x31eeb398    # -6.094259E8f

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1, p2}, LG/p;->U(I)V

    .line 48
    .line 49
    .line 50
    if-eqz v4, :cond_2

    .line 51
    .line 52
    sget-object p2, Lr/c;->b:Lr/b;

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_2
    sget-object p2, Lr/c;->a:Lr/b;

    .line 56
    .line 57
    :goto_1
    const/16 v6, 0x20

    .line 58
    .line 59
    shr-long v6, v2, v6

    .line 60
    .line 61
    long-to-int v6, v6

    .line 62
    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 63
    .line 64
    .line 65
    move-result v8

    .line 66
    const-wide v6, 0xffffffffL

    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    and-long/2addr v2, v6

    .line 72
    long-to-int v2, v2

    .line 73
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 74
    .line 75
    .line 76
    move-result v9

    .line 77
    iget-object v7, p0, LA/c;->g:LS/q;

    .line 78
    .line 79
    const/16 v12, 0xc

    .line 80
    .line 81
    const/4 v10, 0x0

    .line 82
    const/4 v11, 0x0

    .line 83
    invoke-static/range {v7 .. v12}, Landroidx/compose/foundation/layout/b;->n(LS/q;FFFFI)LS/q;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    sget-object v3, LS/b;->m:LS/h;

    .line 88
    .line 89
    invoke-static {p2, v3, p1, v5}, Lr/L;->a(Lr/f;LS/h;LG/p;I)Lr/M;

    .line 90
    .line 91
    .line 92
    move-result-object p2

    .line 93
    iget v3, p1, LG/p;->P:I

    .line 94
    .line 95
    invoke-virtual {p1}, LG/p;->m()LG/n0;

    .line 96
    .line 97
    .line 98
    move-result-object v6

    .line 99
    invoke-static {p1, v2}, LS/a;->d(LG/p;LS/q;)LS/q;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    sget-object v7, Lq0/j;->c:Lq0/i;

    .line 104
    .line 105
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 106
    .line 107
    .line 108
    sget-object v7, Lq0/i;->b:Lq0/n;

    .line 109
    .line 110
    invoke-virtual {p1}, LG/p;->Y()V

    .line 111
    .line 112
    .line 113
    iget-boolean v8, p1, LG/p;->O:Z

    .line 114
    .line 115
    if-eqz v8, :cond_3

    .line 116
    .line 117
    invoke-virtual {p1, v7}, LG/p;->l(Lq0/n;)V

    .line 118
    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_3
    invoke-virtual {p1}, LG/p;->h0()V

    .line 122
    .line 123
    .line 124
    :goto_2
    sget-object v7, Lq0/i;->e:Lq0/h;

    .line 125
    .line 126
    invoke-static {p1, p2, v7}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 127
    .line 128
    .line 129
    sget-object p2, Lq0/i;->d:Lq0/h;

    .line 130
    .line 131
    invoke-static {p1, v6, p2}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 132
    .line 133
    .line 134
    sget-object p2, Lq0/i;->f:Lq0/h;

    .line 135
    .line 136
    iget-boolean v6, p1, LG/p;->O:Z

    .line 137
    .line 138
    if-nez v6, :cond_4

    .line 139
    .line 140
    invoke-virtual {p1}, LG/p;->K()Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v6

    .line 144
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 145
    .line 146
    .line 147
    move-result-object v7

    .line 148
    invoke-static {v6, v7}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result v6

    .line 152
    if-nez v6, :cond_5

    .line 153
    .line 154
    :cond_4
    invoke-static {v3, p1, v3, p2}, LA/m;->k(ILG/p;ILq0/h;)V

    .line 155
    .line 156
    .line 157
    :cond_5
    sget-object p2, Lq0/i;->c:Lq0/h;

    .line 158
    .line 159
    invoke-static {p1, v2, p2}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 160
    .line 161
    .line 162
    sget-object p2, LS/n;->a:LS/n;

    .line 163
    .line 164
    invoke-virtual {p1, v1}, LG/p;->h(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result v2

    .line 168
    invoke-virtual {p1}, LG/p;->K()Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v3

    .line 172
    if-nez v2, :cond_6

    .line 173
    .line 174
    if-ne v3, v0, :cond_7

    .line 175
    .line 176
    :cond_6
    new-instance v3, LA/b;

    .line 177
    .line 178
    const/4 v0, 0x0

    .line 179
    invoke-direct {v3, v1, v0}, LA/b;-><init>(LA/o;I)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {p1, v3}, LG/p;->e0(Ljava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    :cond_7
    check-cast v3, Lkotlin/jvm/functions/Function0;

    .line 186
    .line 187
    const/4 v0, 0x6

    .line 188
    invoke-static {p2, v3, v4, p1, v0}, LF1/a;->e(LS/q;Lkotlin/jvm/functions/Function0;ZLG/p;I)V

    .line 189
    .line 190
    .line 191
    const/4 p2, 0x1

    .line 192
    invoke-virtual {p1, p2}, LG/p;->p(Z)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {p1, v5}, LG/p;->p(Z)V

    .line 196
    .line 197
    .line 198
    goto :goto_3

    .line 199
    :cond_8
    const p2, -0x31e194f0

    .line 200
    .line 201
    .line 202
    invoke-virtual {p1, p2}, LG/p;->U(I)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {p1, v1}, LG/p;->h(Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    move-result p2

    .line 209
    invoke-virtual {p1}, LG/p;->K()Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v2

    .line 213
    if-nez p2, :cond_9

    .line 214
    .line 215
    if-ne v2, v0, :cond_a

    .line 216
    .line 217
    :cond_9
    new-instance v2, LA/b;

    .line 218
    .line 219
    const/4 p2, 0x1

    .line 220
    invoke-direct {v2, v1, p2}, LA/b;-><init>(LA/o;I)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {p1, v2}, LG/p;->e0(Ljava/lang/Object;)V

    .line 224
    .line 225
    .line 226
    :cond_a
    check-cast v2, Lkotlin/jvm/functions/Function0;

    .line 227
    .line 228
    iget-object p2, p0, LA/c;->g:LS/q;

    .line 229
    .line 230
    invoke-static {p2, v2, v4, p1, v5}, LF1/a;->e(LS/q;Lkotlin/jvm/functions/Function0;ZLG/p;I)V

    .line 231
    .line 232
    .line 233
    invoke-virtual {p1, v5}, LG/p;->p(Z)V

    .line 234
    .line 235
    .line 236
    :goto_3
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 237
    .line 238
    return-object p1
.end method
