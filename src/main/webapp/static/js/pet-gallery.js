(function () {
    var main = document.getElementById('petMainPhoto');
    if (!main) return;
    var buttons = document.querySelectorAll('.pet-thumbnails button[data-photo]');
    Array.prototype.forEach.call(buttons, function (button) {
        button.addEventListener('click', function () {
            main.src = button.getAttribute('data-photo');
            Array.prototype.forEach.call(buttons, function (other) { other.classList.remove('is-selected'); });
            button.classList.add('is-selected');
        });
    });
}());
