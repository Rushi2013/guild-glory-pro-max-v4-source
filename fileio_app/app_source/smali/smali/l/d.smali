.class public final Ll/d;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;

.field public final synthetic i:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p5, p0, Ll/d;->e:I

    iput-object p1, p0, Ll/d;->f:Ljava/lang/Object;

    iput-object p2, p0, Ll/d;->g:Ljava/lang/Object;

    iput-object p3, p0, Ll/d;->h:Ljava/lang/Object;

    iput-object p4, p0, Ll/d;->i:Ljava/lang/Object;

    const/4 p1, 0x3

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    iget v0, p0, Ll/d;->e:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, LS/q;

    .line 7
    .line 8
    check-cast p2, LG/p;

    .line 9
    .line 10
    check-cast p3, Ljava/lang/Number;

    .line 11
    .line 12
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 13
    .line 14
    .line 15
    const p3, -0x5097aed    # -6.4000205E35f

    .line 16
    .line 17
    .line 18
    invoke-virtual {p2, p3}, LG/p;->U(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p2}, LG/p;->K()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p3

    .line 25
    sget-object v0, LG/l;->a:LG/W;

    .line 26
    .line 27
    if-ne p3, v0, :cond_0

    .line 28
    .line 29
    new-instance p3, Ly/m;

    .line 30
    .line 31
    invoke-direct {p3}, Ly/m;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p2, p3}, LG/p;->e0(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    move-object v2, p3

    .line 38
    check-cast v2, Ly/m;

    .line 39
    .line 40
    iget-object p3, p0, Ll/d;->f:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p3, LZ/J;

    .line 43
    .line 44
    instance-of v1, p3, LZ/Q;

    .line 45
    .line 46
    const/4 v8, 0x0

    .line 47
    if-eqz v1, :cond_1

    .line 48
    .line 49
    move-object v1, p3

    .line 50
    check-cast v1, LZ/Q;

    .line 51
    .line 52
    iget-wide v3, v1, LZ/Q;->e:J

    .line 53
    .line 54
    const-wide/16 v5, 0x10

    .line 55
    .line 56
    cmp-long v1, v3, v5

    .line 57
    .line 58
    if-nez v1, :cond_1

    .line 59
    .line 60
    move v1, v8

    .line 61
    goto :goto_0

    .line 62
    :cond_1
    const/4 v1, 0x1

    .line 63
    :goto_0
    sget-object v3, Lr0/m0;->r:LG/T0;

    .line 64
    .line 65
    invoke-virtual {p2, v3}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    check-cast v3, Lr0/c1;

    .line 70
    .line 71
    check-cast v3, Lr0/d1;

    .line 72
    .line 73
    invoke-virtual {v3}, Lr0/d1;->a()Z

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    if-eqz v3, :cond_6

    .line 78
    .line 79
    iget-object v3, p0, Ll/d;->g:Ljava/lang/Object;

    .line 80
    .line 81
    move-object v5, v3

    .line 82
    check-cast v5, Lw/Q;

    .line 83
    .line 84
    invoke-virtual {v5}, Lw/Q;->b()Z

    .line 85
    .line 86
    .line 87
    move-result v3

    .line 88
    if-eqz v3, :cond_6

    .line 89
    .line 90
    iget-object v3, p0, Ll/d;->h:Ljava/lang/Object;

    .line 91
    .line 92
    move-object v4, v3

    .line 93
    check-cast v4, LF0/y;

    .line 94
    .line 95
    iget-wide v6, v4, LF0/y;->b:J

    .line 96
    .line 97
    invoke-static {v6, v7}, Lz0/F;->b(J)Z

    .line 98
    .line 99
    .line 100
    move-result v3

    .line 101
    if-eqz v3, :cond_6

    .line 102
    .line 103
    if-eqz v1, :cond_6

    .line 104
    .line 105
    const v1, 0x302dfc9d

    .line 106
    .line 107
    .line 108
    invoke-virtual {p2, v1}, LG/p;->U(I)V

    .line 109
    .line 110
    .line 111
    new-instance v1, Lz0/F;

    .line 112
    .line 113
    invoke-direct {v1, v6, v7}, Lz0/F;-><init>(J)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p2, v2}, LG/p;->h(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v3

    .line 120
    invoke-virtual {p2}, LG/p;->K()Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v6

    .line 124
    if-nez v3, :cond_2

    .line 125
    .line 126
    if-ne v6, v0, :cond_3

    .line 127
    .line 128
    :cond_2
    new-instance v6, Lw/a0;

    .line 129
    .line 130
    const/4 v3, 0x0

    .line 131
    invoke-direct {v6, v2, v3}, Lw/a0;-><init>(Ly/m;Lv1/d;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {p2, v6}, LG/p;->e0(Ljava/lang/Object;)V

    .line 135
    .line 136
    .line 137
    :cond_3
    check-cast v6, Lkotlin/jvm/functions/Function2;

    .line 138
    .line 139
    iget-object v3, v4, LF0/y;->a:Lz0/f;

    .line 140
    .line 141
    invoke-static {v3, v1, v6, p2}, LG/d;->f(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;LG/p;)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {p2, v2}, LG/p;->h(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result v1

    .line 148
    iget-object v3, p0, Ll/d;->i:Ljava/lang/Object;

    .line 149
    .line 150
    check-cast v3, LD/N;

    .line 151
    .line 152
    invoke-virtual {p2, v3}, LG/p;->h(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    move-result v6

    .line 156
    or-int/2addr v1, v6

    .line 157
    invoke-virtual {p2, v4}, LG/p;->f(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result v6

    .line 161
    or-int/2addr v1, v6

    .line 162
    invoke-virtual {p2, v5}, LG/p;->h(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    move-result v6

    .line 166
    or-int/2addr v1, v6

    .line 167
    invoke-virtual {p2, p3}, LG/p;->f(Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result p3

    .line 171
    or-int/2addr p3, v1

    .line 172
    invoke-virtual {p2}, LG/p;->K()Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    if-nez p3, :cond_4

    .line 177
    .line 178
    if-ne v1, v0, :cond_5

    .line 179
    .line 180
    :cond_4
    new-instance p3, LO0/g;

    .line 181
    .line 182
    iget-object v0, p0, Ll/d;->f:Ljava/lang/Object;

    .line 183
    .line 184
    move-object v6, v0

    .line 185
    check-cast v6, LZ/J;

    .line 186
    .line 187
    const/4 v7, 0x2

    .line 188
    move-object v1, p3

    .line 189
    invoke-direct/range {v1 .. v7}, LO0/g;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {p2, p3}, LG/p;->e0(Ljava/lang/Object;)V

    .line 193
    .line 194
    .line 195
    :cond_5
    check-cast v1, Lkotlin/jvm/functions/Function1;

    .line 196
    .line 197
    invoke-static {p1, v1}, Landroidx/compose/ui/draw/a;->c(LS/q;Lkotlin/jvm/functions/Function1;)LS/q;

    .line 198
    .line 199
    .line 200
    move-result-object p1

    .line 201
    invoke-virtual {p2, v8}, LG/p;->p(Z)V

    .line 202
    .line 203
    .line 204
    goto :goto_1

    .line 205
    :cond_6
    const p1, 0x3040856e

    .line 206
    .line 207
    .line 208
    invoke-virtual {p2, p1}, LG/p;->U(I)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {p2, v8}, LG/p;->p(Z)V

    .line 212
    .line 213
    .line 214
    sget-object p1, LS/n;->a:LS/n;

    .line 215
    .line 216
    :goto_1
    invoke-virtual {p2, v8}, LG/p;->p(Z)V

    .line 217
    .line 218
    .line 219
    return-object p1

    .line 220
    :pswitch_0
    check-cast p1, Ll/q;

    .line 221
    .line 222
    check-cast p2, LG/p;

    .line 223
    .line 224
    check-cast p3, Ljava/lang/Number;

    .line 225
    .line 226
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 227
    .line 228
    .line 229
    move-result p3

    .line 230
    and-int/lit8 v0, p3, 0x6

    .line 231
    .line 232
    if-nez v0, :cond_9

    .line 233
    .line 234
    and-int/lit8 v0, p3, 0x8

    .line 235
    .line 236
    if-nez v0, :cond_7

    .line 237
    .line 238
    invoke-virtual {p2, p1}, LG/p;->f(Ljava/lang/Object;)Z

    .line 239
    .line 240
    .line 241
    move-result v0

    .line 242
    goto :goto_2

    .line 243
    :cond_7
    invoke-virtual {p2, p1}, LG/p;->h(Ljava/lang/Object;)Z

    .line 244
    .line 245
    .line 246
    move-result v0

    .line 247
    :goto_2
    if-eqz v0, :cond_8

    .line 248
    .line 249
    const/4 v0, 0x4

    .line 250
    goto :goto_3

    .line 251
    :cond_8
    const/4 v0, 0x2

    .line 252
    :goto_3
    or-int/2addr p3, v0

    .line 253
    :cond_9
    and-int/lit8 p3, p3, 0x13

    .line 254
    .line 255
    const/16 v0, 0x12

    .line 256
    .line 257
    if-ne p3, v0, :cond_b

    .line 258
    .line 259
    invoke-virtual {p2}, LG/p;->B()Z

    .line 260
    .line 261
    .line 262
    move-result p3

    .line 263
    if-nez p3, :cond_a

    .line 264
    .line 265
    goto :goto_4

    .line 266
    :cond_a
    invoke-virtual {p2}, LG/p;->P()V

    .line 267
    .line 268
    .line 269
    goto :goto_5

    .line 270
    :cond_b
    :goto_4
    iget-object p3, p0, Ll/d;->f:Ljava/lang/Object;

    .line 271
    .line 272
    check-cast p3, LQ/s;

    .line 273
    .line 274
    invoke-virtual {p2, p3}, LG/p;->f(Ljava/lang/Object;)Z

    .line 275
    .line 276
    .line 277
    move-result v0

    .line 278
    iget-object v1, p0, Ll/d;->g:Ljava/lang/Object;

    .line 279
    .line 280
    invoke-virtual {p2, v1}, LG/p;->h(Ljava/lang/Object;)Z

    .line 281
    .line 282
    .line 283
    move-result v2

    .line 284
    or-int/2addr v0, v2

    .line 285
    iget-object v2, p0, Ll/d;->h:Ljava/lang/Object;

    .line 286
    .line 287
    check-cast v2, Ll/m;

    .line 288
    .line 289
    invoke-virtual {p2, v2}, LG/p;->h(Ljava/lang/Object;)Z

    .line 290
    .line 291
    .line 292
    move-result v3

    .line 293
    or-int/2addr v0, v3

    .line 294
    invoke-virtual {p2}, LG/p;->K()Ljava/lang/Object;

    .line 295
    .line 296
    .line 297
    move-result-object v3

    .line 298
    sget-object v4, LG/l;->a:LG/W;

    .line 299
    .line 300
    if-nez v0, :cond_c

    .line 301
    .line 302
    if-ne v3, v4, :cond_d

    .line 303
    .line 304
    :cond_c
    new-instance v3, LP/h;

    .line 305
    .line 306
    const/4 v0, 0x5

    .line 307
    invoke-direct {v3, p3, v1, v2, v0}, LP/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 308
    .line 309
    .line 310
    invoke-virtual {p2, v3}, LG/p;->e0(Ljava/lang/Object;)V

    .line 311
    .line 312
    .line 313
    :cond_d
    check-cast v3, Lkotlin/jvm/functions/Function1;

    .line 314
    .line 315
    invoke-static {p1, v3, p2}, LG/d;->d(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LG/p;)V

    .line 316
    .line 317
    .line 318
    iget-object p3, v2, Ll/m;->d:Lj/z;

    .line 319
    .line 320
    const-string v0, "null cannot be cast to non-null type androidx.compose.animation.AnimatedVisibilityScopeImpl"

    .line 321
    .line 322
    invoke-static {p1, v0}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 323
    .line 324
    .line 325
    check-cast p1, Ll/r;

    .line 326
    .line 327
    iget-object p1, p1, Ll/r;->a:LG/j0;

    .line 328
    .line 329
    invoke-virtual {p3, v1, p1}, Lj/z;->i(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 330
    .line 331
    .line 332
    invoke-virtual {p2}, LG/p;->K()Ljava/lang/Object;

    .line 333
    .line 334
    .line 335
    move-result-object p1

    .line 336
    if-ne p1, v4, :cond_e

    .line 337
    .line 338
    new-instance p1, Ll/i;

    .line 339
    .line 340
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 341
    .line 342
    .line 343
    invoke-virtual {p2, p1}, LG/p;->e0(Ljava/lang/Object;)V

    .line 344
    .line 345
    .line 346
    :cond_e
    check-cast p1, Ll/i;

    .line 347
    .line 348
    const/4 p3, 0x0

    .line 349
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 350
    .line 351
    .line 352
    move-result-object p3

    .line 353
    iget-object v0, p0, Ll/d;->i:Ljava/lang/Object;

    .line 354
    .line 355
    check-cast v0, LO/o;

    .line 356
    .line 357
    invoke-virtual {v0, p1, v1, p2, p3}, LO/o;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 358
    .line 359
    .line 360
    :goto_5
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 361
    .line 362
    return-object p1

    .line 363
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
