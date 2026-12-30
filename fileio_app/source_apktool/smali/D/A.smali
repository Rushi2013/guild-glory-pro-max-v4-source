.class public final LD/A;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:J

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public constructor <init>(JLS/q;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LD/A;->e:I

    .line 1
    iput-wide p1, p0, LD/A;->f:J

    iput-object p3, p0, LD/A;->g:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method

.method public constructor <init>(JLr/H;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LD/A;->e:I

    sget-object v0, Lo1/c;->a:LO/o;

    .line 2
    iput-wide p1, p0, LD/A;->f:J

    iput-object p3, p0, LD/A;->g:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    iget-object v2, p0, LD/A;->g:Ljava/lang/Object;

    .line 5
    .line 6
    iget v3, p0, LD/A;->e:I

    .line 7
    .line 8
    packed-switch v3, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast p1, LG/p;

    .line 12
    .line 13
    check-cast p2, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    and-int/lit8 p2, p2, 0x3

    .line 20
    .line 21
    if-ne p2, v1, :cond_1

    .line 22
    .line 23
    invoke-virtual {p1}, LG/p;->B()Z

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    if-nez p2, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-virtual {p1}, LG/p;->P()V

    .line 31
    .line 32
    .line 33
    goto/16 :goto_2

    .line 34
    .line 35
    :cond_1
    :goto_0
    const-wide v3, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    iget-wide v5, p0, LD/A;->f:J

    .line 41
    .line 42
    cmp-long p2, v5, v3

    .line 43
    .line 44
    const/4 v1, 0x0

    .line 45
    if-eqz p2, :cond_5

    .line 46
    .line 47
    const p2, 0x6d028268

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, p2}, LG/p;->U(I)V

    .line 51
    .line 52
    .line 53
    const/16 p2, 0x20

    .line 54
    .line 55
    shr-long v3, v5, p2

    .line 56
    .line 57
    long-to-int p2, v3

    .line 58
    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 59
    .line 60
    .line 61
    move-result v8

    .line 62
    const-wide v3, 0xffffffffL

    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    and-long/2addr v3, v5

    .line 68
    long-to-int p2, v3

    .line 69
    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 70
    .line 71
    .line 72
    move-result v9

    .line 73
    move-object v7, v2

    .line 74
    check-cast v7, LS/q;

    .line 75
    .line 76
    const/16 v12, 0xc

    .line 77
    .line 78
    const/4 v10, 0x0

    .line 79
    const/4 v11, 0x0

    .line 80
    invoke-static/range {v7 .. v12}, Landroidx/compose/foundation/layout/b;->n(LS/q;FFFFI)LS/q;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    sget-object v2, LS/b;->e:LS/i;

    .line 85
    .line 86
    invoke-static {v2, v1}, Lr/n;->e(LS/i;Z)Lo0/E;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    iget v3, p1, LG/p;->P:I

    .line 91
    .line 92
    invoke-virtual {p1}, LG/p;->m()LG/n0;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    invoke-static {p1, p2}, LS/a;->d(LG/p;LS/q;)LS/q;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    sget-object v5, Lq0/j;->c:Lq0/i;

    .line 101
    .line 102
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    .line 104
    .line 105
    sget-object v5, Lq0/i;->b:Lq0/n;

    .line 106
    .line 107
    invoke-virtual {p1}, LG/p;->Y()V

    .line 108
    .line 109
    .line 110
    iget-boolean v6, p1, LG/p;->O:Z

    .line 111
    .line 112
    if-eqz v6, :cond_2

    .line 113
    .line 114
    invoke-virtual {p1, v5}, LG/p;->l(Lq0/n;)V

    .line 115
    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_2
    invoke-virtual {p1}, LG/p;->h0()V

    .line 119
    .line 120
    .line 121
    :goto_1
    sget-object v5, Lq0/i;->e:Lq0/h;

    .line 122
    .line 123
    invoke-static {p1, v2, v5}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 124
    .line 125
    .line 126
    sget-object v2, Lq0/i;->d:Lq0/h;

    .line 127
    .line 128
    invoke-static {p1, v4, v2}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 129
    .line 130
    .line 131
    sget-object v2, Lq0/i;->f:Lq0/h;

    .line 132
    .line 133
    iget-boolean v4, p1, LG/p;->O:Z

    .line 134
    .line 135
    if-nez v4, :cond_3

    .line 136
    .line 137
    invoke-virtual {p1}, LG/p;->K()Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v4

    .line 141
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 142
    .line 143
    .line 144
    move-result-object v5

    .line 145
    invoke-static {v4, v5}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result v4

    .line 149
    if-nez v4, :cond_4

    .line 150
    .line 151
    :cond_3
    invoke-static {v3, p1, v3, v2}, LA/m;->k(ILG/p;ILq0/h;)V

    .line 152
    .line 153
    .line 154
    :cond_4
    sget-object v2, Lq0/i;->c:Lq0/h;

    .line 155
    .line 156
    invoke-static {p1, p2, v2}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 157
    .line 158
    .line 159
    const/4 p2, 0x0

    .line 160
    const/4 v2, 0x1

    .line 161
    invoke-static {p2, p1, v1, v2}, Lw/d;->b(LS/q;LG/p;II)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {p1, v2}, LG/p;->p(Z)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {p1, v1}, LG/p;->p(Z)V

    .line 168
    .line 169
    .line 170
    goto :goto_2

    .line 171
    :cond_5
    const p2, 0x6d07a484

    .line 172
    .line 173
    .line 174
    invoke-virtual {p1, p2}, LG/p;->U(I)V

    .line 175
    .line 176
    .line 177
    check-cast v2, LS/q;

    .line 178
    .line 179
    invoke-static {v2, p1, v1, v1}, Lw/d;->b(LS/q;LG/p;II)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {p1, v1}, LG/p;->p(Z)V

    .line 183
    .line 184
    .line 185
    :goto_2
    return-object v0

    .line 186
    :pswitch_0
    move-object v7, p1

    .line 187
    check-cast v7, LG/p;

    .line 188
    .line 189
    check-cast p2, Ljava/lang/Number;

    .line 190
    .line 191
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 192
    .line 193
    .line 194
    move-result p1

    .line 195
    and-int/lit8 p1, p1, 0x3

    .line 196
    .line 197
    if-ne p1, v1, :cond_7

    .line 198
    .line 199
    invoke-virtual {v7}, LG/p;->B()Z

    .line 200
    .line 201
    .line 202
    move-result p1

    .line 203
    if-nez p1, :cond_6

    .line 204
    .line 205
    goto :goto_3

    .line 206
    :cond_6
    invoke-virtual {v7}, LG/p;->P()V

    .line 207
    .line 208
    .line 209
    goto :goto_4

    .line 210
    :cond_7
    :goto_3
    sget-object p1, LD/E0;->a:LG/T0;

    .line 211
    .line 212
    invoke-virtual {v7, p1}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object p1

    .line 216
    check-cast p1, LD/D0;

    .line 217
    .line 218
    iget-object v5, p1, LD/D0;->m:Lz0/G;

    .line 219
    .line 220
    new-instance p1, LD/z;

    .line 221
    .line 222
    sget-object p2, Lo1/c;->a:LO/o;

    .line 223
    .line 224
    check-cast v2, Lr/H;

    .line 225
    .line 226
    invoke-direct {p1, v2}, LD/z;-><init>(Lr/H;)V

    .line 227
    .line 228
    .line 229
    const p2, 0x4f204156

    .line 230
    .line 231
    .line 232
    invoke-static {p2, p1, v7}, LO/t;->b(ILr1/c;LG/p;)LO/o;

    .line 233
    .line 234
    .line 235
    move-result-object v6

    .line 236
    const/16 v8, 0x180

    .line 237
    .line 238
    iget-wide v3, p0, LD/A;->f:J

    .line 239
    .line 240
    invoke-static/range {v3 .. v8}, LE/c;->a(JLz0/G;LO/o;LG/p;I)V

    .line 241
    .line 242
    .line 243
    :goto_4
    return-object v0

    .line 244
    nop

    .line 245
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
