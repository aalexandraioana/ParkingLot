<%--
  Created by IntelliJ IDEA.
  User: alexa
  Date: 11/11/2026
  Time: 11:12 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
 <t:pageTemplate pageTitle="Users">
    <h1>Users</h1>
    <form method="POST" action="${pageContext.request.contextPath}/Users">
        <c:if test="${pageContext.request.isUserInRole('WRITE_USERS')}">
            <a class=" btn btn-primary btn-lg mb-3" href="${pageContext.request.contextPath}/AddUser">Add User</a>
        </c:if>
        <c:if test="${pageContext.request.isUserInRole('INVOICING')}">
            <button class="btn btn-secondary" type="submit">Invoice</button>
        </c:if>
        <div class="container text-center">
            <c:forEach var="user" items="${users}">
                <div class="row mb-3 align-items-center">
                    <div class="col">
                     <c:if test="${pageContext.request.isUserInRole('INVOICING')}">
                         <input type="checkbox" name="user_ids" value="${user.id}" />
                     </c:if>
                     </div>
                     <div class="col">
                         ${user.username}
                     </div>
                     <div class="col">
                         ${user.email}
                     </div>
                     <div class="col">
                        <c:if test="${pageContext.request.isUserInRole('WRITE_USERS')}">
                            <a class="btn btn-secondary" href="${pageContext.request.contextPath}/EditUser?user_id=${user.id}">Edit User</a>
                        </c:if>
                     </div>
                </div>
            </c:forEach>
        </div>
    </form>
  <c:if test="${pageContext.request.isUserInRole('INVOICING') and not empty invoices}">
    <h2>Invoices</h2>
    <c:forEach var="username" items="${invoices}" varStatus="status">
        ${status.index + 1}. ${username}
        <br/>
    </c:forEach>
  </c:if>
 </t:pageTemplate>



