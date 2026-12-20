package lecture_22_aop_introduction_demo.lecture_22_APO.Introduction.Dem.service;


public class LoggingServiceUtil {

    public static void logStart(String className, String methodName){
        System.out.println("Executing :" + className +" : "+ methodName );
    }


    public static void logEnd(String className, String methodName){
        System.out.println("Finishing :" + className +" : "+ methodName );
    }
}
