package com.oplus.melody.common.data;
public final class WhitelistConfigDTO$Function$a implements android.os.Parcelable$Creator {

    public final Object createFromParcel(android.os.Parcel p129)
    {
        int v34_0;
        com.oplus.melody.common.data.WhitelistConfigDTO$Function v2_39;
        kotlin.jvm.internal.i.e(p129, "parcel");
        int v3_24 = p129.readInt();
        int v4_20 = p129.readInt();
        int v5 = p129.readInt();
        int v6 = p129.readInt();
        int v7 = p129.readInt();
        int v8 = p129.readInt();
        int v9 = p129.readInt();
        int v10 = p129.readInt();
        int v11 = p129.readInt();
        int v12 = p129.readInt();
        int v13 = p129.readInt();
        int v14 = p129.readInt();
        int v15 = p129.readInt();
        int v16 = p129.readInt();
        int v17 = p129.readInt();
        int v18 = p129.readInt();
        int v19 = p129.readInt();
        int v20 = p129.readInt();
        int v21 = p129.readInt();
        int v22 = p129.readInt();
        int v23 = p129.readInt();
        int v24 = p129.readInt();
        int v25 = p129.readInt();
        int v26 = p129.readInt();
        int v27 = p129.readInt();
        int v28 = p129.readInt();
        int v29 = p129.readInt();
        int v30 = p129.readInt();
        int v31 = p129.readInt();
        if (p129.readInt() != 0) {
            java.util.ArrayList v1_47 = p129.readInt();
            v2_39 = new java.util.ArrayList(v1_47);
            v34_0 = v3_24;
            int v3_39 = 0;
            while (v3_39 != v1_47) {
                int v35_3 = v1_47;
                int v36_1 = v4_20;
                v3_39 = A.b.a(com.oplus.melody.common.data.WhitelistConfigDTO$Control.CREATOR, p129, v2_39, v3_39, 1);
                v1_47 = v35_3;
                v4_20 = v36_1;
            }
        } else {
            v34_0 = v3_24;
            v2_39 = 0;
        }
        int v36_2 = v4_20;
        int v3_0;
        if (p129.readInt() != 0) {
            java.util.ArrayList v1_52 = p129.readInt();
            v3_0 = new java.util.ArrayList(v1_52);
            int v4_24 = 0;
            while (v4_24 != v1_52) {
                int v35_4 = v1_52;
                int v37_2 = v2_39;
                v4_24 = A.b.a(com.oplus.melody.common.data.WhitelistConfigDTO$Control.CREATOR, p129, v3_0, v4_24, 1);
                v1_52 = v35_4;
                v2_39 = v37_2;
            }
        } else {
            v3_0 = 0;
        }
        int v37_0 = v2_39;
        com.oplus.melody.common.data.WhitelistConfigDTO$Function v2_1;
        if (p129.readInt() != 0) {
            java.util.ArrayList v1_2 = p129.readInt();
            v2_1 = new java.util.ArrayList(v1_2);
            int v4_0 = 0;
            while (v4_0 != v1_2) {
                int v35_0 = v1_2;
                int v38_0 = v3_0;
                v4_0 = A.b.a(com.oplus.melody.common.data.WhitelistConfigDTO$Control.CREATOR, p129, v2_1, v4_0, 1);
                v1_2 = v35_0;
                v3_0 = v38_0;
            }
        } else {
            v2_1 = 0;
        }
        int v38_1 = v3_0;
        int v35_1;
        if (p129.readInt() != 0) {
            java.util.ArrayList v1_5 = p129.readInt();
            int v3_3 = new java.util.ArrayList(v1_5);
            int v4_1 = 0;
            while (v4_1 != v1_5) {
                int v35_2 = v1_5;
                com.oplus.melody.common.data.WhitelistConfigDTO$PromptVolumeRange v39_0 = v2_1;
                v4_1 = A.b.a(com.oplus.melody.common.data.WhitelistConfigDTO$ControlList.CREATOR, p129, v3_3, v4_1, 1);
                v1_5 = v35_2;
                v2_1 = v39_0;
            }
            v35_1 = v3_3;
        } else {
            v35_1 = 0;
        }
        int v3_6;
        com.oplus.melody.common.data.WhitelistConfigDTO$PromptVolumeRange v39_1 = v2_1;
        int v4_2 = v36_2;
        int v36_0 = p129.readInt();
        java.util.ArrayList v32_0 = v37_0;
        int v37_1 = p129.readInt();
        java.util.ArrayList v33 = v38_1;
        int v38_2 = p129.readInt();
        if (p129.readInt() != 0) {
            v3_6 = com.oplus.melody.common.data.WhitelistConfigDTO$PromptVolumeRange.CREATOR.createFromParcel(p129);
        } else {
            v3_6 = 0;
        }
        java.util.ArrayList v43_0;
        com.oplus.melody.common.data.WhitelistConfigDTO$Function v2_4;
        int v3_7 = ((com.oplus.melody.common.data.WhitelistConfigDTO$PromptVolumeRange) v3_6);
        int v40 = p129.readInt();
        if (p129.readInt() != 0) {
            java.util.ArrayList v1_8 = p129.readInt();
            v2_4 = new java.util.ArrayList(v1_8);
            v43_0 = v3_7;
            int v3_8 = 0;
            while (v3_8 != v1_8) {
                java.util.ArrayList v44_0 = v1_8;
                int v45_0 = v4_2;
                v3_8 = A.b.a(com.oplus.melody.common.data.WhitelistConfigDTO$NoiseReductionMode.CREATOR, p129, v2_4, v3_8, 1);
                v1_8 = v44_0;
                v4_2 = v45_0;
            }
        } else {
            v2_4 = 0;
            v43_0 = v3_7;
        }
        int v45_1 = v4_2;
        int v3_10;
        if (p129.readInt() != 0) {
            java.util.ArrayList v1_11 = p129.readInt();
            v3_10 = new java.util.ArrayList(v1_11);
            int v4_4 = 0;
            while (v4_4 != v1_11) {
                java.util.ArrayList v44_1 = v1_11;
                java.util.ArrayList v46_0 = v2_4;
                v4_4 = A.b.a(com.oplus.melody.common.data.WhitelistConfigDTO$EqualizerMode.CREATOR, p129, v3_10, v4_4, 1);
                v1_11 = v44_1;
                v2_4 = v46_0;
            }
        } else {
            v3_10 = 0;
        }
        java.util.ArrayList v46_1 = v2_4;
        com.oplus.melody.common.data.WhitelistConfigDTO$Function v2_7;
        if (p129.readInt() != 0) {
            java.util.ArrayList v1_14 = p129.readInt();
            v2_7 = new java.util.ArrayList(v1_14);
            int v4_5 = 0;
            while (v4_5 != v1_14) {
                java.util.ArrayList v44_2 = v1_14;
                java.util.ArrayList v47_0 = v3_10;
                v4_5 = A.b.a(com.oplus.melody.common.data.WhitelistConfigDTO$EqualizerMode.CREATOR, p129, v2_7, v4_5, 1);
                v1_14 = v44_2;
                v3_10 = v47_0;
            }
        } else {
            v2_7 = 0;
        }
        java.util.ArrayList v47_1 = v3_10;
        java.util.ArrayList v44_3;
        if (p129.readInt() != 0) {
            java.util.ArrayList v1_17 = p129.readInt();
            int v3_13 = new java.util.ArrayList(v1_17);
            int v4_6 = 0;
            while (v4_6 != v1_17) {
                java.util.ArrayList v44_4 = v1_17;
                int v48_0 = v2_7;
                v4_6 = A.b.a(com.oplus.melody.common.data.WhitelistConfigDTO$EqualizerMode.CREATOR, p129, v3_13, v4_6, 1);
                v1_17 = v44_4;
                v2_7 = v48_0;
            }
            v44_3 = v3_13;
        } else {
            v44_3 = 0;
        }
        com.oplus.melody.common.data.WhitelistConfigDTO$Function v2_10;
        int v48_1 = v2_7;
        int v4_7 = v45_1;
        int v45_2 = p129.readInt();
        if (p129.readInt() != 0) {
            java.util.ArrayList v1_20 = p129.readInt();
            v2_10 = new java.util.ArrayList(v1_20);
            int v3_14 = 0;
            while (v3_14 != v1_20) {
                int v49_0 = v1_20;
                int v50_0 = v4_7;
                v3_14 = A.b.a(com.oplus.melody.common.data.WhitelistConfigDTO$EqualizerMode.CREATOR, p129, v2_10, v3_14, 1);
                v1_20 = v49_0;
                v4_7 = v50_0;
            }
        } else {
            v2_10 = 0;
        }
        int v50_1 = v4_7;
        java.util.ArrayList v1_24;
        if (p129.readInt() != 0) {
            v1_24 = com.oplus.melody.common.data.WhitelistConfigDTO$PersonalNoiseCompat.CREATOR.createFromParcel(p129);
        } else {
            v1_24 = 0;
        }
        int v3_17;
        java.util.ArrayList v1_25 = ((com.oplus.melody.common.data.WhitelistConfigDTO$PersonalNoiseCompat) v1_24);
        if (p129.readInt() != 0) {
            v3_17 = com.oplus.melody.common.data.WhitelistConfigDTO$AiTranslateCompat.CREATOR.createFromParcel(p129);
        } else {
            v3_17 = 0;
        }
        int v51_0;
        int v49_1;
        java.util.ArrayList v1_27;
        int v3_18 = ((com.oplus.melody.common.data.WhitelistConfigDTO$AiTranslateCompat) v3_17);
        if (p129.readInt() != 0) {
            int v4_10 = p129.readInt();
            v49_1 = v1_25;
            v1_27 = new java.util.ArrayList(v4_10);
            v51_0 = v2_10;
            com.oplus.melody.common.data.WhitelistConfigDTO$Function v2_11 = 0;
            while (v2_11 != v4_10) {
                int v53_0 = v2_11;
                v1_27.add(Integer.valueOf(p129.readInt()));
                v2_11 = (v53_0 + 1);
            }
        } else {
            v49_1 = v1_25;
            v51_0 = v2_10;
            v1_27 = 0;
        }
        int v42;
        java.util.ArrayList v1_29;
        int v57_0;
        int v49_2;
        java.util.ArrayList v47_2;
        int v4_11 = v50_1;
        int v50_2 = p129.readInt();
        java.util.ArrayList v41_1 = v46_1;
        java.util.ArrayList v46_2 = v51_0;
        int v51_1 = p129.readInt();
        int v52_1 = p129.readInt();
        int v53_1 = p129.readInt();
        int v54 = p129.readInt();
        if (p129.readInt() != 0) {
            com.oplus.melody.common.data.WhitelistConfigDTO$Function v2_14 = p129.readInt();
            int v56_0 = v1_27;
            v1_29 = new java.util.ArrayList(v2_14);
            v57_0 = v3_18;
            int v3_19 = 0;
            while (v3_19 != v2_14) {
                int v58_0 = v2_14;
                int v59_0 = v4_11;
                v3_19 = A.b.a(com.oplus.melody.common.data.WhitelistConfigDTO$MultiConnectFunction.CREATOR, p129, v1_29, v3_19, 1);
                v2_14 = v58_0;
                v4_11 = v59_0;
            }
            v42 = v47_1;
            v47_2 = v49_1;
            v49_2 = v56_0;
        } else {
            v57_0 = v3_18;
            v42 = v47_1;
            v47_2 = v49_1;
            v49_2 = v1_27;
            v1_29 = 0;
        }
        java.util.ArrayList v1_31;
        int v63_0;
        int v55_1;
        int v59_1 = v4_11;
        int v56_1 = p129.readInt();
        int v3_20 = v57_0;
        int v57_1 = p129.readInt();
        int v58_1 = p129.readInt();
        int v4_13 = v59_1;
        int v59_2 = p129.readInt();
        int v60 = p129.readInt();
        if (p129.readInt() != 0) {
            com.oplus.melody.common.data.WhitelistConfigDTO$Function v2_16 = p129.readInt();
            int v62_0 = v1_29;
            v1_31 = new java.util.ArrayList(v2_16);
            v63_0 = v3_20;
            int v3_21 = 0;
            while (v3_21 != v2_16) {
                int v65_0 = v2_16;
                v1_31.add(Integer.valueOf(p129.readInt()));
                v3_21++;
                v2_16 = v65_0;
            }
            v55_1 = v62_0;
        } else {
            v55_1 = v1_29;
            v63_0 = v3_20;
            v1_31 = 0;
        }
        int v61_1;
        int v69_0;
        java.util.ArrayList v1_33;
        int v62_1 = p129.readInt();
        int v3_22 = v63_0;
        int v63_1 = p129.readInt();
        int v64_1 = p129.readInt();
        int v65_1 = p129.readInt();
        int v66 = p129.readInt();
        if (p129.readInt() != 0) {
            com.oplus.melody.common.data.WhitelistConfigDTO$Function v2_19 = p129.readInt();
            int v68_0 = v1_31;
            v1_33 = new java.util.ArrayList(v2_19);
            v69_0 = v3_22;
            int v3_23 = 0;
            while (v3_23 != v2_19) {
                int v70_0 = v2_19;
                int v71_0 = v4_13;
                v3_23 = A.b.a(com.oplus.melody.common.data.WhitelistConfigDTO$GameMode.CREATOR, p129, v1_33, v3_23, 1);
                v2_19 = v70_0;
                v4_13 = v71_0;
            }
            v61_1 = v68_0;
        } else {
            v61_1 = v1_31;
            v1_33 = 0;
            v69_0 = v3_22;
        }
        int v67_1;
        java.util.ArrayList v1_35;
        int v83_0;
        int v71_1 = v4_13;
        int v68_1 = p129.readInt();
        int v3_25 = v69_0;
        int v69_1 = p129.readInt();
        int v70_1 = p129.readInt();
        int v4_15 = v71_1;
        int v71_2 = p129.readInt();
        int v72 = p129.readInt();
        int v73 = p129.readInt();
        int v74 = p129.readInt();
        int v75 = p129.readInt();
        int v76 = p129.readInt();
        int v77 = p129.readInt();
        int v78 = p129.readInt();
        int v79 = p129.readInt();
        int v80 = p129.readInt();
        if (p129.readInt() != 0) {
            com.oplus.melody.common.data.WhitelistConfigDTO$Function v2_21 = p129.readInt();
            int v82_0 = v1_33;
            v1_35 = new java.util.ArrayList(v2_21);
            v83_0 = v3_25;
            int v3_26 = 0;
            while (v3_26 != v2_21) {
                Integer v85_0 = v2_21;
                v1_35.add(Integer.valueOf(p129.readInt()));
                v3_26++;
                v2_21 = v85_0;
            }
            v67_1 = v82_0;
        } else {
            v67_1 = v1_33;
            v83_0 = v3_25;
            v1_35 = 0;
        }
        Integer v85_3;
        int v82_1 = p129.readInt();
        int v3_27 = v83_0;
        int v83_1 = p129.readInt();
        int v84_1 = p129.createStringArrayList();
        if (p129.readInt() != 0) {
            v85_3 = Integer.valueOf(p129.readInt());
        } else {
            v85_3 = 0;
        }
        int v81_1;
        int v88_0;
        java.util.ArrayList v1_37;
        if (p129.readInt() != 0) {
            com.oplus.melody.common.data.WhitelistConfigDTO$Function v2_24 = p129.readInt();
            int v87_0 = v1_35;
            v1_37 = new java.util.ArrayList(v2_24);
            v88_0 = v3_27;
            int v3_28 = 0;
            while (v3_28 != v2_24) {
                int v89_0 = v2_24;
                int v90_0 = v4_15;
                v3_28 = A.b.a(com.oplus.melody.common.data.WhitelistConfigDTO$GameSound.CREATOR, p129, v1_37, v3_28, 1);
                v2_24 = v89_0;
                v4_15 = v90_0;
            }
            v81_1 = v87_0;
        } else {
            v81_1 = v1_35;
            v1_37 = 0;
            v88_0 = v3_27;
        }
        int v91_1;
        int v90_1 = v4_15;
        int v87_1 = p129.readInt();
        int v3_29 = v88_0;
        int v88_1 = p129.readInt();
        int v89_1 = p129.readInt();
        int v4_17 = v90_1;
        int v90_2 = p129.readInt();
        if (p129.readInt() == 0) {
            v91_1 = 0;
        } else {
            v91_1 = 1;
        }
        java.util.ArrayList v1_39;
        int v86_1;
        int v94_0;
        if (p129.readInt() != 0) {
            com.oplus.melody.common.data.WhitelistConfigDTO$Function v2_27 = p129.readInt();
            int v93_0 = v1_37;
            v1_39 = new java.util.ArrayList(v2_27);
            v94_0 = v3_29;
            int v3_30 = 0;
            while (v3_30 != v2_27) {
                int v95_0 = v2_27;
                int v96_0 = v4_17;
                v3_30 = A.b.a(com.oplus.melody.common.data.WhitelistConfigDTO$LeFilterFunction.CREATOR, p129, v1_39, v3_30, 1);
                v2_27 = v95_0;
                v4_17 = v96_0;
            }
            v86_1 = v93_0;
        } else {
            v86_1 = v1_37;
            v94_0 = v3_29;
            v1_39 = 0;
        }
        int v92_1;
        int v100_0;
        java.util.ArrayList v1_41;
        int v96_1 = v4_17;
        int v93_1 = p129.readInt();
        int v3_31 = v94_0;
        int v94_1 = p129.readInt();
        int v95_1 = p129.readInt();
        int v4_19 = v96_1;
        int v96_2 = p129.readInt();
        int v97 = p129.readInt();
        if (p129.readInt() != 0) {
            com.oplus.melody.common.data.WhitelistConfigDTO$Function v2_30 = p129.readInt();
            int v99_0 = v1_39;
            v1_41 = new java.util.ArrayList(v2_30);
            v100_0 = v3_31;
            int v3_32 = 0;
            while (v3_32 != v2_30) {
                int v102_0 = v2_30;
                v1_41.add(Integer.valueOf(p129.readInt()));
                v3_32++;
                v2_30 = v102_0;
            }
            v92_1 = v99_0;
        } else {
            v92_1 = v1_39;
            v1_41 = 0;
            v100_0 = v3_31;
        }
        int v104_0;
        java.util.ArrayList v1_43;
        int v98_1;
        int v99_1 = p129.readInt();
        int v3_33 = v100_0;
        int v100_1 = p129.readInt();
        int v101_1 = p129.readInt();
        if (p129.readInt() != 0) {
            com.oplus.melody.common.data.WhitelistConfigDTO$Function v2_32 = p129.readInt();
            int v103_0 = v1_41;
            v1_43 = new java.util.ArrayList(v2_32);
            v104_0 = v3_33;
            int v3_34 = 0;
            while (v3_34 != v2_32) {
                int v106_0 = v2_32;
                v1_43.add(Integer.valueOf(p129.readInt()));
                v3_34++;
                v2_32 = v106_0;
            }
            v98_1 = v103_0;
        } else {
            v98_1 = v1_41;
            v104_0 = v3_33;
            v1_43 = 0;
        }
        int v114_0;
        java.util.ArrayList v1_46;
        int v102_2;
        int v103_1 = p129.readInt();
        int v3_35 = v104_0;
        int v104_1 = p129.readInt();
        int v105_1 = p129.readInt();
        int v106_1 = p129.readInt();
        int v107 = p129.readInt();
        int v108 = p129.readInt();
        int v109 = p129.readInt();
        int v110 = p129.readInt();
        int v111 = p129.readInt();
        if (p129.readInt() != 0) {
            com.oplus.melody.common.data.WhitelistConfigDTO$Function v2_35 = p129.readInt();
            int v113_0 = v1_43;
            v1_46 = new java.util.ArrayList(v2_35);
            v114_0 = v3_35;
            int v3_36 = 0;
            while (v3_36 != v2_35) {
                int v116_0 = v2_35;
                v1_46.add(Integer.valueOf(p129.readInt()));
                v3_36++;
                v2_35 = v116_0;
            }
            v102_2 = v113_0;
        } else {
            v102_2 = v1_43;
            v1_46 = 0;
            v114_0 = v3_35;
        }
        java.util.ArrayList v112_1;
        int v118_1;
        int v113_1 = p129.readInt();
        int v3_37 = v114_0;
        int v114_1 = p129.readInt();
        int v115_1 = p129.readInt();
        int v116_1 = p129.readInt();
        int v117 = p129.readInt();
        if (p129.readInt() != 0) {
            com.oplus.melody.common.data.WhitelistConfigDTO$Function v2_38 = p129.readInt();
            v118_1 = v1_46;
            java.util.ArrayList v1_49 = new java.util.ArrayList(v2_38);
            int v119_0 = v3_37;
            int v3_38 = 0;
            while (v3_38 != v2_38) {
                java.util.ArrayList v112_2 = v2_38;
                int v120_0 = v4_19;
                v3_38 = A.b.a(com.oplus.melody.common.data.WhitelistConfigDTO$DressFilter.CREATOR, p129, v1_49, v3_38, 1);
                v2_38 = v112_2;
                v4_19 = v120_0;
            }
            v112_1 = v1_49;
            v3_37 = v119_0;
        } else {
            v118_1 = v1_46;
            v112_1 = 0;
        }
        return new com.oplus.melody.common.data.WhitelistConfigDTO$Function(v34_0, v4_19, v5, v6, v7, v8, v9, v10, v11, v12, v13, v14, v15, v16, v17, v18, v19, v20, v21, v22, v23, v24, v25, v26, v27, v28, v29, v30, v31, v32_0, v33, v39_1, v35_1, v36_0, v37_1, v38_2, v43_0, v40, v41_1, v42, v48_1, v44_3, v45_2, v46_2, v47_2, v3_37, v49_2, v50_2, v51_1, v52_1, v53_1, v54, v55_1, v56_1, v57_1, v58_1, v59_2, v60, v61_1, v62_1, v63_1, v64_1, v65_1, v66, v67_1, v68_1, v69_1, v70_1, v71_2, v72, v73, v74, v75, v76, v77, v78, v79, v80, v81_1, v82_1, v83_1, v84_1, v85_3, v86_1, v87_1, v88_1, v89_1, v90_2, v91_1, v92_1, v93_1, v94_1, v95_1, v96_2, v97, v98_1, v99_1, v100_1, v101_1, v102_2, v103_1, v104_1, v105_1, v106_1, v107, v108, v109, v110, v111, v118_1, v113_1, v114_1, v115_1, v116_1, v117, v112_1, p129.readInt(), p129.readInt(), p129.readInt(), p129.readInt(), p129.readInt(), p129.createStringArrayList(), p129.readInt(), p129.readInt());
    }

    public final Object[] newArray(int p1)
    {
        com.oplus.melody.common.data.WhitelistConfigDTO$Function[] v1_1 = new com.oplus.melody.common.data.WhitelistConfigDTO$Function[p1];
        return v1_1;
    }
}
