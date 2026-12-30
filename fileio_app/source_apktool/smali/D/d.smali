.class public final LD/d;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic e:Lkotlin/jvm/functions/Function2;

.field public final synthetic f:Lkotlin/jvm/functions/Function2;

.field public final synthetic g:Lkotlin/jvm/functions/Function2;

.field public final synthetic h:J

.field public final synthetic i:J

.field public final synthetic j:J

.field public final synthetic k:J

.field public final synthetic l:LO/o;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JJJJLO/o;)V
    .locals 0

    .line 1
    iput-object p1, p0, LD/d;->e:Lkotlin/jvm/functions/Function2;

    .line 2
    .line 3
    iput-object p2, p0, LD/d;->f:Lkotlin/jvm/functions/Function2;

    .line 4
    .line 5
    iput-object p3, p0, LD/d;->g:Lkotlin/jvm/functions/Function2;

    .line 6
    .line 7
    iput-wide p4, p0, LD/d;->h:J

    .line 8
    .line 9
    iput-wide p6, p0, LD/d;->i:J

    .line 10
    .line 11
    iput-wide p8, p0, LD/d;->j:J

    .line 12
    .line 13
    iput-wide p10, p0, LD/d;->k:J

    .line 14
    .line 15
    iput-object p12, p0, LD/d;->l:LO/o;

    .line 16
    .line 17
    const/4 p1, 0x2

    .line 18
    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    check-cast p1, LG/p;

    .line 4
    .line 5
    check-cast p2, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    and-int/lit8 p2, p2, 0x3

    .line 12
    .line 13
    const/4 v2, 0x2

    .line 14
    if-ne p2, v2, :cond_1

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
    goto/16 :goto_6

    .line 27
    .line 28
    :cond_1
    :goto_0
    sget-object p2, LS/n;->a:LS/n;

    .line 29
    .line 30
    sget-object v2, LD/n;->e:Lr/H;

    .line 31
    .line 32
    invoke-static {p2, v2}, Landroidx/compose/foundation/layout/b;->h(LS/q;Lr/H;)LS/q;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    sget-object v2, Lr/j;->c:Lr/d;

    .line 37
    .line 38
    sget-object v3, LS/b;->p:LS/g;

    .line 39
    .line 40
    invoke-static {v2, v3, p1, v1}, Lr/r;->a(Lr/h;LS/g;LG/p;I)Lr/t;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    iget v3, p1, LG/p;->P:I

    .line 45
    .line 46
    invoke-virtual {p1}, LG/p;->m()LG/n0;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    invoke-static {p1, p2}, LS/a;->d(LG/p;LS/q;)LS/q;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    sget-object v5, Lq0/j;->c:Lq0/i;

    .line 55
    .line 56
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    .line 58
    .line 59
    sget-object v8, Lq0/i;->b:Lq0/n;

    .line 60
    .line 61
    invoke-virtual {p1}, LG/p;->Y()V

    .line 62
    .line 63
    .line 64
    iget-boolean v5, p1, LG/p;->O:Z

    .line 65
    .line 66
    if-eqz v5, :cond_2

    .line 67
    .line 68
    invoke-virtual {p1, v8}, LG/p;->l(Lq0/n;)V

    .line 69
    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_2
    invoke-virtual {p1}, LG/p;->h0()V

    .line 73
    .line 74
    .line 75
    :goto_1
    sget-object v9, Lq0/i;->e:Lq0/h;

    .line 76
    .line 77
    invoke-static {p1, v2, v9}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 78
    .line 79
    .line 80
    sget-object v10, Lq0/i;->d:Lq0/h;

    .line 81
    .line 82
    invoke-static {p1, v4, v10}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 83
    .line 84
    .line 85
    sget-object v11, Lq0/i;->f:Lq0/h;

    .line 86
    .line 87
    iget-boolean v2, p1, LG/p;->O:Z

    .line 88
    .line 89
    if-nez v2, :cond_3

    .line 90
    .line 91
    invoke-virtual {p1}, LG/p;->K()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    invoke-static {v2, v4}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v2

    .line 103
    if-nez v2, :cond_4

    .line 104
    .line 105
    :cond_3
    invoke-static {v3, p1, v3, v11}, LA/m;->k(ILG/p;ILq0/h;)V

    .line 106
    .line 107
    .line 108
    :cond_4
    sget-object v12, Lq0/i;->c:Lq0/h;

    .line 109
    .line 110
    invoke-static {p1, p2, v12}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 111
    .line 112
    .line 113
    const p2, -0x72bcbb1b

    .line 114
    .line 115
    .line 116
    invoke-virtual {p1, p2}, LG/p;->U(I)V

    .line 117
    .line 118
    .line 119
    iget-object p2, p0, LD/d;->e:Lkotlin/jvm/functions/Function2;

    .line 120
    .line 121
    if-nez p2, :cond_5

    .line 122
    .line 123
    goto :goto_2

    .line 124
    :cond_5
    sget-object v2, LD/I;->a:LG/z;

    .line 125
    .line 126
    new-instance v3, LZ/t;

    .line 127
    .line 128
    iget-wide v4, p0, LD/d;->h:J

    .line 129
    .line 130
    invoke-direct {v3, v4, v5}, LZ/t;-><init>(J)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v2, v3}, LG/z;->a(Ljava/lang/Object;)LG/q0;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    new-instance v3, LD/b;

    .line 138
    .line 139
    invoke-direct {v3, p2, v1}, LD/b;-><init>(Lkotlin/jvm/functions/Function2;I)V

    .line 140
    .line 141
    .line 142
    const v4, 0x37b5bee5

    .line 143
    .line 144
    .line 145
    invoke-static {v4, v3, p1}, LO/t;->b(ILr1/c;LG/p;)LO/o;

    .line 146
    .line 147
    .line 148
    move-result-object v3

    .line 149
    const/16 v4, 0x38

    .line 150
    .line 151
    invoke-static {v2, v3, p1, v4}, LG/d;->a(LG/q0;LO/o;LG/p;I)V

    .line 152
    .line 153
    .line 154
    :goto_2
    invoke-virtual {p1, v1}, LG/p;->p(Z)V

    .line 155
    .line 156
    .line 157
    const v2, -0x72bc94c7

    .line 158
    .line 159
    .line 160
    invoke-virtual {p1, v2}, LG/p;->U(I)V

    .line 161
    .line 162
    .line 163
    iget-object v2, p0, LD/d;->f:Lkotlin/jvm/functions/Function2;

    .line 164
    .line 165
    if-nez v2, :cond_6

    .line 166
    .line 167
    goto :goto_3

    .line 168
    :cond_6
    sget v3, LF/b;->c:I

    .line 169
    .line 170
    invoke-static {v3, p1}, LD/E0;->a(ILG/p;)Lz0/G;

    .line 171
    .line 172
    .line 173
    move-result-object v4

    .line 174
    new-instance v3, LD/c;

    .line 175
    .line 176
    invoke-direct {v3, p2, v1, v2}, LD/c;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 177
    .line 178
    .line 179
    const p2, 0x19e52984

    .line 180
    .line 181
    .line 182
    invoke-static {p2, v3, p1}, LO/t;->b(ILr1/c;LG/p;)LO/o;

    .line 183
    .line 184
    .line 185
    move-result-object v5

    .line 186
    const/16 v7, 0x180

    .line 187
    .line 188
    iget-wide v2, p0, LD/d;->i:J

    .line 189
    .line 190
    move-object v6, p1

    .line 191
    invoke-static/range {v2 .. v7}, LE/c;->a(JLz0/G;LO/o;LG/p;I)V

    .line 192
    .line 193
    .line 194
    :goto_3
    invoke-virtual {p1, v1}, LG/p;->p(Z)V

    .line 195
    .line 196
    .line 197
    const p2, -0x72bc32ef

    .line 198
    .line 199
    .line 200
    invoke-virtual {p1, p2}, LG/p;->U(I)V

    .line 201
    .line 202
    .line 203
    iget-object p2, p0, LD/d;->g:Lkotlin/jvm/functions/Function2;

    .line 204
    .line 205
    if-nez p2, :cond_7

    .line 206
    .line 207
    goto :goto_4

    .line 208
    :cond_7
    sget v2, LF/b;->e:I

    .line 209
    .line 210
    invoke-static {v2, p1}, LD/E0;->a(ILG/p;)Lz0/G;

    .line 211
    .line 212
    .line 213
    move-result-object v4

    .line 214
    new-instance v2, LD/b;

    .line 215
    .line 216
    invoke-direct {v2, p2, v0}, LD/b;-><init>(Lkotlin/jvm/functions/Function2;I)V

    .line 217
    .line 218
    .line 219
    const p2, -0x2f7edefb

    .line 220
    .line 221
    .line 222
    invoke-static {p2, v2, p1}, LO/t;->b(ILr1/c;LG/p;)LO/o;

    .line 223
    .line 224
    .line 225
    move-result-object v5

    .line 226
    const/16 v7, 0x180

    .line 227
    .line 228
    iget-wide v2, p0, LD/d;->j:J

    .line 229
    .line 230
    move-object v6, p1

    .line 231
    invoke-static/range {v2 .. v7}, LE/c;->a(JLz0/G;LO/o;LG/p;I)V

    .line 232
    .line 233
    .line 234
    :goto_4
    invoke-virtual {p1, v1}, LG/p;->p(Z)V

    .line 235
    .line 236
    .line 237
    sget-object p2, LS/b;->r:LS/g;

    .line 238
    .line 239
    new-instance v2, Landroidx/compose/foundation/layout/HorizontalAlignElement;

    .line 240
    .line 241
    invoke-direct {v2, p2}, Landroidx/compose/foundation/layout/HorizontalAlignElement;-><init>(LS/g;)V

    .line 242
    .line 243
    .line 244
    sget-object p2, LS/b;->d:LS/i;

    .line 245
    .line 246
    invoke-static {p2, v1}, Lr/n;->e(LS/i;Z)Lo0/E;

    .line 247
    .line 248
    .line 249
    move-result-object p2

    .line 250
    iget v1, p1, LG/p;->P:I

    .line 251
    .line 252
    invoke-virtual {p1}, LG/p;->m()LG/n0;

    .line 253
    .line 254
    .line 255
    move-result-object v3

    .line 256
    invoke-static {p1, v2}, LS/a;->d(LG/p;LS/q;)LS/q;

    .line 257
    .line 258
    .line 259
    move-result-object v2

    .line 260
    invoke-virtual {p1}, LG/p;->Y()V

    .line 261
    .line 262
    .line 263
    iget-boolean v4, p1, LG/p;->O:Z

    .line 264
    .line 265
    if-eqz v4, :cond_8

    .line 266
    .line 267
    invoke-virtual {p1, v8}, LG/p;->l(Lq0/n;)V

    .line 268
    .line 269
    .line 270
    goto :goto_5

    .line 271
    :cond_8
    invoke-virtual {p1}, LG/p;->h0()V

    .line 272
    .line 273
    .line 274
    :goto_5
    invoke-static {p1, p2, v9}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 275
    .line 276
    .line 277
    invoke-static {p1, v3, v10}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 278
    .line 279
    .line 280
    iget-boolean p2, p1, LG/p;->O:Z

    .line 281
    .line 282
    if-nez p2, :cond_9

    .line 283
    .line 284
    invoke-virtual {p1}, LG/p;->K()Ljava/lang/Object;

    .line 285
    .line 286
    .line 287
    move-result-object p2

    .line 288
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 289
    .line 290
    .line 291
    move-result-object v3

    .line 292
    invoke-static {p2, v3}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 293
    .line 294
    .line 295
    move-result p2

    .line 296
    if-nez p2, :cond_a

    .line 297
    .line 298
    :cond_9
    invoke-static {v1, p1, v1, v11}, LA/m;->k(ILG/p;ILq0/h;)V

    .line 299
    .line 300
    .line 301
    :cond_a
    invoke-static {p1, v2, v12}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 302
    .line 303
    .line 304
    sget p2, LF/b;->a:I

    .line 305
    .line 306
    const/16 p2, 0xa

    .line 307
    .line 308
    invoke-static {p2, p1}, LD/E0;->a(ILG/p;)Lz0/G;

    .line 309
    .line 310
    .line 311
    move-result-object v4

    .line 312
    iget-object v5, p0, LD/d;->l:LO/o;

    .line 313
    .line 314
    const/4 v7, 0x0

    .line 315
    iget-wide v2, p0, LD/d;->k:J

    .line 316
    .line 317
    move-object v6, p1

    .line 318
    invoke-static/range {v2 .. v7}, LE/c;->a(JLz0/G;LO/o;LG/p;I)V

    .line 319
    .line 320
    .line 321
    invoke-virtual {p1, v0}, LG/p;->p(Z)V

    .line 322
    .line 323
    .line 324
    invoke-virtual {p1, v0}, LG/p;->p(Z)V

    .line 325
    .line 326
    .line 327
    :goto_6
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 328
    .line 329
    return-object p1
.end method
