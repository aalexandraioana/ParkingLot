<%--
  Created by IntelliJ IDEA.
  User: alexa
  Date: 11/25/2026
  Time: 10:49 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<t:pageTemplate pageTitle="Add User">
            <h1>Add User</h1>
            <form class="needs-validation" novalidate method="POST" action="${pageContext.request.contextPath}/AddUser">
            <div class="row">
                <div class="col-sm-6 mb-3">
                    <label for="username">Username</label>
                    <input type="text" class="form-control" id="username" name="username" placeholder="Your name" value="" required>
                    <div class="invalid-feedback">
                        Username is required.
                    </div>
                </div>
            </div>
            <div class="row">
                <div class="col-sm-6 mb-3">
                    <label for="email">Email</label>
                    <input type="email" class="form-control" id="email" name="email" placeholder="yourname@example.com" value="" required>
                    <div class="invalid-feedback">
                        Email is required.
                    </div>
                </div>
            </div>
            <div class="row">
                <div class="col-sm-6 mb-3">
                    <label for="password">Password</label>
                    <input type="password" class="form-control" id="password" name="password" value="" required>
                    <div class="invalid-feedback">
                        Password is required.
                    </div>
                </div>
            </div>
            <div class="row">
                <div class="col-sm-6 mb-3">
                    <c:forEach var="user_group" items="${userGroups}">
                        <div class="form-check">
                            <input class="form-check-input" type="checkbox" name="user_groups" id="group_${user_group}" value="{user_group}" ${selectedGroups.contains(user_group) ? 'checked' : ''}>
                            <label class="form-check-label" for="group_${user_group}">${user_group}</label>
                        </div>
                    </c:forEach>
                </div>
            </div>
            <button class="btn btn-primary btn-lg" type="submit">Save</button>
            </form>
</t:pageTemplate>
