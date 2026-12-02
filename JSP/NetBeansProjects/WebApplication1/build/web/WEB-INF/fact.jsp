<%-- 
    Document   : fact.jsp
    Created on : Nov 30, 2026, 8:15:30 AM
    Author     : manish
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Factoral Number!</h1>
        
    <from action="fact.jsp" method="post" >
        <input type="number" name="num" required><!-- comment -->
        <input type="submit" value="calculte"><!-- comment -->
        
    </from>
    <%
        String n = request.getParameter("num");
        
    if(n != null)
    {
      int num = Integer.parseInt(n);
      long fact = 1;
      
      if(num < 0)
      {
        out.println("Fact is not defined");
    }else{
        for(int i = 1;i<=num;i++)
        fact = fact * i;
    }
    }
    %>
    </body>
</html>
