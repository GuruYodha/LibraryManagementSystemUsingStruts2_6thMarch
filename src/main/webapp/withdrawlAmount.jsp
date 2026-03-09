<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Withdraw Money</title>
</head>

<body>

	<h1>Soumik Bank Service</h1>
	<s:form action="withdrawAction">

		<s:textfield label="Amount you want to withdraw" name="money" />

		<s:submit value="Withdraw" />


	</s:form>

</body>
</html>