	(function () {
	var menu = document.getElementById('userMenu');
	if (!menu) return;
	var btn = menu.querySelector('.my-posts');
	function setOpen(open) {
		menu.classList.toggle('open', open);
		btn.setAttribute('aria-expanded', open);
	}
	btn.addEventListener('click', function (e) {
		e.stopPropagation();
		setOpen(!menu.classList.contains('open'));
	});
	document.addEventListener('click', function (e) {
		if (!menu.contains(e.target)) setOpen(false);
	});
	document.addEventListener('keydown', function (e) {
		if (e.key === 'Escape') setOpen(false);
	});
})();