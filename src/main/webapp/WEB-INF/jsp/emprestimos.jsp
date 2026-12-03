<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="/WEB-INF/jsp/cabecalho.jspf" %>

<section>
    <h2>Registrar empréstimo</h2>
    <form method="post" action="${pageContext.request.contextPath}/emprestimos">
        <input type="hidden" name="acao" value="emprestar">

        <label for="matricula">Usuário</label>
        <select id="matricula" name="matricula" required>
            <option value="">-- selecione --</option>
            <c:forEach items="${usuarios}" var="u">
                <option value="${u.matricula}">${u.nome} (${u.matricula})</option>
            </c:forEach>
        </select>

        <label for="codigoEmp">Item</label>
        <select id="codigoEmp" name="codigoItem" required>
            <option value="">-- selecione --</option>
            <c:forEach items="${itens}" var="item">
                <option value="${item.codigo}">${item.titulo} (${item.codigo})</option>
            </c:forEach>
        </select>

        <label for="dataEmprestimo">Data do empréstimo</label>
        <input id="dataEmprestimo" name="dataEmprestimo" type="date">

        <button type="submit">Emprestar</button>
    </form>
</section>

<section>
    <h2>Registrar devolução</h2>
    <form method="post" action="${pageContext.request.contextPath}/emprestimos">
        <input type="hidden" name="acao" value="devolver">

        <label for="codigoDev">Item devolvido</label>
        <select id="codigoDev" name="codigoItem" required>
            <option value="">-- selecione --</option>
            <c:forEach items="${itens}" var="item">
                <option value="${item.codigo}">${item.titulo} (${item.codigo})</option>
            </c:forEach>
        </select>

        <label for="dataDevolucao">Data da devolução</label>
        <input id="dataDevolucao" name="dataDevolucao" type="date">

        <button type="submit">Devolver</button>
    </form>
</section>

<section>
    <h2>Empréstimos</h2>
    <div class="tabela-wrapper">
    <table>
        <tr>
            <th>Usuário</th><th>Item</th><th>Empréstimo</th><th>Previsto</th>
            <th>Devolução</th><th>Situação</th><th>Atraso (dias)</th><th>Multa</th>
        </tr>
        <c:forEach items="${emprestimos}" var="e">
            <tr>
                <td>${e.usuario}</td>
                <td>${e.titulo} <small>(${e.tipoItem})</small></td>
                <td>${e.dataEmprestimo}</td>
                <td>${e.dataPrevista}</td>
                <td>${e.dataDevolucao}</td>
                <td>${e.situacao}</td>
                <td>${e.diasAtraso}</td>
                <td>${e.multa}</td>
            </tr>
        </c:forEach>
    </table>
    </div>
    <c:if test="${empty emprestimos}"><p>Nenhum empréstimo registrado.</p></c:if>
</section>

<%@ include file="/WEB-INF/jsp/rodape.jspf" %>
