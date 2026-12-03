<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="/WEB-INF/jsp/cabecalho.jspf" %>

<section>
    <h2>Cadastrar item</h2>
    <form method="post" action="${pageContext.request.contextPath}/itens">
        <label>Tipo</label>
        <label><input type="radio" name="tipo" value="livro" checked style="width:auto"> Livro físico</label>
        <label><input type="radio" name="tipo" value="ebook" style="width:auto"> E-book</label>

        <label for="codigo">Código</label>
        <input id="codigo" name="codigo" required>

        <label for="titulo">Título</label>
        <input id="titulo" name="titulo" required>

        <label for="autor">Autor (somente livro físico)</label>
        <input id="autor" name="autor">

        <label for="formato">Formato (somente e-book, ex.: PDF, EPUB)</label>
        <input id="formato" name="formato">

        <label for="ano">Ano de publicação</label>
        <input id="ano" name="ano" type="number" required>

        <button type="submit">Cadastrar</button>
    </form>
</section>

<section>
    <h2>Acervo</h2>
    <div class="tabela-wrapper">
    <table>
        <tr><th>Código</th><th>Tipo</th><th>Título</th><th>Autor / Formato</th><th>Ano</th></tr>
        <c:forEach items="${itens}" var="item">
            <tr>
                <td>${item.codigo}</td>
                <td>${item.tipo}</td>
                <td>${item.titulo}</td>
                <td>${item.tipo == 'Livro físico' ? item.autor : item.formato}</td>
                <td>${item.anoPublicacao}</td>
            </tr>
        </c:forEach>
    </table>
    </div>
    <c:if test="${empty itens}"><p>Nenhum item cadastrado.</p></c:if>
</section>

<%@ include file="/WEB-INF/jsp/rodape.jspf" %>
