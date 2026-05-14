package com.oops;

import org.testng.IMethodInstance;
import org.testng.IMethodInterceptor;
import org.testng.ITestContext;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MethodInterceptor implements IMethodInterceptor {


    @Override
    public List<IMethodInstance> intercept(List<IMethodInstance> methods, ITestContext context) {

        List<IMethodInstance>list = new ArrayList<>();

        for(int i=0;i<methods.size();i++){
            if(methods.get(i).getMethod().getMethodName().equals("Test1")){
                methods.get(i).getMethod().setDescription("Test1");
                methods.get(i).getMethod().setInvocationCount(2);
                list.add(methods.get(i));
            }
        }


        for(IMethodInstance method : methods){


        }

        /*
        test1
        test2
         */

        Map<String,Object> mapList = new HashMap<>();
        mapList.put("name","kiran");
        mapList.put("ID","17");
        mapList.put("Single", true);

        Map<String,Object> mapList1 = new HashMap<>();
        mapList.put("name","gurindagunta");
        mapList.put("ID","17");
        mapList.put("Single", true);


        List<Map<String,Object>>li = new ArrayList<>();
        li.add(mapList1);
        li.add(mapList);

        for(int i=0; i<methods.size();i++){

            for(int j=0;j<li.size();j++){
                if(methods.get(i).getMethod().getMethodName().equals(li.get(j).get("name"))){
                    methods.get(i).getMethod().setInvocationCount(Integer.parseInt(String.valueOf(li.get(j).get("ID"))));
                }
                list.add(methods.get(i));

            }
        }
        return list;



      /*
        XSSFWorkbook xssfWorkbook = new XSSFWorkbook("file path");
        XSSFSheet sheet = xssfWorkbook.getSheet("Sheet name");
        int rowLength = sheet.getLAstRow();
        int columnlength = sheet.getRow(0).getLastCell();


        for(int i=1;i<rowLength;i++){

          map=  new HashMap<String,Object>();
            for(int j=0;j<columnlength;j++){
                String key = sheet.getRow(0).getCell(j);
                map.put(key,sheet.getRow(i).getCell(j));
            }
        }

       */
    }

//    public static void testMethod(Method m){
//        if(m.getName().equals("Test1") && list.get(i).get("execute").equals("yes"){
//
//        }
//
//    }
}
