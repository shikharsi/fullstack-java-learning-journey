<%@page language="java" %>

<html>
    <head>
        <link rel="stylesheet" type="text/css" href="style.css">
    </head>
    <body>

        <!-- JSP way to print result -->
        <!-- <h2>Result is : <%= session.getAttribute("result") %></h2>  -->
        <!-- JSTL way to print result -->
        <!-- <h2>Result is : ${result}</h2> -->

        <h2> Welcome in our world...</h2>
        <h2> ${alien}</h2>
        <h> Welcome to ${course} world</h>
    </body>
</html>
