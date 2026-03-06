<%@ taglib prefix="s" uri="/struts-tags" %>

<html>
<head>
<title>View Books</title>
</head>
<body>

<h2>All Books</h2>

<a href="addBookPage">Add New Book</a> <br><br>

<table border="1">
<tr>
<th>ID</th>
<th>Title</th>
<th>Author</th>
<th>Price</th>
<th>Action</th>
</tr>

<s:iterator value="books">

<tr>

<td><s:property value="id"/></td>
<td><s:property value="title"/></td>
<td><s:property value="author"/></td>
<td><s:property value="price"/></td>

<td>

<a href="editBook?id=<s:property value='id'/>">Edit</a>

<a href="deleteBook?id=<s:property value='id'/>">Delete</a>

</td>

</tr>

</s:iterator>

</table>

<br><br>

<a href="searchBook.jsp">Search Book</a>

</body>
</html>
