<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>提交回访</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/css/theme.css?v=20261130">
</head>
<body>
<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
    <div class="container">
        <a class="navbar-brand" href="${pageContext.request.contextPath}/">流浪猫狗救助系统</a>
    </div>
</nav>

<div class="container mt-4">
    <h3>提交回访</h3>
    <p class="text-muted">请定期反馈宠物近况，帮助我们了解它的适应情况。</p>

    <c:if test="${not empty error}">
        <div class="alert alert-danger">${error}</div>
    </c:if>

    <form action="${pageContext.request.contextPath}/pet/revisit_save" method="post">
        <input type="hidden" name="adoptId" value="${adoptId}">

        <div class="mb-3">
            <label class="form-label">宠物近况描述</label>
            <textarea name="healthDesc" class="form-control" rows="4" placeholder="描述宠物最近的健康状况、饮食、情绪等情况..." required></textarea>
        </div>

        <div class="mb-3">
            <label class="form-label" for="revisitPhotoFile">宠物近况照片（可选）</label>
            <input type="hidden" id="revisitPhoto" name="photo">
            <input type="file" id="revisitPhotoFile" accept="image/jpeg,image/png,image/gif,image/webp" class="form-control" onchange="uploadImage(this,'revisitPhoto','revisitPhotoPreview')">
            <img id="revisitPhotoPreview" class="mt-2 rounded" style="display:none;max-width:240px;max-height:180px;object-fit:cover" alt="照片预览">
            <div class="form-text">支持 JPG、PNG、GIF、WebP，最大 5 MB。</div>
        </div>

        <button type="submit" class="btn btn-primary">提交回访</button>
        <a href="${pageContext.request.contextPath}/pet/my" class="btn btn-outline-secondary">返回</a>
    </form>
</div>
<script>window.APP_CTX='${pageContext.request.contextPath}';window.UPLOAD_ENDPOINT='/user/upload';</script>
<script src="${pageContext.request.contextPath}/static/js/upload.js?v=20261130"></script>
</body>
</html>
