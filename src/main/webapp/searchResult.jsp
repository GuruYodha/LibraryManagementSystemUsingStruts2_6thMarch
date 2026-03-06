<%@ taglib prefix="s" uri="/struts-tags" %>

<html>
<head>
<title>Search Result</title>
</head>
<body>

<h2>Search Result</h2>

<s:if test="book!=null">

<table border="1">

<tr>
<th>ID</th>
<th>Title</th>
<th>Author</th>
<th>Price</th>
</tr>

<tr>

<td><s:property value="book.id"/></td>
<td><s:property value="book.title"/></td>
<td><s:property value="book.author"/></td>
<td><s:property value="book.price"/></td>

</tr>

</table>

</s:if>

<s:else>

Book Not Found

</s:else>

<br><br>

<a href="viewBooks">Back</a>

</body>
</html>
