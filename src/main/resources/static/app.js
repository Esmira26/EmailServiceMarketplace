let stompClient = null;

function connect() {
    // Eyni portda olduğun üçün tam URL yerinə nisbi path daha etibarlıdır
    const socket = new SockJS('/ws');
    stompClient = Stomp.over(socket);

    // Konsolda lazımsız loqları azaltmaq üçün (istəyə bağlı)
    stompClient.debug = null;

    stompClient.connect({}, function (frame) {
        console.log('Bağlantı uğurludur: ' + frame);

        // Status badge-ni yaşıl et
        const statusBadge = document.getElementById('status');
        if (statusBadge) {
            statusBadge.className = "badge bg-success";
            statusBadge.innerText = "Onlayn";
        }

        // Kanala abunə olmaq
        stompClient.subscribe('/topic/notifications', function (response) {
            const data = JSON.parse(response.body);
            renderNotification(data);
        });
    }, function (error) {
        console.log('Bağlantı xətası: ' + error);

        // Xəta halında badge-i qırmızı et
        const statusBadge = document.getElementById('status');
        if (statusBadge) {
            statusBadge.className = "badge bg-danger";
            statusBadge.innerText = "Bağlı deyil";
        }

        // 5 saniyə sonra yenidən cəhd et
        setTimeout(connect, 5000);
    });
}

function renderNotification(msg) {
    const container = document.getElementById('notifications');
    // Əgər ilk bildiriş gəlirsə, "Sifariş gözlənilir" yazısını sil
    if (container.innerHTML.includes("text-muted")) {
        container.innerHTML = "";
    }

    const html = `
        <div class="card shadow-sm p-3 mb-2 border-start border-success border-4 notification-card">
            <div class="d-flex justify-content-between">
                <strong class="text-dark">${msg.sender || 'Sistem'}</strong>
                <small class="text-muted">${new Date().toLocaleTimeString()}</small>
            </div>
            <p class="mb-0 text-secondary">${msg.content}</p>
        </div>
    `;
    container.insertAdjacentHTML('afterbegin', html);
}

// Səhifə yüklənəndə qoşul
connect();