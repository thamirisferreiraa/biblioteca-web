<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="/WEB-INF/jsp/cabecalho.jspf" %>

<section>
    <h2>Cadastrar usuário</h2>
    <form method="post" action="${pageContext.request.contextPath}/usuarios">
        <label for="matricula">Matrícula</label>
        <input id="matricula" name="matricula" required>

        <label for="nome">Nome</label>
        <input id="nome" name="nome" required>

        <label for="email">E-mail</label>
        <input id="email" name="email" type="email" required>

        <button type="submit">Cadastrar</button>
    </form>
</section>

<section>
    <h2>Usuários cadastrados</h2>
    <div class="tabela-wrapper">
    <table>
        <tr><th>Matrícula</th><th>Nome</th><th>E-mail</th></tr>
        <c:forEach items="${usuarios}" var="u">
            <tr>
                <td>${u.matricula}</td>
                <td>${u.nome}</td>
                <td>${u.email}</td>
            </tr>
        </c:forEach>
    </table>
    </div>
    <c:if test="${empty usuarios}"><p>Nenhum usuário cadastrado.</p></c:if>
</section>

<%@ include file="/WEB-INF/jsp/rodape.jspf" %>
