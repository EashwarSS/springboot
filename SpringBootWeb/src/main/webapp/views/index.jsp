<%@page language="java" %>

<html>
  <head>
      <link rel="stylesheet" type="text/css" href="style.css">
  </head>
    <body>
       <h2>Hello Eashwar..!</h2>
<%--         <form action="add">--%>
<%--             <label for="num1">Enter First Number:</label>--%>
<%--             <input type="text" id="num1" name="num1"><br>--%>
<%--             <label for="num2">Enter Second Number:</label>--%>
<%--             <input type="text" id="num2" name="num2"><br>--%>
<%--             <input type="submit" value="Submit">--%>

<%--         </form>--%>
    <form action="addAlien">
        <label for="aid">Enter ID:</label>
        <input type="text" id="aid" name="aid><br>
        <label for="name">Enter Name:</label>
        <input type="text" id="name" name="name"><br>
        <input type="submit" value="Submit">
    </form>
    </body>
</html>