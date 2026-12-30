.class public final LO0/n;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Lo0/M;


# direct methods
.method public synthetic constructor <init>(Lo0/M;I)V
    .locals 0

    .line 1
    iput p2, p0, LO0/n;->e:I

    iput-object p1, p0, LO0/n;->f:Lo0/M;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget v0, p0, LO0/n;->e:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lo0/L;

    .line 7
    .line 8
    iget-object v0, p0, LO0/n;->f:Lo0/M;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-static {p1, v0, v1, v1}, Lo0/L;->d(Lo0/L;Lo0/M;II)V

    .line 12
    .line 13
    .line 14
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 15
    .line 16
    return-object p1

    .line 17
    :pswitch_0
    check-cast p1, Lo0/L;

    .line 18
    .line 19
    iget-object v0, p0, LO0/n;->f:Lo0/M;

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-static {p1, v0, v1, v1}, Lo0/L;->d(Lo0/L;Lo0/M;II)V

    .line 23
    .line 24
    .line 25
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 26
    .line 27
    return-object p1

    .line 28
    :pswitch_1
    check-cast p1, Lo0/L;

    .line 29
    .line 30
    iget-object v0, p0, LO0/n;->f:Lo0/M;

    .line 31
    .line 32
    const/4 v1, 0x0

    .line 33
    invoke-static {p1, v0, v1, v1}, Lo0/L;->f(Lo0/L;Lo0/M;II)V

    .line 34
    .line 35
    .line 36
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 37
    .line 38
    return-object p1

    .line 39
    :pswitch_2
    check-cast p1, Lo0/L;

    .line 40
    .line 41
    iget-object v0, p0, LO0/n;->f:Lo0/M;

    .line 42
    .line 43
    const/4 v1, 0x0

    .line 44
    invoke-static {p1, v0, v1, v1}, Lo0/L;->f(Lo0/L;Lo0/M;II)V

    .line 45
    .line 46
    .line 47
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 48
    .line 49
    return-object p1

    .line 50
    :pswitch_3
    check-cast p1, Lo0/L;

    .line 51
    .line 52
    iget-object v0, p0, LO0/n;->f:Lo0/M;

    .line 53
    .line 54
    const/4 v1, 0x0

    .line 55
    invoke-static {p1, v0, v1, v1}, Lo0/L;->f(Lo0/L;Lo0/M;II)V

    .line 56
    .line 57
    .line 58
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 59
    .line 60
    return-object p1

    .line 61
    :pswitch_4
    check-cast p1, Lo0/L;

    .line 62
    .line 63
    invoke-virtual {p1}, Lo0/L;->b()LL0/k;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    sget-object v1, LL0/k;->d:LL0/k;

    .line 68
    .line 69
    iget-object v2, p0, LO0/n;->f:Lo0/M;

    .line 70
    .line 71
    const-wide/16 v3, 0x0

    .line 72
    .line 73
    const/4 v5, 0x0

    .line 74
    const/4 v6, 0x0

    .line 75
    if-eq v0, v1, :cond_1

    .line 76
    .line 77
    invoke-virtual {p1}, Lo0/L;->c()I

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    if-nez v0, :cond_0

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_0
    invoke-virtual {p1}, Lo0/L;->c()I

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    iget v1, v2, Lo0/M;->d:I

    .line 89
    .line 90
    sub-int/2addr v0, v1

    .line 91
    long-to-int v1, v3

    .line 92
    sub-int/2addr v0, v1

    .line 93
    invoke-static {v0, v1}, La/a;->d(II)J

    .line 94
    .line 95
    .line 96
    move-result-wide v0

    .line 97
    invoke-static {p1, v2}, Lo0/L;->a(Lo0/L;Lo0/M;)V

    .line 98
    .line 99
    .line 100
    iget-wide v3, v2, Lo0/M;->h:J

    .line 101
    .line 102
    invoke-static {v0, v1, v3, v4}, LL0/h;->c(JJ)J

    .line 103
    .line 104
    .line 105
    move-result-wide v0

    .line 106
    invoke-virtual {v2, v0, v1, v5, v6}, Lo0/M;->c0(JFLkotlin/jvm/functions/Function1;)V

    .line 107
    .line 108
    .line 109
    goto :goto_1

    .line 110
    :cond_1
    :goto_0
    invoke-static {p1, v2}, Lo0/L;->a(Lo0/L;Lo0/M;)V

    .line 111
    .line 112
    .line 113
    iget-wide v0, v2, Lo0/M;->h:J

    .line 114
    .line 115
    invoke-static {v3, v4, v0, v1}, LL0/h;->c(JJ)J

    .line 116
    .line 117
    .line 118
    move-result-wide v0

    .line 119
    invoke-virtual {v2, v0, v1, v5, v6}, Lo0/M;->c0(JFLkotlin/jvm/functions/Function1;)V

    .line 120
    .line 121
    .line 122
    :goto_1
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 123
    .line 124
    return-object p1

    .line 125
    :pswitch_5
    check-cast p1, Lo0/L;

    .line 126
    .line 127
    iget-object v0, p0, LO0/n;->f:Lo0/M;

    .line 128
    .line 129
    const/4 v1, 0x0

    .line 130
    invoke-static {p1, v0, v1, v1}, Lo0/L;->f(Lo0/L;Lo0/M;II)V

    .line 131
    .line 132
    .line 133
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 134
    .line 135
    return-object p1

    .line 136
    :pswitch_6
    check-cast p1, Lo0/L;

    .line 137
    .line 138
    iget-object v0, p0, LO0/n;->f:Lo0/M;

    .line 139
    .line 140
    const/4 v1, 0x0

    .line 141
    invoke-static {p1, v0, v1, v1}, Lo0/L;->g(Lo0/L;Lo0/M;II)V

    .line 142
    .line 143
    .line 144
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 145
    .line 146
    return-object p1

    .line 147
    :pswitch_7
    check-cast p1, Lo0/L;

    .line 148
    .line 149
    iget-object v0, p0, LO0/n;->f:Lo0/M;

    .line 150
    .line 151
    const/4 v1, 0x0

    .line 152
    invoke-static {p1, v0, v1, v1}, Lo0/L;->d(Lo0/L;Lo0/M;II)V

    .line 153
    .line 154
    .line 155
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 156
    .line 157
    return-object p1

    .line 158
    :pswitch_8
    check-cast p1, Lo0/L;

    .line 159
    .line 160
    iget-object v0, p0, LO0/n;->f:Lo0/M;

    .line 161
    .line 162
    const/4 v1, 0x0

    .line 163
    invoke-static {p1, v0, v1, v1}, Lo0/L;->d(Lo0/L;Lo0/M;II)V

    .line 164
    .line 165
    .line 166
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 167
    .line 168
    return-object p1

    .line 169
    :pswitch_9
    check-cast p1, Lo0/L;

    .line 170
    .line 171
    iget-object v0, p0, LO0/n;->f:Lo0/M;

    .line 172
    .line 173
    const/4 v1, 0x0

    .line 174
    invoke-static {p1, v0, v1, v1}, Lo0/L;->f(Lo0/L;Lo0/M;II)V

    .line 175
    .line 176
    .line 177
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 178
    .line 179
    return-object p1

    .line 180
    :pswitch_a
    check-cast p1, Lo0/L;

    .line 181
    .line 182
    iget-object v0, p0, LO0/n;->f:Lo0/M;

    .line 183
    .line 184
    const/4 v1, 0x0

    .line 185
    invoke-static {p1, v0, v1, v1}, Lo0/L;->f(Lo0/L;Lo0/M;II)V

    .line 186
    .line 187
    .line 188
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 189
    .line 190
    return-object p1

    .line 191
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
