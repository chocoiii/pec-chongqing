package com.pec.web.config;

import java.io.File;

public class PageConfig {
    private static final String base_path = System.getProperty("user.dir");

    public static String FaultDiagnosis_upload = "/home/pec-Sepa/upload/FaultDiagnosis/";
    public static String FaultDiagnosis_download = "/home/pec-Sepa/download/FaultDiagnosis/";
    public static String Fuse_download = "/home/pec-Sepa/download/matlab/";
    public static String Inference_upload = "/home/pec-Sepa/upload/lineloss/";
    public static String Inference_download = "/home/pec-Sepa/download/lineloss/";

//    public static String FaultDiagnosis_upload = base_path + File.separator + "upload" + File.separator + "FaultDiagnosis" + File.separator;
//    public static String FaultDiagnosis_download = base_path + File.separator + "download" + File.separator + "FaultDiagnosis" + File.separator;
//    public static String Fuse_download = base_path + File.separator + "download" + File.separator + "matlab" + File.separator;
//    public static String Inference_upload = base_path + File.separator + "upload" + File.separator + "lineloss" + File.separator;
//    public static String Inference_download = base_path + File.separator + "download" + File.separator + "lineloss" + File.separator;

}
