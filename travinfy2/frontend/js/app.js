function logout() {
    localStorage.removeItem('travigo_user');
    localStorage.removeItem('travigo_agency');
    window.location.href = '/index.html';
}

function checkAuth() {
    const user = localStorage.getItem('travigo_user');
    const agency = localStorage.getItem('travigo_agency');
    if (!user && !agency) {
        window.location.href = '/auth/user-login.html';
    }
}

// Format date
function formatDate(dateString) {
    const options = { year: 'numeric', month: 'short', day: 'numeric' };
    return new Date(dateString).toLocaleDateString(undefined, options);
}
