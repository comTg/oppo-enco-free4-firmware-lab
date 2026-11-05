package com.oplus.melody.ui.component.control.dialog;
public final class CustomLongPressPanelFragment$a implements java.util.Comparator {
    public final synthetic java.util.List a;

    public CustomLongPressPanelFragment$a(java.util.List p1)
    {
        this.a = p1;
        return;
    }

    public final int compare(Object p2, Object p3)
    {
        java.util.List v0 = this.a;
        return oe.c.g(Integer.valueOf(v0.indexOf(((String) p2))), Integer.valueOf(v0.indexOf(((String) p3))));
    }
}
