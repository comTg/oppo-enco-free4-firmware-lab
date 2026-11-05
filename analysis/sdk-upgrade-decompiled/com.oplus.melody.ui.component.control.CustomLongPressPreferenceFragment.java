package com.oplus.melody.ui.component.control;
public final class CustomLongPressPreferenceFragment extends P9.b {
    public com.coui.appcompat.preference.COUIPreferenceCategory t;
    public com.oplus.melody.ui.component.control.dialog.MultiSelectVO u;
    public com.oplus.melody.ui.component.control.EarControlViewModel v;
    public final B2.d w;

    public CustomLongPressPreferenceFragment()
    {
        this.w = new B2.d(this, 13);
        return;
    }

    public final void onViewCreated(android.view.View p3, android.os.Bundle p4)
    {
        kotlin.jvm.internal.i.e(p3, "view");
        super.onViewCreated(p3, p4);
        com.coui.appcompat.grid.COUIPercentWidthRecyclerView v3_2 = this.c;
        if (v3_2 != null) {
            v3_2.setNestedScrollingEnabled(0);
        }
        if (v3_2 != null) {
            this.getActivity();
            v3_2.setLayoutManager(new com.oplus.melody.ui.component.control.CustomLongPressPreferenceFragment$onViewCreated$1(1));
        }
        if ((this.getParentFragment() != null) && ((v3_2 instanceof com.coui.appcompat.grid.COUIPercentWidthRecyclerView))) {
            ((com.coui.appcompat.grid.COUIPercentWidthRecyclerView) v3_2).setPercentIndentEnabled(0);
        }
        return;
    }

    public final void p()
    {
        Boolean v0_1;
        this.o(2132082703);
        Boolean v0_6 = this.getArguments();
        if (v0_6 == null) {
            v0_1 = 0;
        } else {
            v0_1 = ((com.oplus.melody.ui.component.control.dialog.MultiSelectVO) v0_6.getParcelable("route_value"));
        }
        if (v0_1 == null) {
            v0_1 = 0;
        }
        this.u = v0_1;
        this.t = ((com.coui.appcompat.preference.COUIPreferenceCategory) this.a("key_category_long_press"));
        Boolean v0_5 = this.requireActivity();
        kotlin.jvm.internal.i.d(v0_5, "requireActivity(...)");
        String v2_1 = v0_5.getViewModelStore();
        int v3_5 = v0_5.getDefaultViewModelProviderFactory();
        Boolean v0_8 = A.b.b(Aa.A.b(v0_5, v2_1, "store", v3_5, "factory"), "defaultCreationExtras", v2_1, v3_5, Aa.A.b(v0_5, v2_1, "store", v3_5, "factory"));
        String v2_3 = kotlin.jvm.internal.k.a(com.oplus.melody.ui.component.control.EarControlViewModel);
        int v3_6 = v2_3.a();
        if (v3_6 == 0) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        } else {
            Boolean v0_12 = ((com.oplus.melody.ui.component.control.EarControlViewModel) v0_8.i(v2_3, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(v3_6)));
            this.v = v0_12;
            Boolean v0_13 = v0_12.d;
            if ((v0_13 != null) && (v0_13.length() == 0)) {
                Boolean v0_15 = this.v;
                if (v0_15 != null) {
                    String v2_5;
                    String v2_4 = this.u;
                    if (v2_4 == null) {
                        v2_5 = 0;
                    } else {
                        v2_5 = v2_4.getChooseValue();
                    }
                    v0_15.d = v2_5;
                }
            }
            Boolean v0_16 = this.u;
            if (v0_16 != null) {
                Boolean v0_17 = v0_16.getEntryLongPressTypes();
                if (v0_17 != null) {
                    Boolean v0_19 = ((Iterable) v0_17).iterator();
                    int v3_4 = 0;
                    while (v0_19.hasNext()) {
                        CharSequence v4_5 = v0_19.next();
                        int v5_1 = (v3_4 + 1);
                        if (v3_4 < 0) {
                            td.k.g();
                            throw 0;
                        } else {
                            boolean v7_2;
                            CharSequence v4_6 = ((String) v4_5);
                            boolean v7_0 = this.requireContext();
                            kotlin.jvm.internal.i.d(v7_0, "requireContext(...)");
                            com.oplus.melody.ui.widget.MelodyRadioPreference v6_0 = new com.oplus.melody.ui.widget.MelodyRadioPreference(v7_0, 0);
                            v6_0.setTitle(v4_6);
                            boolean v7_1 = this.v;
                            if (!v7_1) {
                                v7_2 = 0;
                            } else {
                                v7_2 = v7_1.d;
                            }
                            v6_0.setChecked(kotlin.jvm.internal.i.a(v7_2, v4_6));
                            v6_0.setKey(v4_6);
                            v6_0.setOrder(v3_4);
                            v6_0.setPersistent(0);
                            v6_0.setOnPreferenceChangeListener(this.w);
                            int v3_2 = U9.a.g(v6_0.getContext(), v6_0.getTitle(), 0, 0, 0);
                            if (v3_2 != 0) {
                                v6_0.setSummary(v3_2);
                            }
                            int v3_3 = this.t;
                            if (v3_3 != 0) {
                                v3_3.e(v6_0);
                            }
                            v3_4 = v5_1;
                        }
                    }
                }
            }
            Boolean v0_20 = this.v;
            if (v0_20 != null) {
                X8.l v1_2 = v0_20.f;
                if (v1_2 != null) {
                    v1_2.m(Boolean.valueOf(kotlin.jvm.internal.i.a(v0_20.d, this.getString(2131886749))));
                }
            }
            return;
        }
    }
}
