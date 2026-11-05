package com.oplus.melody.common.data;
public final class WhitelistConfigDTO extends com.oplus.melody.common.data.a implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private String brand;
    private java.util.Map btDelayReport;
    private java.util.List children;
    private int coreFrom;
    private int defaultColor;
    private com.oplus.melody.common.data.WhitelistConfigDTO$Function function;
    private boolean fuzzyMatchName;
    private String id;
    private int minRssi;
    private int minVersion;
    private String name;
    private int opsPodsVersion;
    private int podsVersion;
    private Integer protocolType;
    private com.oplus.melody.common.data.WhitelistConfigDTO$Rssi rssi;
    private boolean supportRlmDeviceFunction;
    private boolean supportSpp;
    private String type;
    private String uuid;

    static WhitelistConfigDTO()
    {
        com.oplus.melody.common.data.WhitelistConfigDTO.CREATOR = new com.oplus.melody.common.data.WhitelistConfigDTO$a();
        return;
    }

    public WhitelistConfigDTO()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 524287, 0);
        return;
    }

    public WhitelistConfigDTO(String p2, String p3, java.util.List p4, String p5, String p6, String p7, com.oplus.melody.common.data.WhitelistConfigDTO$Rssi p8, int p9, int p10, int p11, int p12, int p13, com.oplus.melody.common.data.WhitelistConfigDTO$Function p14, boolean p15, boolean p16, int p17, boolean p18, Integer p19, java.util.Map p20)
    {
        kotlin.jvm.internal.i.e(p2, "id");
        kotlin.jvm.internal.i.e(p6, "type");
        this.id = p2;
        this.name = p3;
        this.children = p4;
        this.brand = p5;
        this.type = p6;
        this.uuid = p7;
        this.rssi = p8;
        this.minRssi = p9;
        this.minVersion = p10;
        this.podsVersion = p11;
        this.opsPodsVersion = p12;
        this.coreFrom = p13;
        this.function = p14;
        this.supportSpp = p15;
        this.fuzzyMatchName = p16;
        this.defaultColor = p17;
        this.supportRlmDeviceFunction = p18;
        this.protocolType = p19;
        this.btDelayReport = p20;
        return;
    }

    public synthetic WhitelistConfigDTO(String p21, String p22, java.util.List p23, String p24, String p25, String p26, com.oplus.melody.common.data.WhitelistConfigDTO$Rssi p27, int p28, int p29, int p30, int p31, int p32, com.oplus.melody.common.data.WhitelistConfigDTO$Function p33, boolean p34, boolean p35, int p36, boolean p37, Integer p38, java.util.Map p39, int p40, kotlin.jvm.internal.e p41)
    {
        String v1_1;
        String v2 = "";
        if ((p40 & 1) == 0) {
            v1_1 = p21;
        } else {
            v1_1 = "";
        }
        String v3_1;
        if ((p40 & 2) == 0) {
            v3_1 = p22;
        } else {
            v3_1 = 0;
        }
        java.util.List v5_1;
        if ((p40 & 4) == 0) {
            v5_1 = p23;
        } else {
            v5_1 = 0;
        }
        String v6_1;
        if ((p40 & 8) == 0) {
            v6_1 = p24;
        } else {
            v6_1 = 0;
        }
        if ((p40 & 16) == 0) {
            v2 = p25;
        }
        String v7_2;
        if ((p40 & 32) == 0) {
            v7_2 = p26;
        } else {
            v7_2 = 0;
        }
        com.oplus.melody.common.data.WhitelistConfigDTO$Rssi v8_1;
        if ((p40 & 64) == 0) {
            v8_1 = p27;
        } else {
            v8_1 = 0;
        }
        int v9_1;
        if ((p40 & 128) == 0) {
            v9_1 = p28;
        } else {
            v9_1 = 50;
        }
        int v10_1;
        if ((p40 & 256) == 0) {
            v10_1 = p29;
        } else {
            v10_1 = 0;
        }
        int v12_1;
        if ((p40 & 512) == 0) {
            v12_1 = p30;
        } else {
            v12_1 = 0;
        }
        int v13_1;
        if ((p40 & 1024) == 0) {
            v13_1 = p31;
        } else {
            v13_1 = 0;
        }
        int v14_1;
        if ((p40 & 2048) == 0) {
            v14_1 = p32;
        } else {
            v14_1 = 0;
        }
        com.oplus.melody.common.data.WhitelistConfigDTO$Function v15_1;
        if ((p40 & 4096) == 0) {
            v15_1 = p33;
        } else {
            v15_1 = 0;
        }
        boolean v4_1;
        if ((p40 & 8192) == 0) {
            v4_1 = p34;
        } else {
            v4_1 = 0;
        }
        boolean v11_1;
        if ((p40 & 16384) == 0) {
            v11_1 = p35;
        } else {
            v11_1 = 0;
        }
        int v16_2;
        if ((p40 & 32768) == 0) {
            v16_2 = p36;
        } else {
            v16_2 = -1;
        }
        boolean v17_2;
        if ((p40 & 65536) == 0) {
            v17_2 = p37;
        } else {
            v17_2 = 0;
        }
        Integer v18_2;
        if ((p40 & 131072) == 0) {
            v18_2 = p38;
        } else {
            v18_2 = 0;
        }
        java.util.Map v40_1;
        if ((p40 & 262144) == 0) {
            v40_1 = p39;
        } else {
            v40_1 = 0;
        }
        this(v1_1, v3_1, v5_1, v6_1, v2, v7_2, v8_1, v9_1, v10_1, v12_1, v13_1, v14_1, v15_1, v4_1, v11_1, v16_2, v17_2, v18_2, v40_1);
        return;
    }

    private final Integer component18()
    {
        return this.protocolType;
    }

    private final int component8()
    {
        return this.minRssi;
    }

    public static synthetic com.oplus.melody.common.data.WhitelistConfigDTO copy$default(com.oplus.melody.common.data.WhitelistConfigDTO p17, String p18, String p19, java.util.List p20, String p21, String p22, String p23, com.oplus.melody.common.data.WhitelistConfigDTO$Rssi p24, int p25, int p26, int p27, int p28, int p29, com.oplus.melody.common.data.WhitelistConfigDTO$Function p30, boolean p31, boolean p32, int p33, boolean p34, Integer p35, java.util.Map p36, int p37, Object p38)
    {
        boolean v2_1;
        if ((p37 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.id;
        }
        String v3_1;
        if ((p37 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.name;
        }
        java.util.List v4_1;
        if ((p37 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.children;
        }
        String v5_1;
        if ((p37 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.brand;
        }
        String v6_1;
        if ((p37 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.type;
        }
        String v7_1;
        if ((p37 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.uuid;
        }
        com.oplus.melody.common.data.WhitelistConfigDTO$Rssi v8_1;
        if ((p37 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.rssi;
        }
        int v9_1;
        if ((p37 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.minRssi;
        }
        int v10_1;
        if ((p37 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.minVersion;
        }
        int v11_1;
        if ((p37 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.podsVersion;
        }
        int v12_1;
        if ((p37 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.opsPodsVersion;
        }
        int v13_1;
        if ((p37 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.coreFrom;
        }
        com.oplus.melody.common.data.WhitelistConfigDTO$Function v14_1;
        if ((p37 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.function;
        }
        boolean v15_1;
        if ((p37 & 8192) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.supportSpp;
        }
        boolean v2_3;
        if ((p37 & 16384) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.fuzzyMatchName;
        }
        java.util.Map v1_1;
        if ((p37 & 32768) == 0) {
            v1_1 = p33;
        } else {
            v1_1 = p17.defaultColor;
        }
        java.util.Map v1_2;
        if ((p37 & 65536) == 0) {
            v1_2 = p34;
        } else {
            v1_2 = p17.supportRlmDeviceFunction;
        }
        java.util.Map v1_3;
        if ((p37 & 131072) == 0) {
            v1_3 = p35;
        } else {
            v1_3 = p17.protocolType;
        }
        Integer v37_1;
        java.util.Map v36_1;
        if ((p37 & 262144) == 0) {
            v37_1 = p36;
            v36_1 = v1_3;
        } else {
            v36_1 = v1_3;
            v37_1 = p17.btDelayReport;
        }
        return p17.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v1_1, v1_2, v36_1, v37_1);
    }

    private static synthetic void getProtocolType$annotations()
    {
        return;
    }

    public final String component1()
    {
        return this.id;
    }

    public final int component10()
    {
        return this.podsVersion;
    }

    public final int component11()
    {
        return this.opsPodsVersion;
    }

    public final int component12()
    {
        return this.coreFrom;
    }

    public final com.oplus.melody.common.data.WhitelistConfigDTO$Function component13()
    {
        return this.function;
    }

    public final boolean component14()
    {
        return this.supportSpp;
    }

    public final boolean component15()
    {
        return this.fuzzyMatchName;
    }

    public final int component16()
    {
        return this.defaultColor;
    }

    public final boolean component17()
    {
        return this.supportRlmDeviceFunction;
    }

    public final java.util.Map component19()
    {
        return this.btDelayReport;
    }

    public final String component2()
    {
        return this.name;
    }

    public final java.util.List component3()
    {
        return this.children;
    }

    public final String component4()
    {
        return this.brand;
    }

    public final String component5()
    {
        return this.type;
    }

    public final String component6()
    {
        return this.uuid;
    }

    public final com.oplus.melody.common.data.WhitelistConfigDTO$Rssi component7()
    {
        return this.rssi;
    }

    public final int component9()
    {
        return this.minVersion;
    }

    public final com.oplus.melody.common.data.WhitelistConfigDTO copy(String p22, String p23, java.util.List p24, String p25, String p26, String p27, com.oplus.melody.common.data.WhitelistConfigDTO$Rssi p28, int p29, int p30, int p31, int p32, int p33, com.oplus.melody.common.data.WhitelistConfigDTO$Function p34, boolean p35, boolean p36, int p37, boolean p38, Integer p39, java.util.Map p40)
    {
        kotlin.jvm.internal.i.e(p22, "id");
        kotlin.jvm.internal.i.e(p26, "type");
        return new com.oplus.melody.common.data.WhitelistConfigDTO(p22, p23, p24, p25, p26, p27, p28, p29, p30, p31, p32, p33, p34, p35, p36, p37, p38, p39, p40);
    }

    public final int describeContents()
    {
        return 0;
    }

    public final String getBrand()
    {
        return this.brand;
    }

    public final java.util.Map getBtDelayReport()
    {
        return this.btDelayReport;
    }

    public final java.util.List getChildren()
    {
        return this.children;
    }

    public final int getCoreFrom()
    {
        return this.coreFrom;
    }

    public final int getDefaultColor()
    {
        return this.defaultColor;
    }

    public final com.oplus.melody.common.data.WhitelistConfigDTO$Function getFunction()
    {
        return this.function;
    }

    public final boolean getFuzzyMatchName()
    {
        return this.fuzzyMatchName;
    }

    public final String getId()
    {
        return this.id;
    }

    public final int getMinRssi()
    {
        int v0_0 = this.rssi;
        if (v0_0 == 0) {
            return this.minRssi;
        } else {
            return v0_0.getSecondRssi();
        }
    }

    public final int getMinVersion()
    {
        return this.minVersion;
    }

    public final String getName()
    {
        return this.name;
    }

    public final int getOpsPodsVersion()
    {
        return this.opsPodsVersion;
    }

    public final int getPodsVersion()
    {
        return this.podsVersion;
    }

    public final com.oplus.melody.common.data.WhitelistConfigDTO$Rssi getRssi()
    {
        return this.rssi;
    }

    public final boolean getSupportRlmDeviceFunction()
    {
        return this.supportRlmDeviceFunction;
    }

    public final boolean getSupportSpp()
    {
        return this.supportSpp;
    }

    public final String getType()
    {
        return this.type;
    }

    public final String getUuid()
    {
        return this.uuid;
    }

    public final void setBrand(String p1)
    {
        this.brand = p1;
        return;
    }

    public final void setBtDelayReport(java.util.Map p1)
    {
        this.btDelayReport = p1;
        return;
    }

    public final void setChildren(java.util.List p1)
    {
        this.children = p1;
        return;
    }

    public final void setCoreFrom(int p1)
    {
        this.coreFrom = p1;
        return;
    }

    public final void setDefaultColor(int p1)
    {
        this.defaultColor = p1;
        return;
    }

    public final void setFunction(com.oplus.melody.common.data.WhitelistConfigDTO$Function p1)
    {
        this.function = p1;
        return;
    }

    public final void setFuzzyMatchName(boolean p1)
    {
        this.fuzzyMatchName = p1;
        return;
    }

    public final void setId(String p2)
    {
        kotlin.jvm.internal.i.e(p2, "<set-?>");
        this.id = p2;
        return;
    }

    public final void setMinVersion(int p1)
    {
        this.minVersion = p1;
        return;
    }

    public final void setName(String p1)
    {
        this.name = p1;
        return;
    }

    public final void setOpsPodsVersion(int p1)
    {
        this.opsPodsVersion = p1;
        return;
    }

    public final void setPodsVersion(int p1)
    {
        this.podsVersion = p1;
        return;
    }

    public final void setRssi(com.oplus.melody.common.data.WhitelistConfigDTO$Rssi p1)
    {
        this.rssi = p1;
        return;
    }

    public final void setSupportRlmDeviceFunction(boolean p1)
    {
        this.supportRlmDeviceFunction = p1;
        return;
    }

    public final void setSupportSpp(boolean p1)
    {
        this.supportSpp = p1;
        return;
    }

    public final void setType(String p2)
    {
        kotlin.jvm.internal.i.e(p2, "<set-?>");
        this.type = p2;
        return;
    }

    public final void setUuid(String p1)
    {
        this.uuid = p1;
        return;
    }

    public final void writeToParcel(android.os.Parcel p5, int p6)
    {
        kotlin.jvm.internal.i.e(p5, "dest");
        p5.writeString(this.id);
        p5.writeString(this.name);
        String v0_14 = this.children;
        if (v0_14 != null) {
            String v0_1 = Aa.A.g(p5, 1, v0_14);
            while (v0_1.hasNext()) {
                ((com.oplus.melody.common.data.WhitelistConfigDTO$Child) v0_1.next()).writeToParcel(p5, p6);
            }
        } else {
            p5.writeInt(0);
        }
        p5.writeString(this.brand);
        p5.writeString(this.type);
        p5.writeString(this.uuid);
        String v0_6 = this.rssi;
        if (v0_6 != null) {
            p5.writeInt(1);
            v0_6.writeToParcel(p5, p6);
        } else {
            p5.writeInt(0);
        }
        p5.writeInt(this.minRssi);
        p5.writeInt(this.minVersion);
        p5.writeInt(this.podsVersion);
        p5.writeInt(this.opsPodsVersion);
        p5.writeInt(this.coreFrom);
        String v0_13 = this.function;
        if (v0_13 != null) {
            p5.writeInt(1);
            v0_13.writeToParcel(p5, p6);
        } else {
            p5.writeInt(0);
        }
        p5.writeInt(this.supportSpp);
        p5.writeInt(this.fuzzyMatchName);
        p5.writeInt(this.defaultColor);
        p5.writeInt(this.supportRlmDeviceFunction);
        java.util.Iterator v6_5 = this.protocolType;
        if (v6_5 != null) {
            p5.writeInt(1);
            p5.writeInt(v6_5.intValue());
        } else {
            p5.writeInt(0);
        }
        java.util.Iterator v6_7 = this.btDelayReport;
        if (v6_7 != null) {
            p5.writeInt(1);
            p5.writeInt(v6_7.size());
            java.util.Iterator v6_9 = v6_7.entrySet().iterator();
            while (v6_9.hasNext()) {
                String v0_18 = ((java.util.Map$Entry) v6_9.next());
                p5.writeString(((String) v0_18.getKey()));
                p5.writeString(((String) v0_18.getValue()));
            }
            return;
        } else {
            p5.writeInt(0);
            return;
        }
    }
}
