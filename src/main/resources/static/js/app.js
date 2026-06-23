// Smart City Guide - Main JS

// Map relay via data attributes (Thymeleaf 3.1 blocks strings in onclick)
document.addEventListener('DOMContentLoaded', () => {

    // Attach map button listeners
    document.querySelectorAll('.map-btn').forEach(btn => {
        btn.addEventListener('click', () => {
            const lat = btn.getAttribute('data-lat');
            const lng = btn.getAttribute('data-lng');
            if (lat && lng) {
                const url = `https://www.openstreetmap.org/?mlat=${lat}&mlon=${lng}#map=16/${lat}/${lng}`;
                window.open(url, '_blank');
            }
        });
    });

    // Live search filter
    const searchInput = document.getElementById('searchInput');
    if (searchInput) {
        let debounceTimer;
        searchInput.addEventListener('input', () => {
            clearTimeout(debounceTimer);
            debounceTimer = setTimeout(() => {
                const q = searchInput.value.trim();
                if (q.length >= 2) filterCards(q);
                else if (q.length === 0) showAllCards();
            }, 300);
        });
    }
});

function filterCards(query) {
    const cards = document.querySelectorAll('.place-card');
    const q = query.toLowerCase();
    let visible = 0;
    cards.forEach(card => {
        const matches = card.textContent.toLowerCase().includes(q);
        card.style.display = matches ? '' : 'none';
        if (matches) visible++;
    });
    const counter = document.getElementById('resultsCount');
    if (counter) counter.textContent = `${visible} result${visible !== 1 ? 's' : ''}`;
}

function showAllCards() {
    document.querySelectorAll('.place-card').forEach(c => c.style.display = '');
    const total = document.querySelectorAll('.place-card').length;
    const counter = document.getElementById('resultsCount');
    if (counter) counter.textContent = `${total} location${total !== 1 ? 's' : ''}`;
}

function confirmDelete(formId, entityName) {
    if (confirm(`Delete "${entityName}"? This cannot be undone.`)) {
        document.getElementById(formId).submit();
    }
}
