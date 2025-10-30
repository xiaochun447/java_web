import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Arrays;
import java.util.Map;

@WebServlet("/req03")
public class Request03  extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    //1.获得请求参数--中文会乱码--等会解决
    //1.一个名字一个值
    String name = request.getParameter("name");
    System.out.println("name="+name);
    //2.一个名字多个值
        String[] hobbies = request.getParameterValues("hobby");
        System.out.println(Arrays.toString(hobbies));
        //3.我们接受完--数据--封装
        Map<String, String[]> parameterMap = request.getParameterMap();
        //将名字和值都封装到map集合中
        //System.out.println(parameterMap);
        parameterMap.forEach((k,v)->{
            System.out.println(k+"--"+Arrays.toString(v));
        });
        //页面提交数据 --实体--业务数据进行绑定！！！
        //可以借助一些工具DBUTILS..了解 --  手动封装  --后期框架就可以自动封装

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doGet(request, response);
    }
}
