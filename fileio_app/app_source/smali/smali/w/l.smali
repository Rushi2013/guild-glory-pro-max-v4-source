.class public final Lw/l;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:LA/b0;


# direct methods
.method public synthetic constructor <init>(LA/b0;I)V
    .locals 0

    .line 1
    iput p2, p0, Lw/l;->e:I

    iput-object p1, p0, Lw/l;->f:LA/b0;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Lw/l;->e:I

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
    iget-object p1, p0, Lw/l;->f:LA/b0;

    .line 11
    .line 12
    invoke-virtual {p1}, LA/b0;->o()V

    .line 13
    .line 14
    .line 15
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 16
    .line 17
    return-object p1

    .line 18
    :pswitch_0
    check-cast p1, LG/I;

    .line 19
    .line 20
    new-instance p1, LO0/a;

    .line 21
    .line 22
    iget-object v0, p0, Lw/l;->f:LA/b0;

    .line 23
    .line 24
    const/16 v1, 0x8

    .line 25
    .line 26
    invoke-direct {p1, v1, v0}, LO0/a;-><init>(ILjava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    return-object p1

    .line 30
    nop

    .line 31
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
