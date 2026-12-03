(function () {
    const prefersReducedMotion = window.matchMedia('(prefers-reduced-motion: reduce)').matches;
    const supportsCrossDocVT = 'onpagereveal' in window;

    // Restaurar visibilidad al volver con botones Atrás/Adelante (bfcache)
    window.addEventListener('pageshow', () => {
        document.querySelectorAll('.page-leaving').forEach(el => el.classList.remove('page-leaving'));
    });

    // Fallback suave de salida solo en navegadores sin View Transitions nativas
    if (!prefersReducedMotion && !supportsCrossDocVT) {
        document.addEventListener('click', (event) => {
            if (event.defaultPrevented || event.button !== 0) return;
            if (event.metaKey || event.ctrlKey || event.shiftKey || event.altKey) return;

            const link = event.target.closest('a[href]');
            if (!link) return;

            const rawHref = link.getAttribute('href');
            if (!rawHref || rawHref.startsWith('#') || rawHref.startsWith('javascript:')
                || rawHref.startsWith('mailto:') || rawHref.startsWith('tel:')) {
                return;
            }
            if (link.hasAttribute('download') || link.hasAttribute('onclick')
                || link.hasAttribute('data-bs-toggle')) {
                return;
            }
            if (link.target && link.target !== '_self') return;

            let targetUrl;
            try {
                targetUrl = new URL(link.href, window.location.href);
            } catch {
                return;
            }
            if (targetUrl.origin !== window.location.origin) return;
            if (targetUrl.pathname === window.location.pathname && targetUrl.search === window.location.search) {
                return;
            }

            const targetEl = document.querySelector('.page-transition-target');
            if (!targetEl) return;

            event.preventDefault();
            targetEl.classList.add('page-leaving');
            setTimeout(() => {
                window.location.href = targetUrl.href;
            }, 140);
        });
    }

    // Scroll-reveal suave para secciones de la Landing Page
    const revealItems = document.querySelectorAll('.reveal-on-scroll');
    if (revealItems.length > 0) {
        if (prefersReducedMotion || !('IntersectionObserver' in window)) {
            revealItems.forEach(el => el.classList.add('is-visible'));
        } else {
            const observer = new IntersectionObserver((entries, obs) => {
                entries.forEach(entry => {
                    if (entry.isIntersecting) {
                        entry.target.classList.add('is-visible');
                        obs.unobserve(entry.target);
                    }
                });
            }, { threshold: 0.12, rootMargin: '0px 0px -30px 0px' });

            revealItems.forEach(el => observer.observe(el));
        }
    }
})();
