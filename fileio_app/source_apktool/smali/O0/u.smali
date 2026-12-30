.class public final LO0/u;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:I

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LO0/u;->e:I

    iput-object p3, p0, LO0/u;->g:Ljava/lang/Object;

    iput p1, p0, LO0/u;->f:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, LO0/u;->e:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, LG/p;

    .line 7
    .line 8
    check-cast p2, Ljava/lang/Number;

    .line 9
    .line 10
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 11
    .line 12
    .line 13
    iget p2, p0, LO0/u;->f:I

    .line 14
    .line 15
    or-int/lit8 p2, p2, 0x1

    .line 16
    .line 17
    invoke-static {p2}, LG/d;->T(I)I

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    iget-object v0, p0, LO0/u;->g:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, LA/b0;

    .line 24
    .line 25
    invoke-static {v0, p1, p2}, Lw/N;->e(LA/b0;LG/p;I)V

    .line 26
    .line 27
    .line 28
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 29
    .line 30
    return-object p1

    .line 31
    :pswitch_0
    check-cast p1, LG/p;

    .line 32
    .line 33
    check-cast p2, Ljava/lang/Number;

    .line 34
    .line 35
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 36
    .line 37
    .line 38
    move-result p2

    .line 39
    and-int/lit8 p2, p2, 0x3

    .line 40
    .line 41
    const/4 v0, 0x2

    .line 42
    if-ne p2, v0, :cond_1

    .line 43
    .line 44
    invoke-virtual {p1}, LG/p;->B()Z

    .line 45
    .line 46
    .line 47
    move-result p2

    .line 48
    if-nez p2, :cond_0

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    invoke-virtual {p1}, LG/p;->P()V

    .line 52
    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_1
    :goto_0
    iget-object p2, p0, LO0/u;->g:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast p2, Ls/h;

    .line 58
    .line 59
    iget-object v0, p2, Ls/h;->b:Ls/f;

    .line 60
    .line 61
    iget-object v0, v0, Ls/f;->a:LA/l;

    .line 62
    .line 63
    iget v1, p0, LO0/u;->f:I

    .line 64
    .line 65
    invoke-virtual {v0, v1}, LA/l;->c(I)Lt/h;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    iget v2, v0, Lt/h;->a:I

    .line 70
    .line 71
    sub-int/2addr v1, v2

    .line 72
    iget-object v0, v0, Lt/h;->c:LF0/n;

    .line 73
    .line 74
    iget-object v0, v0, LF0/n;->c:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast v0, LO/o;

    .line 77
    .line 78
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    const/4 v2, 0x0

    .line 83
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    iget-object p2, p2, Ls/h;->c:Ls/c;

    .line 88
    .line 89
    invoke-virtual {v0, p2, v1, p1, v2}, LO/o;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    :goto_1
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 93
    .line 94
    return-object p1

    .line 95
    :pswitch_1
    check-cast p1, LG/p;

    .line 96
    .line 97
    check-cast p2, Ljava/lang/Number;

    .line 98
    .line 99
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 100
    .line 101
    .line 102
    iget p2, p0, LO0/u;->f:I

    .line 103
    .line 104
    or-int/lit8 p2, p2, 0x1

    .line 105
    .line 106
    invoke-static {p2}, LG/d;->T(I)I

    .line 107
    .line 108
    .line 109
    move-result p2

    .line 110
    iget-object v0, p0, LO0/u;->g:Ljava/lang/Object;

    .line 111
    .line 112
    check-cast v0, Lr0/l0;

    .line 113
    .line 114
    invoke-virtual {v0, p2, p1}, Lr0/l0;->a(ILG/p;)V

    .line 115
    .line 116
    .line 117
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 118
    .line 119
    return-object p1

    .line 120
    :pswitch_2
    check-cast p1, LG/p;

    .line 121
    .line 122
    check-cast p2, Ljava/lang/Number;

    .line 123
    .line 124
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 125
    .line 126
    .line 127
    iget p2, p0, LO0/u;->f:I

    .line 128
    .line 129
    or-int/lit8 p2, p2, 0x1

    .line 130
    .line 131
    invoke-static {p2}, LG/d;->T(I)I

    .line 132
    .line 133
    .line 134
    move-result p2

    .line 135
    iget-object v0, p0, LO0/u;->g:Ljava/lang/Object;

    .line 136
    .line 137
    check-cast v0, LS/q;

    .line 138
    .line 139
    invoke-static {v0, p1, p2}, Lr/n;->a(LS/q;LG/p;I)V

    .line 140
    .line 141
    .line 142
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 143
    .line 144
    return-object p1

    .line 145
    :pswitch_3
    check-cast p1, LG/p;

    .line 146
    .line 147
    check-cast p2, Ljava/lang/Number;

    .line 148
    .line 149
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 150
    .line 151
    .line 152
    iget p2, p0, LO0/u;->f:I

    .line 153
    .line 154
    or-int/lit8 p2, p2, 0x1

    .line 155
    .line 156
    invoke-static {p2}, LG/d;->T(I)I

    .line 157
    .line 158
    .line 159
    move-result p2

    .line 160
    iget-object v0, p0, LO0/u;->g:Ljava/lang/Object;

    .line 161
    .line 162
    check-cast v0, Lm/G;

    .line 163
    .line 164
    invoke-virtual {v0, p2, p1}, Lm/G;->a(ILG/p;)V

    .line 165
    .line 166
    .line 167
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 168
    .line 169
    return-object p1

    .line 170
    :pswitch_4
    check-cast p1, LG/p;

    .line 171
    .line 172
    check-cast p2, Ljava/lang/Number;

    .line 173
    .line 174
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 175
    .line 176
    .line 177
    iget p2, p0, LO0/u;->f:I

    .line 178
    .line 179
    or-int/lit8 p2, p2, 0x1

    .line 180
    .line 181
    invoke-static {p2}, LG/d;->T(I)I

    .line 182
    .line 183
    .line 184
    move-result p2

    .line 185
    iget-object v0, p0, LO0/u;->g:Ljava/lang/Object;

    .line 186
    .line 187
    check-cast v0, LO0/B;

    .line 188
    .line 189
    invoke-virtual {v0, p2, p1}, LO0/B;->a(ILG/p;)V

    .line 190
    .line 191
    .line 192
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 193
    .line 194
    return-object p1

    .line 195
    :pswitch_5
    check-cast p1, LG/p;

    .line 196
    .line 197
    check-cast p2, Ljava/lang/Number;

    .line 198
    .line 199
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 200
    .line 201
    .line 202
    iget p2, p0, LO0/u;->f:I

    .line 203
    .line 204
    or-int/lit8 p2, p2, 0x1

    .line 205
    .line 206
    invoke-static {p2}, LG/d;->T(I)I

    .line 207
    .line 208
    .line 209
    move-result p2

    .line 210
    iget-object v0, p0, LO0/u;->g:Ljava/lang/Object;

    .line 211
    .line 212
    check-cast v0, LO0/v;

    .line 213
    .line 214
    invoke-virtual {v0, p2, p1}, LO0/v;->a(ILG/p;)V

    .line 215
    .line 216
    .line 217
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 218
    .line 219
    return-object p1

    .line 220
    nop

    .line 221
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
