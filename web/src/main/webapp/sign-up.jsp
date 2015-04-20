<%@ taglib prefix="s" uri="/struts-tags" %>
<html>
<head>
    <link rel="stylesheet" href="css/custom.css">
</head>

<body>
<h2>Add User</h2>
<s:form action="signUp">
    <s:textfield name="user.userName" label="Enter User Name"/>
    <s:password name="user.password" label="Enter Password"/>
    <s:submit method="addUser"/>
</s:form>

<table>
    <thead>
    <tr>
        <td>User ID</td>
        <td>User Name</td>
        <td>Password</td>
    </tr>
    </thead>
    <tbody>
    <s:iterator value="userList" var="u">
        <tr>
            <td><s:property value="#u.id"/></td>
            <td><s:property value="userName"/></td>
            <td><s:property value="password"/></td>
        </tr>
    </s:iterator>
    </tbody>
</table>


</body>
</html>