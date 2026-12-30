.class public final LA/C;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Lw/Z;


# direct methods
.method public synthetic constructor <init>(Lw/Z;I)V
    .locals 0

    .line 1
    iput p2, p0, LA/C;->e:I

    iput-object p1, p0, LA/C;->f:Lw/Z;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, LA/C;->e:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, LY/c;

    .line 7
    .line 8
    iget-wide v0, p1, LY/c;->a:J

    .line 9
    .line 10
    iget-object p1, p0, LA/C;->f:Lw/Z;

    .line 11
    .line 12
    invoke-interface {p1, v0, v1}, Lw/Z;->c(J)V

    .line 13
    .line 14
    .line 15
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 16
    .line 17
    return-object p1

    .line 18
    :pswitch_0
    check-cast p1, Lk0/s;

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    invoke-static {p1, v0}, Lk0/q;->h(Lk0/s;Z)J

    .line 22
    .line 23
    .line 24
    move-result-wide v0

    .line 25
    iget-object v2, p0, LA/C;->f:Lw/Z;

    .line 26
    .line 27
    invoke-interface {v2, v0, v1}, Lw/Z;->d(J)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1}, Lk0/s;->a()V

    .line 31
    .line 32
    .line 33
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 34
    .line 35
    return-object p1

    .line 36
    nop

    .line 37
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
