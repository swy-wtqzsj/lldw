<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>流浪猫狗救助系统 · 给它一个家</title>
    <meta name="description" content="浏览待领养猫狗，参与流浪动物救助、志愿活动与知识科普。">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/css/home.css">
</head>
<body>
<a class="skip-link" href="#main">跳到主要内容</a>
<header class="site-header">
    <div class="shell header-inner">
        <a class="brand" href="${pageContext.request.contextPath}/" aria-label="流浪猫狗救助系统首页"><span class="brand-mark">♥</span><span>流浪猫狗救助</span></a>
        <button class="menu-toggle" type="button" aria-controls="site-nav" aria-expanded="false">菜单 <span aria-hidden="true">☰</span></button>
        <nav id="site-nav" class="site-nav" aria-label="主导航">
            <a class="current" href="${pageContext.request.contextPath}/">首页</a>
            <a href="${pageContext.request.contextPath}/pet/list">领养中心</a>
            <a href="${pageContext.request.contextPath}/help/list">求助中心</a>
            <a href="${pageContext.request.contextPath}/lost/list">寻宠启事</a>
            <a href="${pageContext.request.contextPath}/activity/list">志愿活动</a>
            <a href="${pageContext.request.contextPath}/knowledge/list">知识科普</a>
            <a href="${pageContext.request.contextPath}/material/list">物资捐赠</a>
        </nav>
        <div class="header-account">
            <c:choose>
                <c:when test="${not empty sessionScope.loginUser}"><a href="${pageContext.request.contextPath}/message/list">消息</a><a class="account-button" href="${pageContext.request.contextPath}/profile">${sessionScope.loginUser.nickname}</a></c:when>
                <c:otherwise><a href="${pageContext.request.contextPath}/login">登录</a><a class="account-button" href="${pageContext.request.contextPath}/register">注册</a></c:otherwise>
            </c:choose>
        </div>
    </div>
</header>
<main id="main">
    <section class="hero shell" aria-labelledby="hero-title">
        <div class="hero-copy">
            <p class="eyebrow">让每一次相遇都有温度</p>
            <h1 id="hero-title">给流浪的它<br><em>一个温暖的家</em></h1>
            <p class="hero-description">从认识一只猫、一只狗开始。浏览待领养动物，了解救助故事，和志愿者一起把善意变成行动。</p>
            <div class="hero-actions"><a class="button button-primary" href="${pageContext.request.contextPath}/pet/list">去看看待领养的它们 <span aria-hidden="true">↗</span></a><a class="button button-light" href="${pageContext.request.contextPath}/help/list">参与救助</a></div>
            <div class="hero-note"><span class="note-dot"></span> 每一份陪伴，都能改变它的世界</div>
        </div>
        <div class="hero-gallery" aria-label="猫狗照片轮播">
            <img class="hero-image is-active" src="${pageContext.request.contextPath}/static/img/demo-cat-orange.jpg" alt="橘色猫咪的演示照片">
            <img class="hero-image" src="${pageContext.request.contextPath}/static/img/demo-corgi.jpg" alt="柯基犬的演示照片">
            <img class="hero-image" src="${pageContext.request.contextPath}/static/img/demo-persian.jpg" alt="年长猫咪的演示照片">
            <div class="gallery-caption"><span>遇见它们的故事</span><small>图片为演示素材，真实动物请以管理员上传的照片为准</small></div>
            <div class="gallery-controls"><button type="button" class="gallery-prev" aria-label="上一张照片">‹</button><span class="gallery-counter" aria-live="polite">01 / 03</span><button type="button" class="gallery-next" aria-label="下一张照片">›</button></div>
        </div>
    </section>
    <section class="feature-strip shell" aria-label="参与方式">
        <a href="${pageContext.request.contextPath}/pet/list"><span class="feature-icon">♡</span><strong>申请领养</strong><small>寻找与你有缘的伙伴</small><span class="feature-arrow">↗</span></a>
        <a href="${pageContext.request.contextPath}/help/list"><span class="feature-icon">✦</span><strong>参与救助</strong><small>回应需要帮助的生命</small><span class="feature-arrow">↗</span></a>
        <a href="${pageContext.request.contextPath}/activity/list"><span class="feature-icon">✳</span><strong>成为志愿者</strong><small>用行动传递温暖</small><span class="feature-arrow">↗</span></a>
    </section>
    <section class="pets-section shell" aria-labelledby="pets-title">
        <div class="section-heading"><div><p class="eyebrow">等待与你相遇</p><h2 id="pets-title">看看这些可爱的伙伴</h2><p>每只动物都有自己的经历，也期待新的故事。</p></div><a class="text-link" href="${pageContext.request.contextPath}/pet/list">查看全部待领养动物 <span aria-hidden="true">↗</span></a></div>
        <div class="pet-grid">
            <c:forEach var="pet" items="${featuredPets}">
                <article class="pet-card">
                    <a class="pet-photo" href="${pageContext.request.contextPath}/pet/detail/${pet.petId}" aria-label="查看${pet.petName}的详情"><img src="${pageContext.request.contextPath}${empty pet.photo ? '/static/img/default.svg' : pet.photo}" alt="${pet.petName}的照片" loading="lazy" onerror="this.onerror=null;this.src='${pageContext.request.contextPath}/static/img/default.svg'"><c:if test="${fn:startsWith(pet.photo, '/static/img/demo-')}"><span class="demo-label">演示照片</span></c:if></a>
                    <div class="pet-info"><span class="pet-species">${pet.speciesText}</span><h3>${pet.petName}</h3><p>${pet.breed} · ${pet.genderText} · ${pet.ageStageText}</p><a href="${pageContext.request.contextPath}/pet/detail/${pet.petId}">了解${pet.petName} <span aria-hidden="true">→</span></a></div>
                </article>
            </c:forEach>
            <c:if test="${empty featuredPets}"><p class="empty-state">目前没有待领养动物，欢迎稍后再来看看。</p></c:if>
        </div>
    </section>
    <section class="story-section" id="about"><div class="shell story-inner"><div><p class="eyebrow">关于我们</p><h2>让救助更有序，<br>让关爱走得更远。</h2></div><div><p>平台连接求助者、领养家庭、志愿者与管理人员，记录从发现、救助到领养和回访的过程。</p><div class="story-links"><a href="${pageContext.request.contextPath}/lost/list">寻找走失伙伴 ↗</a><a href="${pageContext.request.contextPath}/knowledge/list">学习养护知识 ↗</a><a href="${pageContext.request.contextPath}/material/list">查看物资需求 ↗</a></div></div></div></section>
</main>
<footer class="site-footer"><div class="shell footer-inner"><strong>流浪猫狗救助系统</strong><span>让每一份善意，都有到达的方向。</span><a href="${pageContext.request.contextPath}/report/publish">问题举报</a></div></footer>
<script src="${pageContext.request.contextPath}/static/js/home.js" defer></script>
</body>
</html>
