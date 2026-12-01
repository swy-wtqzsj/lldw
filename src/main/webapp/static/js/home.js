(function () {
    var toggle = document.querySelector('.menu-toggle');
    var nav = document.querySelector('.site-nav');
    if (toggle && nav) {
        toggle.addEventListener('click', function () {
            var open = nav.classList.toggle('is-open');
            toggle.setAttribute('aria-expanded', String(open));
        });
    }

    var images = Array.prototype.slice.call(document.querySelectorAll('.hero-image'));
    if (images.length < 2) return;
    var counter = document.querySelector('.gallery-counter');
    var current = 0;
    function show(index) {
        images[current].classList.remove('is-active');
        current = (index + images.length) % images.length;
        images[current].classList.add('is-active');
        if (counter) counter.textContent = String(current + 1).padStart(2, '0') + ' / ' + String(images.length).padStart(2, '0');
    }
    document.querySelector('.gallery-prev').addEventListener('click', function () { show(current - 1); });
    document.querySelector('.gallery-next').addEventListener('click', function () { show(current + 1); });
    if (!window.matchMedia('(prefers-reduced-motion: reduce)').matches) {
        window.setInterval(function () { show(current + 1); }, 5500);
    }
}());
