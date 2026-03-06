<%@ taglib prefix="s" uri="/struts-tags" %>

<html>
<head>
<title>Search Book</title>
</head>
<body>

<h2>Search Book By ID</h2>

<s:form action="searchBook">

<s:textfield name="id" label="Enter Book ID"/>

<s:submit value="Search"/>

</s:form>

</body>
</html>
